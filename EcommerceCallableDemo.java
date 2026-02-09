import java.sql.*;

public class EcommerceCallableDemo {

    public static void main(String[] args) {

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/forjdbc",
                    "root",
                    "smrushi1810"
            );

            CallableStatement cs1 =
                    con.prepareCall("{call totalOrders(?)}");

            cs1.registerOutParameter(1, Types.INTEGER);
            cs1.execute();

            int totalOrders = cs1.getInt(1);
            System.out.println("Total Orders : " + totalOrders);

            CallableStatement cs2 =
                    con.prepareCall("{call totalCustomers(?)}");

            cs2.registerOutParameter(1, Types.INTEGER);
            cs2.execute();

            int totalCustomers = cs2.getInt(1);
            System.out.println("Total Customers : " + totalCustomers);


            CallableStatement cs3 =
                    con.prepareCall("{call whoOrderedProduct()}");

            ResultSet rs1 = cs3.executeQuery();

            System.out.println("\nCustomer  -  Product");
            System.out.println("---------------------");

            while (rs1.next()) {
                System.out.println(
                        rs1.getString("customer_name") + "  -  " +
                                rs1.getString("product_name")
                );
            }


            CallableStatement cs4 =
                    con.prepareCall("{call whoOrderedProductCount()}");

            ResultSet rs2 = cs4.executeQuery();

            System.out.println("\nCustomer  -  Product  -  Times Ordered");
            System.out.println("---------------------------------------");

            while (rs2.next()) {
                System.out.println(
                        rs2.getString("customer_name") + "  -  " +
                                rs2.getString("product_name") + "  -  " +
                                rs2.getInt("order_count")
                );
            }


            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
