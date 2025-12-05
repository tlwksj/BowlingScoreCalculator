package bowling;

import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Scanner;



public class Server {

	public static void main(String[] args) throws IOException {
		int serverPort = 3333;
		ServerSocket welcomeSocket = new ServerSocket(serverPort);
		System.out.println("Server on...");
		int series = 0;
		while (true) {
			// establishing connection
			Socket connectionSocket = welcomeSocket.accept();
			System.out.println("Client connected: " + connectionSocket.getInetAddress());
			
			// Things we will need for comms.
			Scanner inFromClient = new Scanner(connectionSocket.getInputStream());
			DataOutputStream outToClient = new DataOutputStream(connectionSocket.getOutputStream());
			Boolean flag = true;
			double games  = 0;
			int gameScore = 0;
			while (flag) {
			// Setting up Game
			Bowling game = new Bowling();
			
			// Running frame by frame
			for (int i = 0 ;  i < 10; i++) {
				String clientString = inFromClient.nextLine();
				int conf = Integer.parseInt(clientString.substring(0, 1));
				if (conf == i) {
					String frame = clientString.substring(1);
					int frameScore = game.frame(frame,i);
					outToClient.write((frameScore + "\n").getBytes("UTF-8"));
					gameScore = frameScore;
				}	
			}
			
			outToClient.write((game + "\n").getBytes("UTF-8"));
			games++;
			series += gameScore;
			String cont = inFromClient.nextLine();
			if(cont.equals("GOODBYE")) {
				outToClient.write(("Series total: "+series+ "\nSeries Average: "+ (series/games)).getBytes("UTF-8"));
				System.out.println("Client Disconnected");
				flag = false;
			}
			else {
				System.out.println("Setting up new game...");
			}
	}
	}
	}
}
