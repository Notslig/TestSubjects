package greetings;

import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalTime;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/greetings")
public class greetings extends HttpServlet{
    protected void processRequest(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        LocalTime currentTime = LocalTime.now();
        int h = currentTime.getHour();
        String greeting;
        if (h < 12) {
            greeting = "Good Morning!";
        } else if (h < 18) {
            greeting = "Good Afternoon!";
        } else {
            greeting = "Good Evening!";
        }

        String bg = request.getParameter("bg");
        if (bg==null || bg.equals(""))
            bg = "white";

        out.println("""
                <!Doctype html>
                <html>
                <head>
                    <title>Greetings</title>
                </head>
                <body style="background-color: %s; text-align: center ;">
                    <h1>Current Time: %s</h1>
                    <h2>%s</h2>
                </body>
                </html>
        """.formatted(bg, currentTime,greeting));
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        processRequest(request, response);
    }
}
