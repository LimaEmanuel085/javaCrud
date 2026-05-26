package com.emanuelDev.javaCrud.service;

import com.emanuelDev.javaCrud.database.model.ProductEntity;
import com.emanuelDev.javaCrud.dto.ProductDto;
import com.emanuelDev.javaCrud.exception.NotFoundException;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {
    private static final List<ProductEntity> PRODUCT_LIST = new ArrayList<>();

    static { //Cria uma lista STATIC (não precisa ser instanciada para ser utilizada) de produtos para simular um banco de dados
        PRODUCT_LIST.add(ProductEntity.builder()
                .id(1)
                .name("Notebook")
                .description("Notebook ASUS")
                .value(new BigDecimal(3500))
                .quantity(2)
                .build());
        PRODUCT_LIST.add(ProductEntity.builder()
                .id(2)
                .name("Celular")
                .description("Celular Samsung")
                .value(new BigDecimal(2000))
                .quantity(2)
                .build());
        PRODUCT_LIST.add(ProductEntity.builder()
                .id(3)
                .name("Fone")
                .description("Fone de ouvido razer")
                .value(new BigDecimal(300))
                .quantity(2)
                .build());
    }

    public List<ProductEntity> findAll() {
        return new ArrayList<>(PRODUCT_LIST); //List<> -> imutável - ArrayList<> -> mutável
    }

    public ProductEntity findById(Integer id) throws NotFoundException {
        Optional<ProductEntity> productOptional = PRODUCT_LIST.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst();

        return productOptional.orElseThrow(() -> new NotFoundException("Produto não encontrado"));
    }

    public ProductEntity createProduct(ProductDto productDto) {

        Integer identificador = PRODUCT_LIST.stream()
                .mapToInt(ProductEntity::getId)
                .max()
                .orElse(0) + 1;

        ProductEntity newProduct = ProductEntity.builder()
                .id(identificador)
                .name(productDto.getName())
                .description(productDto.getDescription())
                .value(productDto.getValue())
                .quantity(productDto.getQuantity())
                .build();

        PRODUCT_LIST.add(newProduct);

        return newProduct;
    }

    public ProductEntity updateProduct(ProductDto productDto, Integer id) throws NotFoundException {

        ProductEntity updatedProduct = PRODUCT_LIST.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new NotFoundException("Produto não encontrado"));

        updatedProduct.setName(productDto.getName());
        updatedProduct.setDescription(productDto.getDescription());
        updatedProduct.setValue(productDto.getValue());
        updatedProduct.setQuantity(productDto.getQuantity());

        return updatedProduct;
    }

    public void deleteProduct(Integer id) {
        PRODUCT_LIST.removeIf(p -> p.getId().equals(id));
    }
}
