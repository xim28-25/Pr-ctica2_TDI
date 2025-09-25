

package com.mycompany.tiedaDeLibros.dao;

import com.mycompany.tiendaDeLibros.model.Book; 
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author ximenaandrade
 */
public class BookDAO {
   private final String jdbcURL = "jdbc:mysql://localhost:3306/LIBRERIA?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    private final String jdbcUsername = "root";
    private final String jdbcPassword = "Xim2825-L";
    
    
    private static final String SELECT_ALL_BOOKS = "SELECT * FROM libros";
    private static final String INSERT_BOOK = "INSERT INTO libros (nombre, autor, precio) VALUES (?, ?, ?)";
    private static final String SEARCH_BOOKS = 
    "SELECT * FROM libros WHERE nombre LIKE ? OR autor LIKE ? OR precio LIKE ?";
    
    public static void main(String[] args){
        BookDAO dao = new BookDAO();
        dao.testConnection();
    }
    
    public List<Book> searchBooks(String keyword) {
    List<Book> books = new ArrayList<>();
    
    try (Connection conn = getConnection();
         PreparedStatement ps = conn.prepareStatement(SEARCH_BOOKS)) {
        
        String searchTerm = "%" + keyword + "%";  
        ps.setString(1, searchTerm);
        ps.setString(2, searchTerm);
        ps.setString(3, searchTerm);
        
        try (ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                String title = rs.getString("nombre");
                String author = rs.getString("autor");
                double price = rs.getDouble("precio");
                books.add(new Book(title, author, price));
            }
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    
    return books;
}

    
    protected Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(jdbcURL, jdbcUsername, jdbcPassword);
        } catch (ClassNotFoundException e){
            throw new SQLException(e);
        }
    }
    
    public List<Book> getAllBooks() {
        List<Book> books = new ArrayList<>();
        
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(SELECT_ALL_BOOKS);
             ResultSet rs = ps.executeQuery()) { 
            
            while (rs.next()) {
             
                String title = rs.getString("nombre"); 
                String author = rs.getString("autor");
                double price = rs.getDouble("precio");
                books.add(new Book(title, author, price));
            }
        } catch (SQLException e){
            e.printStackTrace();
        }
        return books;
    }
    
    public void addBook(Book book) {
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(INSERT_BOOK)) {
            
            ps.setString(1, book.getTitle());
            ps.setString(2, book.getAuthor());
            ps.setDouble(3, book.getPrice()); 
            
           int filas = ps.executeUpdate();
        System.out.println("Filas insertadas: " + filas);
        } catch (SQLException e) {
            System.out.println("Error al insertar libro:");
            e.printStackTrace();
        }
    }
    //tuve problemas con la bd asi que para ver si esta conectada correctamente
    public boolean testConnection() {
    System.out.println("Intentando conectar a la base de datos...");
    try (Connection conn = getConnection()) {
        System.out.println("¡Conexión exitosa!");
        return true;
    } catch (SQLException e) {
        System.err.println("¡Error de conexión! Revisa los detalles:");
        e.printStackTrace();
        return false;
    }
}
}