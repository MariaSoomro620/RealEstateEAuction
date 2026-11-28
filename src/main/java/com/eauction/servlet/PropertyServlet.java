package com.eauction.servlet;
import com.eauction.util.*;import jakarta.servlet.*;import jakarta.servlet.http.*;import jakarta.servlet.annotation.*;
import java.io.IOException;import java.sql.*;
@WebServlet(urlPatterns={"/properties","/property/add","/property/status"})
public class PropertyServlet extends HttpServlet{
 protected void doGet(HttpServletRequest q,HttpServletResponse p)throws ServletException,IOException{
  String path=q.getServletPath();
  if(path.equals("/property/add")){if(!Web.require(q,p,"SELLER"))return;q.getRequestDispatcher("/WEB-INF/views/property-form.jsp").forward(q,p);return;}
  try(Connection c=DB.getConnection()){
   String search=q.getParameter("q"),type=q.getParameter("type"),min=q.getParameter("min"),max=q.getParameter("max");
   boolean admin="ADMIN".equals(Web.role(q));
   String sql="SELECT p.*,u.name seller_name FROM properties p JOIN users u ON p.seller_id=u.id WHERE (?=1 OR p.status='APPROVED') AND (? IS NULL OR p.title LIKE ? OR p.location LIKE ?) AND (? IS NULL OR p.property_type=?) AND (? IS NULL OR p.starting_price>=?) AND (? IS NULL OR p.starting_price<=?) ORDER BY p.created_at DESC";
   try(PreparedStatement s=c.prepareStatement(sql)){
    s.setInt(1,admin?1:0);String term=(search==null||search.isBlank())?null:"%"+search.trim()+"%";
    s.setString(2,term);s.setString(3,term);s.setString(4,term);s.setString(5,(type==null||type.isBlank())?null:type);s.setString(6,(type==null||type.isBlank())?null:type);
    setDecimal(s,7,min);setDecimal(s,8,min);setDecimal(s,9,max);setDecimal(s,10,max);
    try(ResultSet rs=s.executeQuery()){q.setAttribute("properties",rsToList(rs));}
   }
   q.getRequestDispatcher("/WEB-INF/views/properties.jsp").forward(q,p);
  }catch(SQLException e){throw new ServletException(e);}
 }
 private void setDecimal(PreparedStatement s,int i,String v)throws SQLException{if(v==null||v.isBlank())s.setNull(i,Types.DECIMAL);else try{s.setBigDecimal(i,new java.math.BigDecimal(v));}catch(NumberFormatException e){s.setNull(i,Types.DECIMAL);}}
 private java.util.List<java.util.Map<String,Object>> rsToList(ResultSet rs)throws SQLException{
  var list=new java.util.ArrayList<java.util.Map<String,Object>>();while(rs.next()){var m=new java.util.LinkedHashMap<String,Object>();var md=rs.getMetaData();for(int i=1;i<=md.getColumnCount();i++)m.put(md.getColumnLabel(i),rs.getObject(i));list.add(m);}return list;
 }
 protected void doPost(HttpServletRequest q,HttpServletResponse p)throws ServletException,IOException{
  String path=q.getServletPath();
  if(path.equals("/property/status")){
   if(!Web.require(q,p,"ADMIN"))return;String id=q.getParameter("id"),status=q.getParameter("status");
   if(!"APPROVED".equals(status)&&!"REJECTED".equals(status)){p.sendError(400);return;}
   try(Connection c=DB.getConnection();PreparedStatement s=c.prepareStatement("UPDATE properties SET status=? WHERE id=? AND status='PENDING'")){
    s.setString(1,status);s.setInt(2,Integer.parseInt(id));s.executeUpdate();p.sendRedirect(q.getContextPath()+"/properties");
   }catch(Exception e){throw new ServletException(e);}return;
  }
  if(!Web.require(q,p,"SELLER"))return;
  String title=q.getParameter("title"),desc=q.getParameter("description"),loc=q.getParameter("location"),type=q.getParameter("propertyType"),price=q.getParameter("startingPrice");
  if(title==null||title.isBlank()||loc==null||loc.isBlank()||type==null||price==null){q.setAttribute("error","Please complete all required fields.");q.getRequestDispatcher("/WEB-INF/views/property-form.jsp").forward(q,p);return;}
  try(Connection c=DB.getConnection();PreparedStatement s=c.prepareStatement("INSERT INTO properties(seller_id,title,description,location,property_type,size_sqft,starting_price,status) VALUES(?,?,?,?,?,?,?,'PENDING')")){
   s.setInt(1,Web.userId(q));s.setString(2,title.trim());s.setString(3,desc);s.setString(4,loc.trim());s.setString(5,type);
   String size=q.getParameter("sizeSqft");if(size==null||size.isBlank())s.setNull(6,Types.INTEGER);else s.setInt(6,Integer.parseInt(size));
   s.setBigDecimal(7,new java.math.BigDecimal(price));s.executeUpdate();p.sendRedirect(q.getContextPath()+"/properties");
  }catch(Exception e){q.setAttribute("error","Could not save property. Check the entered values.");q.getRequestDispatcher("/WEB-INF/views/property-form.jsp").forward(q,p);}
 }
}
