package com.cohan.personal_crud.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.xml.bind.annotation.XmlRootElement;
import lombok.Data;

@XmlRootElement
@JsonInclude(JsonInclude.Include.NON_NULL)
@Data
public class PersonDTO {
    private Long id;

    @NotBlank(message = "El nombre es obligatorio")
    @Pattern(regexp = "^[A-Za-zÁÉÍÓÚáéíóúÑñ\\s]+$", message = "El nombre no debe contener números ni caracteres especiales")
    private String firstName;

    @NotBlank(message = "El Apellido es obligatorio")
    @Pattern(regexp = "^[A-Za-zÁÉÍÓÚáéíóúÑñ\\s]+$", message = "El apellido no debe contener números ni caracteres especiales")
    private String lastName;

    @Email(message = "El email debe tener un formato válido, es decir, debe contener @ y un dominio (por ejemplo: @elpoli.edu.co)")
    @NotBlank(message = "El email es obligatorio")
    private String email;

    @NotBlank(message = "Número de identificación es obligatoria")
    @Pattern(regexp = "^\\d+$", message = "Solo se permiten números en el campo de la identificación")
    private String dni;

    @NotBlank(message = "Digitar el genero es obligatorio")
    private String gender;

    private AddressDTO address;



}
