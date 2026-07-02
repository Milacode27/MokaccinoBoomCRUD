package com.mycompany.mokaccinoboomcrud.principal;

import com.mycompany.mokaccinoboomcrud.conexion.ConexionBD;

public class PruebaConexion {

    public static void main(String[] args) {

        ConexionBD conexion = new ConexionBD();

        conexion.conectar();

    }
}
