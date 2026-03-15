<%@ page import="model.OrderItem, java.util.*" %>

<html>
<body>
<h2>Your Cart</h2>

<%
List<OrderItem> cart = (List<OrderItem>) session.getAttribute("cart");
if (cart == null || cart.isEmpty()) {
%>
<p>No items in cart</p>

<% } else { %>

<table border="1">
<tr><th>Item</th><th>Price</th></tr>

<%
double total = 0;
for (OrderItem item : cart) {
    total += item.getPrice();
%>
<tr>
    <td><%= item.getName() %></td>
    <td>₹<%= item.getPrice() %></td>
</tr>
<%
}
%>
</table>

<h3>Total: ₹ <%= total %></h3>

<form action="GenerateBillServlet" method="post">
    <button type="submit">Proceed to Checkout</button>
</form>

<% } %>

<br><br>
<a href="menu.jsp">Back to Menu</a>

</body>
</html>
