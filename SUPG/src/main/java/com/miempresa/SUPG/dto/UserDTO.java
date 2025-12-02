package com.miempresa.SUPG.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class UserDTO {
    @NotNull @Size(min=8)
    private String usuario;

    @NotNull @Size(min=6)
    private String contrasenia;

}
