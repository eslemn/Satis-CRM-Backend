package com.eslem.Project.repository;

import com.eslem.Project.Entities.Customers;
import jakarta.persistence.Id;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.yaml.snakeyaml.events.Event;

@Repository
public interface CustomerRepository extends JpaRepository<Customers , Integer> {
}
