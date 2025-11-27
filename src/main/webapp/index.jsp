<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>àlcool ou Gasolina?</title>
</head>
<body>
		<h1>Calcular O melhor Combustível</h1>
	<form action="combustivel" method="post">
	<label>Preço do Álcool (R$): </label>
	
	<input type = "text" name = "alcool" required>
	<br>
	<br>
	<label>Preco da Gasolina (R$): </label>
	<input type="text" name="gasolina" required>
	<br>
	<br>
	<button type="submit">Calcular</button>
</form>

  <br>
  
  <%--Exibe o resultado se existir --%>
  
 <%
 String resultado = (String) request.getAttribute("resultado");
 if (resultado != null) {
 %>
  <h2>
  	<%=resultado %></h2>
  	
 <%
 }
 %>
  
</body>
</html>