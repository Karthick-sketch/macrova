package org.karthick.macrova.foodsuggest.service;

import java.util.List;
import lombok.AllArgsConstructor;
import org.karthick.macrova.foodsuggest.dto.FilterDTO;
import org.karthick.macrova.foodsuggest.entity.*;
import org.karthick.macrova.foodsuggest.repository.*;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class FoodSuggestService {

  private final FoodSuggestRepository foodSuggestRepository;

  public List<FoodSuggest> suggestFood(FilterDTO filterDTO) {
    return foodSuggestRepository.findByMealAndMealTypeAndDietType(
      filterDTO.getMealFilter().toLowerCase(),
      filterDTO.getMealTypeFilter().toLowerCase(),
      filterDTO.getDietTypeFilter().toLowerCase()
    );
  }
}
