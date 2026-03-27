/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ex2p2_germanfigueroa;

import javax.swing.JLabel;
import javax.swing.JProgressBar;
import javax.swing.SwingUtilities;

/**
 *
 * @author gafm2
 */
public class RelojFabrica extends Thread{
    private JLabel lblEstado;
    private JProgressBar barraCiclo;

    public RelojFabrica(JLabel lblEstado, JProgressBar barraCiclo) {
        this.lblEstado = lblEstado;
        this.barraCiclo = barraCiclo;
        this.barraCiclo.setMaximum(4);
    }
    @Override
    public void run (){
        String[] ciclos = {" Dia 1 ", " Noche 1 ", " Dia 2 ", " Noche 2 "};
        
        for(int i = 0; i < ciclos.length; i++ ){
            final String texto = ciclos[i];
            final int paso = i + 1;
            Etapa.esDia = (i % 2 == 0);
            
            SwingUtilities.invokeLater(() -> {
                lblEstado.setText("Estado Actual: " +texto);
                barraCiclo.setValue(paso);
            });
            try{
                Thread.sleep(2000);
            }catch(InterruptedException e) { break; }
                
        }
        lblEstado.setText("Simulacion de Tiempo Terminada");
    }
}
    

