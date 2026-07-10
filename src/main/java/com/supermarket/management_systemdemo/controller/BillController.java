package com.supermarket.management_systemdemo.controller;

import com.supermarket.management_systemdemo.model.Bill;
import com.supermarket.management_systemdemo.model.BillItem;
import com.supermarket.management_systemdemo.model.Product;
import com.supermarket.management_systemdemo.repository.BillRepository;
import com.supermarket.management_systemdemo.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/bills")
@CrossOrigin(origins = "*")
public class BillController {

    @Autowired
    private BillRepository billRepository;

    @Autowired
    private ProductRepository productRepository;

    @GetMapping
    public List<Bill> getAllBills() {
        return billRepository.findAllByOrderByDateDesc();
    }

    @GetMapping("/search/{phone}")
    public List<Bill> searchByPhone(@PathVariable String phone) {
        return billRepository.findByCustomerPhone(phone);
    }

    @PostMapping
    public ResponseEntity<?> createBill(@RequestBody Bill bill) {
        // Validate stock
        for (BillItem item : bill.getItems()) {
            Product product = productRepository.findByName(item.getName());
            if (product == null || product.getStock() < item.getQuantity()) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body(Map.of("error", "Short stock for " + item.getName()));
            }
        }

        // Deduct stock
        for (BillItem item : bill.getItems()) {
            Product product = productRepository.findByName(item.getName());
            product.setStock(product.getStock() - item.getQuantity());
            productRepository.save(product);
        }

        // Save bill
        Bill savedBill = billRepository.save(bill);
        return ResponseEntity.ok(Map.of("message", "Success", "bill", savedBill));
    }
}