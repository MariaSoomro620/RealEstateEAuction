<%@ include file="includes/header.jsp" %><section class="form-card"><h1>Submit Property</h1>
<% if(request.getAttribute("error")!=null){ %><p class="error"><%=request.getAttribute("error")%></p><% } %>
<form method="post" action="<%=request.getContextPath()%>/properties">
<label>Property Title</label><input name="title" required><label>Description</label><textarea name="description" rows="4"></textarea>
<label>Location</label><input name="location" required><label>Property Type</label><select name="propertyType"><option>House</option><option>Apartment</option><option>Plot</option><option>Commercial</option></select>
<label>Size (sq. ft.)</label><input type="number" name="sizeSqft" min="1"><label>Starting Price</label><input type="number" step="0.01" min="1" name="startingPrice" required><button>Submit for Approval</button></form></section>
<%@ include file="includes/footer.jsp" %>
