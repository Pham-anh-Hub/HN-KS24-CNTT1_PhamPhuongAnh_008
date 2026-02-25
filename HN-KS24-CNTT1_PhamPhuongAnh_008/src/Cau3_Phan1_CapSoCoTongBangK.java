import java.util.Scanner;

public class Cau3_Phan1_CapSoCoTongBangK {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input đầu vào
        System.out.println("Nhập số lượng phần tử: ");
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

        // Khai báo và gán giá trị cho tổng target
        System.out.println("Nhập tổng cần tìm cặp số: ");
        int K = sc.nextInt();


        // Tiến hành duyệt và kiểm tra kèm output (nếu có)
        for (int i = 0; i < size; i++) {
            for (int j = i+1; j < size; j++) {
                if (numbers[i] + numbers[j] == K){
                    System.out.println("Cặp số tìm được: " + numbers[i] + " và " + numbers[j]);
                    return;
                }
            }
        }

        // output khi không tồn tại
        System.out.println("Không tồn tại cặp nào");
    }
}
