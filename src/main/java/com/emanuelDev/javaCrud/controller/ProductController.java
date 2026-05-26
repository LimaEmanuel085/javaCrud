package com.emanuelDev.javaCrud.controller;

import com.emanuelDev.javaCrud.database.model.ProductEntity;
import com.emanuelDev.javaCrud.dto.ProductDto;
import com.emanuelDev.javaCrud.exception.NotFoundException;
import com.emanuelDev.javaCrud.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {

    public final ProductService productService;

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<ProductEntity> getAll() {

        return productService.findAll();

    }

    @GetMapping(value = "/{id}")
    @ResponseStatus(HttpStatus.OK)
    public ProductEntity findById(@PathVariable("id") Integer id) throws NotFoundException {
        return productService.findById(id);
    }

    @PostMapping(value = "")
    @ResponseStatus(HttpStatus.CREATED)
    public ProductEntity createProduct(@RequestBody ProductDto productDto) {

        return productService.createProduct(productDto);

    }

    @PutMapping(value = "/{id}")
    @ResponseStatus(HttpStatus.CREATED)
    public ProductEntity updateProduct(@RequestBody ProductDto productDto, @PathVariable("id") Integer id) throws NotFoundException {

        return productService.updateProduct(productDto, id);

    }

    @DeleteMapping(value = "/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteProduct(@PathVariable("id") Integer id) {

        productService.deleteProduct(id);

    }

}
