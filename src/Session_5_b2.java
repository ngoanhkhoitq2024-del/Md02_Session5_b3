import java.util.Scanner;

public class Session_5_b2 {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String regex = "^(?=.*[a-z])(?=.*[A-Z])(?=.*[0-9])(?=.*[@#$!%]).{8,}";
        String password;
        do {
            System.out.print("Nhập mật khẩu: ");
            password = scanner.nextLine();
            if (!password.matches(regex)) {
                System.out.println("Mật khẩu không hợp lệ");
            }
        } while (!password.matches(regex));
        System.out.println("Mật khẩu hợp lệ");
    }
}


/* ?=: nhìn từ vị trí đó trở về sau
   .* : một kí tự bất kì xuất hiện 0 hoặc nhiều lần
   [a-z]: cho đến khi gặp chữ thường
 */