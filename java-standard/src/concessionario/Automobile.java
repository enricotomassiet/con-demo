package concessionario;

public class Automobile {

    private int id;
    private String marca;
    private String modello;
    private String categoria;
    private int anno;
    private double prezzo;
    private String immagine;

    public Automobile(int id, String marca, String modello, String categoria,
                      int anno, double prezzo, String immagine) {
        this.id = id;
        this.marca = marca;
        this.modello = modello;
        this.categoria = categoria;
        this.anno = anno;
        this.prezzo = prezzo;
        this.immagine = immagine;
    }

    public int getId() {
        return id;
    }

    public String getMarca() {
        return marca;
    }

    public String getModello() {
        return modello;
    }

    public String getCategoria() {
        return categoria;
    }

    public int getAnno() {
        return anno;
    }

    public double getPrezzo() {
        return prezzo;
    }

    public String getImmagine() {
        return immagine;
    }

    @Override
    public String toString() {
        return id + " - " + marca + " " + modello
                + " | " + categoria
                + " | anno " + anno
                + " | euro " + String.format("%.2f", prezzo);
    }
}
