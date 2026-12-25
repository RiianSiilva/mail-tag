package com.RiianSiilva.mail_tag.model;

import java.time.LocalDateTime;

public class ProcessingLog {
    private Long id;
    private String idMensagemExt;
    private String assunto;
    private String remetente;
    private TipoAcaoFiltro acaoExecutada;
    private StatusExecucao statusExecucao;
    private String mensagemErro;
    private LocalDateTime processadoEm;


    public ProcessingLog(Long id, String idMensagemExt, String assunto, String remetente, TipoAcaoFiltro acaoExecutada, StatusExecucao statusExecucao, String mensagemErro) {
        if (idMensagemExt == null || idMensagemExt.isBlank()){
            throw new IllegalArgumentException("idMensagemExt não pode ser nulo ou branco");
        }
        if (statusExecucao == null){
            throw new IllegalArgumentException("Argumento invalido");
        }
        if (statusExecucao == StatusExecucao.ERRO && (mensagemErro == null || mensagemErro.isBlank())){
            throw new IllegalArgumentException("Mensagem de erro é obrigatoria quando o status for error");
        }
        this.id = id;
        this.idMensagemExt = idMensagemExt;
        this.assunto = assunto;
        this.remetente = remetente;
        this.acaoExecutada = acaoExecutada;
        this.statusExecucao = statusExecucao;
        this.mensagemErro = (statusExecucao == StatusExecucao.ERRO) ? mensagemErro.trim() : null;
        this.processadoEm = LocalDateTime.now();
    }

    protected ProcessingLog(){

    }

    public boolean foiBemSucedido(){
        return  this.statusExecucao == StatusExecucao.SUCESSO;
    }

    public Long getId() {
        return id;
    }

    public String getIdMensagemExt() {
        return idMensagemExt;
    }

    public String getAssunto() {
        return assunto;
    }

    public String getRemetente() {
        return remetente;
    }

    public TipoAcaoFiltro getAcaoExecutada() {
        return acaoExecutada;
    }

    public StatusExecucao getStatusExecucao() {
        return statusExecucao;
    }

    public String getMensagemErro() {
        return mensagemErro;
    }

    public LocalDateTime getProcessadoEm() {
        return processadoEm;
    }
}
