package uiUtility;


import UISteps.UI_Hooks;
import org.junit.jupiter.api.Assertions;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class DB_Executor extends UI_Hooks {
    private static ResultSet queryResult = null;

    public static void runQuery(String query, String column) {
        try (Connection con = DriverManager.getConnection(db_url, db_username, db_password);
             Statement state = con.createStatement();
             ResultSet res = state.executeQuery(query)) {
            while (res.next()) {
                System.out.println(res.getString(column));
            }
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Unable to create connection");
        }
    }

    public static ResultSet getQueryResult(String query)
    {
        try {
            Connection con = DriverManager.getConnection(db_url, db_username, db_password);
            Statement state = con.createStatement();
            queryResult = state.executeQuery(query);
            return queryResult;
        } catch (Exception e) {
            System.out.println("Unable to create connection");
            e.printStackTrace();
            Assertions.fail("Unable run quer :"+query);
        }
        return queryResult;
    }
}