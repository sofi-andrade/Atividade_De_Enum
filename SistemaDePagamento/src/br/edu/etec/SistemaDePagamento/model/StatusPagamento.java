/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */
package br.edu.etec.SistemaDePagamento.model;

/**
 *
 * @author cacal
 */
public enum StatusPagamento {
    PENDENTE("Pagameneto pendente"), 
    PROCESSANDO("Pagameneto processando"),
    CONCLUIDO("Pagameneto efetuado com sucesso"),
    FALHA("Falha ao executar o pagameneto");
    
    private String descricao;
    
    StatusPagamento(String descricao){
    this.descricao= descricao;
}
public String getDescricao(){
    return descricao;
}}
