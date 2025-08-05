import javax.swing.*;
import java.awt.*;
class Text_Label{
public static void main(String args[]){
JFrame frame=new JFrame("Text using Label");
frame.setSize(500,500);
frame.setBackground(Color.red);
frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
frame.setLayout(null);
JLabel label=new JLabel();
label.setBounds(0,100,500,50);
frame.add(label);
JLabel label2=new JLabel();
label2.setBounds(500,90,300,60);
frame.add(label2);
String str="This text is written using a label";
label.setText(str);
String str2="This text is written using a keyboard";
label2.setText(str2);
frame.setVisible(true);
}
}
