package servlet;

import model.OrderItem;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.*;

public class AddToCartServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        double price = Double.parseDouble(request.getParameter("price"));

        HttpSession session = request.getSession();
        List<OrderItem> cart = (List<OrderItem>) session.getAttribute("cart");

        if (cart == null) {
            cart = new ArrayList<>();
        }

        // Add item to cart
        cart.add(new OrderItem(name, price, 1));

        // SAVE cart back to session (THIS WAS MISSING)
        session.setAttribute("cart", cart);

        // redirect to cart page
        response.sendRedirect("cart.jsp");
    }
}
