package util;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class InputValidator {
    private static final Scanner scanner = new Scanner(System.in);
    public static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("HH:mm dd-MM-yyyy");

    public static String inputBookTitle() {
        while (true) {
            System.out.print("Nhập tên sách (tối đa 150 ký tự, không để trống): ");
            String title = scanner.nextLine().trim();
            if (title.isEmpty()) {
                System.out.println("Lỗi: Tên sách không được để trống!");
            } else if (title.length() > 150) {
                System.out.println("Lỗi: Tên sách không được vượt quá 150 ký tự!");
            } else {
                return title;
            }
        }
    }

    public static String inputBorrowName() {
        while (true) {
            System.out.print("Nhập tên độc giả (tối đa 100 ký tự, không để trống): ");
            String name = scanner.nextLine().trim();
            if (name.isEmpty()) {
                System.out.println("Lỗi: Tên độc giả không được để trống!");
            } else if (name.length() > 150) {
                System.out.println("Lỗi: Tên độc giả không được vượt quá 100 ký tự!");
            } else {
                return name;
            }
        }
    }

    public static LocalDateTime inputDateTime(String message) {
        while (true) {
            System.out.print(message);
            String input = scanner.nextLine().trim();
            try {
                return LocalDateTime.parse(input, DATE_FORMATTER);
            } catch (DateTimeParseException e) {
                System.out.println("Lỗi: Định dạng ngày giờ phải là HH:mm dd-MM-yyyy (Ví dụ: 14:30 12-08-2026");
            }
        }
    }

    public static LocalDateTime inputDeadline(LocalDateTime borrowDate) {
        while (true) {
            LocalDateTime deadline = inputDateTime("Nhập hạn trả sách (HH:mm dd-MM-yyyy): ");
            if (deadline.isAfter(borrowDate)) {
                return deadline;
            }
            System.out.println("Lỗi: Hạn trả sách phải sau thời gian mượn sách!");
        }
    }

    public static int inputQuantity() {
        while (true) {
            System.out.print("Nhập số lượng mượn (> 0): ");
            try {
                int quantity = Integer.parseInt(scanner.nextLine().trim());
                if (quantity > 0) {
                    return quantity;
                }
                System.out.println("Lỗi: Số lượng mượn phải lớn hơn 0!");
            } catch (NumberFormatException e) {
                System.out.println("Lỗi: Vui lòng nhập số nguyên hợp lệ!");
            }
        }
    }

    public static String inputStatus() {
        while (true) {
            System.out.println("Nhập trạng thái (1: Borrowing, 2: Returned, 3: Overdue): ");
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                case "Borrowing":
                    return "Borrowing";
                case "2":
                case "Returned":
                    return "Returned";
                case "3":
                case "Overdue":
                    return "Overdue";
                default:
                    System.out.println("Lỗi: Trạng thái chỉ được chọn 1 (Borrowing), 2 (Returned) hoặc 3 (Overdue)!");

            }
        }
    }

    public static int inputInt(String input) {
        while (true) {
            System.out.print(input);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Lỗi: Vui lòng nhập vào một số nguyên!");
            }
        }
    }

    public static String inputString(String input) {
        System.out.println(input);
        return scanner.nextLine().trim();
    }
}
