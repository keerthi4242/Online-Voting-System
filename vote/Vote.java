package vote;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.*;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class Vote extends JFrame implements ActionListener {
	Vote(){
		setBounds(0,0,1600,700);
		getContentPane().setBackground(Color.WHITE);

		JLabel ll=new JLabel( "Welcome to");
		ll.setFont(new Font ("Tahmona",Font.BOLD,50));
		ll.setBounds(100,250,300,100);
		add(ll);
		JLabel l2=new JLabel("online voting System..");
		l2.setFont(new Font ("Tahmona",Font.BOLD,50));
		l2.setBounds(60,300,700,100);
		add(l2);
      //ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("votingsystem/icons/voter.png"));
		//ImageIcon i1 =new ImageIcon(VotingSystem.class.getResource("vote/icons/voter.png"));
		ImageIcon i1 = new ImageIcon(
				"C:/Users/Admin/eclipse-workspace/vote/src/vote/icons/voter.png");
		Image i2=i1.getImage().getScaledInstance(330,160,Image.SCALE_DEFAULT);
	ImageIcon i3=new ImageIcon(i2);
	JLabel l3=new JLabel(i3);
	l3.setBounds(800,300,300,100);
	add(l3);
	
     JButton b1=new JButton("Next");
		b1.setFont(new Font ("Tahmona",Font.PLAIN,20));
		b1.addActionListener(this);
		b1.setBounds(250,500,300,80);
		add(b1);
		setLayout(null);
		setVisible(true);
	}
     public static void main(String[] args) {
    	 new Vote ();
     }
     public void actionPerformed(ActionEvent e) {
    	 new Page().setVisible(true);
     }
     
}