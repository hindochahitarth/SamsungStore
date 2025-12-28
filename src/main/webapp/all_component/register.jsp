<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Registration</title>
</head>
<%@include file="allCss.jsp"%>
<body>

	<div class="container p-2">
		<div class="row">
			<div class="col-md-4 offset-md-4">
				<div class="card">
					<div class="card-body">
						<h4 class="text-center">Registration Page</h4>

						<form action="register" method="post">
							<div class="form-group">
								<label for="exampleInputEmail1">Enter Full Name</label> <input
									type="text" class="form-control" name="name"
									aria-describedby="emailHelp" placeholder="Enter Full Name">
							</div>
							<div class="form-group">
								<label for="exampleInputEmail1">Email address</label> <input
									type="email" class="form-control" name="email"
									aria-describedby="emailHelp" placeholder="Enter email">
							</div>
							<div class="form-group">
								<label for="exampleInputEmail1">Phone No</label> <input
									type="number" class="form-control" name="phone"
									aria-describedby="emailHelp" placeholder="Enter Phone">
							</div>
							<div class="form-group">
								<label for="exampleInputPassword1">Password</label> <input
									type="password" class="form-control" name="password"
									placeholder="Password">
							</div>
							<div class="form-group">
								<label for="exampleInputEmail1">Address</label> <input
									type="text" class="form-control" name="address"
									aria-describedby="emailHelp" placeholder="Enter Address">
							</div>
							<div class="form-group">
								<label for="exampleInputEmail1">City</label> <input type="text"
									class="form-control" name="city" aria-describedby="emailHelp"
									placeholder="Enter city">
							</div>
							<div class="form-group">
								<label for="exampleInputEmail1">State</label> <input type="text"
									class="form-control" name="state" aria-describedby="emailHelp"
									placeholder="Enter state">
							</div>
							<button type="submit" class="btn btn-primary">Submit</button>
						</form>
					</div>
				</div>
			</div>
		</div>
	</div>

</body>
</html>