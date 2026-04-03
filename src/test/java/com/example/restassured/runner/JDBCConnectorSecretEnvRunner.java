package com.example.restassured.runner;

import org.testng.annotations.Test;

import io.github.cdimascio.dotenv.Dotenv;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
public class JDBCConnectorSecretEnvRunner {
//open source to manage secret data: HashiCorp Vault
    @Test
    public void connectPostgresql(){
    
        Dotenv dotEnv = Dotenv.load();
        String hostUrl = dotEnv.get("DB_HOST");
        String user = dotEnv.get("DB_USER");
        String password = dotEnv.get("DB_PASSWORD");
        
        try(Connection con=DriverManager.getConnection(hostUrl,user,password)){
            String query = "Select * from booking_response where booking_id=?";
            PreparedStatement prstmt = con.prepareStatement(query);
            prstmt.setInt(1, 637);
            ResultSet rs = prstmt.executeQuery();
            ResultSetMetaData rsmd = rs.getMetaData();
            while(rs.next()){
                for(int i=1; i<rsmd.getColumnCount();i++){
                    System.out.println(rs.getString(i));
                }
            }
        }catch(SQLException sqe){
            System.out.println(sqe.getMessage());
        }

    }



}
