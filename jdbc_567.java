package core;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Scanner;

public class jdbc_567 {
	public static void main(String[] args)  {
		// TODO Auto-generated method stub
		String url = "jdbc:mysql://localhost:3306/intro"; 
        String user = "root"; 
        String password = "Shaurya@1";
        
        try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			Connection conn=DriverManager.getConnection(url,user,password);
			Statement st=conn.createStatement();
			Scanner sc=new Scanner(System.in);
			
			System.out.println("Insert :");
			System.out.println("enter the id:");
			int insert_id=sc.nextInt();
			sc.nextLine();
			
			System.out.println("enter the name:");
			String insert_name=sc.nextLine();
			
			System.out.println("enter the age:");
			int insert_age=sc.nextInt();
			
			int row_Insert = st.executeUpdate("INSERT INTO Regis (id, name, age) VALUES (" 
                    + insert_id + ", '" + insert_name + "', " + insert_age + ")");
			System.out.println( row_Insert+"rows inserted");
			
			System.out.println("__________");
			System.out.println("Update:");
			System.out.println("enetr the id to update:");
			int update_id=sc.nextInt();
			
			System.out.println("enetr the new age:");
			int new_age=sc.nextInt();
			int row_Update = st.executeUpdate("UPDATE Regis SET age = " + new_age + " WHERE id = " + update_id);
			System.out.println(row_Update + " row(s) updated.");	
			
			
			System.out.println("Delete:::::");
			System.out.println("Enter the id to be deletd:");
			int delete_id=sc.nextInt();
			int row_Delete=st.executeUpdate("DELETE FROM Regis where id="+delete_id);
			System.out.println(row_Delete+"rows deleted");
			
			
			System.out.println("Display:::::");
			ResultSet rs=st.executeQuery("SELECT id,name,age FROM Regis");
			while(rs.next()) {
				int id=rs.getInt("id");
				String name=rs.getString("name");
				int age=rs.getInt("age");
				System.out.println("Id:"+id+",Name:"+name+", age:"+age);
			}	
			rs.close();
			st.close();
			conn.close();
			
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}

