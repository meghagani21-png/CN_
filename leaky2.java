
import java.util.Scanner;

class leaky2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int bucketSize, outputRate, input, sent, bucket = 0;

        System.out.print("Enter bucket size: ");
        bucketSize = sc.nextInt();

        System.out.print("Enter output rate: ");
        outputRate = sc.nextInt();

        System.out.print("Enter number of packets: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            System.out.print("Enter packet size: ");
            input = sc.nextInt();

            if (input <= bucketSize - bucket) {
                bucket += input;
                System.out.println("Packet accepted");
            } else {
                System.out.println("Packet dropped");
            }

            sent = Math.min(bucket, outputRate);
            bucket -= sent;

            System.out.println("Packets sent: " + sent);
            System.out.println("Packets remaining: " + bucket);
        }

        sc.close();
    }
}
