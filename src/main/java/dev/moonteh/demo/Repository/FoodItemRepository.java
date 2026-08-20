package dev.moonteh.demo.Repository;

import dev.moonteh.demo.model.FoodItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FoodItemRepository extends JpaRepository <FoodItem, Long>{
}
