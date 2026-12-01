package gta;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.util.ArrayList;
import javax.swing.*;

public class GrandTheftAutoV {
	
	public static void main(String[] args) {
		String choice, fName = "users.ser";
		String p1, p2, uname;
		boolean f = false;
		String[] actions = {"Dzēst lietotāju", "Apturēt"};
		ArrayList<User> userList = new ArrayList<User>();
		User person = null;
		
		// Lietotāju datru deserializācija
		userList = Serialization.Deserialize(fName);
		
		// Sākuma skats, kurā var izvēlēties pieslēgties, reģistrēties vai atvērt admin paneli
		Object[] users = {"Pieslēgties", "Reģistrēties", "Admin", "Atcelt"};
		int user = JOptionPane.showOptionDialog(null, "Kkāds teksts", 
						"Kkāds teksts", JOptionPane.DEFAULT_OPTION, 
						JOptionPane.QUESTION_MESSAGE, null, users, users[0]);
				if (user == -1 || user == 3)
					System.exit(0);
				
				// Pārbaude, kur nosaka izvēlēto opciju
				if (user == 2) {
					//Admin - iespēja apskatīt reģistrētos lietotājus un dzēst, atrodot pēc ID vai izvēloties no dropdown
					// Admin.DarbibasIzvele(fName);
				} else if(user == 1) {
					//Lietotājs reģistrē jaunu kontu
					person = new User();
					
					do {
						f = false;
						//Lauks lietotājvārda un paroles ievadei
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

					    JOptionPane.showMessageDialog(null, panel, "Reģistrācija", JOptionPane.QUESTION_MESSAGE);
					    
					    //Paroles un lietotājvārdu pārvērš par String, lai varētu salīdzināt ar citiem eksistējošiem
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
					    
					    
					} while(!p1.equals(p2) || f == true);
					
					// Jauna lietotāja pievienošana kopējam sarakstam
					person.setPassword(p1);
					person.setUsername(uname);
					userList.add(person);
					person.setId(userList.indexOf(person));
					
					Serialization.Serialize(userList, fName);
					GameActions.open(person, userList, fName);
					
				} else {
					// Lietotājs pieslēdzas sistēmai ar savu username un paroli
					do {
						f = false;
						//Lauks lietotājvārda un paroles ievadei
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

					    JOptionPane.showMessageDialog(null, panel, "Pieslēgšanās", JOptionPane.QUESTION_MESSAGE);
					    
					    p1 = new String(password.getPassword());
					    uname = new String(username.getText());
					    
					    for(int i=0; i<userList.size(); i++) 
					    	if(userList.get(i).getUsername().equals(uname) && userList.get(i).getPassword().equals(p1)) {
					    		f = true;
					    		person = userList.get(i);
					    	}
					    
					    if(f == false) 
					    	JOptionPane.showMessageDialog(null, "Lietotājvārds un/vai parole nepareizi!", 
					    			"Brīdinājums", JOptionPane.WARNING_MESSAGE);
					    
					    
					} while(f == false);
					
					GameActions.open(person, userList, fName);
				}
				
				// Lietotāju datu serializācija
				Serialization.Serialize(userList, fName);
				

	}

}