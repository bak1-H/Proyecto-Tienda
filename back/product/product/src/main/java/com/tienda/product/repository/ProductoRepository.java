package com.tienda.product.repository;
import com.tienda.product.model.Producto;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductoRepository extends MongoRepository<Producto, String> {
    public Producto findByNombre(String nombre);
}
