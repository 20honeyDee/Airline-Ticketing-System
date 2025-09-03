package Login_Package;

import javax.swing.*;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.border.EtchedBorder;

interface Container {
	public void input();
	public void display();
}

class Updater extends Contain implements Container { 

	@SuppressWarnings("unchecked")
	public void input() {
		// Show the JComboBox in a frame
        JFrame frame = new JFrame();
        frame.setBounds(450, 100, 460, 700);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
        frame.setLayout(null);
        frame.getContentPane().setBackground(Color.gray);
        
        JPanel panel = new JPanel();
        
        
        JComboBox<String> cmb = new JComboBox<String>();
        cmb.addItem("CHOOSE HERE");
        cmb.addItem("Philippine Airlines");
        cmb.addItem("Cebu Pacific");
        cmb.addItem("Air Asia");
        cmb.addActionListener(cmb);
        panel.add(cmb);  
        cmb.setBounds(130,20,150,30);
        
        
        JButton btn = new JButton("Enter");
        btn.setBounds(150,380, 100,25);
        btn.setBackground(new Color(175, 238, 238));
		btn.setFont(new Font("Tahoma", Font.BOLD, 12));
                btn.setBackground(new Color(59, 89, 182));
	        btn.setForeground(Color.WHITE);
	        btn.setFocusPainted(false);
        panel.add(btn);
        
        //TEXTFIELD FOR DESTINATION
        JTextField dest1 = new JTextField();    
//        JTextField dest2 = new JTextField();
//        JTextField dest3 = new JTextField();
        
        //TEXTFIELD FOR TIME OF ARRIVAL
        JTextField toa1 = new JTextField();
//        JTextField toa2 = new JTextField();
//        JTextField toa3 = new JTextField();
        
        //TEXTFIELD FOR TIME OF DEPARTURE
        JTextField tod1 = new JTextField();
//        JTextField tod2 = new JTextField();
//        JTextField tod3 = new JTextField();
        
        //TEXTFIELD FOR DATE
        JTextField date1 = new JTextField();
//        JTextField date2 = new JTextField();
//        JTextField date3 = new JTextField();
//        
        //TEXTFIELD FOR RESERVATIONS
        JTextField res1 = new JTextField();
//        JTextField res2 = new JTextField();
//        JTextField res3 = new JTextField();
//        
        //TEXTFIELD FOR AVAILABLE
        JTextField avail1 = new JTextField();
//        JTextField avail2 = new JTextField();
//        JTextField avail3 = new JTextField();
//        
                    dest1.setVisible(true);
                    dest1.setBounds(200,100,150,30);
                    toa1.setVisible(true);
                    toa1.setBounds(200,140,150,30);
                    tod1.setVisible(true);
                    tod1.setBounds(200,180,150,30);
                    date1.setVisible(true);
                    date1.setBounds(200,220,150,30);
                    res1.setVisible(true);
                    res1.setBounds(200,260,150,30);
                    avail1.setVisible(true);
                    avail1.setBounds(200,300,150,30);
        
        //LABELS FOR EVERY AIRLINE
        JLabel lbl1 = new JLabel();
        lbl1.setFont(new Font("Tahoma", Font.BOLD, 14));
        lbl1.setBounds(120,50,200,50);
        
        JLabel lbl2 = new JLabel();
        lbl2.setFont(new Font("Tahoma", Font.BOLD, 14));
        lbl2.setBounds(150,50,250,50);
        
        JLabel lbl3 = new JLabel();
        lbl3.setFont(new Font("Tahoma", Font.BOLD, 14));
        lbl3.setBounds(160,50,250,50);
        
        //LABELS FOR EVERY TEXTFIELD
        //DESTINATION
        JLabel lbl_dest1 = new JLabel("DESTINATION");
        lbl_dest1.setFont(new Font("Tahoma", Font.BOLD, 12));
        lbl_dest1.setBounds(20,100,100,30);

        //TIME OF ARRIVAL
        JLabel lbl_toa1 = new JLabel("TIME OF ARRIVAL");
        lbl_toa1.setFont(new Font("Tahoma", Font.BOLD, 12));
        lbl_toa1.setBounds(20,140,150,30);

        JLabel lbl_tod1 = new JLabel("TIME OF DEPARTURE");
        lbl_tod1.setFont(new Font("Tahoma", Font.BOLD, 12));
        lbl_tod1.setBounds(20,180,150,30);

        JLabel lbl_date1 = new JLabel("DATE OF ARRIVAL");
        lbl_date1.setFont(new Font("Tahoma", Font.BOLD, 12));
        lbl_date1.setBounds(20,220,150,30);

        JLabel lbl_res1 = new JLabel("RESERVATIONS");
        lbl_res1.setFont(new Font("Tahoma", Font.BOLD, 12));
        lbl_res1.setBounds(20,260,100,30);

        JLabel lbl_avail1 = new JLabel("AVAILABLE");
        lbl_avail1.setFont(new Font("Tahoma", Font.BOLD, 12));
        lbl_avail1.setBounds(20,300,100,30);

        
                
        //ADD TEXTFIELDS IN PANEL
        panel.add(dest1);
//        panel.add(dest2);
//        panel.add(dest3);
        panel.add(toa1);
//        panel.add(toa2);
//        panel.add(toa3);
        panel.add(tod1);
//        panel.add(tod2);
//        panel.add(tod3);
        panel.add(date1);
//        panel.add(date2);
//        panel.add(date3);
        panel.add(res1);
//        panel.add(res2);
//        panel.add(res3);
        panel.add(avail1);
//        panel.add(avail2);
//        panel.add(avail3);
        
        JTextArea txtarea1 = new JTextArea();
        txtarea1.setBounds(50,420,300,150);
        txtarea1.setFont(new Font("Tahoma", Font.BOLD, 14));
        txtarea1.setBorder(new EtchedBorder(EtchedBorder.LOWERED, new Color(0, 102, 255), new Color(0, 204, 255)));
        panel.add(txtarea1);
        
        JTextArea txtarea2 = new JTextArea();
        txtarea2.setBounds(50,420,300,150);
        txtarea2.setFont(new Font("Tahoma", Font.BOLD, 14));
        txtarea2.setBorder(new EtchedBorder(EtchedBorder.LOWERED, new Color(0, 102, 255), new Color(0, 204, 255)));
        panel.add(txtarea2);
        
        JTextArea txtarea3 = new JTextArea();
        txtarea3.setBounds(50,420,300,150);
        txtarea3.setFont(new Font("Tahoma", Font.BOLD, 14));
        txtarea3.setBorder(new EtchedBorder(EtchedBorder.LOWERED, new Color(0, 102, 255), new Color(0, 204, 255)));
        panel.add(txtarea3);
        
        //ADD LABEL IN PANEL
        panel.add(lbl1);
        panel.add(lbl2);
        panel.add(lbl3);
        panel.add(lbl_dest1);
        panel.add(lbl_toa1);
        panel.add(lbl_tod1);
        panel.add(lbl_date1);
        panel.add(lbl_res1);
        panel.add(lbl_avail1);
        
        //panel.setBackground(Color.gray);
        panel.setBorder(new EtchedBorder(EtchedBorder.LOWERED, new Color(0, 102, 255), new Color(0, 204, 255)));
        frame.add(panel);
        panel.setBounds(20,20,405,620);
        panel.setLayout(null);
        
      ActionListener listener = new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                
                JComboBox<String> cmb = (JComboBox<String>) e.getSource();
                String selectedOption = (String) cmb.getSelectedItem();
                
               
                if (selectedOption.equals("Philippine Airlines")) {
                       
                    //TEXTFIELD
                    lbl1.setVisible(true);
                    lbl1.setText("PHILIPPINE AIRLINES");
                    
                    //remove if not chosen
                    lbl2.setVisible(false);
                    lbl3.setVisible(false);
                    txtarea2.setVisible(false);
                    txtarea3.setVisible(false);
                                //LABELS
                                lbl_dest1.setVisible(true);
                                lbl_toa1.setVisible(true);
                                lbl_tod1.setVisible(true);
                                lbl_date1.setVisible(true);
                                lbl_res1.setVisible(true);
                                lbl_avail1.setVisible(true);
                                
                        btn.setVisible(true);
                        txtarea1.setVisible(true);
                        
                
                btn.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent event) {
                String text = avail1.getText();
                String display = "AVAILABLE: ";
                txtarea1.append(display + text + "\n");
                avail1.setText("");
              }
            });
                btn.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent event) {
                String display = "RESERVATION: ";     
                String text = res1.getText();
                txtarea1.append(display + text + "\n");
                res1.setText("");
              }
            });         
                btn.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent event) {
                String text = date1.getText();
                String display = "DATE: ";
                txtarea1.append(display + text + "\n");
                date1.setText("");
              }
            });        
                btn.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent event) {
                String text = tod1.getText();
                String display = "TIME OF DEPARTURE: ";
                txtarea1.append(display + text + "\n");
                tod1.setText("");
              }
            });    
                btn.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent event) {
                String text = tod1.getText();
                String display = "TIME OF DEPARTURE: ";
                txtarea1.append(display + text + "\n");
                tod1.setText("");
              }
            });           
                btn.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent event) {
                String display = "TIME OF ARRIVAL: ";     
                String text = toa1.getText();
                txtarea1.append(display + text + "\n");
                toa1.setText("");
              }
            });        
                        
                btn.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent event) {
                String display = "DESTINATION: ";     
                String text = dest1.getText();
                txtarea1.append(display + text + "\n");
                dest1.setText("");
              }
            });
                
                   
                    

                }
                    else if (selectedOption.equals("Cebu Pacific")) {
                    //TEXTFIELD
                    lbl2.setVisible(true);
                    lbl2.setText("CEBU PACIFIC");
  
                    //remove if not chosen
                    lbl1.setVisible(false);
                    lbl3.setVisible(false);
                    txtarea1.setVisible(false);
                    txtarea3.setVisible(false);
                                //LABELS
                                lbl_dest1.setVisible(true);
                                lbl_toa1.setVisible(true);
                                lbl_tod1.setVisible(true);
                                lbl_date1.setVisible(true);
                                lbl_res1.setVisible(true);
                                lbl_avail1.setVisible(true);
                                
                        btn.setVisible(true);
               
                        txtarea2.setVisible(true);
                btn.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent event) {
                String text = avail1.getText();
                String display = "AVAILABLE: ";
                txtarea2.append(display + text + "\n");
                avail1.setText("");
              }
            });        
                btn.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent event) {
                String display = "RESERVATION: ";     
                String text = res1.getText();
                txtarea2.append(display + text + "\n");
                res1.setText("");
              }
            });        
                        
                btn.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent event) {
                String text = date1.getText();
                String display = "DATE: ";
                txtarea2.append(display + text + "\n");
                date1.setText("");
              }
            });
                
                btn.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent event) {
                String text = tod1.getText();
                String display = "TIME OF DEPARTURE: ";
                txtarea2.append(display + text + "\n");
                tod1.setText("");
              }
            });        
                        
                btn.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent event) {
                String display = "TIME OF ARRIVAL: ";     
                String text = toa1.getText();
                txtarea2.append(display + text + "\n");
                toa1.setText("");
              }
            });        
                btn.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent event) {
                String display = "DESTINATION: ";     
                String text = dest1.getText();
                txtarea2.append(display + text + "\n");
                dest1.setText("");
              }
            });
                               
                    
                }
                    else if (selectedOption.equals("Air Asia")) {
                    //TEXTFIELD
                    lbl3.setVisible(true);
                    lbl3.setText("AIR ASIA");

                    //remove if not chosen
                    lbl1.setVisible(false);
                    lbl2.setVisible(false);
                    txtarea1.setVisible(false);
                    txtarea2.setVisible(false);
                                //LABELS
                                lbl_dest1.setVisible(true);
                                lbl_toa1.setVisible(true);
                                lbl_tod1.setVisible(true);
                                lbl_date1.setVisible(true);
                                lbl_res1.setVisible(true);
                                lbl_avail1.setVisible(true);
                                
                        btn.setVisible(true);
                        txtarea3.setVisible(true);
                        
                        
                btn.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent event) {
                String text = avail1.getText();
                String display = "AVAILABLE: ";
                txtarea3.append(display + text + "\n");
                avail1.setText("");
              }
            });        
                        
                btn.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent event) {
                String display = "RESERVATION: ";     
                String text = res1.getText();
                txtarea3.append(display + text + "\n");
                res1.setText("");
              }
            });
                btn.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent event) {
                String text = date1.getText();
                String display = "DATE: ";
                txtarea3.append(display + text + "\n");
                date1.setText("");
              }
            });        
                btn.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent event) {
                String text = tod1.getText();
                String display = "TIME OF DEPARTURE: ";
                txtarea3.append(display + text + "\n");
                tod1.setText("");
              }
            });
                btn.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent event) {
                String display = "TIME OF ARRIVAL: ";     
                String text = toa1.getText();
                txtarea3.append(display + text + "\n");
                toa1.setText("");
              }
            });
                btn.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent event) {
                String display = "DESTINATION: ";     
                String text = dest1.getText();
                txtarea3.append(display + text + "\n");
                dest1.setText("");
              }
            });

                }
            }
            
            
        };

        // Add the ActionListener to the JComboBox
        cmb.addActionListener(listener);

                
                    
		}

    @Override
    public void display() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
               
}