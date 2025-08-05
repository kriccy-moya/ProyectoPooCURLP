/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.curlp.capadatos;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author kricc
 */
public class Conexion {
    private static String url = "jdbc:mysql://localhost:3306/controlcliente?zeroDateTimeBehavior=CONVERT_TO_NULL";
    private static String user = "root";
    private static String clave ="123456789";
    
    public static Connection conectar() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            //obtener la cadena de conexion 
            return DriverManager.getConnection(url,user,clave);
            
        } catch (ClassNotFoundException e) {
            throw new SQLException(e.getMessage());
        }
        
    }
}
