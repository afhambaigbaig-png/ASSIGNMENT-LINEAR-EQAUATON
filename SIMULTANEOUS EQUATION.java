import java.util.Scanner;

   class afham {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of variables: ");
        int n = sc.nextInt();

        double a[][] = new double[n][n+1];

        System.out.println("Enter augmented matrix:");
        for(int i=0;i<n;i++){
            for(int j=0;j<=n;j++){
                a[i][j]=sc.nextDouble();
            }
        }

        // elementray row operation
        for(int i=0;i<n;i++){

            double pivot = a[i][i];

            for(int j=0;j<=n;j++){
                a[i][j] = a[i][j] / pivot;
            }

            for(int k=0;k<n;k++){
                if(k!=i){
                    double factor = a[k][i];
                    for(int j=0;j<=n;j++){
                        a[k][j] = a[k][j] - factor * a[i][j];
                    }
                }
            }
        }

        System.out.println("Solution:");

        for(int i=0;i<n;i++){
            System.out.println("x"+(i+1)+" = "+a[i][n]);
        }

    }
}