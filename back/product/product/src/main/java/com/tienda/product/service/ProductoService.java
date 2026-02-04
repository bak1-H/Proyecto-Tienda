package com.tienda.product.service;
import org.springframework.stereotype.Service;
import com.tienda.product.repository.ProductoRepository;
import com.tienda.product.model.Producto;
import java.util.List;

@Service
public class ProductoService {

    private final ProductoRepository productoRepository;

    public ProductoService(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }
    

    public Producto crearProducto(Producto producto) {
        return productoRepository.save(producto);
    }

    public List<Producto> ObtenerTodosLosProductos() {
        return productoRepository.findAll();
    }

    public Producto obtenerProductoPorId(String id) {
        return productoRepository.findById(id).orElse(null);
    }

    public void eliminarProducto(String id) {
        productoRepository.deleteById(id);
    }

    public Producto actualizarProducto(Producto producto) {
        Producto existingProducto = productoRepository.findById(producto.getId()).orElse(null);
        if (existingProducto == null) {
            throw new RuntimeException("Producto no encontrado con ID: " + producto.getId());
        }
        else {
            existingProducto.setNombre(producto.getNombre());
            existingProducto.setDescripcion(producto.getDescripcion());
            existingProducto.setPrecio(producto.getPrecio());
            existingProducto.setStock(producto.getStock());
        }
        return productoRepository.save(existingProducto);

    }
}
