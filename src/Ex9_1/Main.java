package Ex9_1;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final List<Student> students = new ArrayList<>();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("*********************QUẢN LÝ SINH VIÊN********************");
            System.out.println("1. Hiển thị danh sách sinh viên");
            System.out.println("2. Thêm sinh viên");
            System.out.println("3. Cập nhật thông tin sinh viên theo mã sinh viên");
            System.out.println("4. Xóa sinh viên theo mã sinh viên");
            System.out.println("5. Tìm sinh viên theo tên sinh viên");
            System.out.println("6. Thoát");
            System.out.print("Lựa chọn của bạn: ");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    displayStudents();
                    break;
                case "2":
                    addStudents(scanner);
                    break;
                case "3":
                    updateStudent(scanner);
                    break;
                case "4":
                    deleteStudent(scanner);
                    break;
                case "5":
                    searchByName(scanner);
                    break;
                case "6":
                    System.out.println("Tạm biệt!");
                    return;
                default:
                    System.out.println("Lựa chọn không hợp lệ, vui lòng chọn từ 1 đến 6.");
            }
            System.out.println();
        }
    }

    private static void displayStudents() {
        if (students.isEmpty()) {
            System.out.println("Danh sách sinh viên trống.");
            return;
        }
        for (Student s : students) {
            s.displayData();
        }
    }

    private static void addStudents(Scanner scanner) {
        System.out.print("Nhập số lượng sinh viên muốn thêm: ");
        int n = Integer.parseInt(scanner.nextLine().trim());
        for (int i = 1; i <= n; i++) {
            System.out.println("--- Sinh viên thứ " + i + " ---");
            Student s = new Student();
            // Nhập mã và kiểm tra trùng ngay
            while (true) {
                s.inputId(scanner);
                if (findById(s.getStudentId()) == null) {
                    break;
                }
                System.out.println("Mã sinh viên đã tồn tại, vui lòng nhập mã khác.");
            }
            s.inputName(scanner);
            s.inputAge(scanner);
            s.inputMajor(scanner);
            students.add(s);
        }
        System.out.println("Đã thêm " + n + " sinh viên.");
    }

    private static void updateStudent(Scanner scanner) {
        System.out.print("Nhập mã sinh viên cần cập nhật: ");
        Student s = findById(scanner.nextLine().trim());
        if (s == null) {
            System.out.println("Mã sinh viên không tồn tại");
            return;
        }
        System.out.println("Nhập thông tin mới (mã sinh viên giữ nguyên):");
        s.inputName(scanner);
        s.inputAge(scanner);
        s.inputMajor(scanner);
        System.out.println("Cập nhật thành công.");
    }

    private static void deleteStudent(Scanner scanner) {
        System.out.print("Nhập mã sinh viên cần xóa: ");
        Student s = findById(scanner.nextLine().trim());
        if (s == null) {
            System.out.println("Mã sinh viên không tồn tại");
            return;
        }
        students.remove(s);
        System.out.println("Đã xóa sinh viên.");
    }

    private static void searchByName(Scanner scanner) {
        System.out.print("Nhập tên sinh viên cần tìm: ");
        String keyword = scanner.nextLine().trim().toLowerCase();
        int count = 0;
        for (Student s : students) {
            if (s.getStudentName().toLowerCase().contains(keyword)) {
                s.displayData();
                count++;
            }
        }
        System.out.println("Tổng số sinh viên tìm thấy: " + count);
    }

    private static Student findById(String id) {
        for (Student s : students) {
            if (s.getStudentId().equalsIgnoreCase(id)) {
                return s;
            }
        }
        return null;
    }
}
