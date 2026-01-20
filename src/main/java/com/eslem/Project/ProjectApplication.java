package com.eslem.Project;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

// Entity (Customers.java) sınıfını taramak için:
@EntityScan(basePackages = {"com.eslem.Project.Entities"})
// Repository arayüzlerini taramak için: (Repository paketinizin com.eslem.Project.repository olduğunu varsayıyorum)
@EnableJpaRepositories(basePackages = {"com.eslem.Project.repository"})
@SpringBootApplication
@EnableJpaAuditing
public class ProjectApplication {

    public static void main(String[] args) {
        SpringApplication.run(ProjectApplication.class, args);
    }

}