import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Laptop laptop = null;

        System.out.println("=== PILIH LAPTOP ===");
        System.out.println("1.Toshiba");
        System.out.println("2.Macbook");
        System.out.print("pilihan:");

        int pilih = input.nextInt();
        input.nextLine();

        switch (pilih) {
            case 1:
                laptop = new Toshiba();
                break;
            case 2:
                laptop = new Macbook();
                break;
        }
        System.out.println("\nLaptop berhasil dipilih");
        System.out.println("ketik ON,OFF,UP,DOWN atau EXIT");

        while (true) {
            System.out.println("\nperintah:");
            String perintah = input.nextLine().trim().toUpperCase();

            switch (perintah) {
                case "ON":
                    laptop.powerOn();
                    break;
                
                case "OFF":
                    laptop.powerOff();
                    break;
                

                case "UP":
                    laptop.volumeUp();
                    break;

                case "DOWN":
                    laptop.volumeDown();
                    break;

                case "EXIT":
                    System.out.println("program selesai!");
                    input.close();
                    return;
                    
                default:
                    System.out.println("perintah tidak dikenal");
                    break;
            }
        }
    }
}
