package Ex9_1;

import java.util.Scanner;

public class Student {
    private String studentId;
    private String studentName;
    private int age;
    private String major;

    public Student() {
    }

    public Student(String studentId, String studentName, int age, String major) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.age = age;
        this.major = major;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }
    public void inputData(Scanner scanner){
        inputId(scanner);
        inputName(scanner);
        inputAge(scanner);
        inputMajor(scanner);
    }
    public  void inputId(Scanner scanner){
        System.out.println("Nhap ma sinh vien: ");
        this.studentId = scanner.nextLine();
    }
    public  void inputName(Scanner scanner){
        System.out.println("Nhap ten sinh vien: ");
        this.studentName = scanner.nextLine();
    }
    public void inputAge(Scanner scanner) {
        while (true) {
            System.out.print("Nhập tuổi: ");
            int age = Integer.parseInt(scanner.nextLine().trim());
            if (age > 0) {
                this.age = age;
                return;
            }
            System.out.println("Tuổi phải lớn hơn 0.");
        }
    }
    public void inputMajor(Scanner scanner){
        System.out.println("Nhap chuyen nghanh: ");
        this.major = scanner.nextLine();
    }
    public void displayData() {
        System.out.printf("Mã SV: %-10s | Tên: %-25s | Tuổi: %-3d | Chuyên ngành: %s%n",
                studentId, studentName, age, major);
    }
}
