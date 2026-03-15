package servlet;

import model.OrderItem;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;
import java.util.ArrayList;

public class GenerateBillServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();

        List<OrderItem> cart = (List<OrderItem>) session.getAttribute("cart");

        if (cart == null || cart.isEmpty()) {
            request.setAttribute("total", 0.0);
            request.setAttribute("gst", 0.0);
            request.setAttribute("finalAmount", 0.0);
            request.getRequestDispatcher("bill.jsp").forward(request, response);
            return;
        }

        double total = cart.stream()
                .mapToDouble(i -> i.getPrice() * i.getQuantity())
                .sum();

        double gst = total * 0.05;
        double finalAmount = total + gst;

        request.setAttribute("total", total);
        request.setAttribute("gst", gst);
        request.setAttribute("finalAmount", finalAmount);

        // Clear cart
        session.removeAttribute("cart");

        request.getRequestDispatcher("bill.jsp").forward(request, response);
    }
}
