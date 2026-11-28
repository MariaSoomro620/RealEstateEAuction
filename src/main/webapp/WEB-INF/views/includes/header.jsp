<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="com.eauction.util.Web" %>
<!DOCTYPE html><html><head><meta charset="UTF-8"><meta name="viewport" content="width=device-width, initial-scale=1">
<title>Real Estate E-Auction</title><link rel="stylesheet" href="<%=request.getContextPath()%>/assets/style.css?v=2"></head><body>
<header><a class="brand" href="<%=request.getContextPath()%>/">EstateBid</a><nav>
<a href="<%=request.getContextPath()%>/properties">Properties</a><a href="<%=request.getContextPath()%>/auctions">Auctions</a>
<% if(session.getAttribute("userId")==null){ %><a href="<%=request.getContextPath()%>/login">Login</a><a href="<%=request.getContextPath()%>/register">Register</a>
<% } else { %><a href="<%=request.getContextPath()%>/dashboard">Dashboard</a><a href="<%=request.getContextPath()%>/logout">Logout</a><% } %>
</nav></header><main>
