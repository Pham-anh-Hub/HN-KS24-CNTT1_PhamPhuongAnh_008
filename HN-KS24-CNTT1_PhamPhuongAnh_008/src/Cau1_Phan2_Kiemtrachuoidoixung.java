import java.util.Scanner;

public class Cau1_Phan2_Kiemtrachuoidoixung {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input đầu vào
        System.out.println("Nhập chuỗi cần xử lý: ");
        String input = sc.nextLine();

        // Kiểm tra chuỗi rỗng
        if(input.isEmpty()){
            System.out.println("Lỗi: Không nhập nội dung");
            return;
        }

        // Khai báo chỉ số và biến cờ
        int k = input.length() - 1;
        boolean isPalindorm = false;
        for (int i = 0; i < input.length() / 2; i++) {
            if(input.charAt(i) == input.charAt(k--)){
                isPalindorm = true;
            }else {
                isPalindorm = false;
                break;
            }
        }

        // Output
        if(isPalindorm){
            System.out.println("Chuỗi đối xứng");
        }else{
            System.out.println("Chuỗi không đối xứng");
        }

    }
}
