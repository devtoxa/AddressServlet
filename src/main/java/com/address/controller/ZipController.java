package com.address.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

import org.json.JSONArray;
import org.json.JSONObject;

import com.address.model.SAddrDAO;
import com.address.model.SAddrDAOImpl;
import com.address.model.ZipDTO;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class ZipController
 */
@WebServlet("/addr/zip.ad")
public class ZipController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		RequestDispatcher rd = request.getRequestDispatcher("zipCheck.jsp");
		rd.forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		request.setCharacterEncoding("utf-8");
		String dong = request.getParameter("dong");
		SAddrDAO dao = SAddrDAOImpl.getInstance();
		ArrayList<ZipDTO> zarr = dao.zipRead(dong);
		JSONArray jsonArray = new JSONArray();
		for (ZipDTO z : zarr) {
			JSONObject obj = new JSONObject();
			obj.put("zipcode", z.getZipcode());
			obj.put("sido", z.getSido());
			obj.put("gugun", z.getGugun());
			obj.put("dong", z.getDong());
			obj.put("bunji", z.getBunji());
			jsonArray.put(obj);
		}
//		System.out.println(jsonArray.toString());
		response.setContentType("application/json;charset=utf-8");
		PrintWriter pw = response.getWriter();
		pw.println(jsonArray.toString());
	}

}
