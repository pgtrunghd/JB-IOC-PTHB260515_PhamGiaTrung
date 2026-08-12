package presentation;

import business.BorrowCardService;
import entity.BorrowCard;
import util.ConsoleHelper;
import util.InputValidator;

import java.time.LocalDateTime;
import java.util.List;

public class Main {
    private static final BorrowCardService service = new BorrowCardService();

    public static void main(String[] args) {
        int choice;
        do {
            ConsoleHelper.printMenu();
            choice = InputValidator.inputInt("");

            switch (choice) {
                case 1:
                    displayAll();
                    break;
                case 2:
                    addNew();
                    break;
                case 3:
                    update();
                    break;
                case 4:
                    delete();
                    break;
                case 5:
                    searchByBorrower();
                    break;
                case 6:
                    searchByBookTitle();
                    break;
                case 7:
                    System.out.println("Đang thoát chương trình. Tạm biệt!");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ, vui lòng chọn từ 1 đến 7!");
            }
        } while (choice != 7);
    }

    private static void displayAll() {
        List<BorrowCard> list = service.getAllCard();
        ConsoleHelper.printList(list, "DANH SÁCH PHIẾU MƯỢN");
    }

    private static void addNew() {
        System.out.println("\n--- THÊM MỚI PHIẾU MƯỢN ---");
        String title = InputValidator.inputBookTitle();
        String name = InputValidator.inputBorrowName();
        LocalDateTime borrowDate = InputValidator.inputDateTime("Nhập ngày mượn (HH:mm dd-MM-yyyy): ");
        LocalDateTime deadline = InputValidator.inputDeadline(borrowDate);
        int quantity = InputValidator.inputQuantity();
        String status = InputValidator.inputStatus();

        BorrowCard card = new BorrowCard(title, name, borrowDate, deadline, quantity, status);
        if (service.addCard(card)) {
            System.out.println("Thêm mới phiếu mượn thành công!");
        } else {
            System.out.println("Thêm mới thất bại.");
        }
    }

    private static void update() {
        System.out.println("\n--- CẬP NHẬT PHIẾU MƯỢN ---");
        int cardId = InputValidator.inputInt("Nhập mã phiếu mượn cần sửa: ");

        if (!service.existById(cardId)) {
            System.out.println("Mã phiếu mượn không tồn tại!");
            return;
        }

        System.out.println("Nhập thông tin mới: ");
        String title = InputValidator.inputBookTitle();
        String name = InputValidator.inputBorrowName();
        LocalDateTime borrowDate = InputValidator.inputDateTime("Nhập ngày mượn mới (HH:mm dd-MM-yyyy): ");
        LocalDateTime deadline = InputValidator.inputDeadline(borrowDate);
        int quantity = InputValidator.inputQuantity();
        String status = InputValidator.inputStatus();

        BorrowCard card = new BorrowCard(cardId, title, name, borrowDate, deadline, quantity, status);
        if (service.updateCard(card)) {
            System.out.println("Cập nhật thành công!");
        } else {
            System.out.println("Cập nhật thất bại.");
        }
    }

    private static void delete() {
        System.out.println("\n--- XOÁ PHIẾU MƯỢN ---");
        int cardId = InputValidator.inputInt("Nhập mã phiếu mượn cần xoá: ");

        if (!service.existById(cardId)) {
            System.out.println("Mã phiếu mượn không tồn tại!");
            return;
        }

        String confirm = InputValidator.inputString("Bạn có chắc chắn xoá không? (Y/N)");
        if (confirm.equalsIgnoreCase("Y")) {
            if (service.deleteCard(cardId)) {
                System.out.println("Xoá thành công!");
            } else {
                System.out.println("Xoá thất bại.");
            }
        } else {
            System.out.println("Huỷ thao tác xoá");
        }
    }

    private static void searchByBorrower() {
        System.out.println("\n--- TÌM KIẾM THEO TÊN ĐỘC GIẢ ---");
        String name = InputValidator.inputString("Nhập tên độc giả cần tìm: ");
        List<BorrowCard> list = service.searchByBorrower(name);
        ConsoleHelper.printList(list, "KẾT QUẢ TÌM KIẾM THEO ĐỘC GIẢ: " + name);
    }

    private static void searchByBookTitle() {
        System.out.println("\n--- TÌM KIẾM THEO TÊN SÁCH ---");
        String title = InputValidator.inputString("Nhập tên sách cần tìm: ");
        List<BorrowCard> list = service.searchByBorrower(title);
        ConsoleHelper.printList(list, "KẾT QUẢ TÌM KIẾM THEO SÁCH: " + title);
    }
}
