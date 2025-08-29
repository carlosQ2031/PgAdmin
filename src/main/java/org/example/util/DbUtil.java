package org.example.util;

import org.example.entity.Carro;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DbUtil {
    private static String url;
    private static String user;
    private static String password;

    static {
        Properties prop = new Properties();
        try(InputStream is = DbUtil.class.getClassLoader().getResourceAsStream("aplication.properties")){
            if(is != null) prop.load(is);
            url = prop.getProperty("url","jdbc:postgresql://localhost:5432/demo1");
            user = prop.getProperty("user","postgres");
            password = prop.getProperty("password","postgres");
        }catch(IOException e){
            throw new RuntimeException("No se pudo cargar aplication.properties");
        }
    }

    public static Connection getConnection()throws SQLException {
        return DriverManager.getConnection(url,user,password);
    }
}
