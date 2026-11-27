package gta;

import javax.swing.JOptionPane;

public class GrandTheftAutoV {

	public static void main(String[] args) {
		String dropdown, fName = "users.ser";
		String[] actions = {"Dzēst lietotāju", "Apturēt"};
		
		// Sākuma skats, kurā var izvēlēties pieslēgties, reģistrēties vai atvērt admin paneli
		Object[] users = {"Pieslēgties", "Reģistrēties", "Admin", "Atcelt"};
		int user = JOptionPane.showOptionDialog(null, "Kkāds teksts", 
						"Kkāds teksts", JOptionPane.DEFAULT_OPTION, 
						JOptionPane.QUESTION_MESSAGE, null, users, users[0]);
				if (user == -1 || user == 3)
					System.exit(0);
				
				// Pārbaude, kur nosaka izvēlēto opciju
				if (user == 1) {
					//Admin - iespēja apskatīt reģistrētos lietotājus
					// Admin.DarbibasIzvele(fName);
				} else if(user == 3) {
					//Lietotājs reģistrē jaunu kontu
				} else {
					// Lietotājs pieslēdzas sistēmai ar savu username un paroli
				}

	}

}
