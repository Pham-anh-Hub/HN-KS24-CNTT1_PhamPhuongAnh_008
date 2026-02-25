import java.util.Scanner;

public class Cau1_Phan1_Demkytu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input đầu vào
        System.out.print("Nhập vào chuỗi cần thực thi: ");
        String input = sc.nextLine();

        // Kiểm tra độ dài hợp lệ
        if (input.isEmpty()){
            System.out.println("Lỗi: Không nhập nội dung");
            return;
        }

        // Khai báo biến đếm
        int alphabetCount = 0;
        int numberCount = 0;
        int otherCount = 0;

        // Tiến hành duyệt, kiểm tra và đếm
        for (int i = 0; i < input.length(); i++) {
            if(Character.isAlphabetic(input.charAt(i))){
                alphabetCount++;
            } else if (Character.isDigit(input.charAt(i))) {
                numberCount++;
            }else{
                if(!Character.isSpaceChar(input.charAt(i))){
                    otherCount++;
                }
            }
        }

        // Output
        System.out.println("Số chữ cái: " + alphabetCount);
        System.out.println("Số chứ số: " + numberCount);
        System.out.println("Số ký tự đặc biệt: " + otherCount);
    }
}
