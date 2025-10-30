package br.com.UWbike.dto;

public class HistoricoRequestDto {
    public HistoricoRequestDto() {
    }

    public HistoricoRequestDto(long idMoto, long idPatio, double posicaoX, double posicaoY) {
        this.idMoto = idMoto;
        this.idPatio = idPatio;
        this.posicaoX = posicaoX;
        this.posicaoY = posicaoY;
    }

    private long idMoto;
    private long idPatio;
    private double posicaoX;
    private double posicaoY;

    public long getIdMoto() {
        return idMoto;
    }

    public void setIdMoto(long idMoto) {
        this.idMoto = idMoto;
    }

    public long getIdPatio() {
        return idPatio;
    }

    public void setIdPatio(long idPatio) {
        this.idPatio = idPatio;
    }

    public double getPosicaoX() {
        return posicaoX;
    }

    public void setPosicaoX(double posicaoX) {
        this.posicaoX = posicaoX;
    }

    public double getPosicaoY() {
        return posicaoY;
    }

    public void setPosicaoY(double posicaoY) {
        this.posicaoY = posicaoY;
    }
}
