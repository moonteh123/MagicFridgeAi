package dev.moonteh.demo.service;

import dev.moonteh.demo.DTO.FoodRequestDTO;
import dev.moonteh.demo.DTO.FoodResponseDTO;
import dev.moonteh.demo.Mapper.FoodMapper;
import dev.moonteh.demo.Repository.FoodItemRepository;
import dev.moonteh.demo.model.FoodItem;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class FoodItemService {
    private final FoodItemRepository foodItemRepository;
    private final FoodMapper foodMapper;

    public FoodItemService(FoodItemRepository foodItemRepository, FoodMapper foodMapper) {
        this.foodItemRepository = foodItemRepository;
        this.foodMapper = foodMapper;
    }


    /*criar item*/
    public FoodResponseDTO criar(FoodRequestDTO foodRequestDTO) {
        FoodItem foodItem = foodMapper.map(foodRequestDTO);
        FoodItem createdFoodItem = foodItemRepository.save(foodItem);

        return foodMapper.map(createdFoodItem);
    }

    /*Listar todas comidas*/

    public List<FoodResponseDTO> listar() {
        List<FoodItem> listFoodItem = foodItemRepository.findAll();
        return listFoodItem.stream().map(foodMapper::map).toList();
    }

    /*Lista comida por id*/

    public FoodResponseDTO listarPorId(Long id) {
        FoodItem foodItem =  foodItemRepository.findById(id).
                orElseThrow(() -> new RuntimeException("Comida não encontrada"));

        return foodMapper.map(foodItem);
    }

    /*Atualizar comida*/

    public FoodResponseDTO atualizar(FoodRequestDTO foodRequestDTO, Long id) {
        FoodItem foodItem = foodItemRepository.findById(id).
                orElseThrow(() -> new RuntimeException("Item não cadastrado no banco"));

        foodItem.setNome(foodRequestDTO.getNome());
        foodItem.setQuantidade(foodRequestDTO.getQuantidade());
        foodItem.setValidade(foodRequestDTO.getValidade());
        foodItemRepository.save(foodItem);
        return foodMapper.map(foodItem);
    }

    /*Deletar comida*/

    public FoodResponseDTO remover(Long id) {
        FoodItem foodItem = foodItemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Item não encontrado"));

        foodItemRepository.delete(foodItem);
        return foodMapper.map(foodItem);
    }
}

