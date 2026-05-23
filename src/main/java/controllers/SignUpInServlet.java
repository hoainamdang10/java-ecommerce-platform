package controllers;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import model.BOs.ClientBO;
import model.BOs.OwnerShopBO;
import model.entities.Client;
import model.entities.Product;
import model.entities.Shop;
@WebServlet(urlPatterns = "/Trangchu/SignUpIn")
public class SignUpInServlet extends HttpServlet{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	ArrayList<Product> productList=new ArrayList<Product>();
	private String userAdmin="Admin";
	private String passAdmin="0123456789";
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	    req.setCharacterEncoding("UTF-8");
	    resp.setCharacterEncoding("UTF-8");
	    resp.setContentType("text/html; charset=UTF-8");
	    HttpSession ses=req.getSession();
	    ses.setAttribute("accesser", "unknow");
	    ses.setAttribute("eror", null);
		RequestDispatcher dispatcher=req.getRequestDispatcher("/Pages/SignUp-In/SignUpIn.jsp");
		dispatcher.forward(req, resp);
	}
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	    req.setCharacterEncoding("UTF-8");
	    resp.setCharacterEncoding("UTF-8");
	    resp.setContentType("text/html; charset=UTF-8");
	    String account = req.getParameter("account");
	    if (account == null) {
	    	resp.sendRedirect(req.getContextPath() + "/Trangchu/SignUpIn");
	    	return;
	    }
	    
	    String user = req.getParameter("user");
	    String pass = req.getParameter("password");
	    String accesser = null;
	    HttpSession ses = req.getSession();
	    
	    // Basic validation and trimming
	    if (user != null) user = user.trim();
	    if (pass != null) pass = pass.trim();
	    
	    if (user == null || user.isEmpty() || pass == null || pass.isEmpty()) {
	    	ses.setAttribute("eror", "Username and password are required.");
	    	resp.sendRedirect(req.getContextPath() + "/Trangchu/SignUpIn");
	    	return;
	    }
	    switch (account) {
		case "client":
			String name = req.getParameter("fullName");
			String address = req.getParameter("address");
			String phone = req.getParameter("phone");
			String birthday = req.getParameter("birthday");
			
			// Trim fields
			if (name != null) name = name.trim();
			if (address != null) address = address.trim();
			if (phone != null) phone = phone.trim();
			Client client=new Client(0,user,pass,"0",name,birthday,address,phone,null);
			ClientBO.addClientToData(client);
			ses.setAttribute("accesser","user");
			ses.setAttribute("user", client);
			resp.sendRedirect(req.getContextPath()+"/Trangchu");
			break;
		case "shop":
			String nameShop = req.getParameter("nameShop");
			String urlAvatar = req.getParameter("urlAvatar");
			
			if (nameShop != null) nameShop = nameShop.trim();
			if (urlAvatar != null) urlAvatar = urlAvatar.trim();
			Shop shop=new Shop(0, user, pass, nameShop,urlAvatar);
			OwnerShopBO.addShopToData(shop);
			ses.setAttribute("accesser","shop");
			ses.setAttribute("shop", shop);
			resp.sendRedirect(req.getContextPath()+"/Trangchu/OwnerShop");
			break;
		case "login":

			Client object1=ClientBO.getAccesser(user, pass);
			if(object1!=null)
			{
				ses.setAttribute("accesser", "user");
				ses.setAttribute("user", object1);
				break;
			}
			Shop object2=OwnerShopBO.getAccesser(user, pass);
			if(object2!=null)
			{
				ses.setAttribute("accesser", "shop");
				ses.setAttribute("shop", object2);
				break;
			}
		}
	    accesser=(String) ses.getAttribute("accesser");
	    if(account.equals("login")) {
		if(user.equals(userAdmin) && pass.equals(passAdmin) )
		{
			ses.setAttribute("eror",null);
			ses.setAttribute("accesser", "admin");
			resp.sendRedirect(req.getContextPath()+"/Admin");	
		}else if(accesser.equals("user")) {
			ses.setAttribute("eror",null);
	    	resp.sendRedirect(req.getContextPath()+"/Trangchu");
	    }
	    else if(accesser.equals("shop")) {
	    	ses.setAttribute("eror",null);
	    	resp.sendRedirect(req.getContextPath()+"/Trangchu/OwnerShop");
	    } else {
	    	ses.setAttribute("eror", "Invalid username or password.");
	    	resp.sendRedirect(req.getContextPath()+"/Trangchu/SignUpIn");
	    }
	    }
	}
}
