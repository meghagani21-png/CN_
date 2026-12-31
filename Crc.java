import java.util.*;
public class Crc{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enetr teh message bit");
        String message  = sc.nextLine();
        System.out.println("Enter teh geneerator bit");
        String generator  = sc.nextLine();

        int data[]  = new int[message.length() + generator.length()-1];
        int divisor[] = new int[generator.length()];

        for(int  i = 0; i<message.length(); i++){
            data[i] = Integer.parseInt(message.charAt(i) + "");
        }
          for(int  i = 0; i<generator.length(); i++){
            divisor[i] = Integer.parseInt(generator.charAt(i) + "");
        }

        //calculatoiuon of Crc 

        for(int  i = 0; i<message.length(); i++){
            if(data[i] == 1)
            for(int j  = 0; j<divisor.length; j++){
                data[i+j] ^= divisor[j];
            }
        }

        
        System.out.println("Enetr teh checksum bit");
         message  = sc.nextLine();
        System.out.println("Enter teh geneerator bit");
         generator  = sc.nextLine();

          data  = new int[message.length() + generator.length()-1];
         divisor = new int[generator.length()];

        for(int  i = 0; i<message.length(); i++){
            data[i] = Integer.parseInt(message.charAt(i) + "");
        }
          for(int  i = 0; i<generator.length(); i++){
            divisor[i] = Integer.parseInt(generator.charAt(i) + "");
        }

        //calculatoiuon of Crc 

        for(int  i = 0; i<message.length(); i++){
            if(data[i] == 1)
            for(int j  = 0; j<divisor.length; j++){
                data[i+j] ^= divisor[j];
            }
        }

        boolean valid  = true;
        for(int  i =0; i<data.length; i++){
            if(data[i] == 1){
                valid  = false;
                break;
            }
        }

        if(valid == true){
            System.out.println("Data stream is valid");
        }
        else{
            System.out.println("Data strea is not valid");
        }

    }
}