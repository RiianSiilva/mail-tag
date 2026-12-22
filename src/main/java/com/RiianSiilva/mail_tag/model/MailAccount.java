package com.RiianSiilva.mail_tag.model;

import java.time.LocalDateTime;

public class MailAccount {
    private Long id;
    private String enderecoEmail;
    private ProvedorEmail provedor;
    private boolean ativa;
    private LocalDateTime conectada;
    private LocalDateTime ultimaSincronizacao;

    public MailAccount(Long id, String enderecoEmail, ProvedorEmail provedor, boolean ativa){
        this.id = id;
        this.enderecoEmail = enderecoEmail;
        this.provedor = provedor;
        this.ativa = ativa;
        this.conectada = LocalDateTime.now();
    }

    protected MailAccount(){}

    public boolean estaDisponivel(){
        if(ativa == false){
            return false;
        }
        if (conectada == null){
            return false;
        }
        if (enderecoEmail == null){
            return false;
        }
        if (provedor == null){
            return false;
        }
        if (enderecoEmail.isBlank()){
            return false;
        }
        return true;
    }

    public void registrarSinc(LocalDateTime momento) throws IllegalStateException{

        if (estaDisponivel() == false){
            throw new IllegalStateException("Verifique o estado do E-mail");
        }
        if (momento == null){
            throw new IllegalArgumentException("Verifique o momento que foi instanciado");
        }

        this.ultimaSincronizacao = momento;

    }

    public void ativar(){
        ativa = true;
    }

    public void desativar(){
        ativa = false;
    }

    public LocalDateTime getUltimaSincronizacao() {
        return ultimaSincronizacao;
    }

    public LocalDateTime getConectada() {
        return conectada;
    }

    public boolean isAtiva() {
        return ativa;
    }

    public ProvedorEmail getProvedor() {
        return provedor;
    }

    public String getEnderecoEmail() {
        return enderecoEmail;
    }

    public Long getId() {
        return id;
    }
}
