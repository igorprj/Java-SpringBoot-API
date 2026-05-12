package com.example.demo.Service;

import com.example.demo.DTO.ProductRequestDTO;
import com.example.demo.DTO.ProductResponseDto;
import com.example.demo.Exception.DuplicateProductException;
import com.example.demo.Exception.ProductNotFoundException;
import com.example.demo.Repository.Repositories;
import com.example.demo.model.Product;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private Repositories repositories;

    public ProductService(Repositories repositories) {
        this.repositories = repositories;
    }

    public List<ProductResponseDto> showall() {
        List<Product> products = repositories.findAll();

        return products.stream().map(product ->  {
            ProductResponseDto productdto = new ProductResponseDto();
            productdto.setName(product.getName());
            productdto.setPrice(product.getPrice());
            productdto.setDescription(product.getDescription());
            return productdto;
        }).toList();
    }

    public ProductResponseDto create(ProductRequestDTO productdto) {

        Product product = repositories.findById(productdto.getId())
                .orElseThrow(() -> new ProductNotFoundException("Produto não encontrado!"));

        product.setName(productdto.getName());
        product.setDescription(productdto.getDescription());
        product.setPrice(productdto.getPrice());

        repositories.save(product);

        ProductResponseDto response = new ProductResponseDto();
        response.setName(product.getName());
        response.setDescription(product.getDescription());
        response.setPrice(product.getPrice());


        return response;
    }

    public ProductResponseDto update(ProductRequestDTO productdto) {

        Product product = new Product();
        product.setId(productdto.getId());
        product.setName(productdto.getName());
        product.setDescription(productdto.getDescription());
        product.setPrice(productdto.getPrice());

        repositories.save(product);

        ProductResponseDto response = new ProductResponseDto();
        response.setName(product.getName());
        response.setDescription(product.getDescription());
        response.setPrice(product.getPrice());

        return response;
    }

    @Transactional
    public void delete(Long id) {

        Product product = repositories.findById(id)
                .orElseThrow(() -> new ProductNotFoundException("Nenhum produto com o id " + id));

        repositories.delete(product);

    }

    public ProductResponseDto findById(Long id) {
        Product product = repositories.findById(id)
                .orElseThrow(() -> new ProductNotFoundException("Nenhum produto encontrado!"));

        ProductResponseDto response = new ProductResponseDto();
        response.setId(product.getId());
        response.setName(product.getName());
        response.setDescription(product.getDescription());
        response.setPrice(product.getPrice());

        return response;
    }
}
