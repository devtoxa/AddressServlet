package com.address.controller;

import java.io.IOException;
import java.util.ArrayList;

import com.address.model.AddrDTO;
import com.address.model.SAddrDAO;
import com.address.model.SAddrDAOImpl;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/addr/list.ad")
public class ListController extends HttpServlet {
	private static final long serialVersionUID = 1L;
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		request.setCharacterEncoding("utf-8");
		SAddrDAO dao = SAddrDAOImpl.getInstance();
		String field = null;
		String word = null;
		field = request.getParameter("field");
		word = request.getParameter("word");
		ArrayList<AddrDTO> arr = null;
		int count = 0;
		if (field == null || word == null || field =="" || word=="") {
			arr = dao.getList();
			count = dao.getCount();
		} else {
			arr = dao.searchList(field, word);
			count = dao.searchCount(field, word);
		}
		request.setAttribute("arr", arr);
		request.setAttribute("count", count);
		RequestDispatcher rd = request.getRequestDispatcher("list.jsp");
		rd.forward(request, response);
	}

}
