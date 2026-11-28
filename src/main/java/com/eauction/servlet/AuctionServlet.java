package com.eauction.servlet;
import com.eauction.util.*;import jakarta.servlet.*;import jakarta.servlet.http.*;import jakarta.servlet.annotation.*;
import java.io.IOException;import java.sql.*;
@WebServlet(urlPatterns={"/auctions","/auction/create","/bid","/auction/result"})
public class AuctionServlet extends HttpServlet{
 protected void doGet(HttpServletRequest q,HttpServletResponse p)throws ServletException,IOException{
  String path=q.getServletPath();if(path.equals("/auction/create")){if(!Web.require(q,p,"ADMIN","SELLER"))return;q.getRequestDispatcher("/WEB-INF/views/auction-form.jsp").forward(q,p);return;}
  if(path.equals("/auction/result")){if(!Web.require(q,p))return;}
  try(Connection c=DB.getConnection()){
   String sql="SELECT a.*,p.title property_title,(SELECT MAX(b.amount) FROM bids b WHERE b.auction_id=a.id) highest_bid FROM auctions a JOIN properties p ON p.id=a.property_id ORDER BY a.start_time DESC";
   try(PreparedStatement s=c.prepareStatement(sql);ResultSet rs=s.executeQuery()){
    var list=new java.util.ArrayList<java.util.Map<String,Object>>();while(rs.next()){var m=new java.util.LinkedHashMap<String,Object>();var md=rs.getMetaData();for(int i=1;i<=md.getColumnCount();i++)m.put(md.getColumnLabel(i),rs.getObject(i));list.add(m);}q.setAttribute("auctions",list);
   }
   q.getRequestDispatcher("/WEB-INF/views/auctions.jsp").forward(q,p);
  }catch(SQLException e){throw new ServletException(e);}
 }
 protected void doPost(HttpServletRequest q,HttpServletResponse p)throws ServletException,IOException{
  String path=q.getServletPath();
  if(path.equals("/auction/create")){
   if(!Web.require(q,p,"ADMIN","SELLER"))return;
   try(Connection c=DB.getConnection();PreparedStatement s=c.prepareStatement("INSERT INTO auctions(property_id,starting_price,start_time,end_time,status,created_by) SELECT id,?,?,?,'SCHEDULED',? FROM properties WHERE id=? AND status='APPROVED'")){
    s.setBigDecimal(1,new java.math.BigDecimal(q.getParameter("startingPrice")));s.setTimestamp(2,Timestamp.valueOf(q.getParameter("startTime").replace("T"," ")+":00"));s.setTimestamp(3,Timestamp.valueOf(q.getParameter("endTime").replace("T"," ")+":00"));s.setInt(4,Web.userId(q));s.setInt(5,Integer.parseInt(q.getParameter("propertyId")));
    if(s.executeUpdate()==0)throw new SQLException("Property must be approved before auction.");p.sendRedirect(q.getContextPath()+"/auctions");
   }catch(Exception e){q.setAttribute("error","Auction could not be created. Ensure the property is approved and values are valid.");q.getRequestDispatcher("/WEB-INF/views/auction-form.jsp").forward(q,p);}return;
  }
  if(!path.equals("/bid")||!Web.require(q,p,"BUYER"))return;
  try(Connection c=DB.getConnection()){
   c.setAutoCommit(false);
   try(PreparedStatement lock=c.prepareStatement("SELECT id,starting_price,start_time,end_time,status FROM auctions WHERE id=? FOR UPDATE")){
    lock.setInt(1,Integer.parseInt(q.getParameter("auctionId")));
    try(ResultSet rs=lock.executeQuery()){
     if(!rs.next())throw new SQLException("Auction not found.");
     Timestamp now=new Timestamp(System.currentTimeMillis());
     if(now.before(rs.getTimestamp("start_time"))||now.after(rs.getTimestamp("end_time")))throw new SQLException("Auction is not currently active.");
     java.math.BigDecimal highest=rs.getBigDecimal("starting_price");
     try(PreparedStatement hs=c.prepareStatement("SELECT MAX(amount) FROM bids WHERE auction_id=?")){hs.setInt(1,rs.getInt("id"));try(ResultSet hr=hs.executeQuery()){if(hr.next()&&hr.getBigDecimal(1)!=null)highest=hr.getBigDecimal(1);}}
     java.math.BigDecimal amount=new java.math.BigDecimal(q.getParameter("amount"));
     if(amount.compareTo(highest)<=0)throw new SQLException("Your bid must be higher than the current highest bid.");
     try(PreparedStatement ins=c.prepareStatement("INSERT INTO bids(auction_id,buyer_id,amount) VALUES(?,?,?)")){ins.setInt(1,rs.getInt("id"));ins.setInt(2,Web.userId(q));ins.setBigDecimal(3,amount);ins.executeUpdate();}
     c.commit();q.getSession().setAttribute("notice","Bid submitted successfully.");
    }
   }catch(Exception e){c.rollback();q.getSession().setAttribute("notice",e.getMessage());}
   finally{c.setAutoCommit(true);}
   p.sendRedirect(q.getContextPath()+"/auctions");
  }catch(SQLException e){throw new ServletException(e);}
 }
}
