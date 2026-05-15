/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.etec.Equipementos.Teste;

import br.edu.etec.Equipementos.model.Computador;
import br.edu.etec.Equipementos.model.TipoEquipamento;

/**
 *
 * @author Admin
 */
public class TesteEquipamento {
    public static void main(String args[]){
        
    Computador computador = new Computador("Lenovo", "Inspiron",TipoEquipamento.Computador, "Intel i6" );
    computador.ExibirInfo();
}}
