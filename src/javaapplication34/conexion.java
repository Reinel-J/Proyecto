/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication34;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
/**
 *
 * @author Reinel V
 */
public class conexion {
    
       Connection cn;

    public Connection conectarBD() {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            cn = (Connection) DriverManager.getConnection(
                    "jdbc:mysql://localhost/usuarios", "root", "");
            System.out.println("Conexion exitosa");
        } catch (Exception e) {
            System.out.println("Conexion fallida: " + e.getMessage());
        }

        return cn;  

}
}