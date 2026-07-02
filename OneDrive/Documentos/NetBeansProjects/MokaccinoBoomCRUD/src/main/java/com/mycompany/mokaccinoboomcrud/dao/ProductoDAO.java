package com.mycompany.mokaccinoboomcrud.dao;

import com.mycompany.mokaccinoboomcrud.conexion.ConexionBD;
import com.mycompany.mokaccinoboomcrud.modelo.Producto;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.sql.Statement;

public class ProductoDAO {

    ConexionBD conexionBD = new ConexionBD();

    public void insertarProducto(Producto producto) {

        String sql = "INSERT INTO productos(nombre, precio) VALUES (?, ?)";

        try {

            Connection conexion = conexionBD.conectar();

            PreparedStatement ps = conexion.prepareStatement(sql);

            ps.setString(1, producto.getNombre());
            ps.setDouble(2, producto.getPrecio());

            ps.executeUpdate();

            System.out.println("Producto insertado correctamente");

            conexion.close();

        } catch (SQLException e) {

            System.out.println("Error al insertar: " + e.getMessage());

        }
    }
    public void consultarProductos() {

    String sql = "SELECT * FROM productos";

    try {

        Connection conexion = conexionBD.conectar();

        Statement st = conexion.createStatement();

        ResultSet rs = st.executeQuery(sql);

        while (rs.next()) {

            System.out.println("-------------------");
            System.out.println("ID: " + rs.getInt("id_producto"));
            System.out.println("Nombre: " + rs.getString("nombre"));
            System.out.println("Precio: " + rs.getDouble("precio"));

        }

        conexion.close();

    } catch (SQLException e) {

        System.out.println("Error al consultar: " + e.getMessage());

    } 
    } 
public void actualizarProducto(Producto producto) {

    String sql = "UPDATE productos SET nombre = ?, precio = ? WHERE id_producto = ?";

    try {

        Connection conexion = conexionBD.conectar();

        PreparedStatement ps = conexion.prepareStatement(sql);

        ps.setString(1, producto.getNombre());
        ps.setDouble(2, producto.getPrecio());
        ps.setInt(3, producto.getIdProducto());

        ps.executeUpdate();

        System.out.println("Producto actualizado correctamente");

        conexion.close();

    } catch (SQLException e) {

        System.out.println("Error al actualizar: " + e.getMessage());

    }
}
public void eliminarProducto(int idProducto) {

    String sql = "DELETE FROM productos WHERE id_producto = ?";

    try {

        Connection conexion = conexionBD.conectar();

        PreparedStatement ps = conexion.prepareStatement(sql);

        ps.setInt(1, idProducto);

        ps.executeUpdate();

        System.out.println("Producto eliminado correctamente");

        conexion.close();

    } catch (SQLException e) {

        System.out.println("Error al eliminar: " + e.getMessage());

    }
}
}