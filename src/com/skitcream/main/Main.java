package com.skitcream.main;

import com.skitcream.dao.ProductoDAO;
import com.skitcream.modelo.Producto;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        ProductoDAO productoDAO = new ProductoDAO();

        // 1. INSERTAR un producto de prueba
        Producto nuevoProducto = new Producto(0, "Torta Red Velvet", "Tortas", 65000, "Bizcocho de cacao con queso crema");
        productoDAO.insertarProducto(nuevoProducto);

        // 2. CONSULTAR todos los productos
        System.out.println("\n--- Lista de productos ---");
        List<Producto> productos = productoDAO.consultarProductos();
        for (Producto p : productos) {
            System.out.println(p);
        }

        // 3. ACTUALIZAR el primer producto encontrado (si existe)
        if (!productos.isEmpty()) {
            Producto productoActualizar = productos.get(0);
            productoActualizar.setPrecio(70000);
            productoDAO.actualizarProducto(productoActualizar);
        }

        // 4. ELIMINAR un producto (cambia el id según lo que veas en tu tabla)
          productoDAO.eliminarProducto(1);
    }
}
    

