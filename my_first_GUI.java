import javax.swing.*;
import javax.swing.JPanel;

import java.awt.*;

public class swing3 {
	public static void main(String[] args) {
		JFrame mainFrame = new JFrame();
		mainFrame.setTitle("sign Up From");
		mainFrame.setSize(500,300);
		JPanel mainpanel = new JPanel();
		mainpanel.setLayout(new GridLayout(6,2,10,10));
		
		JLabel nameLabel = new JLabel ("Name ");
		JTextField namField = new JTextField();
		
		JLabel emailLabel = new JLabel ("email ");
		JTextField emailField = new JTextField();
	
		JLabel genderLabel = new JLabel("gender");
		JRadioButton male = new JRadioButton("Male");
		JRadioButton female = new JRadioButton("Female");

		ButtonGroup genButtonGroup = new ButtonGroup();
		genButtonGroup.add(male);
		genButtonGroup.add(female);

		
		JPanel genderPanel = new JPanel();
		genderPanel.setLayout(new FlowLayout());
		
	    genderPanel.add(male);
	    genderPanel.add(female);
	   
	    
	    JLabel countryLabel = new JLabel ("countries");
	    String [] countries = { "india","USA","China"};
	    JComboBox<String>countryBox = new JComboBox<>(countries);
	    
	    JLabel addressJLabel = new JLabel("address");
	    JTextArea addressArea = new JTextArea(3,4);
	    
	    JButton Submitbtn = new JButton ("Submit");
	    
	    mainpanel.add(nameLabel);mainpanel.add(namField);
	    mainpanel.add(emailLabel);mainpanel.add(emailField);
	    mainpanel.add(genderLabel);
	    mainpanel.add(genderPanel);
	    mainpanel.add(countryLabel);
	    mainpanel.add(countryBox);
	    mainpanel.add(addressJLabel);
	    mainpanel.add(addressArea);
	    mainpanel.add(new JLabel(""));
	    mainpanel.add(Submitbtn);
	    
	    
	    mainFrame.add(mainpanel);
		mainFrame.setLocationRelativeTo(null);
			
		mainFrame.setVisible(true);
	    
	   
	}
}
