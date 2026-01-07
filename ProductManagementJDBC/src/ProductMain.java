import java.sql.*;

// Product class
class Product {
    private int id;
    private String name;
    private double price;

    Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }
}

// Main class
public class ProductMain {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/productdb"; 
        String user = "root";      
        String password = ""; 

        try {
           
            Class.forName("com.mysql.cj.jdbc.Driver");

            
            Connection conn = DriverManager.getConnection(url, user, password);

           
            String insertQuery = "INSERT INTO products (id, name, price) VALUES (?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(insertQuery);

            Product p1 = new Product(101, "Laptop", 55000);
            Product p2 = new Product(102, "Phone", 20000);

            // Insert Product 1
            ps.setInt(1, p1.getId());
            ps.setString(2, p1.getName());
            ps.setDouble(3, p1.getPrice());
            ps.executeUpdate();

            // Insert Product 2
            ps.setInt(1, p2.getId());
            ps.setString(2, p2.getName());
            ps.setDouble(3, p2.getPrice());
            ps.executeUpdate();

            // Retrieve and display products
            ResultSet rs = conn.createStatement().executeQuery("SELECT * FROM products");
            System.out.println("ID\tName\tPrice");
            while (rs.next()) {
                System.out.println(rs.getInt("id") + "\t" + rs.getString("name") + "\t₹" + rs.getDouble("price"));
            }

            // Close resources
            rs.close();
            ps.close();
            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
