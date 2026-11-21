package org.karthick.macrova.foodsuggest.entity;

import lombok.Data;
import org.karthick.macrova.shared.model.Calories;
import org.karthick.macrova.shared.model.Macros;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection = "food_suggests")
public class FoodSuggest {

  private @Id String id;
  private String name;
  private Calories calories;
  private Macros macronutrients;
  private String description;
  private String meal;
  private String mealType;
  private String dietType;
}
