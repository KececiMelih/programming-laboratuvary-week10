/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package programm;

import javax.swing.*;
import java.awt.*;
public class Programm {

    
    




    public static void main(String[] args) {
        JFrame frame=new JFrame("Workshop Registration");
        JPanel panel=new JPanel(new GridLayout(0,3,5,5));
        
        JPanel p1=new JPanel(new GridLayout(0,1,5,5));
        JLabel nameLabel=new JLabel("Participant name");
        JTextField name=new JTextField(15);
        
        JLabel workshopLabel=new JLabel("Workshop");
        String[] workList={"select a workshop","Robotics:150tl","Design:100tl","Coding:120tl"};
        JComboBox<String> workshopBox=new JComboBox<>(workList);
        p1.add(nameLabel);
        p1.add(name);
        p1.add(workshopLabel);
        p1.add(workshopBox);
        
        JPanel p2=new JPanel(new GridLayout(0,1,5,5));
        JLabel sessionLabel=new JLabel("Session");
        JRadioButton morning=new JRadioButton("Morning");
        JRadioButton afternoon=new JRadioButton("Afternoon");
        ButtonGroup group=new ButtonGroup();
        group.add(morning);
        group.add(afternoon);
        
        JLabel optionLabel=new JLabel("Optional materials");
        JCheckBox option=new JCheckBox("Materials kit(+30tl)");
        
        JLabel totalFee= new JLabel("Total Fee ");
        p2.add(sessionLabel);
        p2.add(morning);
        p2.add(afternoon);
        p2.add(optionLabel);
        p2.add(option);
        p2.add(totalFee);
        
        JPanel p3=new JPanel(new FlowLayout());
        JButton confirm=new JButton("Confirm");
        JButton clear=new JButton("Clear");
        p3.add(confirm);
        p3.add(clear);
        JPanel p23=new JPanel(new GridLayout(0,1,5,5));
        p23.add(p2);
        p23.add(p3);
        
        JPanel p4=new JPanel(new GridLayout(0,1,5,5));
        JLabel sumLabel=new JLabel("Registration summary");
        JTextArea sum=new JTextArea(6,20);
        sum.setEditable(false);
        p4.add(sumLabel);
        p4.add(sum);
        
        JPanel p5=new JPanel(new GridLayout(1,0,5,5));
        JLabel warningLabel=new JLabel("warning");
        p5.add(warningLabel);
        JPanel finalPanel=new JPanel(new GridLayout(2,0,5,5));
        
        workshopBox.addItemListener(e->{
            int index=workshopBox.getSelectedIndex();
            int total=0;
            if(index==1){
                total=150;
            }
            if(index==2){
                total=100;
            }
            if(index==3){
                total=120;
            }
            if(index!=0 && option.isSelected()){
                total +=30;
            }
            totalFee.setText("Total fee: " +total +"tl");

        });
        
        option.addItemListener(e->{
            int index=workshopBox.getSelectedIndex();
            int total=0;
            if(index==1){
                total=150;
            }
            if(index==2){
                total=100;
            }
            if(index==3){
                total=120;
            }
            if(index!=0 && option.isSelected()){
                total +=30;
            }
            totalFee.setText("Total fee: " +total +"tl");

        });
        
        confirm.addActionListener(e->{
           String namee=name.getText().trim();
           int indx=workshopBox.getSelectedIndex();
            if(namee.isEmpty()){
                warningLabel.setText("please enter your name");
            }
            else if(indx==0){
                warningLabel.setText("please select a workshop");
            }
            else if(!morning.isSelected() && !afternoon.isSelected()){
                warningLabel.setText("please select a session");
            }
            else{
                warningLabel.setText("");
                String workshop=(String)workshopBox.getSelectedItem();
                String session="";
                if(morning.isSelected()){
                    session="morning";
                if(afternoon.isSelected()){
                    session="afternoon";
                }
                String material="no";
                if(option.isSelected()){
                    material="yes";
                }
                sum.setText(
                        "Name:"+namee+
                        "\n Workshop:"+workshop+
                        "\n Session:"+session+
                        "\n Material kit:"+material+
                        "\n"+ totalFee.getText()
                );
                
                    
                }
            }

            
       });
        
        clear.addActionListener(e->{
            name.setText("");
            workshopBox.setSelectedIndex(0);
            group.clearSelection();
            option.setSelected(false);
            warningLabel.setText(" ");
            sum.setText("");
            totalFee.setText("Total fee:0 tl");


});
        
        panel.add(p1);
        panel.add(p23);
        panel.add(p4);
        finalPanel.add(panel);
        finalPanel.add(p5);
        
        frame.add(finalPanel);
        
        
        
        frame.setSize(600,400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
       
         }
        

       
    }
    
    
    

