import java.util.Scanner;

public class s191{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of rows: ");
        int n = sc.nextInt();
        System.out.print("Enter number of columns: ");
        int m = sc.nextInt();

        int[][] arr = new int[n][m];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++)
            for (int j = 0; j < m; j++)
                arr[i][j] = sc.nextInt();

        int sum = 0;
        for (int i = 0; i < n && i < m; i++) 
            sum += arr[i][i];

        System.out.println("Sum of diagonal elements: " + sum);

        sc.close();
    }
}
