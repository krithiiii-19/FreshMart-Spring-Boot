package com.supermarket.management_systemdemo.repository;

import com.supermarket.management_systemdemo.model.Bill;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;

public interface BillRepository extends MongoRepository<Bill, String> {
    List<Bill> findAllByOrderByDateDesc();
    List<Bill> findByCustomerPhone(String customerPhone);
}