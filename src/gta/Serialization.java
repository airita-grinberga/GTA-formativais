package gta;

import java.io.*;
import java.util.ArrayList;

import javax.swing.JOptionPane;

public class Serialization {
	static void Serialize(ArrayList<User> userList, String fName) {
		try {
			FileOutputStream fos = new FileOutputStream(fName);
			ObjectOutputStream oos = new ObjectOutputStream(fos);
			oos.writeObject(userList);
			oos.close();
		} catch(FileNotFoundException e) {
			JOptionPane.showMessageDialog(null, "Netika atrasts fails!", 
					"Kļūda", JOptionPane.ERROR_MESSAGE);
		} catch (IOException io) {
			JOptionPane.showMessageDialog(null, "Kļūda serializējot datus!\n"+io, 
					"Kļūda", JOptionPane.ERROR_MESSAGE);
		}
	}
	
	@SuppressWarnings("unchecked")
	static ArrayList<User> Deserialize(String fName) {
		ArrayList<User> userList = new ArrayList<User>();
		try {
			FileInputStream fis = new FileInputStream(fName);
			ObjectInputStream ois = new ObjectInputStream(fis);
			userList = (ArrayList<User>) ois.readObject();
			ois.close();
		} catch(IOException io) {
			JOptionPane.showMessageDialog(null, "Kļūda nolasot datus!", 
					"Kļūda", JOptionPane.ERROR_MESSAGE);
		} catch(ClassNotFoundException c) {
			JOptionPane.showMessageDialog(null, "Netika atrasta klase!", 
					"Kļūda", JOptionPane.ERROR_MESSAGE);
		}
		
		return userList;
	}
}