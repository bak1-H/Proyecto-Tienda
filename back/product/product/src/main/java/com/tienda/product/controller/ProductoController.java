package com.tienda.product.controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import com.tienda.product.model.Producto;
import com.tienda.product.service.ProductoService;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;




@RestController
@RequestMapping("/productos")
@Tag(name="Producto Controller", description="Operaciones relacionadas con productos")
public class ProductoController {

    private final ProductoService productoService;

    public ProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }

    @Operation(summary="Crear un nuevo producto", description="Crea un nuevo producto en la base de datos")
    @PostMapping("/create")
    public ResponseEntity<Producto> crearProducto(@RequestParam Producto producto) {
        Producto productoCreado = productoService.crearProducto(producto);
        return ResponseEntity.ok(productoCreado);
    }

     @Operation(summary="Obtener todos los productos", description="Recupera todos los productos de la base de datos")
     @GetMapping("/all")
     public ResponseEntity<List<Producto>> ObtenerTodosLosProductos() {
         return ResponseEntity.ok(productoService.ObtenerTodosLosProductos());
     }


     @Operation(summary="Obtener producto por ID", description="Recupera un producto específico por su ID")
        @GetMapping("/{id}")
        public ResponseEntity<Producto> obtenerProductoPorId(@RequestParam String id) {
            Producto producto = productoService.obtenerProductoPorId(id);
            if (producto != null) {
                return ResponseEntity.ok(producto);
            } else {
                return ResponseEntity.notFound().build();
            }
        }


    @Operation(summary="Eliminar un producto", description="Elimina un producto de la base de datos por su ID")
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> eliminarProducto(@RequestParam String id) {
        productoService.eliminarProducto(id);
        return ResponseEntity.noContent().build();
    }


    @Operation(summary="Actualizar un producto", description="Actualiza los detalles de un producto existente")
    @PutMapping("/update")
    public ResponseEntity<Producto> actualizarProducto(@RequestParam Producto producto) {
        Producto actualizado = productoService.actualizarProducto(producto);
        return ResponseEntity.ok(actualizado);
    }

     
    
};
