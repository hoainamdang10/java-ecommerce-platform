package controllers;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import model.BOs.CartBO;
import model.entities.Client;

@WebServlet("/Trangchu/GioHang")
public class CartServlet extends HttpServlet {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		req.setCharacterEncoding("UTF-8");
		resp.setCharacterEncoding("UTF-8");
		resp.setContentType("text/html; charset=UTF-8");
		String actionCart = req.getParameter("actionCart");
		if (actionCart != null) {
			try {
				String cartIDParam = req.getParameter("cartID");
				if (cartIDParam != null && !cartIDParam.trim().isEmpty()) {
					int cartID = Integer.parseInt(cartIDParam.trim());
					int quantity = 1; // Default safe value
					
					String quantityParam = req.getParameter("quantity");
					if (quantityParam != null && !quantityParam.trim().isEmpty()) {
						quantity = Integer.parseInt(quantityParam.trim());
					}
					
					// Ensure quantity is positive
					if (quantity > 0) {
						switch (actionCart) {
						case "remove":
							CartBO.deleteItemInCart(cartID);
							break;
						case "plus":
							CartBO.increaseItemInCart(cartID, quantity);
							break;
						case "minus":
							CartBO.decreaseItemInCart(cartID, quantity);
							break;
						default:
							break;
						}
					}
				}
			} catch (NumberFormatException e) {
				// Safely ignore invalid number format, log for debugging
				System.err.println("Cart Error: Invalid number format for cartID or quantity.");
			}
		}
		RequestDispatcher dispatcher = req.getRequestDispatcher("/Pages/ActionDataPage/Cart.jsp");
		dispatcher.forward(req, resp);
	}

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		req.setCharacterEncoding("UTF-8");
		resp.setCharacterEncoding("UTF-8");
		resp.setContentType("text/html; charset=UTF-8");
		HttpSession ses = req.getSession();
		Client client = (Client) ses.getAttribute("user");
		
		if (client != null) {
			try {
				String totalMoneyParam = req.getParameter("totalMoney");
				if (totalMoneyParam != null && !totalMoneyParam.trim().isEmpty()) {
					long totalMoney = Long.parseLong(totalMoneyParam.trim());
					if (totalMoney >= 0) {
						CartBO.paymentInCart(client.getId(), totalMoney);
					}
				}
			} catch (NumberFormatException e) {
				System.err.println("Payment Error: Invalid totalMoney format.");
			}
		}
		resp.sendRedirect(req.getContextPath()+"/Trangchu/GioHang");
	}
}
