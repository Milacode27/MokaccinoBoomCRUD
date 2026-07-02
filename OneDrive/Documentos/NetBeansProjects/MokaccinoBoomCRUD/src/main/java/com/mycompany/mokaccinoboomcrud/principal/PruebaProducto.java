package com.mycompany.mokaccinoboomcrud.principal;

import com.mycompany.mokaccinoboomcrud.dao.ProductoDAO;
import com.mycompany.mokaccinoboomcrud.modelo.Producto;

public class PruebaProducto {

    public static void main(String[] args) {

        Producto producto = new Producto();

        producto.setNombre("Latte");
        producto.setPrecio(10000);

        ProductoDAO dao = new ProductoDAO();

        dao.insertarProducto(producto);

    }
}