package com.ebexmart.repository;

import com.ebexmart.entity.Customer;
import com.ebexmart.entity.CustomerDocument;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerMongoRespository extends MongoRepository<CustomerDocument, Long> {
}
