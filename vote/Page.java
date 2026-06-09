package vote;
import java.awt.Color;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

public class Page extends JFrame implements ActionListener {
	JButton b1,b2,b3,b4,b5;
	int a,b,c,d,e;
	Page()
	{
		ImageIcon i1 = new ImageIcon(
				"C:/Users/Admin/eclipse-workspace/vote/src/vote/icons/aamaadmi.jpeg");
		//ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("votings/icons/shivasena.png"));
		Image i2=i1.getImage().getScaledInstance(300,200,Image.SCALE_DEFAULT);
		ImageIcon i3=new ImageIcon(i2);
		JLabel l1=new JLabel(i3);
		l1.setBounds(50,50,300,200);
		add(l1);
		//ImageIcon i4=new ImageIcon(ClassLoader.getSystemResource("vote/icons/shivasena.png"));
		ImageIcon i4 = new ImageIcon(
				"C:/Users/Admin/eclipse-workspace/vote/src/vote/icons/bjp.jpeg");
		Image i5=i4.getImage().getScaledInstance(300,200,Image.SCALE_DEFAULT);
		ImageIcon i6=new ImageIcon(i5);
		JLabel l2=new JLabel(i6);
		l2.setBounds(800,50,300,200);
		add(l2);
		//ImageIcon i7=new ImageIcon(ClassLoader.getSystemResource("vote/icons/shivasena.png"));
		ImageIcon i7 = new ImageIcon(
				"C:/Users/Admin/eclipse-workspace/vote/src/vote/icons/congress.jpeg");
		Image i8=i7.getImage().getScaledInstance(300,200,Image.SCALE_DEFAULT);
		ImageIcon i9=new ImageIcon(i8);
		JLabel l3=new JLabel(i9);
		l3.setBounds(800,350,300,200);
		add(l3);
		//ImageIcon i10=new ImageIcon(ClassLoader.getSystemResource("vote/icons/shivasena.png"));
		ImageIcon i10 = new ImageIcon(
				"C:/Users/Admin/eclipse-workspace/vote/src/vote/icons/shivasena.png");
		Image i11=i10.getImage().getScaledInstance(300,200,Image.SCALE_DEFAULT);
		ImageIcon i12=new ImageIcon(i11);
		JLabel l4=new JLabel(i12);
		l4.setBounds(50,350,300,200);
		add(l4);
		 b1=new JButton("Vote");
		b1.addActionListener(this);
		b1.setBounds(120,260,150,50);
		add(b1);
		 b2=new JButton("Vote");
		b2.addActionListener(this);
		b2.setBounds(860,260,150,50);
		add(b2);
		 b3=new JButton("Vote");
		b3.addActionListener(this);
		b3.setBounds(120,560,150,50);
		add(b3);
		 b4=new JButton("Results");
		b4.addActionListener(this);
		b4.setBounds(500,260,150,50);
		add(b4);
		 b5=new JButton("Vote");
		b5.addActionListener(this);
		b5.setBounds(860,560,150,50);
		add(b5);

		setBounds(0,0,1600,700);
		getContentPane().setBackground(Color.WHITE);
		setLayout(null);
		 getContentPane().setBackground(Color.WHITE);
		setVisible(true);


	}
		public static void main(String[] args) {
			new Page();
	}
		@Override
		public void actionPerformed(ActionEvent e) {
			if(e.getSource()==b1) {
				a=a+1;
		        JOptionPane.showMessageDialog(null, "Your vote is added to aamaadmi party");
			}
			if(e.getSource()==b2) {
				b=b+1;
		        JOptionPane.showMessageDialog(null, "Your vote is added to BJP ");
			}
			if(e.getSource()==b3) {
				c=c+1;
		        JOptionPane.showMessageDialog(null, "Your vote is added to shivasena");
			}
			if(e.getSource()==b5) {
				d=d+1;
		        JOptionPane.showMessageDialog(null, "Your vote is added to congress");
			}
			if(e.getSource()==b4) {

		        JOptionPane.showMessageDialog(null,"aamaadmi-"+a+"\nBJP-"+b+"\nshivasena-  "+c+"\nconggres- "+d);
			}
		}
  }
