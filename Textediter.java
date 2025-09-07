import java.awt.Color;
import java.awt.Font;

import java.io.*;
import javax.swing.*;
public class Textediter {

	private static BufferedWriter BufferedWriter;

	public static void main(String[] args) {
		
		JFrame f = new JFrame();
		f.setLayout(null);
		f.setSize(700, 600);
		f.setVisible(true);
		
		JLabel T = new JLabel("Text_Editer");
		T.setForeground(Color.BLACK);
		T.setFont(new Font("Serif",Font.BOLD,15));
		T.setBounds(300, 1, 700, 30); 
		f.add(T);
		
		JTextArea text = new JTextArea();
		text.setBackground(Color.lightGray);
		text.setForeground(Color.black);
		text.setFont(new Font("SansSerif",Font.BOLD,15));
		text.setBounds(0, 80, 700, 500);
		f.add(text);
		
		JScrollPane scroll = new JScrollPane(text);
		scroll.setBounds(0, 60, 685, 500); 
        f.add(scroll);
        
        //menu bar
        JMenuBar menu = new JMenuBar();
        JMenu File = new JMenu("File");
        JMenuItem open = new JMenuItem("Open");
        JMenuItem save = new JMenuItem("Save");
        JMenuItem exit = new JMenuItem("Exit");
        
        File.add(open);
        File.add(save);
        File.add(exit);
        File.addSeparator();
        menu.setBounds(0, 30, 700, 30); 
        menu.add(File);
        f.setJMenuBar(menu);
        
    
        
        //Action
        
        open.addActionListener(e -> openFile(text,f));
        save.addActionListener(e -> saveFile(text,f));
        exit.addActionListener(e ->  System.exit(0));
        
     }
	 
	public static  void openFile(JTextArea text,JFrame f) {
		
		JFileChooser ch = new JFileChooser();
		 int result = ch.showOpenDialog(ch);
		 File file =null;
		 if(result==ch.APPROVE_OPTION) {
			 file=ch.getSelectedFile();
		 }
		 try(BufferedReader br = new BufferedReader(new FileReader(file))){
			 
			 text.read(br,null);
			 
			 
		 }catch(IOException e) {
			 JOptionPane.showMessageDialog(f, "Error reading file: " + e.getMessage());
			 
		 }
	}
	
	public static void saveFile(JTextArea text,JFrame f) {
		JFileChooser ch1 = new JFileChooser();
		
		int get =ch1.showSaveDialog(ch1);
		
		File file1 = null;
		
		if(get==ch1.APPROVE_OPTION) {
			file1=ch1.getSelectedFile();
		}
		try(BufferedWriter wr = new BufferedWriter(new FileWriter(file1))){
			text.write(wr);
			
			
		}catch(IOException e1) {
			
			JOptionPane.showMessageDialog(f, "Error Writing file:"+e1.getMessage());
		}
		
	}
	 
	
	

}
