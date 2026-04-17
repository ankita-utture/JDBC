/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package jdbc;

/**
 *
 * @author Ankita
 */

import java.sql.*;


public class JDBC {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        try{
            
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/test","root","staringalaxy");
            
//            String sql ="INSERT INTO user (id,name,password,address,email)VALUES(2,'Ankita','Ankita@1','Kollhapur','Ankita@Ankita.com')";
//             Statement stm =con.createStatement();
//             stm.executeUpdate(sql);
//            
//             System.out.println("New Data Is Added");
//             
               String sql ="INSERT INTO user (id,name,password,address,email)VALUES(?,?,?,?,?)";

                String Name ="Disha",password="Disha@123",address="Kop",email="Disha@ckop.com";
                
                PreparedStatement ps = con.prepareStatement(sql);
                ps.setInt(1, 3);
                ps.setString(2, Name);
                ps.setString(3, password);
                ps.setString(4, address);
                ps.setString(, email);
                
                ps.executeUpdate();
                
                System.out.println("New Data Is added");
                
             
             
             
        }catch(Exception e)
        {
            System.out.println(e);
        }
    }
    
}
