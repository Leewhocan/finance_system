package org.example.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.example.entity.FinanceUser;

@Repository
public interface UserRepository extends JpaRepository<FinanceUser, String> {
  boolean existsByName(String name);

  Optional<FinanceUser> findByNameAndPassword(String name, String password);
}
