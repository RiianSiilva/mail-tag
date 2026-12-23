package com.RiianSiilva.mail_tag.model;

import java.time.LocalDateTime;

public class Label {
    private Long id;
    private String nome;
    private String cor;
    private LocalDateTime criadoEm;
    private boolean ativa;
    private String idExterno;

    public Label(Long id, String nome, String cor, boolean ativa, String idExterno) {
        this.id = id;
        this.nome = nome;
        this.cor = cor;
        this.ativa = ativa;
        this.idExterno = idExterno;
        this.criadoEm = LocalDateTime.now();
    }

    public Label(Long id, String nome, String cor, boolean ativa) {
        this.id = id;
        this.nome = nome;
        this.cor = cor;
        this.ativa = ativa;
        this.criadoEm = LocalDateTime.now();
    }

    protected Label() {
    }


    public void vincularIdExterno(String novoId) {
        if (novoId == null){
            throw new IllegalArgumentException("Id não existe");
        }
        if (novoId.isBlank()){
            throw new IllegalArgumentException("Id em branco");
        }
        this.idExterno = novoId;
    }

    public void renomear(String novoNome) {
        if (novoNome == null){
            throw new IllegalArgumentException("Nome não pode ser nulo");
        }
        if (novoNome.isBlank()){
            throw new IllegalArgumentException("Nome não pode está em branco");
        }
        this.nome = novoNome;
    }

    public void alterarCor(String novaCor) {
        if (novaCor == null){
            throw new IllegalArgumentException("Cor não pode ser nulo");
        }
        if (novaCor.isBlank()){
            throw new IllegalArgumentException("Cor não pode estar em branco");
        }
        this.cor = novaCor;
    }

    public void ativar() {
        ativa = true;
    }

    public void desativar() {
        ativa = false;
    }


    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getCor() {
        return cor;
    }

    public String getIdExterno() {
        return idExterno;
    }

    public LocalDateTime getCriadoEm() {
        return criadoEm;
    }

    public boolean isAtiva() {
        return ativa;
    }
}
