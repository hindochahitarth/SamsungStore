<%@page import="java.sql.DriverManager"%>
<%@ page import="java.sql.Connection"%>
<%@ page import="java.sql.*"%>
<%@ page import="java.util.Base64"%>
<%@ page import="java.util.Base64.Encoder"%>
<%@ page import="java.io.*"%>

<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Samsung Store</title>
<%@include file="all_component/allCss.jsp"%>
<style>
.product {
	display: flex;
	margin: 20px;
	text-align: center;
	justify-content: center;
	align-items: center;
	height: auto;
}
</style>
</head>
<body>

	<%@include file="all_component/navbar.jsp"%>
	<%@include file="all_component/slider.jsp"%>

	<%
	try {

		Class.forName("com.mysql.cj.jdbc.Driver");

		Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/sstore", "root", "");

		System.out.println(conn);
		String sql = "select * from product";

		Statement stmt = conn.createStatement();

		ResultSet rs = stmt.executeQuery(sql);

		while (rs.next()) {
			String name = rs.getString("p_name");
			String details = rs.getString("details");
			String price = rs.getString("price");
			Blob blob = rs.getBlob("img");
			byte[] imageData = blob.getBytes(1, (int) blob.length());
			String base64Image = Base64.getEncoder().encodeToString(imageData);
			String id = rs.getString("id");
			request.setAttribute("ID", id);
	%>
	<div class="product">
		<img src="data:image/png;base64, <%=base64Image%>" alt="Product Image">
		<h2><%=name%></h2>
		<h3><%=details%></h3>
		<p>
			Price:<%=price%></p>
		<a href="CartServlet?id=<%=id%>" class="btn btn-danger btn-sm ml-2">
			Add To Cart</a>
	</div>
	<%
	}

	} catch (Exception e) {
	out.println(e);
	}
	%>

	<%@include file="all_component/footer.jsp"%>

</body>
</html>
