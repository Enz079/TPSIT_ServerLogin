package socket;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {

    public static final int port = 3000;

    public static void main(String[] args) throws IOException{

        System.out.println("Server in ascolto sulla porta " + port);

        try(ServerSocket serverSocket = new ServerSocket(port)){
        
                    while (true){
        
                        Socket clientSocket = serverSocket.accept();
                        System.out.println("Nuovo client connesso: " + clientSocket.getInetAddress());
                        new ClienteHandler(clientSocket).start();
                    }
        } 
        catch (IOException e){

            e.printStackTrace();
        }
        
    }
}
