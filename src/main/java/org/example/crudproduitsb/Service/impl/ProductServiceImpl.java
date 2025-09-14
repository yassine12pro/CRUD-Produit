package org.example.crudproduitsb.Service.impl;

import lombok.RequiredArgsConstructor;
import org.example.crudproduitsb.dto.ProductRequest;
import org.example.crudproduitsb.dto.ProductResponse;
import org.example.crudproduitsb.Entity.Product;
import org.example.crudproduitsb.Repository.ProductRepository;
import org.example.crudproduitsb.Service.ProductService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {
    private final ProductRepository repo;

    // Mapper : Entity -> DTO
    private ProductResponse toResponse(Product p) {
        return new ProductResponse(
                p.getId(),
                p.getName(),
                p.getDescription(),
                p.getPrice(),
                p.getStock()
        );
    }

    // Mapper : DTO -> Entity
    private Product toEntity(ProductRequest r) {
        Product p = new Product();
        p.setName(r.getName());
        p.setDescription(r.getDescription());
        p.setPrice(r.getPrice());
        p.setStock(r.getStock());
        return p;
    }


    @Override
    public ProductResponse create(ProductRequest request) {
        Product p = toEntity(request);
        Product saved = repo.save(p);
        return toResponse(saved);
    }

    @Override
    public ProductResponse getById(Long id) {
        Product p = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Produit introuvable avec id = " + id));
        return toResponse(p);
    }

    @Override
    public Page<ProductResponse> getAll(Pageable pageable) {
        return repo.findAll(pageable)
                .map(this::toResponse);
    }

    @Override
    public ProductResponse update(Long id, ProductRequest request) {
        Product p = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Produit introuvable avec id = " + id));

        p.setName(request.getName());
        p.setDescription(request.getDescription());
        p.setPrice(request.getPrice());
        p.setStock(request.getStock());

        Product updated = repo.save(p);
        return toResponse(updated);
    }

    @Override
    public void delete(Long id) {
        if (!repo.existsById(id)) {
            throw new RuntimeException("Produit introuvable avec id = " + id);
        }
        repo.deleteById(id);
    }
}
