package com.miempresa.SUPG.model;

public class User {
    String usuario;
    String contrasenia;
    String estado;
    String rol;

    public User( String usuario, String contrasenia, String estado, String rol){
        this.usuario = usuario;
        this.contrasenia = contrasenia;
        this.estado = estado;  
        this.rol = rol;
    }

    public String getUsuario() {
        return usuario;
    }

    public String gerContrasenia() {
        return contrasenia;
    }

    public String getEstado() {
        return estado;
    }

    public String getRol() {
        return rol;
    }

    //Setters

    public void serUsuario(String usuario) {
        this.usuario = usuario;
    }

    public void setContrasenia(String contrasenia) {
        this.contrasenia = contrasenia;
    }

}