package util;

import entity.BorrowCard;

import java.util.List;

public class ConsoleHelper {
    public static void printMenu() {
        System.out.println("\n=================== LIBRARY MANAGEMENT =================");
        System.out.println("1. Danh sách tất cả phiếu mượn");
        System.out.println("2. Thêm mới phiếu mượn");
        System.out.println("3. Cập nhật thông tin phiếu mượn");
        System.out.println("4. Xoá phiếu mượn");
        System.out.println("5. Tìm kiếm phiếu mượn theo tên độc giả");
        System.out.println("6. Tìm kiếm phiếu mượn theo tên sách");
        System.out.println("7. Thoát");
        System.out.print("Lựa chọn của bạn (1-7): ");
    }

    public static void printList(List<BorrowCard> cards, String title) {
        System.out.println("\n--- " + title + " ---");
        if (cards.isEmpty()) {
            System.out.println("Không có dữ liệu");
        } else {
            cards.forEach(System.out::println);
        }
    }
}
