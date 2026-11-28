<%@ include file="includes/header.jsp" %><section class="form-card"><h1>Create Account</h1>
<% if(request.getAttribute("error")!=null){ %><p class="error"><%=request.getAttribute("error")%></p><% } %>
<form method="post" action="<%=request.getContextPath()%>/register"><label>Full Name</label><input name="name" required maxlength="100">
<label>Email</label><input type="email" name="email" required><label>Password (minimum 6 characters)</label><input type="password" name="password" minlength="6" required>
<label>Register as</label><select name="role"><option value="BUYER">Buyer</option><option value="SELLER">Seller</option></select><button>Create Account</button></form></section>
<%@ include file="includes/footer.jsp" %>
