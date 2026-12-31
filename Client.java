import java.util.*;
import java.net.*;
import java.io.*;
public class Client {
public static void main(String args[]){
    try{

        Socket s = new Socket("localhost", 5001);
        DataInputStream dis = new DataInputStream(s.getInputStream());
        DataOutputStream dos  = new DataOutputStream(s.getOutputStream());

        


        BufferedReader br  = new BufferedReader(new InputStreamReader(System.in));


        System.out.println("Enetr the file name");

        dos.writeUTF(br.readLine());

        String response = dis.readUTF();

        if(response.equals("FOUND")){
            long size  = dis.readLong();
            byte b[] = new byte[4096];
            while(size > 0){
                int n  = dis.read(b,0,(int)Math.min(b.length,size));
                if(n == -1) break;
                System.out.write(b,0,n);
                size -= n;

            }
            System.out.println("\nfile received");
        }else{
            System.out.println("File not found");
        }
        dis.close();
        dos.close();
        s.close();
    }

    catch (Exception e){
        System.out.println(e);
    }
    
}
}