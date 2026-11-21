package org.karthick.macrova.foodsuggest.controller;

import java.util.List;
import lombok.AllArgsConstructor;
import org.karthick.macrova.foodsuggest.dto.FilterDTO;
import org.karthick.macrova.foodsuggest.entity.FoodSuggest;
import org.karthick.macrova.foodsuggest.service.FoodSuggestService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/food-suggest")
@AllArgsConstructor
public class FoodSuggestController {

  private final FoodSuggestService foodSuggestService;

  @PostMapping
  public List<FoodSuggest> suggestFood(@RequestBody FilterDTO filterDTO) {
    return foodSuggestService.suggestFood(filterDTO);
  }
}
