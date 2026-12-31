import java.util.*;
public class Bellmanford{
    public static void main(String args[]){
         Scanner sc = new Scanner(System.in);
         System.out.println("enter the number of the vertices");
         int n = sc.nextInt();
         int a[][] = new int[n][n];
         int d[] = new int[n];

         System.out.println("enter the adjacentry matrux");
         for(int i =0; i<n; i++)
            for(int j = 0; j<n; j++)
                a[i][j] = sc.nextInt();


        System.out.println("Enter teh source vertex");
        int s = sc.nextInt() - 1;
        Arrays.fill(d,999);
        d[s] = 0;


        for(int k =1; k<n; k++)
            for(int i = 0; i<n; i++)
                for(int j = 0; j<n; j++)
                    if(a[i][j] !=0 && d[i] != 999 && d[j] > a[i][j] + d[i])
                        d[j] = a[i][j] + d[i];

        for(int i = 0; i<n; i++)
                for(int j = 0; j<n; j++)
                  if(a[i][j] !=0 && d[i] != 999 && d[j] > a[i][j] + d[i]){
                System.out.println("negative cycle has been detected");
    }

        for(int  i =0 ; i<n; i++)
        System.out.println("Distance from the source" + (s+1) + " to " + (i+1)   + " is "  + d[i]);
        sc.close();

                
    }
}