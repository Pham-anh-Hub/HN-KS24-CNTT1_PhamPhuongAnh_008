import java.util.Scanner;

public class Cau2_Phan1_Kiemtramangdoixung {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input đầu vào
        System.out.println("Nhập số lượng phần tử mảng: ");
        int size = sc.nextInt();

        // Kiểm tra điều kiện số lượng phần tử
        if(size <= 0 || size >= 100){
            System.out.println("Số lượng phần tử không hợp lệ");
            return;
        }

        // Khởi tạo và gán giá trị mảng
        int[] numbers = new int[size];
        for (int i = 0; i < size; i++) {
            numbers[i] = sc.nextInt();
        }

        // Triển khai
        int k = size - 1;
        boolean isPalindArr = false;
        for (int i = 0; i < size / 2; i++) {
            if(numbers[i] == numbers[k--]){
                isPalindArr = true;
            }else{
                isPalindArr = false;
            }
        }

        // Output
        if (isPalindArr){
            System.out.println("Mảng đối xứng");
        }else{
            System.out.println("Mảng không đối xứng");
        }


    }
}
