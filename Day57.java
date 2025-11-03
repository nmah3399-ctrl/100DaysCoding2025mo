import java.util.Scanner;

public class Day57 {

    public static  void main(String[] args) {
        Scanner n = new Scanner(System.in);
        System.out.print("masukkan jumlah siswa: ");
        int siswa = n.nextInt();
        
        for (int i = 1; i <= siswa; i++){
            for (int m = 1; m <= i; m++){
                System.out.print("* ");
            }
          System.out.println();
        }
    }
    
}
