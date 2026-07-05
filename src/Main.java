import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String hoTen = "", email = "", soDienThoai = "", matKhau = "";
        int luaChon;

        do {
            System.out.println("****************** QUẢN LÝ NGƯỜI DÙNG ******************");
            System.out.println("1. Nhập thông tin người dùng");
            System.out.println("2. Chuẩn hóa họ tên");
            System.out.println("3. Kiểm tra email hợp lệ");
            System.out.println("4. Kiểm tra số điện thoại hợp lệ");
            System.out.println("5. Kiểm tra mật khẩu hợp lệ");
            System.out.println("6. Thoát");
            System.out.print("Lựa chọn của bạn: ");
            luaChon = Integer.parseInt(scanner.nextLine().trim());

            switch (luaChon) {
                case 1:
                    System.out.print("Nhập họ và tên: ");
                    hoTen = scanner.nextLine();
                    System.out.print("Nhập email: ");
                    email = scanner.nextLine();
                    System.out.print("Nhập số điện thoại: ");
                    soDienThoai = scanner.nextLine();
                    System.out.print("Nhập mật khẩu: ");
                    matKhau = scanner.nextLine();
                    break;

                case 2:
                    if (hoTen.isEmpty()) {
                        System.out.println("Chưa nhập họ tên.");
                    } else {
                        String[] words = hoTen.trim().split("\\s+");
                        StringBuilder sb = new StringBuilder();
                        for (String w : words) {
                            if (w.isEmpty()) continue;
                            String lower = w.toLowerCase();
                            sb.append(Character.toUpperCase(lower.charAt(0)));
                            sb.append(lower.substring(1));
                            sb.append(" ");
                        }
                        String result = sb.toString().trim();
                        System.out.println("Họ tên sau khi chuẩn hóa: " + result);
                    }
                    break;

                case 3:
                    if (email.isEmpty()) {
                        System.out.println("Chưa nhập email.");
                    } else {
                        String emailRegex = "^[a-zA-Z0-9._-]+@[a-zA-Z0-9-]+\\.[a-zA-Z]{2,}$";
                        if (email.matches(emailRegex)) {
                            System.out.println("Email hợp lệ");
                        } else {
                            System.out.println("Email không hợp lệ");
                        }
                    }
                    break;

                case 4:
                    if (soDienThoai.isEmpty()) {
                        System.out.println("Chưa nhập số điện thoại.");
                    } else {
                        String phoneRegex = "^(0|\\+84)(3|5|7|8|9)[0-9]{8}$";
                        if (soDienThoai.matches(phoneRegex)) {
                            System.out.println("Số điện thoại hợp lệ");
                        } else {
                            System.out.println("Số điện thoại không hợp lệ");
                        }
                    }
                    break;

                case 5:
                    if (matKhau.isEmpty()) {
                        System.out.println("Chưa nhập mật khẩu.");
                    } else {
                        String passwordRegex = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@#$!%^&*()_+\\-=\\[\\]{};':\"\\\\|,.<>/?]).{8,}$";
                        if (matKhau.matches(passwordRegex)) {
                            System.out.println("Mật khẩu hợp lệ");
                        } else {
                            System.out.println("Mật khẩu không hợp lệ");
                        }
                    }
                    break;

                case 6:
                    System.out.println("Thoát chương trình.");
                    break;

                default:
                    System.out.println("Lựa chọn không hợp lệ, vui lòng chọn lại.");
            }

        } while (luaChon != 6);

        scanner.close();
    }
}