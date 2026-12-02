package gta;

import java.util.ArrayList;
import javax.swing.JOptionPane;

public class Admin {
	static void AdminPanel(ArrayList<User> userList) {
		int ch;
		
		do {
			// Admin darbību izvēlne
			Object[] choice = {"Apskatīt lietotājus", "Izrakstīties", "Atcelt"};
			ch = JOptionPane.showOptionDialog(null, "Izvēlies darbību", 
							"Administratora panelis", JOptionPane.DEFAULT_OPTION, 
							JOptionPane.QUESTION_MESSAGE, null, choice, choice[0]);
			
			if (ch == -1 || ch == 2)
				break;
			
			switch(ch) {
			case 0 : // "Apskatīt lietotājus"
				if(userList.size() != 0) {
					String[] users = new String[userList.size()];
					
					for (int i=0; i<userList.size(); i++) 
						users[i] = userList.get(i).getUsername();
					
					String c = (String) JOptionPane.showInputDialog(null, "Izvēlies lietotāju", "Administratora panelis", 
							JOptionPane.QUESTION_MESSAGE, null, users, users[0]);
					String s = "=====Lietotāja informācija=====\n";
					int id=0;
					for (int i=0; i<userList.size(); i++) {
						if(userList.get(i).getUsername().equals(c)) {
							s += "ID: "+userList.get(i).getId()+
									"\nLietotājvārds: "+userList.get(i).getUsername()+
									"\nParole: "+"•".repeat(userList.get(i).getUsername().length());
							id = userList.get(i).getId();
						}
					}
					
					Object[] options = {"Labi", "Dzēst", "Atcelt"};
					int o = JOptionPane.showOptionDialog(null, s, 
									"Lietotāja informācija", JOptionPane.DEFAULT_OPTION, 
									JOptionPane.QUESTION_MESSAGE, null, options, options[0]);
					if (o == -1 || o == 2 || o == 0)
						break;
					if (o == 1) // "Dzēst"
						for (int i=0; i<userList.size(); i++) 
							if(userList.get(i).getId() == id) {
								userList.remove(i);
								JOptionPane.showMessageDialog(null, "Lietotājs ar ID: "+id+" ir dzēsts!", 
						    			"Paziņojums", JOptionPane.INFORMATION_MESSAGE);
							}
				} else 
					JOptionPane.showMessageDialog(null, "Nav reģistrētu lietotāju!", 
			    			"Paziņojums", JOptionPane.INFORMATION_MESSAGE);
							
				
				break;
			case 1 :
				JOptionPane.showMessageDialog(null, "Esat izrakstījies no administratora konta!", 
		    			"Paziņojums", JOptionPane.INFORMATION_MESSAGE);
				break;
			}
			
		}while(ch != 1);
	}
}
