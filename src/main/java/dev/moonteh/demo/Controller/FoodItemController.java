package dev.moonteh.demo.Controller;

import dev.moonteh.demo.DTO.FoodRequestDTO;
import dev.moonteh.demo.DTO.FoodResponseDTO;
import dev.moonteh.demo.service.FoodItemService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/foods")
public class FoodItemController {

    private final FoodItemService foodItemService;

    public FoodItemController(FoodItemService foodItemService) {
        this.foodItemService = foodItemService;
    }

    //Listar todos itens
    @GetMapping("/listar")
    public ResponseEntity<List<FoodResponseDTO>> listar() {
        List<FoodResponseDTO> foodResponseDTOS = foodItemService.listar();
        return ResponseEntity.ok(foodResponseDTOS);
    }

    //POST
    @PostMapping("/criar")
    public ResponseEntity<FoodResponseDTO> criar(@RequestBody FoodRequestDTO foodRequestDTO) {
        FoodResponseDTO foodItem = foodItemService.criar(foodRequestDTO);
        return ResponseEntity.ok(foodItem);

    }

    //PUT - atualizar por id
    @PutMapping("/atualizar/{id}")
    public ResponseEntity<FoodResponseDTO> atualizar(@PathVariable Long id, @RequestBody FoodRequestDTO foodRequestDTO) {
        FoodResponseDTO foodItem = foodItemService.atualizar(foodRequestDTO, id);
        return ResponseEntity.ok(foodItem);

    }

    //DELETE
    @DeleteMapping("/deletar/{id}")
    public ResponseEntity<FoodResponseDTO> deletar(@PathVariable Long id) {
        FoodResponseDTO foodItem = foodItemService.remover(id);
        return ResponseEntity.ok(foodItem);
    }
    /*GET LISTAR POR ID*/
    @GetMapping("/listar/{id}")
    public ResponseEntity<FoodResponseDTO> listar(@PathVariable Long id) {
        FoodResponseDTO foodItem = foodItemService.listarPorId(id);
        return ResponseEntity.ok(foodItem);
    }
}


