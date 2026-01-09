package org.example.action;

import lombok.RequiredArgsConstructor;
import org.example.service.UserService;
import org.springframework.stereotype.Component;


@Component
@RequiredArgsConstructor
public class LogoutAction implements Action {
  private final UserService userService;

  @Override
  public String getName() {
    return "Logout";
  }

  @Override
  public void run() {
    userService.logout();
  }
}
