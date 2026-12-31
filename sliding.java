import java.util.*;
public class sliding{
    public static void main(String args[]){
        Scanner sc  = new Scanner(System.in);

        System.out.println("Enetr the total nuber of the  packets");
        int total = sc.nextInt();

        System.out.println("Enter the window size");
        int window = sc.nextInt();

        int sent = 0;
        int ack = 0;

        while(ack<total){
            for(int i = 0; i<window && sent<total; i++){
                System.out.println("sending the packet " + sent++);
            }
                   System.out.println("enter ack: ");
                   ack += sc.nextInt();
                   System.out.println("ACk recevied up to the packet " + (ack -1));

        }
        System.out.println("ALl packets has been sent and acknowledge");
        sc.close();
            }
        }