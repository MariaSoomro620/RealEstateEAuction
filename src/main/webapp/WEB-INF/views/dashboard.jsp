<%@ include file="includes/header.jsp" %><h1>Welcome, <%=session.getAttribute("name")%></h1><p>Your role: <strong><%=session.getAttribute("role")%></strong></p>
<div class="cards">
<% if("SELLER".equals(session.getAttribute("role"))){ %><article><h3>My Property Listings</h3><p>Submit your property for administrator review.</p><a class="btn" href="<%=request.getContextPath()%>/property/add">Add Property</a></article><article><h3>Create Auction</h3><a href="<%=request.getContextPath()%>/auction/create">Schedule an auction</a></article><% } %>
<% if("BUYER".equals(session.getAttribute("role"))){ %><article><h3>Explore Auctions</h3><a href="<%=request.getContextPath()%>/auctions">View and bid on auctions</a></article><% } %>
<% if("ADMIN".equals(session.getAttribute("role"))){ %><article><h3>Moderate Properties</h3><a href="<%=request.getContextPath()%>/properties">Review listings</a></article><article><h3>Monitor Auctions</h3><a href="<%=request.getContextPath()%>/auctions">View auctions</a></article><% } %>
<article><h3>Browse</h3><a href="<%=request.getContextPath()%>/properties">Browse properties</a></article></div>
<%@ include file="includes/footer.jsp" %>
