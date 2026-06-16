import java.sql.*;

import java.util.Scanner;

public class Test {

    static final String URL = "jdbc:mysql://localhost:3306/registrationdb";

    static final String USER = "root";

    static final String PASSWORD = "root";

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        try 

            {

            Class.forName("com.mysql.cj.jdbc.Driver");

            while (true) 

            {

                System.out.println("\n===== USER MANAGEMENT =====");

                System.out.println("1. Register User");

                System.out.println("2. Search User");

                System.out.println("3. Update Email");

                System.out.println("4. Delete User");

                System.out.println("5. View All Users");

                System.out.println("6. Exit");

                System.out.print("Enter Choice: ");

                int choice = Integer.parseInt(sc.nextLine());

                switch (choice) 

                {

                    case 1:

                        registerUser();

                        break;

                    case 2:

                        searchUser();

                        break;

                    case 3:

                        updateUser();

                        break;

                    case 4:

                        deleteUser();

                        break;

                    case 5:

                        viewUsers();

                        break;

                    case 6:

                        System.out.println("Thank You");

                        System.exit(0);

                    default:

                        System.out.println("Invalid Choice");

                }

            }

        } 

        catch (Exception e) 

        {

            e.printStackTrace();

        }

    }

    // CREATE

    static void registerUser() 

    {

        try 

        {

            String firstName;

            String lastName;

            String email;

            String mobile;

            String password;

            String confirmPassword;

            while (true) 

            {

                System.out.print("Enter First Name: ");

                firstName = sc.nextLine();

                if (firstName.matches("[A-Za-z]+"))

                    break;

                System.out.println("Only letters allowed!");

            }

            while (true) 

            {

                System.out.print("Enter Last Name: ");

                lastName = sc.nextLine();

                if (lastName.matches("[A-Za-z]+"))

                    break;

                System.out.println("Only letters allowed!");

            }

            while (true) {

                System.out.print("Enter Email: ");

                email = sc.nextLine();

                if (email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$"))

                    break;

                System.out.println("Invalid Email!");

            }

            while (true) {

                System.out.print("Enter Mobile: ");

                mobile = sc.nextLine();

                if (mobile.matches("\\d{10}"))

                    break;

                System.out.println("Mobile must be 10 digits!");

            }

            while (true) 

            {

                System.out.print("Enter Password: ");

                password = sc.nextLine();

                if (password.matches("^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d).{8,12}$"))

                    break;

                System.out.println("Password must be 8-12 chars with Capital, Small and Number");

            }

            while (true) 

            {

                System.out.print("Confirm Password: ");

                confirmPassword = sc.nextLine();

                if (password.equals(confirmPassword))

                    break;

                System.out.println("Passwords do not match!");

            }

            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);

            String sql = "INSERT INTO users(first_name,last_name,email,mobile,password) VALUES(?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, firstName);

            ps.setString(2, lastName);

            ps.setString(3, email);

            ps.setString(4, mobile);

            ps.setString(5, password);

            int result = ps.executeUpdate();

            if (result > 0)

                System.out.println("Registration Successful!");

            else

                System.out.println("Registration Failed!");

            ps.close();

            con.close();

        } 

        catch (Exception e) 

        {

            e.printStackTrace();

        }

    }

    // SEARCH

    static void searchUser() 

    {

        try 

        {

            System.out.print("Enter First Name: ");

            String name = sc.nextLine();



            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);



            String sql =

                    "SELECT * FROM users WHERE first_name=?";



            PreparedStatement ps =

                    con.prepareStatement(sql);



            ps.setString(1, name);



            ResultSet rs = ps.executeQuery();



            if (rs.next()) {



                System.out.println("User Found");

                System.out.println("ID : " + rs.getInt("id"));

                System.out.println("Name : " + rs.getString("first_name"));

                System.out.println("Email : " + rs.getString("email"));

                System.out.println("Mobile : " + rs.getString("mobile"));



            } else {



                System.out.println("User Not Found");

            }



            rs.close();

            ps.close();

            con.close();



        } 

        catch (Exception e) 

        {

            e.printStackTrace();

        }

    }

    // UPDATE

    static void updateUser() 

    {

        try 

        {

            System.out.print("Enter First Name: ");

            String name = sc.nextLine();

            System.out.print("Enter New Email: ");

            String email = sc.nextLine();

            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);

            String sql = "UPDATE users SET email=? WHERE first_name=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, email);

            ps.setString(2, name);

            int rows = ps.executeUpdate();

            if (rows > 0)

                System.out.println("Updated Successfully");

            else

                System.out.println("User Not Found");

            ps.close();

            con.close();

        } 

        catch (Exception e) 

        {

            e.printStackTrace();

        }

    }



    // DELETE

    static void deleteUser() 

    {

        try 

        {

            System.out.print("Enter First Name: ");

            String name = sc.nextLine();

            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);

            String sql = "DELETE FROM users WHERE first_name=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, name);

            int rows = ps.executeUpdate();

            if (rows > 0)

                System.out.println("User Deleted");

            else

                System.out.println("User Not Found");

            ps.close();

            con.close();

        } 

        catch (Exception e) 

        {

            e.printStackTrace();

        }

    }

    // VIEW ALL

    static void viewUsers() 

    {

        try 

        {

            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM users");

            System.out.println("\n USERS ");

            while (rs.next()) 

            {

                System.out.println(

                        rs.getInt("id") + " | " +

                        rs.getString("first_name") + " | " +

                        rs.getString("last_name") + " | " +

                        rs.getString("email") + " | " +

                        rs.getString("mobile"));

            }

            rs.close();

            st.close();

            con.close();

        } 

        catch (Exception e) 

        {

            e.printStackTrace();

        }

    }

}