package com.kodnest.jdbc.delete;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class Demo1 {

	public static void main(String[] args) {
		Connection con = null;
		PreparedStatement ps = null;
		Scanner scan = new Scanner(System.in);
		String dPath = "com.mysql.cj.jdbc.Driver";
		String url = "jdbc:mysql://localhost:3306/kodnest?user=root&password=Rishitha@123";
		String sql = "Delete from kodnest.employe where id = ?";
		
		try {
			//Step-1
			Class.forName(dPath);
			//Step-2
			con = DriverManager.getConnection(url);
			ps = con.prepareStatement(sql);
			
			System.out.println("Enter id to delete the employee");
			int emp_id = scan.nextInt();
			ps.setInt(1, emp_id);
			int nora = ps.executeUpdate();
			System.out.println(nora+"row(s)Deleted");
			
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				if (con != null) con.close();
				if (ps != null) ps.close();
				if (scan != null) scan.close();
			} catch (Exception e) {
				e.printStackTrace();
			}
		}

	}

}
