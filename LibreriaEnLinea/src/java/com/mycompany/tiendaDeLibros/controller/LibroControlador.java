package com.mycompany.tiendaDeLibros.controller;

import com.mycompany.tiedaDeLibros.dao.BookDAO;
import com.mycompany.tiendaDeLibros.model.Book;
import java.io.IOException;
import java.util.List;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@WebServlet("/books")
public class LibroControlador extends HttpServlet {
    private BookDAO bookDAO;   
    
    @Override
    public void init() {
        bookDAO = new BookDAO();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
String keyword = request.getParameter("search"); 
        List<Book> books;
           if (keyword != null && !keyword.trim().isEmpty()) {
        books = bookDAO.searchBooks(keyword);  
    } else {
        books = bookDAO.getAllBooks();        
    }
        request.setAttribute("libros", books);
        RequestDispatcher dispatcher = request.getRequestDispatcher("libreria.jsp");
        dispatcher.forward(request, response);
    }
    
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String title = request.getParameter("titulo");
        String author = request.getParameter("autor");
        double price = Double.parseDouble(request.getParameter("precio"));
        
        Book newBook = new Book(title, author, price);
        bookDAO.addBook(newBook);
        response.sendRedirect("books"); 
    }
}