package controller;

import java.io.BufferedReader;
import java.io.InputStreamReader;

import javax.swing.JOptionPane;

public class KillController {

	public KillController() {
		super();
	}
	private String os() {
		return System.getProperty("os.name");
	}
	
	public void listaProcessos() {
	    String os = os();
	    String comando;

	    if (os.contains("Windows")) {
	        comando = "TASKLIST /FO TABLE";
	    } else {
	        comando ="ps -ef";
	    }
	    String[] cmd = comando.split(" ");
	    
	    try {
	        Process p = Runtime.getRuntime().exec(cmd);
	        BufferedReader reader = new BufferedReader(new InputStreamReader(p.getInputStream()));
	        String linha;
	        while ((linha = reader.readLine()) != null) {
	            System.out.println(linha);
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}
	
	public void mataPid(String pid) {
		String os = os();
	    String comando;

	    if (os.contains("Windows")) {
	        comando = "TASKKILL /PID " + pid;
	    } else {
	        comando ="kill -9 " + pid;
	    }
	    String[] cmd = comando.split(" ");

	    try {
	        Runtime.getRuntime().exec(cmd);
	        System.out.println("Processo com PID " + pid + " finalizado (ou tentativa enviada).");

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}
	
	public void mataNome(String nome) {
		String os = os();
	    String comando;

	    if (os.contains("Windows")) {
	        comando = "TASKKILL /IM " + nome;
	    } else {
	        comando ="pkill -f " + nome;
	    }
	    String[] cmd = comando.split(" ");

	    try {
	        Runtime.getRuntime().exec(cmd);
	        System.out.println("Processo com PID " + nome + " finalizado (ou tentativa enviada).");

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}
	
}
