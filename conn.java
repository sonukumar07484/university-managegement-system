// Source code is decompiled from a .class file using FernFlower decompiler.
import java.beans.Statement;
import java.sql.Connection;
import java.sql.DriverManager;

public class conn {
  /*  Connection connection;*/
   Connection c;
   Statement statement;

   conn() {
      try {
         Class.forName("com.mysql.cj.jdbc.Driver");
         c= DriverManager.getConnection("jdbc:mysql:///universitymanagement", "root", "123456");
         statement = (Statement) c.createStatement();
      } catch (Exception e) {
         e.printStackTrace();
      }

   }
}
