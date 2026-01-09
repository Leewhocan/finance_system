package org.example.action;

import lombok.RequiredArgsConstructor;
import org.example.exception.ExitException;
import org.springframework.stereotype.Component;


@Component
@RequiredArgsConstructor
public class ExitAction implements Action {

  @Override
  public String getName() {
    return "Exit";
  }

  @Override
  public void run() {
    throw new ExitException();
  }
}
