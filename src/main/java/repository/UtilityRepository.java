package repository;

import java.sql.Connection;
import java.sql.DriverManager;

import utils.Config;

public class UtilityRepository {

    public static Connection getConnection() {

        Connection con = null;

        try {

            Class.forName(Config.get("DB_DRIVER"));

            con = DriverManager.getConnection(
                    Config.get("DB_URL"),
                    Config.get("DB_USERNAME"),
                    Config.get("DB_PASSWORD"));

        } catch (Exception e) {
            e.printStackTrace();
        }

        return con;
    }
}