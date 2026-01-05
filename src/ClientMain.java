import java.io.*;
import java.net.*;
import java.util.Scanner;

// thread class for client side work
class ClientThread extends Thread {

    String idd;
    String vdate;
    String ptype;
    String service;

    // constructor to store values
    public ClientThread(String a, String b, String c, String d) {
        idd = a;
        vdate = b;
        ptype = c;
        service = d;
    }

    // run method of thread
    public void run() {

        try {

            // connecting to server
            Socket s = new Socket("localhost", 5000);
            System.out.println("connected to server now");

            // sending data
            PrintWriter pw = new PrintWriter(s.getOutputStream(), true);

            pw.println(idd);
            pw.println(vdate);
            pw.println(ptype);
            pw.println(service);

            System.out.println("data send to server");

            // reading response
            BufferedReader br =
                    new BufferedReader(new InputStreamReader(s.getInputStream()));

            String serviceName = br.readLine();
            String baseCharge = br.readLine();
            String insurancePlan = br.readLine();
            String discountVal = br.readLine();
            String extraCharge = br.readLine();
            String finalBill = br.readLine();

            // printing bill info
            System.out.println();
            System.out.println("bill info");
            System.out.println("patient id " + idd);
            System.out.println("visit date " + vdate);
            System.out.println("patient type " + ptype);
            System.out.println("service " + serviceName);
            System.out.println("base charge " + baseCharge);
            System.out.println("insurance " + insurancePlan);
            System.out.println("discount " + discountVal);
            System.out.println("extra charge " + extraCharge);
            System.out.println("final bill " + finalBill);

            // closing stuff
            br.close();
            pw.close();
            s.close();

        } catch (Exception e) {
            System.out.println("some error occured");
            System.out.println(e.getMessage());
        }
    }
}

// main client class
public class ClientMain {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("client program start");

        // patient id input
        System.out.print("enter patient id ");
        String idd = sc.nextLine();

        if (idd.length() == 0) {
            System.out.println("id empty");
            return;
        }

        // visit date
        System.out.print("enter visit date ");
        String vdate = sc.nextLine();

        if (vdate.length() == 0) {
            System.out.println("date empty");
            return;
        }

        // patient type
        System.out.print("enter patient type ");
        String ptype = sc.nextLine();

        if (!ptype.equals("Outpatient")
                && !ptype.equals("Inpatient")
                && !ptype.equals("Emergency")) {

            System.out.println("type not correct");
            return;
        }

        // service code
        System.out.print("enter service code ");
        String service = sc.nextLine();

        if (service.length() == 0) {
            System.out.println("service empty");
            return;
        }

        // create thread and start
        ClientThread ct =
                new ClientThread(idd, vdate, ptype, service);

        ct.start();

        try {
            ct.join(); // waiting for thread
        } catch (InterruptedException e) {
            System.out.println("thread problem");
        }

        sc.close();
    }
}
