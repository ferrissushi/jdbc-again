package ferrissushi.util.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import io.github.cdimascio.dotenv.Dotenv;

public class Database {
  Dotenv dotenv = Dotenv.load();
  private String URL = dotenv.get("DATABASE_URL");
  private String USER = dotenv.get("USER");
  private String PASSWORD = dotenv.get("PASSWORD");
  private String DATABASE = dotenv.get("DATABASE");
  private String PORT = dotenv.get("PORT");

  public Database() {
    if (this.USER == null || this.PASSWORD == null) {
      throw new IllegalArgumentException("USER and PASSWORD must be set.");
    }

    if (this.URL != null && this.URL.startsWith("jdbc:postgresql://")) {
      this.PORT = extractPort(this.URL);
      this.DATABASE = extractDatabase(this.URL);
    } else if (this.URL == null || this.URL.isBlank()) {
      if (this.DATABASE == null) {
        throw new IllegalArgumentException("PORT and DATABASE must be set.");
      }
      this.PORT = (this.PORT == null || this.PORT.isBlank()) ? "5432" : this.PORT;
      this.URL = "jdbc:postgresql://localhost:" + this.PORT + "/" + this.DATABASE;
    } else {
      throw new IllegalArgumentException("Invalid database configuration.");
    }
  }

  public Connection getConnection() throws SQLException {
    return DriverManager.getConnection(this.URL, this.USER, this.PASSWORD);
  }

  public String getURL() {
    return URL;
  }

  public String getUSER() {
    return USER;
  }

  public String getPASSWORD() {
    return PASSWORD;
  }

  public String getDATABASE() {
    return DATABASE;
  }

  public String getPORT() {
    return PORT;
  }

  private String extractPort(String url) {
    String withoutPrefix = url.replace("jdbc:postgresql://", "");
    String hostPort = withoutPrefix.split("/")[0];
    String port = hostPort.contains(":") ? hostPort.split(":")[1] : "5432";
    return port;
  }

  private String extractDatabase(String url) {
    String withoutPrefix = url.replace("jdbc:postgresql://", "");
    String[] parts = withoutPrefix.split("/");
    String database = parts.length > 1 ? parts[1] : null;
    if (database != null && database.contains("?")) {
      database = database.split("\\?")[0];
    }
    return database;
  }
}
