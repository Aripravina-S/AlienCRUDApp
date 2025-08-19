package com.ari.edu.Dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.ari.edu.model.Alien;

public class AlienDao {

	private String url = "jdbc:mysql://localhost:3307/ari";
	private String username = "root";
	private String password = "root";

	private String NEW_ALIEN = "insert into alien" + "(aname,tech)values" + "(?,?);";
	private String GET_ALIEN_BY_ID = "select * from alien where aid = ?";
	private String GET_ALL_ALIENS = "select * from alien";
	private String DELETE_ALIEN = "delete from alien where aid = ?";
	private String UPDATE_ALIEN = "update alien set aname = ?, tech = ? where aid = ?";

	Connection con;

	protected void connect() throws ClassNotFoundException, SQLException {

		Class.forName("com.mysql.cj.jdbc.Driver");
		con = DriverManager.getConnection(url, username, password);

	}

	public Alien getAlien(int aid) throws SQLException, ClassNotFoundException {
		connect();
		Alien a = null;

		PreparedStatement ps = con.prepareStatement(GET_ALIEN_BY_ID);
		ps.setInt(1, aid);
		ResultSet rs = ps.executeQuery();

		if (rs.next()) {
			a = new Alien();
			a.setAid(rs.getInt("aid"));
			a.setAname(rs.getString("aname"));
			a.setTech(rs.getString("tech"));
		}

		rs.close();
		ps.close();
		return a;
	}

	public List<Alien> getAliens() throws SQLException, ClassNotFoundException {
		connect();
		List<Alien> al = new ArrayList<>();

		PreparedStatement ps = con.prepareStatement(GET_ALL_ALIENS);
		ResultSet rs = ps.executeQuery();

		while (rs.next()) {
			Alien a = new Alien();
			a.setAid(rs.getInt("aid"));
			a.setAname(rs.getString("aname"));
			a.setTech(rs.getString("tech"));

			al.add(a);
		}

		rs.close();
		ps.close();
		return al;
	}

	public void deleteAlien(int aid) throws SQLException {

		PreparedStatement ps = con.prepareStatement(DELETE_ALIEN);
		ps.setInt(1, aid);
		ps.executeUpdate();

		ps.close();
	}

	public void createAlien(Alien a) throws SQLException, ClassNotFoundException {
		connect();
		PreparedStatement ps = con.prepareStatement(NEW_ALIEN);
		ps.setString(1, a.getAname());
		ps.setString(2, a.getTech());

		ps.executeUpdate();
		ps.close();
	}

	public void updateAlien(Alien a) throws SQLException, ClassNotFoundException {
		connect();

		PreparedStatement ps = con.prepareStatement(UPDATE_ALIEN);

		ps.setString(1, a.getAname());
		ps.setString(2, a.getTech());
		ps.setInt(3, a.getAid());

		ps.executeUpdate();
		ps.close();
	}

}
