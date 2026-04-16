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
import za.ac.tut.model.bl.Author2FacadeLocal;

/**
 *
 * @author VUKONA
 */
public class AddServlet extends HttpServlet {


    @EJB
    Author2FacadeLocal afl;
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Long id = Long.parseLong(request.getParameter("id"));
        String name = request.getParameter("name");
        String surname = request.getParameter("surname");
        Integer age = Integer.parseInt(request.getParameter("age"));
        
        Author2 author = new Author2();
        
        
        author.setId(id);
        author.setName(name);
        author.setAge(age);
        author.setSurname(surname);
        
        afl.create(author);
        request.setAttribute("name", name);
        
        RequestDispatcher rd = request.getRequestDispatcher("added_auth.jsp");
        rd.forward(request, response);
                        

        
        
        
        
    }


}
