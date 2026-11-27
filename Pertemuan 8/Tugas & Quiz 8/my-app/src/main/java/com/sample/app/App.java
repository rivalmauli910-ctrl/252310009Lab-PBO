package com.sample.app;

import javax.swing.*;
import java.awt.*;

public class App extends JFrame {
	
	public App() {
		setTitle("Login Form");
		setSize(400, 350);
		setDefaultCloseOperation (JFrame.EXIT_ON_CLOSE);
		setLocationRelativeTo(null);;
		
		GenerateUI(this);
		
		setVisible(true);
	}
	
	private	 void GenerateUI(App frame) {
		
		//panel utama
		JPanel mainPanel = new JPanel();
		mainPanel.setLayout(new BorderLayout());
		
		frame.setContentPane(mainPanel);
		
		//oanel untuk form
		JPanel paneli = new JPanel();
		paneli.setLayout(null);
		paneli.setBackground(Color.WHITE);
		
		//judul
		JLabel title = new JLabel("LOGIN FORM");
		title.setFont(new Font("Arial", Font.BOLD, 22));
		title.setBounds(120, 20, 200, 30);
		paneli.add(title);
		
	}
	
	public static void main(String[] args) {
		new App();
		
	}
}

