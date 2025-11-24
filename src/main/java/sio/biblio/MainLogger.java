package sio.biblio;

public class MainLogger {

	public static void main(String[] args) {
		String message = "base de données supprimée";
		Logger logger = Logger.getInstance();
		logger.log(message);

	}

}
