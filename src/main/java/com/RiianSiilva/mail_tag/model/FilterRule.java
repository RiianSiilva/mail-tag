package com.RiianSiilva.mail_tag.model;

import java.time.LocalDateTime;

public class FilterRule {
    private Long id;
    private String nome;
    private String remetenteTem;
    private String assuntoContem;
    private String palavraChave;
    private TipoAcaoFiltro tipoAcaoFiltro;
    private int prioridade;
    private boolean ativa;
    private LocalDateTime criada;

    public FilterRule(Long id, String nome, String remetenteTem, String assuntoContem, String palavraChave, TipoAcaoFiltro tipoAcaoFiltro, int prioridade, boolean ativa) {
        if (prioridade <= 0) {
            throw new IllegalArgumentException("Prioridade deve ser maior que zero");
        }
        validarAoMenosUmCriterio(remetenteTem, assuntoContem, palavraChave);
        this.id = id;
        this.nome = nome;
        this.remetenteTem = remetenteTem;
        this.assuntoContem = assuntoContem;
        this.palavraChave = palavraChave;
        this.tipoAcaoFiltro = tipoAcaoFiltro;
        this.prioridade = prioridade;
        this.ativa = ativa;
        this.criada = LocalDateTime.now();
    }

    protected FilterRule() {
    }

    public boolean corresponde(String remetente, String assunto, String corpo) {
        if (!ativa) {
            return false;
        }

        return contemCriterio(remetente, remetenteTem)
                && contemCriterio(assunto, assuntoContem)
                && contemCriterio(corpo, palavraChave);
    }

    public void atualizarCriterios(String remetente, String assunto, String palavraChave) {
        validarAoMenosUmCriterio(remetente, assunto, palavraChave);

        this.remetenteTem = normalizarTexto(remetente);
        this.assuntoContem = normalizarTexto(assunto);
        this.palavraChave = normalizarTexto(palavraChave);
    }

    public void alterarPrioridade(int novaPrioridade) {

        if (novaPrioridade <= 0) {
            throw new IllegalArgumentException("Argumento invalido");
        }
        this.prioridade = novaPrioridade;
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

    public String getRemetenteTem() {
        return remetenteTem;
    }

    public String getAssuntoContem() {
        return assuntoContem;
    }

    public String getPalavraChave() {
        return palavraChave;
    }

    public TipoAcaoFiltro getTipoAcaoFiltro() {
        return tipoAcaoFiltro;
    }

    public int getPrioridade() {
        return prioridade;
    }

    public boolean isAtiva() {
        return ativa;
    }

    public LocalDateTime getCriada() {
        return criada;
    }

    private void validarAoMenosUmCriterio(String remetente, String assunto, String palavraChave) {
        if (!temTexto(remetente) && !temTexto(assunto) && !temTexto(palavraChave)) {
            throw new IllegalArgumentException("Informe ao menos um criterio de filtro");
        }
    }

    private boolean contemCriterio(String valorEmail, String criterio) {
        if (!temTexto(criterio)) {
            return true;
        }
        if (valorEmail == null) {
            return false;
        }
        return valorEmail.toLowerCase().contains(criterio.toLowerCase());
    }

    private String normalizarTexto(String texto) {
        return temTexto(texto) ? texto.trim() : null;
    }

    private boolean temTexto(String valor) {
        return valor != null && !valor.isBlank();
    }
}

