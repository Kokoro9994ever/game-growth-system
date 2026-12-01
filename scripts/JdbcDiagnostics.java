import com.game.Db;
import java.sql.*;
public class JdbcDiagnostics {
 public static void main(String[] args) throws Exception {
  System.out.println("CASE 1: intentionally wrong driver class");
  try { Class.forName("com.mysql.cj.jdbc.MissingDriver"); }
  catch(ClassNotFoundException e) { e.printStackTrace(System.out); }
  Class.forName("com.mysql.cj.jdbc.Driver");
  System.out.println("FIX 1: correct driver loads");
  System.out.println("CASE 2: intentionally wrong column name");
  try { Db.query("SELECT role_nam FROM game_role"); }
  catch(SQLException e) { e.printStackTrace(System.out); }
  System.out.println("FIX 2: use existing column name");
  System.out.println("ROW COUNT = "+Db.query("SELECT name FROM game_role").size());
 }
}
