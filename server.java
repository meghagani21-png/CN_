import java.net.*;
import java.io.*;
public class server {
public static void main(String args[]){
    try{

        ServerSocket ss = new ServerSocket(5001);
        System.out.print("waiting of teh client");
        Socket s = ss.accept();

        System.out.println("clien connected");

        DataInputStream dis = new DataInputStream(s.getInputStream());
        DataOutputStream dos  = new DataOutputStream(s.getOutputStream());
        String name  = dis.readUTF();
        File f = new File(name);

        if(f.exists() && f.isFile()){
            dos.writeUTF("FOUND");
            dos.writeLong(f.length());

            FileInputStream fis  = new FileInputStream(f);
            byte b[] = new byte[4096];
            int n ;

            while((n = fis.read(b)) != -1)
                dos.write(b,0,n);

            fis.close();
            dos.flush();
            System.out.println("File sent");
        }else{
            dos.writeUTF("NOT_FOUND");
            System.out.println("file is not found");
        }

        dis.close();
        dos.close();
        ss.close();
        s.close();


    }

    catch(Exception e){
        System.out.println(e);
    }
}
}