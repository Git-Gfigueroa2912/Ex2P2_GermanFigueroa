/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ex2p2_germanfigueroa;

import javax.swing.*;
import java.awt.*;
import java.io.File;
import javax.swing.JProgressBar;
import javax.swing.JLabel;
import java.util.ArrayList;

/**
 *
 * @author gafm2
 */
public class FormularioFabrica extends JFrame{
    private JProgressBar barraEnsamblaje;
    private JProgressBar barraPintura;
    private JProgressBar barraEmpaque;
    private JLabel lblCicloActual;
    private ArrayList<Etapa> listaEtapas = new ArrayList<>();
    
    public FormularioFabrica(){
        setTitle("Fabrica de Motores - Linea de Produccion");
        setSize(450, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new java.awt.GridLayout(11, 1, 10, 10));
        JLabel lblEstado = new JLabel("ESTADO: ESPERANDO ARCHIVO", SwingConstants.CENTER);
        lblEstado.setForeground(Color.RED);
    }
}
