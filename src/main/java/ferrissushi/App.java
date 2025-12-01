package ferrissushi;

import ferrissushi.util.db.Database;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class App {
  public static void main(String[] args) {
    Database database = new Database();
    try (Connection conn = database.getConnection();
        PreparedStatement ps = conn.prepareStatement("SELECT current_date"); ) {
      ResultSet rs = ps.executeQuery();
      if (rs.next()) {
        System.out.println(rs.getRow());
      }
      System.out.println("Connection opened on port = " + database.getPORT());
      System.out.println("Database = " + database.getDATABASE());
    } catch (SQLException e) {
      e.printStackTrace();
      throw new RuntimeException(e);
    }
  }
}
