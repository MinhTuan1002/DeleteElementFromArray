import java.util.Scanner;

public class DeleteElementFromArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = {10, 4, 6, 7, 8, 6, 0, 0, 0, 0};
        int n = arr.length;
        System.out.print("value:     ");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.print("\nindex:     ");
        for (int i = 0; i < n; i++) {
            System.out.print(i + " ");
        }
        System.out.print("\n\nNhập phần tử cần xoá X: ");
        int X = sc.nextInt();
        int index_del = -1;
        for (int i = 0; i < n; i++) {
            if (arr[i] == X) {
                index_del = i;
                break;
            }
        }
        if (index_del == -1) {
            System.out.println("Phần tử " + X + " không có trong mảng.");
        } else {
            for (int i = index_del; i < n - 1; i++) {
                arr[i] = arr[i + 1];
            }
            arr[n - 1] = 0;
            System.out.print("new value: ");
            for (int i = 0; i < n; i++) {
                System.out.print(arr[i] + " ");
            }
        }
        sc.close();
    }
}

