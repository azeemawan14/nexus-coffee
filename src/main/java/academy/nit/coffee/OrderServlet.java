
package academy.nit.coffee;

import java.io.IOException;
import java.util.Locale;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Nexus Coffee - Java Servlet
 * Handles coffee orders from the web application.
 */
@WebServlet("/order")
public class OrderServlet extends HttpServlet {

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType(
            "application/json;charset=UTF-8"
        );

        response.setHeader("Cache-Control", "no-store");

        try {
            // Read the coffee selected by the customer
            String drink = request.getParameter("drink");

            // Read the quantity
            int qty = Integer.parseInt(
                request.getParameter("quantity")
            );

            // Call the CoffeeOrder class
            int cents = CoffeeOrder.totalCents(drink, qty);

            // Prepare the response in JSON format
            String json = String.format(
                Locale.US,
                "{\"drink\":\"%s\","
                + "\"quantity\":%d,"
                + "\"totalCents\":%d,"
                + "\"message\":\"Demo order placed (no payment charged)\"}",
                drink, qty, cents
            );

            // Send the result back to the browser
            response.getWriter().write(json);

        } catch (IllegalArgumentException e) {

            response.setStatus(
                HttpServletResponse.SC_BAD_REQUEST
            );

            response.getWriter().write(
                "{\"error\":\"Invalid drink or quantity (1-50)\"}"
            );
        }
    }
}
