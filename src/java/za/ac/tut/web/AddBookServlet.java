package za.ac.tut.web;
import java.io.IOException;
import java.io.PrintWriter;
import javax.ejb.EJB;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import za.ac.tut.entity.Author2;
import za.ac.tut.entity.Book2;
import za.ac.tut.model.bl.Author2FacadeLocal;
import za.ac.tut.model.bl.Book2Facade;
import za.ac.tut.model.bl.Book2FacadeLocal;

/**
 *
 * @author VUKONA
 */
public class AddBookServlet extends HttpServlet {

    @EJB
    Author2FacadeLocal afl;
    @EJB
    Book2FacadeLocal bfl; 
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Long id = Long.parseLong(request.getParameter("id"));
        String title = request.getParameter("title");
        String type = request.getParameter("type");
        String theme = request.getParameter("theme");
        
        Author2 author = afl.find(id);
        String name = author.getName();
        
        Book2 book = new Book2();
        book.setTheme(theme);
        book.setTitle(title);
        book.setTheme(theme);
        book.setAuthor(author);
        
        bfl.create(book);
        request.setAttribute("name", name);
        
        RequestDispatcher rd = request.getRequestDispatcher("added_book.jsp");
        rd.forward(request, response);
        
        
    }

}
