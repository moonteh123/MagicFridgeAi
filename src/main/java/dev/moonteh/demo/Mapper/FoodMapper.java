package dev.moonteh.demo.Mapper;

import dev.moonteh.demo.DTO.FoodRequestDTO;
import dev.moonteh.demo.DTO.FoodResponseDTO;
import dev.moonteh.demo.model.FoodItem;
import org.springframework.stereotype.Component;

@Component
public class FoodMapper {

    public FoodItem map(FoodRequestDTO foodRequestDTO) {
        FoodItem foodItem = new FoodItem();

        foodItem.setNome(foodRequestDTO.getNome());
        foodItem.setCategoria(foodRequestDTO.getCategoria());
        foodItem.setQuantidade(foodRequestDTO.getQuantidade());
        foodItem.setValidade(foodRequestDTO.getValidade());
        return foodItem;

    }

    public FoodResponseDTO map(FoodItem foodItem) {
        FoodResponseDTO foodResponseDTO = new FoodResponseDTO();

        foodResponseDTO.setId(foodItem.getId());
        foodResponseDTO.setNome(foodItem.getNome());
        foodResponseDTO.setCategoria(foodItem.getCategoria());
        foodResponseDTO.setQuantidade(foodItem.getQuantidade());
        foodResponseDTO.setValidade(foodItem.getValidade());
        return foodResponseDTO;
    }
}
