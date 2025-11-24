package sio.biblio;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.Date;


public class Logger {
	private FileWriter fileWriter;
	private PrintWriter printWriter;

	static private Logger uniqueinstance;
	 
	public static Logger getInstance() {
		if (uniqueinstance == null) {
			uniqueinstance = new Logger();
			return uniqueinstance;
		} else {
			return uniqueinstance;
		}
	}
	
	public void log(String message) {
		try {
			 fileWriter = new FileWriter("myapp.log", true);
			 printWriter = new PrintWriter(fileWriter);
		} catch (IOException e) {
			 System.err.println("Error initializing logger: " + e.getMessage());
		}
		
		String timestamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date().getTime());
		
		printWriter.println(timestamp + "-" + message);
		printWriter.flush();
		System.out.println("message enregistré dans le fichier myapp.log");
	} 
}

