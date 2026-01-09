package org.example.service;

import lombok.RequiredArgsConstructor;
import org.example.entity.FinanceUser;
import org.example.exception.UserNotFoundException;
import org.example.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {
  private final UserRepository userRepository;

  private static FinanceUser currentUser;

  public FinanceUser getCurrentUser() {
    if (currentUser == null) {
      return null;
    }

    var userUpdate = userRepository.findById(currentUser.getName());
    currentUser = userUpdate.orElse(null);
    return currentUser;
  }

  public FinanceUser login(String name, String password) {
    var user = userRepository.findByNameAndPassword(name, password);

    if (user.isEmpty()) {
      throw new UserNotFoundException();
    }

    currentUser = user.get();
    return currentUser;
  }

  public FinanceUser register(String name, String password) {
    currentUser =
        userRepository.save(FinanceUser.builder().name(name).password(password).balance(0).build());
    return currentUser;
  }

  public boolean isNameTaken(String name) {
    return userRepository.existsByName(name);
  }

  public void logout() {
    currentUser = null;
  }

  public void changeBalance(Integer amount) {
    var user = getCurrentUser();

    if (user == null) {
      return;
    }

    user.setBalance(user.getBalance() + amount);
    userRepository.save(user);
  }
}
