package org.karthick.macrova.foodsuggest.dto;

import lombok.Data;

@Data
public class FilterDTO {

  private String mealFilter;
  private String mealTypeFilter;
  private String dietTypeFilter;
}
