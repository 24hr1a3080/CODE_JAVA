import java.sql.*;
public class JDBC {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/Food";
        String username = "root";
        String password = "Anil@3080";
        try{
                Class.forName("com.mysql.cj.jdbc.Driver");
                Connection con = DriverManager.getConnection(url,username,password);
                Statement stat = con.createStatement();
                String query = "select * from snacks";
                ResultSet rs = stat.executeQuery(query);
                while (rs.next()) {
                    int s_no = rs.getInt("s_no");
                    String snack = rs.getNString("snack");
                    int cost = rs.getInt("cost");
                    System.out.println(s_no+" "+snack+" "+cost);                                        
                }
                rs.close();
                stat.close();
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
    }
}
