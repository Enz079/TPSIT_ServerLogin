package socket;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.ArrayList;

public class ClienteHandler extends Thread{
    
    private final Socket socket;
    private BufferedReader in;
    private PrintWriter out;
    private int pinCode;
    private ArrayList<String> zone;

    public ClienteHandler(Socket socket){

        this.socket = socket;
        this.pinCode = 12345;
        this.zone = new ArrayList<>();
    }

    @Override
    public void run() {
        
        zone.add("A");
        zone.add("B");
        zone.add("C");
        zone.add("D");

        try {
            
            this.in = new BufferedReader(new InputStreamReader(this.socket.getInputStream()));
            this.out = new PrintWriter(this.socket.getOutputStream(), true);
        
            this.out.println("WELCOME");

            //Login
            boolean logged = false;
            if (!logged){

                this.out.println("Inserisci il pin: ");
                
                do{
                    
                    String code = in.readLine();

                    try {

                        int pin = Integer.parseInt(code);
                        
                        if (pin == pinCode) {
                            
                            logged = true;
                            this.out.println("Logged in");
                        }
                        else{

                            this.out.println("Wrong passcode");
                        }
                    }
                    catch (Exception e) {
                        
                        this.out.println("Error");
                    }
                }
                while(!logged);
            }
            
            String cmd;
            while ((cmd = in.readLine()) != null) {
                
                String g = "g";
                if (cmd.contentEquals(g)) {

                    String inZone = cmd.substring(3).trim();
                    for (int i = 0; i < zone.size(); i++) {
                        if (inZone == zone.get(i)) {
                            
                            this.out.println("Test " + inZone);
                        }
                    }
                    
                }
            }

        }
        catch (IOException e) {

            e.printStackTrace();
        }
    }
}