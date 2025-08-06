/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package jackprueba;

import com.mysql.jdbc.Connection;
import java.io.FileReader;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Properties;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Scrappy Doo Coco
 */
public class MYSQL {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        insertar();
    }

    public static void insertar() {

      
        try {
//          Class.forName("com.mysql.jdbc.Driver");
            Connection con = (Connection) DriverManager.getConnection("jdbc:mysql://127.0.0.1/bienestarpuce?relaxAutoCommit=true", "root", "emelec20132014");
            String id="123", nombre="isaac";
            
            String queryDe= "DELETE FROM paciente WHERE ID_PACIENTE ='"+id+"'";
            String query ="INSERT INTO paciente (ID_PACIENTE,NOMBRE_PACIENTE) VALUES('"+id+"','"+nombre+"')";
            String queryConsulta="SELECT * FROM paciente WHERE ID_PACIENTE='"+id+"'";
            String queryUpdate ="UPDATE paciente SET ID_PACIENTE ='"+id+"'";
            
            
            
            Statement pps = con.createStatement();
            pps.executeUpdate(queryDe);


        }
        catch(Exception e){
            
        }
    }

}
