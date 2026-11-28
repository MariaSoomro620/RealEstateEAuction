<%@ include file="includes/header.jsp" %><section class="form-card"><h1>Login</h1>
<% if(request.getAttribute("error")!=null){ %><p class="error"><%=request.getAttribute("error")%></p><% } %>
<% if(request.getAttribute("message")!=null){ %><p class="success"><%=request.getAttribute("message")%></p><% } %>
<form method="post" action="<%=request.getContextPath()%>/login"><label>Email</label><input type="email" name="email" required>
<label>Password</label><input type="password" name="password" minlength="6" required><button>Login</button></form><p>No account? <a href="<%=request.getContextPath()%>/register">Register</a></p></section>
<%@ include file="includes/footer.jsp" %>
