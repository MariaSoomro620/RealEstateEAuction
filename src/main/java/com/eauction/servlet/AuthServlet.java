package com.eauction.servlet;
import com.eauction.util.*;
import jakarta.servlet.*;import jakarta.servlet.http.*;import jakarta.servlet.annotation.*;
import java.io.IOException;import java.sql.*;
@WebServlet(urlPatterns={"/login","/register","/logout"})
public class AuthServlet extends HttpServlet {
 protected void doGet(HttpServletRequest q,HttpServletResponse p)throws ServletException,IOException{
  String path=q.getServletPath(); if(path.equals("/logout")){q.getSession().invalidate();p.sendRedirect(q.getContextPath()+"/");return;}
  q.getRequestDispatcher(path.equals("/login")?"/WEB-INF/views/login.jsp":"/WEB-INF/views/register.jsp").forward(q,p);
 }
 protected void doPost(HttpServletRequest q,HttpServletResponse p)throws ServletException,IOException{
  String path=q.getServletPath(); String email=q.getParameter("email"), pass=q.getParameter("password");
  if(email==null||pass==null||email.isBlank()||pass.length()<6){q.setAttribute("error","Please enter a valid email and password (minimum 6 characters).");q.getRequestDispatcher(path.equals("/login")?"/WEB-INF/views/login.jsp":"/WEB-INF/views/register.jsp").forward(q,p);return;}
  try(Connection c=DB.getConnection()){
   if(path.equals("/register")){
    String name=q.getParameter("name"),role=q.getParameter("role");
    if(name==null||name.isBlank()||!("BUYER".equals(role)||"SELLER".equals(role))){q.setAttribute("error","Enter your name and choose Buyer or Seller.");q.getRequestDispatcher("/WEB-INF/views/register.jsp").forward(q,p);return;}
    try(PreparedStatement s=c.prepareStatement("INSERT INTO users(name,email,password_hash,role) VALUES(?,?,?,?)")){
     s.setString(1,name.trim());s.setString(2,email.trim().toLowerCase());s.setString(3,PasswordUtil.hash(pass));s.setString(4,role);s.executeUpdate();
    }
    q.setAttribute("message","Account created. Please log in.");q.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(q,p);
   }else{
    try(PreparedStatement s=c.prepareStatement("SELECT id,name,password_hash,role FROM users WHERE email=? AND active=1")){
     s.setString(1,email.trim().toLowerCase());try(ResultSet rs=s.executeQuery()){
      if(rs.next()&&PasswordUtil.verify(pass,rs.getString("password_hash"))){
       HttpSession session=q.getSession();session.setAttribute("userId",rs.getInt("id"));session.setAttribute("name",rs.getString("name"));session.setAttribute("role",rs.getString("role"));
       p.sendRedirect(q.getContextPath()+"/dashboard");
      }else{q.setAttribute("error","Invalid email or password.");q.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(q,p);}
     }
    }
   }
  }catch(SQLIntegrityConstraintViolationException e){q.setAttribute("error","This email is already registered.");q.getRequestDispatcher("/WEB-INF/views/register.jsp").forward(q,p);}
   catch(SQLException e){throw new ServletException("Database operation failed. Check MySQL configuration.",e);}
 }
}
