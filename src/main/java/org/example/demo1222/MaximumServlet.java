package org.example.demo1222;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(name = "maximumServlet", value = "/maximum-servlet")
public class MaximumServlet extends HttpServlet {
    public void doGet(HttpServletRequest request,
                      HttpServletResponse response) throws IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        String numStr1 = request.getParameter("number1");
        String numStr2 = request.getParameter("number2");
        String numStr3 = request.getParameter("number3");
        out.println("<html><head><title>The max value</title></head><body>");
        int num1 = Integer.parseInt(numStr1);
        int num2 = Integer.parseInt(numStr2);
        int num3 = Integer.parseInt(numStr3);

        int max = Math.max(num1, Math.max(num2, num3));

        out.println("<h1 style=\"text-align: center; color: red; font-size: 40px;\">The max value is " + max + "</h1>");


        out.println(" <a href='.'>Назад</a>");
                out.println("</body></html>");
    }
}
