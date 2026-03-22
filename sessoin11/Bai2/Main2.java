package Sessoin11.Bai2;

import Sessoin11.Bai2.dao.PharmacyDAO;

import java.util.Scanner;

public class Main2 {

    public static void main(String[] args) {

        PharmacyDAO dao = new PharmacyDAO();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Xem danh sách thuốc");
            System.out.println("2. Thêm thuốc");
            System.out.println("3. Cập nhật tồn kho");
            System.out.println("4. Xóa thuốc");
            System.out.println("0. Thoát");
            System.out.print("Chọn: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    dao.getAllMedicines();
                    break;

                case 2:
                    System.out.print("Tên thuốc: ");
                    String name = sc.nextLine();
                    System.out.print("Số lượng: ");
                    int stock = sc.nextInt();
                    dao.addMedicine(name, stock);
                    break;

                case 3:
                    System.out.print("Tên thuốc: ");
                    name = sc.nextLine();
                    System.out.print("Số lượng mới: ");
                    stock = sc.nextInt();
                    dao.updateStock(name, stock);
                    break;

                case 4:
                    System.out.print("Tên thuốc: ");
                    name = sc.nextLine();
                    dao.deleteMedicine(name);
                    break;

                case 0:
                    System.out.println("Thoát...");
                    return;

                default:
                    System.out.println("Sai lựa chọn!");
            }
        }
    }
}
