public class Agenda {
    private String judul;
    private String tanggal;
    private String prioritas;
    private String deskripsi;

    public Agenda() {}

    public Agenda(String judul, String tanggal, String prioritas, String deskripsi) {
        this.judul = judul;
        this.tanggal = tanggal;
        this.prioritas = prioritas;
        this.deskripsi = deskripsi;
    }

    public String getJudul() { return judul; }
    public String getTanggal() { return tanggal; }
    public String getPrioritas() { return prioritas; }
    public String getDeskripsi() { return deskripsi; }

    public void setJudul(String judul) { this.judul = judul; }
    public void setTanggal(String tanggal) { this.tanggal = tanggal; }
    public void setPrioritas(String prioritas) { this.prioritas = prioritas; }
    public void setDeskripsi(String deskripsi) { this.deskripsi = deskripsi; }
}

