package br.com.UWbike.entity;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "HISTORICO_LOC_MOTO")
public class HistoricoLocMoto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_LOCALIZACAO")
    private Long idLocalizacao;

    @Column(name = "ID_MOTO", nullable = false)
    private Long idMoto;

    @Column(name = "ID_PATIO", nullable = false)
    private Long idPatio;

    @Column(name = "X", nullable = false)
    private double x;

    @Column(name = "Y", nullable = false)
    private double y;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "DATA_REGISTRO")
    private Date dataRegistro = new Date(); // default para o momento atual

    // Construtores
    public HistoricoLocMoto() {}

    public HistoricoLocMoto(Long idMoto,Long idPatio, double x, double y) {
        this.idMoto = idMoto;
        this.idPatio = idPatio;
        this.x = x;
        this.y = y;
        this.dataRegistro = new Date();
    }

    // Getters e Setters
    public Long getIdLocalizacao() { return idLocalizacao; }
    public void setIdLocalizacao(Long idLocalizacao) { this.idLocalizacao = idLocalizacao; }

    public Long getIdMoto() { return idMoto; }
    public void setIdMoto(Long idMoto) { this.idMoto = idMoto; }

    public Long getIdPatio() {return idPatio;}
    public void setIdPatio(Long idPatio){this.idPatio =  idPatio;}

    public double getX() { return x; }
    public void setX(double x) { this.x = x; }

    public double getY() { return y; }
    public void setY(double y) { this.y = y; }

    public Date getDataRegistro() { return dataRegistro; }
    public void setDataRegistro(Date dataRegistro) { this.dataRegistro = dataRegistro; }
}
