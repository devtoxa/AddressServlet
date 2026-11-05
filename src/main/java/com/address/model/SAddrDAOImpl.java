package com.address.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import javax.naming.Context;
import javax.naming.InitialContext;
import javax.sql.DataSource;

public class SAddrDAOImpl implements SAddrDAO {
	private static SAddrDAO instance;

	public static SAddrDAO getInstance() {
		if (instance == null) {
			instance = new SAddrDAOImpl();
		}
		return instance;
	}

	// JNDI -- Connection Pool
	private Connection getConnection() throws Exception {
		Context initCtx = new InitialContext();
		Context envCtx = (Context) initCtx.lookup("java:comp/env");
		DataSource ds = (DataSource) envCtx.lookup("jdbc/jsp");
		return ds.getConnection();
	}

	@Override
	public void insert(AddrDTO address) {
		String sql = "insert into address values(address_seq.nextval,?,?,?,?)";
		try (Connection con = getConnection(); PreparedStatement ps = con.prepareStatement(sql);) {
			ps.setString(1, address.getName());
			ps.setString(2, address.getAddr());
			ps.setString(3, address.getZipcode());
			ps.setString(4, address.getTel());
			ps.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public ArrayList<AddrDTO> getList() {
		String sql = "select * from address";
		ArrayList<AddrDTO> arr = new ArrayList<AddrDTO>();
		try (Connection con = getConnection();
				Statement st = con.createStatement();
				ResultSet rs = st.executeQuery(sql)) {
			while (rs.next()) {
				AddrDTO ad = new AddrDTO();
				ad.setAddr(rs.getString("addr"));
				ad.setName(rs.getString("name"));
				ad.setNum(rs.getInt("num"));
				ad.setTel(rs.getString("tel"));
				ad.setZipcode(rs.getString("zipcode"));
				arr.add(ad);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return arr;
	}

	@Override
	public int getCount() {
		String sql = "select count(*) from address";
		int count = 0;
		try (Connection con = getConnection();
				Statement st = con.createStatement();
				ResultSet rs = st.executeQuery(sql)) {
			if (rs.next()) {
				count = rs.getInt(1);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return count;
	}

	@Override
	public AddrDTO detail(int num) {
		String sql = "select * from address where num = " + num;
		AddrDTO ad = null;
		try (Connection con = getConnection();
				Statement st = con.createStatement();
				ResultSet rs = st.executeQuery(sql)) {
			if (rs.next()) {
				ad = new AddrDTO();
				ad.setAddr(rs.getString("addr"));
				ad.setName(rs.getString("name"));
				ad.setNum(rs.getInt("num"));
				ad.setTel(rs.getString("tel"));
				ad.setZipcode(rs.getString("zipcode"));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return ad;
	}

	@Override
	public void update(AddrDTO address) {
		String sql = "update address set addr =?, name=?, tel=?, zipcode=? where num=?";
		try (Connection con = getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setString(1, address.getAddr());
			ps.setString(2, address.getName());
			ps.setString(3, address.getTel());
			ps.setString(4, address.getZipcode());
			ps.setInt(5, address.getNum());
			ps.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public void delete(int num) {
		String sql = "delete from address where num=?";

		try (Connection con = getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setInt(1, num);
			ps.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public ArrayList<AddrDTO> searchList(String field, String word) {
		String sql = "select * from address where " + field + " like '%" + word + "%'";
		ArrayList<AddrDTO> arr = new ArrayList<AddrDTO>();
		try (Connection con = getConnection();
				Statement st = con.createStatement();
				ResultSet rs = st.executeQuery(sql)) {
			while (rs.next()) {
				AddrDTO ad = new AddrDTO();
				ad.setAddr(rs.getString("addr"));
				ad.setName(rs.getString("name"));
				ad.setNum(rs.getInt("num"));
				ad.setTel(rs.getString("tel"));
				ad.setZipcode(rs.getString("zipcode"));
				arr.add(ad);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return arr;
	}

	@Override
	public int searchCount(String field, String word) {
		String sql = "select count(*) from address where " + field + " like '%" + word + "%'";
		int count = 0;
		try (Connection con = getConnection();
				Statement st = con.createStatement();
				ResultSet rs = st.executeQuery(sql)) {
			if (rs.next()) {
				count = rs.getInt(1);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return count;
	}

	@Override
	public ArrayList<ZipDTO> zipRead(String dong) {
		// TODO Auto-generated method stub
		ArrayList<ZipDTO> zarr = new ArrayList<ZipDTO>();
		String sql = "select * from zipcode where dong like '%"+dong+"%'";
		try (Connection con = getConnection(); Statement st = con.createStatement();) {
			ResultSet rs = st.executeQuery(sql);
			while (rs.next()) {
				ZipDTO zipCode = new ZipDTO();
				zipCode.setZipcode(rs.getString("zipcode"));
				zipCode.setSido(rs.getString("sido"));
				zipCode.setGugun(rs.getString("gugun"));
				zipCode.setDong(rs.getString("dong"));
				zipCode.setBunji(rs.getString("bunji"));
				zipCode.setSeq(rs.getInt("seq"));
				zarr.add(zipCode);
				System.out.println(zarr.size());
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return zarr;

	}

}
