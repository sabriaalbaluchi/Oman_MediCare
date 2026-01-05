import java.util.*;

// Service class to store service information
class Service {
    private String code;
    private String name;
    private double baseFee;

    public Service(String code, String name, double baseFee) {
        this.code = code;
        this.name = name;
        this.baseFee = baseFee;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getBaseFee() {
        return baseFee;
    }

    public String toString() {
        return "code=" + code + " , name=" + name + " , fee=" + baseFee + " omr";
    }
}

public class UtilityClassMenu {

    static void addService(ArrayList<Service> services) {
        Scanner sc = new Scanner(System.in);

        System.out.print("enter service code : ");
        String c = sc.nextLine();

        System.out.print("enter service name : ");
        String n = sc.nextLine();

        System.out.print("enter base fee : ");
        double f = Double.parseDouble(sc.nextLine());

        Service s = new Service(c, n, f);
        services.add(s);

        System.out.println("service added");
    }

    static void displayService(ArrayList<Service> services) {
        Scanner sc = new Scanner(System.in);

        System.out.print("enter code to show : ");
        String c = sc.nextLine();

        boolean found = false;
        for (Service s : services) {
            if (s.getCode().equals(c)) {
                System.out.println("service info below");
                System.out.println(s);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("no service with this code");
        }
    }

    static void removeService(ArrayList<Service> services) {
        Scanner sc = new Scanner(System.in);

        System.out.print("enter code to delete : ");
        String c = sc.nextLine();

        boolean removed = false;
        for (int i = 0; i < services.size(); i++) {
            if (services.get(i).getCode().equals(c)) {
                services.remove(i);
                System.out.println("service removed");
                removed = true;
                break;
            }
        }

        if (!removed) {
            System.out.println("service not found ");
        }
    }

    static void iterateServices(ArrayList<Service> services) {
        if (services.isEmpty()) {
            System.out.println("list empty");
            return;
        }

        System.out.println("all services list");
        int i = 1;
        for (Service s : services) {
            System.out.println(i + " -> " + s);
            i++;
        }
        System.out.println("end of list\n");
    }

    public static void main(String[] args) {

        ArrayList<Service> services = new ArrayList<Service>();

        services.add(new Service("CONS100", "Consultation", 12.00));
        services.add(new Service("LAB210", "Lab Test", 8.50));
        services.add(new Service("IMG330", "X Ray", 25.00));

        Scanner sc = new Scanner(System.in);
        int choice;

        while (true) {
            System.out.println("\nservice menu ");
            System.out.println("1 add service");
            System.out.println("2 show service");
            System.out.println("3 remove service");
            System.out.println("4 show all");
            System.out.println("5 exit");
            System.out.print("choose option : ");

            choice = Integer.parseInt(sc.nextLine());

            if (choice == 1) {
                addService(services);
            } else if (choice == 2) {
                displayService(services);
            } else if (choice == 3) {
                removeService(services);
            } else if (choice == 4) {
                iterateServices(services);
            } else if (choice == 5) {
                System.out.println("program end");
                break;
            } else {
                System.out.println("wrong option");
            }
        }

        sc.close();
    }
}
