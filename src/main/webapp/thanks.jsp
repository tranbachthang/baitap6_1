<%@page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head><meta charset="utf-8"><title>Thanks</title></head>
<body>
  <%@ include file="/includes/header.html" %>

  <h1>Thanks for joining our email list</h1>
  <p>Here is the information that you entered:</p>
  <p>Email: ${user.email}<br>
     First Name: ${user.firstName}<br>
     Last Name: ${user.lastName}</p>

  <%@ include file="/includes/footer.jsp" %>
  <p>
  <a href="${pageContext.request.contextPath}/emailList">← Go back </a>
</p>

</body>
</html>
