package com.example.cibil;

import java.util.Random;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CibilScoreController {

  @GetMapping("/cibil/score/{panCardNumber}")
  public int getScore(@PathVariable("panCardNumber") String panCardNumber) {
      int seed = Math.abs(panCardNumber.hashCode());
      Random random = new Random(seed);
      return 300 + random.nextInt(601);
  }

}
