package org.example.repository;

import java.util.Optional;
import java.util.UUID;

import org.example.entity.Category;
import org.example.entity.FinanceUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface CategoryRepository extends JpaRepository<Category, UUID> {
  Optional<Category> findByNameAndUser(String name, FinanceUser user);
}
