package Login_Package;
import java.awt.Color;
import java.awt.Font;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JRadioButton;
import javax.swing.JTextField;
import javax.swing.border.EtchedBorder;
	class Registerform extends Form
{
		public void form() {
			final JFrame f = new JFrame("Registration Form");
	        f.setBounds(450, 100, 460, 600);
	        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
			f.getContentPane().setBackground(Color.gray);
		    f.setIconImage(Toolkit.getDefaultToolkit().getImage("C:\\Users\\User\\Downloads\\b.png"));	
		    
		    
			
		    final JPanel p = new JPanel();
			p.setBounds(50,50,100,100);
			p.setSize(350,450);
			p.setBorder(new EtchedBorder(EtchedBorder.LOWERED, new Color(0, 102, 255), new Color(0, 204, 255)));
					

			final JLabel lblNewLabel = new JLabel("Registration Form");
			lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 15));
			lblNewLabel.setBounds(100, 50, 200, 50);
			lblNewLabel.setHorizontalAlignment(JLabel.CENTER);
			f.getContentPane().add(lblNewLabel);
			
			final JLabel lblNewLabel_1 = new JLabel("First Name:");
			lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD, 13));
			lblNewLabel_1.setBounds(70, 105, 100, 50);		
			f.getContentPane().add(lblNewLabel_1);
			
			final JLabel lblNewLabel_2 = new JLabel("Middle Name:");
			lblNewLabel_2.setFont(new Font("Tahoma", Font.BOLD, 13));
			lblNewLabel_2.setBounds(70, 150, 100, 30);
			f.getContentPane().add(lblNewLabel_2);
			
			final JLabel lblNewLabel_3 = new JLabel("Last Name:");
			lblNewLabel_3.setFont(new Font("Tahoma", Font.BOLD, 13));
			lblNewLabel_3.setBounds(70, 185, 100, 30);
			f.getContentPane().add(lblNewLabel_3);
			
			final JLabel lblNewLabel_4 = new JLabel("Gender:");
			lblNewLabel_4.setFont(new Font("Tahoma", Font.BOLD, 13));
			lblNewLabel_4.setBounds(70, 220, 100, 30);
			f.getContentPane().add(lblNewLabel_4);
			
			final JLabel lblNewLabel_5 = new JLabel("Email:");
			lblNewLabel_5.setFont(new Font("Tahoma", Font.BOLD, 13));
			lblNewLabel_5.setBounds(70, 258, 100, 30);
			f.getContentPane().add(lblNewLabel_5);
			
			final JLabel lblNewLabel_6 = new JLabel("Mobile No.:");
			lblNewLabel_6.setFont(new Font("Tahoma", Font.BOLD, 13));
			lblNewLabel_6.setBounds(70, 300, 100, 30);
			f.getContentPane().add(lblNewLabel_6);
			
			final JLabel lblNewLabel_7 = new JLabel("Username:");
			lblNewLabel_7.setFont(new Font("Tahoma", Font.BOLD, 13));
			lblNewLabel_7.setBounds(70, 335, 100, 30);
			f.getContentPane().add(lblNewLabel_7);

			final JLabel lblNewLabel_8 = new JLabel("Password:");
			lblNewLabel_8.setFont(new Font("Tahoma", Font.BOLD, 13));
			lblNewLabel_8.setBounds(70, 365, 100, 30);
			f.getContentPane().add(lblNewLabel_8);

						
			final JTextField fname = new JTextField(25);
			fname.setFont(new Font("Tahoma", Font.BOLD, 12));
			fname.setBounds(170, 120, 200, 20);
			fname.setColumns(20);
			f.getContentPane().add(fname);
			
			final JTextField mname = new JTextField(25);
			mname.setFont(new Font("Tahoma", Font.BOLD, 12));
			mname.setBounds(170, 155, 200, 20);
			mname.setColumns(20);
			f.getContentPane().add(mname);
			
			final JTextField lname = new JTextField(30);
			lname.setFont(new Font("Tahoma", Font.BOLD, 12));
			lname.setBounds(170, 190, 200, 20);
			lname.setColumns(20);
			
			f.getContentPane().add(lname);
			
			
			final JRadioButton Female = new JRadioButton("Female");			
			Female.setFont(new Font("Tahoma", Font.BOLD, 12)); 
			Female.setBounds(165, 225, 100, 20);
			f.getContentPane().add(Female);
			final JRadioButton Male = new JRadioButton("Male");		
			Male.setFont(new Font("Tahoma", Font.BOLD, 12));
			Male.setBounds(270, 225, 120, 20);
			f.getContentPane().add(Male);
			
			final JTextField email = new JTextField(30);
			email.setFont(new Font("Tahoma", Font.BOLD, 12));
			email.setBounds(170, 265, 200, 20);
			email.setColumns(20);			
			f.getContentPane().add(email);

			final JTextField mobile = new JTextField(30);
			mobile.setFont(new Font("Tahoma", Font.BOLD, 12));
			mobile.setBounds(170, 305, 200, 20);
			mobile.setColumns(20);
			f.getContentPane().add(mobile);
		
			final JTextField user = new JTextField(30);
			user.setFont(new Font("Tahoma", Font.BOLD, 12));
			user.setBounds(170, 340, 200, 20);
			user.setColumns(20);
			f.getContentPane().add(user);
			
			
			final JPasswordField password = new JPasswordField(30);
			password.setFont(new Font("Tahoma", Font.BOLD, 12));
			password.setBounds(170, 375, 200, 20);
			password.setColumns(20);
			f.getContentPane().add(password);
				
                JButton Register = new JButton("Register");
                Register.setBackground(new Color(175, 238, 238));
                Register.setFont(new Font("Tahoma", Font.BOLD, 12));
                Register.setBounds(100, 430, 250, 20);
                Register.setBackground(new Color(59, 89, 182));
	        Register.setForeground(Color.WHITE);
	        Register.setFocusPainted(false);
	        Register.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
	       		 	
				
					String FirstN = fname.getText();
		        	String Fnvar=fname.getText();
		        	
					String MiddleN = mname.getText();
					String Mnvar=mname.getText();
					
					String Lnvar=lname.getText();
					String LastN = lname.getText();
					
					String Evar=email.getText();
					String Imail = email.getText();
					
					String Movar=mobile.getText();
					String Contact = mobile.getText();
					
					String Uvar=user.getText();
					String Uname[]= new String[100];
					for (int t=0;t<Uname.length;t++) {
						if (Uname[t]==null) {
							Uname[t] = user.getText();
							break;
						}
						else if (Uname[t]!=null) {
							continue;
						}
					}
					String Pass[]= new String[100];
					String Pvar=new String (password.getPassword());
					for (int t=0;t<Pass.length;t++) {
						if (Pass[t]==null) {
							Pass[t] = new String(password.getPassword());
							break;
						}
						else if (Pass[t]!=null) {
							continue;
						}

					}
					String Gen="";
					if (Female.isSelected()) {
		                Gen = "Female";  
		            }
		            else if (Male.isSelected()) {
		            		Gen = "Male";
		            }
							
			        if (e.getSource() == Register) {	
						
			            
			            if (Uvar.isEmpty()==false && Pvar.isEmpty()==false && Fnvar.isEmpty()==false && Mnvar.isEmpty()==false && Lnvar.isEmpty()==false && Evar.isEmpty()==false && Movar.isEmpty()==false)
			            {
			            	Login.in(FirstN,MiddleN,LastN,Imail,Contact,Uname,Pass,Gen);
			            }
			            else {
			            	JOptionPane.showMessageDialog(f, "Error.... \nPlease Fill up your Form ",
						               "ERROR....", JOptionPane.ERROR_MESSAGE);
			            }
			            
			        }
	        	}
	        });
			f.getContentPane().add(Register);
			f.setLocationRelativeTo(null);
			f.getContentPane().add(p);
			f.getContentPane().setLayout(null);
			f.setVisible(true);
		}
			
			public static void main(String args[]) {
				Registerform Registerform = new Registerform();
			    Registerform.form();
			}
}