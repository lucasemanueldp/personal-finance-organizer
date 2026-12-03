package personalfinanceorganizer;

import java.math.BigDecimal;

public class Transacao {
    //ATRIBUTOS
    private int id;
    private TipoTransacao tipo;
    private String descricao;
    private BigDecimal valor;
    private String data;
    
    //CONSTRUTOR
    public Transacao(TipoTransacao tipo, String descricao, BigDecimal valor, String data) {
        this.tipo = tipo;
        this.descricao = descricao;
        this.valor = valor;
        this.data = data;
    }
    
    //GETTERS AND SETTERS
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
    

    public TipoTransacao getTipo() {
        return tipo;
    }

    public void setTipo(TipoTransacao tipo) {
        this.tipo = tipo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    @Override
    public String toString() {
        return "\n { " + "ID = " + id + "| Tipo = " + tipo + "| Descrição = " + descricao + "| Valor = " + valor + "| Data = " + data + " }";
    }


}
