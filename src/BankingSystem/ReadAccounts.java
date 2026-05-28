package BankingSystem;

import java.io.*;
import java.util.LinkedList;
	public class ReadAccounts {
		private String filePath;

	    public ReadAccounts(String filePath) {
	        this.filePath = filePath;
	    }

	    public LinkedList<Account> readAccountsFromFile() {
	        LinkedList<Account> accounts = new LinkedList<>();
	        try {
	            BufferedReader br = new BufferedReader(new FileReader(filePath));
	            String line;

	            while ((line = br.readLine()) != null) {
	                String[] data = line.split(",");
	                String fName = data[0];
	                String lName = data[1];
	                int accNum = Integer.parseInt(data[2]);
	                int balance = Integer.parseInt(data[3]);

	                accounts.add(new Account(fName, lName, accNum, balance));
	            }

	            br.close();
	        } catch (Exception e) {
	            System.out.println("Error reading file.");
	        }

	        return accounts;
	    }
	}
	
		
	          



