<%@ include file="includes/header.jsp" %><section class="form-card"><h1>Schedule Auction</h1>
<% if(request.getAttribute("error")!=null){ %><p class="error"><%=request.getAttribute("error")%></p><% } %>
<p>Enter an approved property ID. You can find property IDs in the database properties table.</p>
<form method="post" action="<%=request.getContextPath()%>/auction/create"><label>Approved Property ID</label><input type="number" name="propertyId" required min="1"><label>Starting Price</label><input type="number" name="startingPrice" step="0.01" min="1" required>
<label>Start Time</label><input type="datetime-local" name="startTime" required><label>End Time</label><input type="datetime-local" name="endTime" required><button>Create Auction</button></form></section>
<%@ include file="includes/footer.jsp" %>
