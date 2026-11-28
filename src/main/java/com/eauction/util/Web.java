package com.eauction.util;
import jakarta.servlet.http.*;
public final class Web {
 private Web(){}
 public static String esc(String s){ if(s==null)return ""; return s.replace("&","&amp;").replace("<","&lt;").replace(">","&gt;").replace("\"","&quot;").replace("'","&#39;"); }
 public static String role(HttpServletRequest r){ Object v=r.getSession().getAttribute("role"); return v==null?"":v.toString(); }
 public static int userId(HttpServletRequest r){ Object v=r.getSession().getAttribute("userId"); return v instanceof Integer?(Integer)v:-1; }
 public static boolean require(HttpServletRequest r,HttpServletResponse p,String... roles) throws java.io.IOException {
  String role=role(r); if(role.isEmpty()){p.sendRedirect(r.getContextPath()+"/login");return false;}
  if(roles.length>0){ for(String x:roles)if(x.equals(role))return true; p.sendError(403,"You are not authorized to perform this action.");return false;} return true;
 }
}
