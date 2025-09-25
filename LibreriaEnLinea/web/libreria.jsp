<%-- 
    Document   : libreria
    Created on : Sep 23, 2025, 8:53:34 PM
    Author     : ximenaandrade
--%>
<%@page import="java.util.List"%>
<%@page import="com.mycompany.tiendaDeLibros.model.Book"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html lang="es">
    <head>
        <title>Práctica2</title>
        <link rel="stylesheet" href="./style/style.css">
        <link href='https://unpkg.com/boxicons@2.1.4/css/boxicons.min.css' rel='stylesheet'>  
        <link rel="icon" href="img/logo.png" type="image/png">
    </head>
    <body>
        <header>
            <nav class="navbar section-content">
                <div class="nav-brand">
                    <a href="#home">
                        <img src="img/logo.png" alt="nav" class="nav-section">
                    </a>                 
                </div>
                <ul class="nav-menu">
                    <li class="nav-item"><a href="#home" class="nav-link">HOME</a></li>
                    <li class="nav-item"><a href="#books" class="nav-link">Books</a></li>
                    <li class="nav-item"><a href="#views" class="nav-link">View Books </a></li>             
                </ul>
                <ul class="nav-social-list">
                    <li class="nav-item"><a href="" target="_blank" rel="noopener noreferrer" class="social-link">
                        <i class="bx bxl-facebook"></i>
                    </a>
                </li>
                   <li class="nav-item"><a href="" target="_blank" rel="noopener noreferrer" class="social-link">
                    <i class="bx bxl-instagram"></i>
                </a>
            </li>

                </ul>
            </nav>
        </header>
        <main>
            <!-- Sección principal (Hero) -->
            <section id="home" class="hero-section">
                <div class="section-content">
                    <h2 class="hero-title">Experience our
                        <span>New Exclusive</span>
                        <span>Books</span>
                    </h2>
                    <p class="hero-description">La mejor experiencia en libros, ubicuo, didactico, interactivo e intituivo</p>
                </div>
                <div class="hero-image">
                    <img src="img/img1.png" alt="hero" class="hero-img" />
                </div>
            </section>
            <!-- Sección Books -->    
             
            <section id="books" class="registrar-section">
               <div class="book-contain">
                  <h2 class="registrar-title">Registrar Libros</h2>
                   <form action="books" method="POST" class="contenedor-book">
                      <div class="book-field">
                       <label for="titulo">Título: </label>
                       <input type="text" name="titulo" id="nameBook" placeholder="Nombre" required/>
                      </div>
                     <div class="book-field">
                     <label for="autor">Autor: </label>
                      <input type="text" name="autor" id="autorBook" placeholder="Autor" required/>
                     </div>
                     <div class="book-field">
                      <label for="precio">Precio: $</label>
                      <input type="number" name="precio" id="precio" placeholder="Precio" min="0.00" step="0.01" required/>
                      </div>
                     <button type="submit" class="send">Registrar</button>
                  </form>
                </div>
                <div class="book-image">
                   <img src="img/img2.png" alt="formulario" class="book-registrar"/>
                </div>
            </section>
             <!-- Sección View Books -->   
              <section id="views" class="views-section">
                <div class="views-container">
                    <h2 class="views-title">Buscar Libros 🔍</h2>
                        <div class="books-search">
                            <form action="books" method="GET" class="contenedor-search">
                                <div class="search-field">
                                   <label for="search">Buscar por título | autor | precio:</label>
                                   <input type="text" name="search" id="searchTerm" placeholder="Ej: Harry Potter" required/>
                                </div>
                                    <button type="submit" class="mandar">Buscar</button>
                            </form>
                         </div>
               <table class="table-container style">
                <thead>
                  <tr>
                    <th>Título</th>
                    <th>Autor</th>
                    <th>Precio ($)</th>
                </tr>
            </thead>
            <tbody>
               <%
                    List<Book> listaLibros = (List<Book>) request.getAttribute("libros");
                     if (listaLibros != null && !listaLibros.isEmpty()) {
                     for (Book libro : listaLibros) {
                %>
              <tr>
                <td><%= libro.getTitle() %></td>
                <td><%= libro.getAuthor() %></td>
                <td><%= libro.getPrice() %></td>
              </tr>
             <%
                  }
                  }
              %>
            </tbody>
        </table>
                </div>
              </section>       
        </main>
         <!-- Sección del footer -->    
        <footer>
            <div class="footer-section">
                <img src="img/logo.png" alt="nav" class="nav-section">
                <p class="footer-description">&copy; 2025. Todos los derechos reservados</p>   
                <ul class="footer-social-list">
                    <li class="footer-item">
                        <a href="" target="_blank" rel="noopener noreferrer" class="social-link">
                        <i class="bx bxl-facebook"></i>
                        </a>
                    </li>
                    <li class="footer-item">
                        <a href="" target="_blank" rel="noopener noreferrer" class="social-link">
                            <i class="bx bxl-instagram"></i>
                        </a>
                    </li>
                </ul>                          
            </div>
        </footer>
    </body>
</html>
