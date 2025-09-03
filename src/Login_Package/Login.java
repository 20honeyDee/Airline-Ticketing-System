package Login_Package;

import javax.swing.*;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Login extends Update_Main {
	public void system(String FirstN,String MiddleN,String LastN,String Imail,String Contact,String Uname[],String Pass[], String Gen) {
		JFrame f = new JFrame();
		f.setBounds(450, 100, 460, 600);
		f.getContentPane().setBackground(Color.gray);
		f.getContentPane().setLayout(null);
                

		JTextPane Usern = new JTextPane();
		Usern.setBounds(140, 104, 153, 19);
		f.getContentPane().add(Usern);

		JPasswordField Pass2 = new JPasswordField();
		Pass2.setBounds(140, 154, 153, 19);
		f.getContentPane().add(Pass2);

		JButton Lbtn = new JButton("Login");
                Lbtn.setBackground(new Color(175, 238, 238));
		Lbtn.setFont(new Font("Tahoma", Font.BOLD, 12));
                Lbtn.setBackground(new Color(59, 89, 182));
	        Lbtn.setForeground(Color.WHITE);
	        Lbtn.setFocusPainted(false);
		Lbtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent Verify) {
				Memo(FirstN,MiddleN,LastN,Imail,Contact,Uname,Pass,Gen);
				String LUser, LPass;
				LUser = Usern.getText();
				LPass = new String(Pass2.getPassword());
				
					if(LUser.isEmpty()==false && LPass.isEmpty()==false) {
						int i=0;
						while(i<User.length) {
							if(LUser.equals(User[i])&&LPass.equals(Password[i])) {							
								Update_Main.extender();
								break;
							}
							else if(LUser.equals(User[i])==false||LPass.equals(Password[i])==false) {
								JOptionPane.showMessageDialog(f, "Wrong Username or Password",
										"Invalid Input", JOptionPane.WARNING_MESSAGE);
								break;
								
							}
							else {
								++i;
							}
						}
						
						
					}
					else {
						JOptionPane.showMessageDialog(f, "No Input Detected.",
								"Missing Details", JOptionPane.ERROR_MESSAGE);
										
					}
				}
		});
		Lbtn.setBounds(177, 183, 85, 21);
		f.getContentPane().add(Lbtn);

		JButton Cbtn = new JButton("Clear");
                Cbtn.setBackground(new Color(175, 238, 238));
		Cbtn.setFont(new Font("Tahoma", Font.BOLD, 12));
                Cbtn.setBackground(new Color(59, 89, 182));
	        Cbtn.setForeground(Color.WHITE);
	        Cbtn.setFocusPainted(false);
		Cbtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Usern.setText("");
				Pass2.setText("");
			}
		});
		Cbtn.setBounds(177, 214, 85, 21);
		f.getContentPane().add(Cbtn);

		JLabel lblNewLabel = new JLabel("Username");
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 12));
		lblNewLabel.setBounds(184, 63, 60, 31);
		f.getContentPane().add(lblNewLabel);

		JLabel lblNewLabel_1 = new JLabel("Password");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD, 12));
		lblNewLabel_1.setBounds(184, 133, 60, 19);
		f.getContentPane().add(lblNewLabel_1);
		f.setVisible(true);
                
                
	}
	public static void in(String FirstN,String MiddleN,String LastN,String Imail,String Contact,String Uname[],String Pass[], String Gen) {
			Login Log = new Login();
		    Log.system(FirstN,MiddleN,LastN,Imail,Contact,Uname,Pass,Gen);
	}
}
