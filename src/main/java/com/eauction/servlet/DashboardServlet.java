package com.eauction.servlet;
import com.eauction.util.*;import jakarta.servlet.*;import jakarta.servlet.http.*;import jakarta.servlet.annotation.*;import java.io.IOException;
@WebServlet("/dashboard")
public class DashboardServlet extends HttpServlet{
 protected void doGet(HttpServletRequest q,HttpServletResponse p)throws ServletException,IOException{
  if(!Web.require(q,p))return;
  q.getRequestDispatcher("/WEB-INF/views/dashboard.jsp").forward(q,p);
 }
}
