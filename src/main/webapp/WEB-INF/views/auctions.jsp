<%@ page import="java.util.*" %><%@ include file="includes/header.jsp" %><h1>Auctions</h1>
<% String notice=(String)session.getAttribute("notice"); if(notice!=null){session.removeAttribute("notice");%><p class="success"><%=notice%></p><%}%>
<% List<Map<String,Object>> list=(List<Map<String,Object>>)request.getAttribute("auctions"); if(list==null||list.isEmpty()){ %><p>No auctions available.</p><% } else { for(Map<String,Object> x:list){ %>
<article class="listing"><div><h3><%=x.get("property_title")%></h3><p>Starting price: <%=x.get("starting_price")%> · Highest bid: <%=x.get("highest_bid")==null?"No bids":x.get("highest_bid")%></p>
<p>Starts: <%=x.get("start_time")%> · Ends: <%=x.get("end_time")%></p><p>Status: <%=x.get("status")%></p></div>
<% if("BUYER".equals(session.getAttribute("role"))){ %><form method="post" action="<%=request.getContextPath()%>/bid"><input type="hidden" name="auctionId" value="<%=x.get("id")%>"><input type="number" step="0.01" min="0.01" name="amount" placeholder="Your bid" required><button>Place Bid</button></form><% } %></article><% }} %>
<%@ include file="includes/footer.jsp" %>
