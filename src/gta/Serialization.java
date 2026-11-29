package gta;

import java.io.*;
import javax.swing.JOptionPane;

public class Serialization {
	static void Serialize(User[] userArray, String fName) {
		try {
			FileOutputStream fos = new FileOutputStream(fName);
			ObjectOutputStream oos = new ObjectOutputStream(fos);
			oos.writeObject(userArray);
			oos.close();
		} catch(FileNotFoundException e) {
			JOptionPane.showMessageDialog(null, "Netika atrasts fails!", 
					"Kļūda", JOptionPane.ERROR_MESSAGE);
		} catch (IOException io) {
			JOptionPane.showMessageDialog(null, "Kļūda serializējot datus!\n"+io, 
					"Kļūda", JOptionPane.ERROR_MESSAGE);
		}
	}
	
	static User[] Deserialize(String fName) {
		User[] userArray = new User[100];
		try {
			FileInputStream fis = new FileInputStream(fName);
			ObjectInputStream ois = new ObjectInputStream(fis);
			userArray = (User[]) ois.readObject();
			ois.close();
		} catch(IOException io) {
			JOptionPane.showMessageDialog(null, "Kļūda nolasot datus!", 
					"Kļūda", JOptionPane.ERROR_MESSAGE);
		} catch(ClassNotFoundException c) {
			JOptionPane.showMessageDialog(null, "Netika atrasta klase!", 
					"Kļūda", JOptionPane.ERROR_MESSAGE);
		}
		
		return userArray;
	}
}
