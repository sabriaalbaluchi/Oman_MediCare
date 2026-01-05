import java.io.*;
import java.net.*;
import java.sql.*;

// Thread class for server side
class ServerThread extends Thread {
    private Socket s;

    public ServerThread(Socket s) {
        this.s = s;
    }

    public void run() {
        try {
            System.out.println("Thread start...");

            InputStream is = s.getInputStream();
            BufferedReader br = new BufferedReader(new InputStreamReader(is));

            String idd = br.readLine();
            String vdate = br.readLine();
            String ptype = br.readLine();
            String service = br.readLine();

            System.out.println("data recvd frm client");
            System.out.println("id = " + idd);
            System.out.println("date  = " + vdate);
            System.out.println("type= " + ptype);
            System.out.println("serv code = " + service);

            // Apache Derby database connection
            String url = "jdbc:derby://localhost:1527/oman_medicare";
            String user = "APP";
            String pass = "APP";

            System.out.println("trying DB connect...");
            Class.forName("org.apache.derby.jdbc.ClientDriver");
            Connection con = DriverManager.getConnection(url, user, pass);
            System.out.println("db connected ok");

            String insurancePlan = "";
            String query = "SELECT insurance_plan FROM Patient WHERE id = ?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, Integer.parseInt(idd));

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                insurancePlan = rs.getString("insurance_plan");
                System.out.println("insurance plan found : " + insurancePlan);
            } else {
                System.out.println("no insurance data??");
            }

            double baseCharge = 0;
            String serviceName = "";

            if (service.equals("CONS100")) {
                baseCharge = 12.00;
                serviceName = "Consultation";
            } else if (service.equals("LAB210")) {
                baseCharge = 8.50;
                serviceName = "Lab test";
            } else if (service.equals("IMG330")) {
                baseCharge = 25.00;
                serviceName = "Xray";
            } else if (service.equals("US400")) {
                baseCharge = 35.00;
                serviceName = "Ultra sound";
            } else if (service.equals("MRI700")) {
                baseCharge = 180.00;
                serviceName = "MRI scan";
            }

            System.out.println("service name = " + serviceName);
            System.out.println("base charge = " + baseCharge);

            double discount = 0;
            double perVisitDiscount = 0;

            if (insurancePlan.equals("Premium")) {
                discount = baseCharge * 0.15;
                perVisitDiscount = 5.00;
            } else if (insurancePlan.equals("Standard")) {
                discount = baseCharge * 0.10;
                perVisitDiscount = 8.00;
            } else if (insurancePlan.equals("Basic")) {
                discount = 0;
                perVisitDiscount = 10.00;
            }

            System.out.println("discount = " + discount);
            System.out.println("per visit disc = " + perVisitDiscount);

            double afterDiscount = baseCharge - discount;
            System.out.println("after disc amount = " + afterDiscount);

            double extraCharge = 0;

            if (ptype.equals("Outpatient")) {
                extraCharge = 0;
            } else if (ptype.equals("Inpatient")) {
                extraCharge = afterDiscount * 0.05;
            } else if (ptype.equals("Emergency")) {
                extraCharge = afterDiscount * 0.15;
            }

            System.out.println("extra charge = " + extraCharge);

            double finalBill = afterDiscount + extraCharge - perVisitDiscount;

            if (finalBill < 0) {
                finalBill = 0;
            }

            System.out.println("final bill = " + finalBill);

            String insertQuery = "INSERT INTO PatientBill (patient_id, visit_date, bill_amount) VALUES (?, ?, ?)";
            PreparedStatement ps2 = con.prepareStatement(insertQuery);
            ps2.setInt(1, Integer.parseInt(idd));
            ps2.setString(2, vdate);
            ps2.setDouble(3, finalBill);

            int result = ps2.executeUpdate();
            if (result > 0) {
                System.out.println("bill saved in db");
            } else {
                System.out.println("bill not saved??");
            }

            OutputStream os = s.getOutputStream();
            PrintWriter pw = new PrintWriter(os, true);

            pw.println(serviceName);
            pw.println(baseCharge);
            pw.println(insurancePlan);
            pw.println(discount + perVisitDiscount);
            pw.println(extraCharge);
            pw.println(finalBill);

            System.out.println("sent data to client");
            System.out.println("closing connection...");

            ps.close();
            ps2.close();
            con.close();
            br.close();
            pw.close();
            s.close();

            System.out.println("thread end");

        } catch (Exception e) {
            System.out.println("error occured");
            System.out.println(e.getMessage());
            e.printStackTrace();
        }
    }
}

// Main server class
public class ServerMain {
    public static void main(String[] args) {
        try {
            System.out.println("server start...");
            ServerSocket ss = new ServerSocket(5000);
            System.out.println("port 5000 open");

            while (true) {
                System.out.println("waiting client  ");
                Socket s = ss.accept();
                System.out.println("client connected ");

                ServerThread st = new ServerThread(s);
                st.start();
            }

        } catch (Exception e) {
            System.out.println("server fail");
            System.out.println(e.getMessage());
        }
    }
}