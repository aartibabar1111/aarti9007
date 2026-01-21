package com.amb1.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("✅ MySQL Driver Loaded");
        } catch (ClassNotFoundException e) {
            System.err.println("❌ MySQL Driver not found");
            e.printStackTrace();
        }
    }

    public static Connection getConnection() throws Exception {

        String host = "mainline.proxy.rlwy.net";
        String port = "49774";
        String db   = "railway";
        String user = "root";
        String pass = "ALqzNOSkGVDQKhTrgaRLuhMFhjTNmQYZ";

        String url = "jdbc:mysql://" + host + ":" + port + "/" + db
                + "?useSSL=false"
                + "&allowPublicKeyRetrieval=true"
                + "&serverTimezone=UTC";

        System.out.println("🔗 Connecting to: " + url);

        return DriverManager.getConnection(url, user, pass);
    }
}
