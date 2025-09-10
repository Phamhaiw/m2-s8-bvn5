package bvn;

import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        CategoryManagement categoryManagement = new CategoryManagement();
        int choice;

        do {
            System.out.println("\n--- QUẢN LÝ DANH MỤC ---");
            System.out.println("1. Thêm mới danh mục");
            System.out.println("2. Hiển thị danh sách danh mục");
            System.out.println("3. Cập nhật danh mục");
            System.out.println("4. Xóa danh mục");
            System.out.println("5. Thoát");
            System.out.print("Vui lòng chọn chức năng: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("\n--- THÊM DANH MỤC MỚI ---");
                    System.out.print("Nhập tên danh mục: ");
                    String name = scanner.nextLine();
                    System.out.print("Nhập mô tả: ");
                    String description = scanner.nextLine();
                    Category newCategory = new Category(0, name, description);
                    categoryManagement.addCategory(newCategory);
                    break;
                case 2:
                    System.out.println("\n--- DANH SÁCH DANH MỤC ---");
                    Category[] allCategories = categoryManagement.findAll();
                    if (allCategories.length == 0) {
                        System.out.println("Danh sách danh mục trống.");
                    } else {
                        for (Category c : allCategories) {
                            System.out.println("ID: " + c.getId() + ", Tên: " + c.getName() + ", Mô tả: " + c.getDescription());
                        }
                    }
                    break;
                case 3:
                    System.out.println("\n--- CẬP NHẬT DANH MỤC ---");
                    System.out.print("Nhập ID danh mục cần cập nhật: ");
                    int updateId = scanner.nextInt();
                    scanner.nextLine();
                    Category categoryToUpdate = categoryManagement.findById(updateId, updateId);
                    if (categoryToUpdate != null) {
                        System.out.println("Tìm thấy danh mục: ID " + categoryToUpdate.getId() + ", Tên " + categoryToUpdate.getName());
                        System.out.print("Nhập tên mới: ");
                        String newName = scanner.nextLine();
                        System.out.print("Nhập mô tả mới: ");
                        String newDescription = scanner.nextLine();
                        categoryToUpdate.setName(newName);
                        categoryToUpdate.setDescription(newDescription);
                        categoryManagement.updateCategory(categoryToUpdate);
                    } else {
                        System.out.println("Không tìm thấy danh mục có ID: " + updateId);
                    }
                    break;
                case 4:
                    System.out.println("\n--- XÓA DANH MỤC ---");
                    System.out.print("Nhập ID danh mục cần xóa: ");
                    int deleteId = scanner.nextInt();
                    scanner.nextLine();
                    categoryManagement.deleteById(deleteId);
                    break;
                case 5:
                    System.out.println("Thoát chương trình. Tạm biệt!");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ. Vui lòng chọn lại.");
            }
        } while (true);
    }
}



