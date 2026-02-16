/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.tocompu.proyecto_6ticompu;

import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

/**
 *
 * @author Alexp
 */
public class Proyecto_6tiCompu extends JFrame{//extension = extends
    private JTextField txtNombre;
    private JButton btnGuardar;
    
    public Proyecto_6tiCompu(){
        setTitle("6to Computación");
        setSize(300,300);
        //setDefultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(3,2));
        
        //crear nuevo componentes
        add(new JLabel("nombre"));
        txtNombre = new JTextField();
        add(txtNombre);
        
        btnGuardar = new JButton("Guarda");
        add(btnGuardar);
        
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(()-> new Proyecto_6tiCompu().setVisible(true));
        System.out.println("Hello World!");
    }

   
}
