package BankingSystem;

import java.util.LinkedList;
import javax.swing.JFrame;

public class Main {
	public static void main(String[] args) {
        ReadAccounts reader = new ReadAccounts("Accounts.csv");
        LinkedList<Account> accountList = reader.readAccountsFromFile();

        GUI gui = new GUI(accountList);
        gui.setSize(820, 650);
        gui.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        gui.setVisible(true);
        
    } 
}

	   


	        
	       
	        	




