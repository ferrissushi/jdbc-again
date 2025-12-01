package ferrissushi.util.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Database {
  private final String URL;
  private final String USER;
  private final String PASSWORD;
  private final String DATABASE;
  private final String PORT;

  public Database(String user, String password, String database, String port) {
    if (database == null
        || database.isEmpty()
        || password == null
        || password.isEmpty()
        || user == null
        || user.isEmpty()) {
      throw new IllegalArgumentException("Invalid database configuration.");
    }
    this.PORT = (port == null) ? "5432" : port;
    this.DATABASE = database;
    this.USER = user;
    this.PASSWORD = password;
    this.URL = "jdbc:postgresql://localhost:" + this.PORT + "/" + this.DATABASE;
  }

  public Database(String url, String user, String password) {
    if (url == null
        || url.isEmpty()
        || user == null
        || user.isEmpty()
        || password == null
        || password.isEmpty()) {
      throw new IllegalArgumentException("Invalid database configuration.");
    }
    if (url.startsWith("jdbc:postgresql://")) {
      this.URL = url;
      this.USER = user;
      this.PASSWORD = password;
      this.PORT = extractPort(url);
      this.DATABASE = extractDatabase(url);
    } else {
      throw new IllegalArgumentException("Invalid postgresql url.");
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
