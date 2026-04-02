package misprimerasinterfaces;

public class Usuario {
    private String nombre, email, telefono, genero, pais, intereses;

    public Usuario(String nombre, String email, String telefono, String genero, String pais, String intereses) {
        this.nombre = nombre;
        this.email = email;
        this.telefono = telefono;
        this.genero = genero;
        this.pais = pais;
        this.intereses = intereses;
    }

    // Getters (para leer los datos) y Setters (para editarlos)
    public String getNombre() { return nombre; }
    public void setNombre(String n) { this.nombre = n; }
    public String getEmail() { return email; }
    public void setEmail(String e) { this.email = e; }
    public String getTelefono() { return telefono; }
    public void setTelefono(String t) { this.telefono = t; }
    public String getGenero() { return genero; }
    public void setGenero(String g) { this.genero = g; }
    public String getPais() { return pais; }
    public void setPais(String p) { this.pais = p; }
    public String getIntereses() { return intereses; }
    public void setIntereses(String i) { this.intereses = i; }
}