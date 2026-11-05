package com.address.controller;

import java.io.IOException;

import com.address.model.AddrDTO;
import com.address.model.SAddrDAO;
import com.address.model.SAddrDAOImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class InsertController
 */
@WebServlet("/addr/update.ad")
public class UpdateController extends HttpServlet {
	private static final long serialVersionUID = 1L;
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		request.setCharacterEncoding("utf-8");
		int num = Integer.parseInt(request.getParameter("num"));
		String name = request.getParameter("name");
		String addr =request.getParameter("addr");
		String zipcode = request.getParameter("zipcode");
		String tel= request.getParameter("tel");
		AddrDTO ad = new AddrDTO();
		ad.setNum(num);
		ad.setName(name);
		ad.setZipcode(zipcode);
		ad.setTel(tel);
		ad.setAddr(addr);
		SAddrDAO dao = SAddrDAOImpl.getInstance();
		dao.update(ad);

		response.sendRedirect("view.ad?num="+num);

	}

}
