package com;
import java.io.Closeable;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Collection;
import java.util.Scanner;

class EmployeeManagementSystem {
		private static Object DriverManager;

		public static void main(String[] args) throws SQLException {
			try {
				Class.forName("com.mysql.cj.jdbc.Driver");
				Collection con =DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbcclass","root","Kiran123@");
				System.out.println("connected to the database");
				Scanner sc =new Scanner(System.in);
				int choice;
				do {
					System.out.println(" Employee Management system");
					System.out.println("1.Add Employee");
					System.out.println("2.updateEmployee");
					System.out.println("3.Remove employee");
					System.out.println("4.Access Employee");
					System.out.println("5.Exit");
					System.out.println("Enter your choice");
					choice =sc.nextInt();
					sc.nextLine();

					switch(choice){
					case 1:
						System.out.println("Enter Employee id");
						int id =sc.nextInt();
						sc.nextLine();
						System.out.println("Enter Name");
						String name = sc.next();
						System.out.println("Enter age");
						int age = sc.nextInt();
						sc.nextLine();
						System.out.println("successfully executed");
					
						String sql = "insert into root2 (id, name, age) VALUES (?, ?, ?)";
						PreparedStatement pst = con.prepareStatement(sql);
						pst.setInt(1, id);
						pst.setString(2, name);
						pst.setInt(3, age);
						int rows = pst.executeUpdate();	
						if (rows > 0) {
							System.out.println("Employee added successfully!");
						}
						pst.close();
						break;

					case 2:
						System.out.println("Enter Employee id to update");
						int uid =sc.nextInt();
						sc.nextLine();
						System.out.println("Enter name to update");
						String uname =sc.nextLine();
						System.out.println("Enter Age to Update");
						int uage =sc.nextInt();
						sc.nextLine();
						System.out.println("Updated ");
						
						String sql1 = "update root2 set name =?,age=? where id =?";
						PreparedStatement pst1 = con.prepareStatement(sql1);
						pst1.setString(1, uname);
						pst1.setInt(2, uage);
						pst1.setInt(3,uid );
						int rows1 = pst1.executeUpdate();
						if(rows1 >0) {
							System.out.println("Employee updated successfully");
						}
						else {
							System.out.println("Employee not found");
						}
						pst1.close();
						break;

					case 3:
						System.out.println(" Enter Employee id to Remove");
						int vid = sc.nextInt();
						sc.nextLine();

						String sql2 = "Delete from root2 where id=?";
						PreparedStatement pst2 =con.prepareStatement(sql2);
						pst2.setInt(1, vid);
						int rows2 = pst2.executeUpdate();
						if(rows2>0) {
							System.out.println("Employee Removed Successfully");
						}
						else {
							System.out.println("Emplpoyee not found !");
						}
						pst2.close();
						break;
					case 4:
						String sql3 ="Select * from root2";
						Statement st = con.createStatement();
						ResultSet res = st.executeQuery(sql3);
						while(res.next()){
							System.out.println(res.getInt("id"));
							System.out.println(res.getString("name"));
							System.out.println(res.getInt("age"));
						}
						res.close();
						st.close();
						break;
					case 5:
						System.out.println("Exiting");
					}
				} 
				while(choice !=5);
				sc.close();
				 con.close();
			}
			catch (ClassNotFoundException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		
	}
}
