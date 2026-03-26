/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ex2p2_germanfigueroa;

import javax.swing.JOptionPane;
import javax.swing.JProgressBar;
import javax.swing.SwingUtilities;

/**
 *
 * @author gafm2
 */
public class Etapa extends Thread {
    private String nombre;
    private int unidadesTotales;
    private int unidadesProcesadas;
    private double tiempoEstimado;
    private JProgressBar barra;
    
    public static boolean esDia = true;
    public boolean activa = true;

    public Etapa(String nombre, int unidadesTotales, int unidadesProcesadas, double tiempoEstimado, JProgressBar barra) {
        this.nombre = nombre;
        this.unidadesTotales = unidadesTotales;
        this.unidadesProcesadas = unidadesProcesadas;
        this.tiempoEstimado = tiempoEstimado;
        this.barra = barra;
    }
    @Override
    public void run(){
        while(unidadesProcesadas < unidadesTotales){
            try{
                if(debePausar()){
                    Thread.sleep(100);
                    continue;
                }
                double tiempoAjustado = calcularTiempo();
                
                Thread.sleep((long) (tiempoAjustado * 1000));
                unidadesProcesadas++;
                
                int progreso = unidadesProcesadas;
                SwingUtilities.invokeLater(() -> barra.setValue(progreso));
                
                
            }catch(InterruptedException e) { break; }
                
            }
            JOptionPane.showMessageDialog(null, nombre + " ha finalizado. ");
        }
        private boolean debePausar(){
            if(nombre.equalsIgnoreCase("Ensamblaje")){
                return esDia;
            }else{
                return !esDia;
            }
        }
        private double calcularTiempo(){
            if(nombre.equalsIgnoreCase("Ensamblaje") && !esDia) return tiempoEstimado / 2;
            if(!nombre.equalsIgnoreCase("Ensamblaje") && esDia) return tiempoEstimado / 2;
            return tiempoEstimado;
        }
}
