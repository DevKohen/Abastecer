package fuel;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/combustivel")
public class CombustivelServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	
		double precoAlcool = Double.parseDouble(request.getParameter("alcool"));
		double precoGasolina = Double.parseDouble(request.getParameter("gasolina"));
		
		String resultado;
		
	if((precoAlcool / precoGasolina) <0.7) {
		resultado = "Melhor abastecer com Álcool.";
	}else {
		resultado = "Melhor abastecer com Gasolina.";
	}
	
	
	request.setAttribute("resultado", resultado);

	RequestDispatcher dispatcher = request.getRequestDispatcher("index.jsp");
	dispatcher.forward(request, response);
	
	}
}
