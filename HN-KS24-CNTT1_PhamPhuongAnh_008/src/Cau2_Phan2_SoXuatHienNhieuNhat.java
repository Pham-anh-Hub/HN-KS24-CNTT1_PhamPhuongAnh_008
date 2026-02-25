import java.util.Scanner;

public class Cau2_Phan2_SoXuatHienNhieuNhat {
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

        // Khai báo, khởi tạo các biến đếm
        // Tiến hành duyệt, kiểm tra và đếm
        int count = 0, maxCount = 0;
        int target = numbers[0];
        for (int i = 0; i < size; i++) {
            count = 1;
            for (int j = i+1; j < size; j++) {
                if(numbers[i] == numbers[j]){
                    count++;
                }
            }
            if(count > maxCount){
                maxCount = count;
                target = numbers[i];
            }
        }

        // 5 7 6 3 2 5 8


        // Output
        System.out.println("Số xuất hiện nhiều nhất: " + target);
        System.out.println("Số lần xuất hiện: " + maxCount);

    }
}
