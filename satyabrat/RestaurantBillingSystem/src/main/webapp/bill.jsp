<%@ page contentType="text/html; charset=UTF-8" %>
<html>
<head>
    <title>Final Bill</title>
</head>
<body>

<h2>Final Bill</h2>

<%
    Double total = (Double) request.getAttribute("total");
    Double gst = (Double) request.getAttribute("gst");
    Double finalAmount = (Double) request.getAttribute("finalAmount");

    if (total == null) total = 0.0;
    if (gst == null) gst = 0.0;
    if (finalAmount == null) finalAmount = 0.0;
%>

<p>Total: ₹ <%= total %></p>
<p>GST (5%): ₹ <%= gst %></p>
<h3>Final Amount: ₹ <%= finalAmount %></h3>

<h4>Thank you! Visit again.</h4>

<a href="menu.jsp">Order Again</a>

</body>
</html>
