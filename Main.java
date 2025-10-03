import java.util.Scanner;
import models.*;
import services.*;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        TicketService ticketService = new TicketService();

        int choice;
        do {
            System.out.println("====================================");
            System.out.println("     SISTEM PENJUALAN TIKET");
            System.out.println("====================================");
            System.out.println("1. Tambah Event");
            System.out.println("2. Tambah Customer");
            System.out.println("3. Beli Tiket");
            System.out.println("4. Lihat Event");
            System.out.println("5. Lihat Customer");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");
            choice = input.nextInt();
            input.nextLine();

            switch(choice) {
                case 1:
                    System.out.print("Nama Event: ");
                    String eName = input.nextLine();
                    System.out.print("Harga Tiket: ");
                    double ePrice = input.nextDouble();
                    ticketService.addEvent(new Event(eName, ePrice));
                    System.out.println("Event berhasil ditambahkan!\n");
                    break;

                case 2:
                    System.out.print("Nama Customer: ");
                    String cName = input.nextLine();
                    System.out.print("Kontak: ");
                    String cContact = input.nextLine();
                    ticketService.addCustomer(new Customer(cName, cContact));
                    System.out.println("Customer berhasil ditambahkan!\n");
                    break;

                case 3:
                    if(ticketService.getEvents().isEmpty() || ticketService.getCustomers().isEmpty()) {
                        System.out.println("Tambah event dan customer dulu!\n");
                        break;
                    }

                    ticketService.listEvents();
                    System.out.print("Pilih Event: ");
                    int eIndex = input.nextInt() - 1;

                    ticketService.listCustomers();
                    System.out.print("Pilih Customer: ");
                    int cIndex = input.nextInt() - 1;

                    System.out.print("Jumlah Tiket: ");
                    int qty = input.nextInt();

                    System.out.println("Pilih Jenis Tiket: 1. Regular | 2. VIP");
                    int tType = input.nextInt();

                    Ticket ticket;
                    if(tType == 1) {
                        ticket = new RegularTicket(ticketService.getCustomers().get(cIndex),
                                                   ticketService.getEvents().get(eIndex), qty);
                    } else {
                        ticket = new VIPTicket(ticketService.getCustomers().get(cIndex),
                                               ticketService.getEvents().get(eIndex), qty);
                    }

                    System.out.println("\n===== STRUK PEMBELIAN =====");
                    System.out.println(ticket);
                    System.out.println("============================");

                    System.out.println("Pilih Metode Pembayaran: 1. Cash | 2. Credit Card");
                    int pType = input.nextInt();

                    PaymentMethod payment;
                    if(pType == 1) {
                        payment = new CashPayment();
                    } else {
                        payment = new CreditCardPayment();
                    }
                    payment.pay(ticket.getTotalPrice());
                    System.out.println("============================\n");
                    break;

                case 4:
                    ticketService.listEvents();
                    System.out.println();
                    break;

                case 5:
                    ticketService.listCustomers();
                    System.out.println();
                    break;

                case 0:
                    System.out.println("Terima kasih, keluar dari sistem...");
                    break;

                default:
                    System.out.println("Pilihan tidak valid!\n");
            }
        } while(choice != 0);

        input.close();
    }
}
