package gta;

import java.awt.*;
import java.io.File;
import java.util.ArrayList;
import javax.swing.*;

public class GrandTheftAutoV {
	
	static String LogIn() {
		boolean cancelled = false;
		String p1, uname;
		// Lauks lietotājvārda un paroles ievadei
		JPanel panel = new JPanel(new BorderLayout(5, 5));
	    JPanel label = new JPanel(new GridLayout(0, 1, 2, 2));
	    label.add(new JLabel("Lietotājvārds:", SwingConstants.RIGHT));
	    label.add(new JLabel("Parole:", SwingConstants.RIGHT));
	    panel.add(label, BorderLayout.WEST);

	    JPanel controls = new JPanel(new GridLayout(0, 1, 2, 2));
	    JTextField username = new JTextField();
	    controls.add(username);
	    JPasswordField password = new JPasswordField();
	    controls.add(password);
	    panel.add(controls, BorderLayout.CENTER);

		int result = JOptionPane.showConfirmDialog(null, panel, "Pieslēgšanās",
				JOptionPane.OK_CANCEL_OPTION);

			if(result != JOptionPane.OK_OPTION) {
				cancelled = true;
			}
	    
		if(cancelled == false) {
			p1 = new String(password.getPassword());
	    	uname = new String(username.getText());
	    	String s = p1+"#"+uname;
	    
	    	return s;
		} else
			return "-1";
	}

	public static void main(String[] args) {
		String fName = "users.ser";
		String p1 = "", p2, uname = "";
		boolean f = false;
		int user, id=0;
		ArrayList<User> userList = new ArrayList<User>();
		User person = null;
		File file = new File(fName);
		
		// Lietotāju datu deserializācija, ja "users.ser" nav tukšs
		if(file.length() != 0) 
			userList = Serialization.Deserialize(fName);
		
		if(userList.size() != 0)
			id = userList.get(userList.size()-1).getId()+1;
		
		// Sākuma skats, kurā var izvēlēties pieslēgties, reģistrēties vai atvērt admin paneli
		do {
			Object[] users = {"Pieslēgties", "Reģistrēties", "Admin", "Apturēt"};
			user = JOptionPane.showOptionDialog(null, "Laipni lūgti GTA V!", 
							"GTA V", JOptionPane.DEFAULT_OPTION, 
							JOptionPane.QUESTION_MESSAGE, null, users, users[0]);
			if (user == -1 || user == 3)
				break;
					
			switch(user) {
			case 0 :
				// Lietotājs pieslēdzas sistēmai ar savu username un paroli
				boolean cancelled = false;
				do {
					f = false;
					String s = LogIn();
					if (!s.equals("-1")) {
						p1 = s.substring(0, s.indexOf("#"));
						uname = s.substring(s.indexOf("#")+1, s.length());
							    
						for(int i=0; i<userList.size(); i++) 
							if(userList.get(i).getUsername().equals(uname) && userList.get(i).getPassword().equals(p1)) {
								person = userList.get(i);
								f = true;
							}
						if(f == false) 
							JOptionPane.showMessageDialog(null, "Lietotājvārds un/vai parole nepareizi!", 
									"Brīdinājums", JOptionPane.WARNING_MESSAGE);
					} else {
						cancelled = true;
						break;
					}
						
						    
				} while(f == false);
				
				if(cancelled == false)
					GameActions.open(person, userList, fName);
				break;
			case 1 :
				// Lietotājs reģistrē jaunu kontu
				person = new User();
				cancelled = false;
						
				do {
					f = false;
					
					// Lauks lietotājvārda un paroles ievadei
					JPanel panel = new JPanel(new BorderLayout(5, 5));
					JPanel label = new JPanel(new GridLayout(0, 1, 2, 2));
					label.add(new JLabel("Lietotājvārds:", SwingConstants.RIGHT));
					label.add(new JLabel("Parole:", SwingConstants.RIGHT));
					label.add(new JLabel("Atkārtoti parole:", SwingConstants.RIGHT));
					panel.add(label, BorderLayout.WEST);

					JPanel controls = new JPanel(new GridLayout(0, 1, 2, 2));
					JTextField username = new JTextField();
					controls.add(username);
					JPasswordField password = new JPasswordField();
					controls.add(password);
					JPasswordField password2 = new JPasswordField();
					controls.add(password2);
					panel.add(controls, BorderLayout.CENTER);

					int result = JOptionPane.showConfirmDialog(null, panel, "Reģistrācija",
							JOptionPane.OK_CANCEL_OPTION);

						if(result != JOptionPane.OK_OPTION) {
							cancelled = true;
						    break;
						}
						    
					// Paroles un lietotājvārdu pārvērš par String, lai varētu salīdzināt ar citiem eksistējošiem
					// lietotājiem un pārbaudīt vai paroles savā starpā sakrīt
					p1 = new String(password.getPassword());
					p2 = new String(password2.getPassword());
					uname = new String(username.getText());
						    
					// Paroļu un lietotājvārda pārbaudes
					if(!p1.equals(p2)) 
						JOptionPane.showMessageDialog(null, "Ievadītajām parolēm ir jāsakrīt!", 
								"Kļūda", JOptionPane.ERROR_MESSAGE);
						    
					for(int i=0; i<userList.size(); i++) 
						if(userList.get(i).getUsername().equals(uname))
						   f = true;
						    
					if(f == true) 
						JOptionPane.showMessageDialog(null, "Šāds lietotājvārds jau eksistē!", 
								"Brīdinājums", JOptionPane.WARNING_MESSAGE);
					
					if(p1.length() == 0 || p2.length() == 0 || uname.length() == 0)
						JOptionPane.showMessageDialog(null, "Ir nepieciešams aizpildīt visus ievades laukus!", 
								"Brīdinājums", JOptionPane.WARNING_MESSAGE);
						    
				} while(!p1.equals(p2) || f == true || p1.length() == 0 || p2.length() == 0 || uname.length() == 0);
						
				if(cancelled == false) {
					JOptionPane.showMessageDialog(null, "Jauns lietotāja konts veiksmīgi reģistrēts! 🎉🎉🎉", 
					    	"Paziņojums", JOptionPane.INFORMATION_MESSAGE);
							
					// Jauna lietotāja pievienošana kopējam sarakstam
					person.setPassword(p1);
					person.setUsername(uname);
					person.setId(id);
					userList.add(person);
					id++;
					
					Serialization.Serialize(userList, fName);
					GameActions.open(person, userList, fName);
				}
				break;
						
			case 2 :
				// Admin - iespēja apskatīt reģistrētos lietotājus un dzēst, izvēloties no dropdown
				cancelled = false;
				do {
					f = false;
					String s = LogIn();
					if(!s.equals("-1")) {
						p1 = s.substring(0, s.indexOf("#"));
						uname = s.substring(s.indexOf("#")+1, s.length());
							    
						if(uname.equals("admin") && p1.equals("admin123"))
							JOptionPane.showMessageDialog(null, "Pieslēgšanās vieksmīga!", 
									"Paziņojums", JOptionPane.INFORMATION_MESSAGE);
						else
							JOptionPane.showMessageDialog(null, "Lietotājvārds un/vai parole nepareizi!", 
									"Brīdinājums", JOptionPane.WARNING_MESSAGE);
					} else {
						cancelled = true;
						break;
					}
						    
				} while(!uname.equals("admin") || !p1.equals("admin123"));
				if(cancelled == false)
					Admin.AdminPanel(userList);
				break;
			}
					
		} while(user != -1 || user != 3);
		
		// Lietotāju datu serializācija
		Serialization.Serialize(userList, fName);

	}

}
