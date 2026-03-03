package entity;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

import jakarta.persistence.Column;

public class Cupom {
    private Long id;
    @Column(unique = true)
    private String codigo;
    private enum percentual {PERCENTUAL, FIXO};
    private BigDecimal valor;
    private BigDecimal valorMinimoCarrinho;
    private BigDecimal descontoMaximo;
    private OffsetDateTime inicioVigencia;
    private OffsetDateTime fimVigencia;
    private int limiteDeUsos;
    private int quantidadeUsada;
    private boolean ativo;


    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public String getCodigo() {
        return codigo;
    }

    
    

    
}
