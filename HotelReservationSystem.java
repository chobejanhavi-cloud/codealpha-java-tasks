import java.util.*;
import java.io.*;

class Room {
    int roomNo;
    String type;
    double price;
    boolean available;

    Room(int roomNo, String type, double price) {
        this.roomNo = roomNo;
        this.type = type;
        this.price = price;
        this.available = true;
    }
}

class Reservation {
    String customerName;
    int roomNo;
    String roomType;
    String reservationCode;

    Reservation(String customerName, int roomNo, String roomType) {
        this.customerName = customerName;
        this.roomNo = roomNo;
        this.roomType = roomType;
        this.reservationCode = "RES" + new Random().nextInt(10000);
    }

    public String toString() {
        return "Reservation Code: " + reservationCode +
                "\nCustomer: " + customerName +
                "\nRoom No: " + roomNo +
                "\nRoom Type: " + roomType;
    }
}

public class HotelReservationSystem {

    static ArrayList<Room> rooms = new ArrayList<>();
    static ArrayList<Reservation> bookings = new ArrayList<>();

    static void saveFile() {
        try {
            FileWriter fw = new FileWriter("booking.txt");

            for(Reservation r : bookings) {
                fw.write(r.toString() + "\n\n");
            }

            fw.close();
        }
        catch(Exception e) {
            System.out.println(e);
        }
    }

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        rooms.add(new Room(101,"Standard",2000));
        rooms.add(new Room(102,"Deluxe",3000));
        rooms.add(new Room(103,"Suite",5000));

        while(true) {

            System.out.println("\n1. Search Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Cancel Reservation");
            System.out.println("4. Exit");

            System.out.print("Enter choice: ");
            int ch = sc.nextInt();

            if(ch==1) {

                for(Room r: rooms) {
                    if(r.available)
                        System.out.println(r.roomNo+" "+r.type+" Rs."+r.price);
                }

            }

            else if(ch==2) {

                sc.nextLine();

                System.out.print("Enter name: ");
                String name=sc.nextLine();

                System.out.print("Enter room number: ");
                int no=sc.nextInt();

                for(Room r: rooms) {

                    if(r.roomNo==no && r.available) {

                        r.available=false;

                        Reservation res =
                        new Reservation(name,r.roomNo,r.type);

                        bookings.add(res);

                        saveFile();

                        System.out.println("\nBooking Successful");
                        System.out.println(res);

                    }
                }
            }

            else if(ch==3) {

                System.out.print("Enter room number to cancel: ");
                int no=sc.nextInt();

                for(Room r:rooms) {

                    if(r.roomNo==no) {
                        r.available=true;
                        System.out.println("Reservation Cancelled");
                    }
                }
            }

            else {
                break;
            }
        }
    }
}