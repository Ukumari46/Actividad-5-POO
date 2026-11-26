/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejercicio_8._Cuadros_Dialogo;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.table.DefaultTableModel;

public class VentanaNómina extends JFrame {
        private Container contenedor;
        private ListaEmpleados lista;
        private JLabel empleados, nómina;
        private JTable tabla;
        public VentanaNómina(ListaEmpleados lista) {
        this.lista = lista;
        inicio();
        setTitle("Nómina de Empleados"); 
        setSize(350,250);
        setLocationRelativeTo(null);
        setResizable(false);
        }
        public void inicio() {
        contenedor = getContentPane(); 
        contenedor.setLayout(null); 
        empleados = new JLabel();
        empleados.setText("Lista de empleados:");
        empleados.setBounds(20, 10, 135, 23);
        String[][] datos = lista.obtenerMatriz(); 
        String[] titulos = { "NOMBRE","APELLIDOS","SUELDO"};
        DefaultTableModel model = new
        DefaultTableModel(datos,titulos);
        tabla = new JTable(model); 
        tabla.setBounds(20, 50, 310, 100);
        nómina = new JLabel();
        nómina.setText("Total nómina mensual = $ " + String.format("%.2f", lista.totalNómina));
        nómina.setBounds(20, 160, 250, 23);
        contenedor.add(empleados);
        contenedor.add(tabla);
        contenedor.add(nómina);
        }
}
