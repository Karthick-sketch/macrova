package org.karthick.macrova.foodsuggest.repository;

import java.util.List;
import org.karthick.macrova.foodsuggest.entity.FoodSuggest;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

public interface FoodSuggestRepository
  extends MongoRepository<FoodSuggest, String>
{
  @Query("{ 'meal': ?0, 'mealType': ?1, 'dietType': ?2 }")
  List<FoodSuggest> findByMealAndMealTypeAndDietType(
    String meal,
    String mealType,
    String dietType
  );
}
