package com.sena.moralespicture.model;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

// Indica que esta clase representa una entidad almacenada en la base de datos.
@Entity
@Table(name = "clientes")
public class Cliente {

    // Llave primaria de la tabla clientes con valor autoincremental en MySQL.
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // Nombre del cliente que solicita el servicio fotografico.
    @NotBlank(message = "El nombre es obligatorio.")
    @Size(min = 3, max = 80, message = "El nombre debe tener entre 3 y 80 caracteres.")
    @Pattern(regexp = "^[A-Za-zÁÉÍÓÚáéíóúÑñ ]+$", message = "El nombre solo debe contener letras y espacios.")
    @Column(nullable = false, length = 80)
    private String nombre;

    // Correo electronico usado para contactar al cliente.
    @NotBlank(message = "El correo es obligatorio.")
    @Email(message = "Digite un correo electronico valido.")
    @Column(nullable = false, length = 100)
    private String correo;

    // Telefono del cliente. Se permite cualquier cantidad de numeros.
    @NotBlank(message = "El telefono es obligatorio.")
    @Pattern(regexp = "^[0-9]+$", message = "El telefono solo debe contener numeros.")
    @Column(nullable = false, length = 20)
    private String telefono;
    
    // Tipo de servicio fotografico solicitado.
    @NotBlank(message = "Seleccione un tipo de servicio.")
    @Column(nullable = false, length = 40)
    private String servicio;

    // Fecha programada para realizar la sesion fotografica.
    @NotNull(message = "La fecha de la sesion es obligatoria.")
    @FutureOrPresent(message = "La fecha debe ser actual o futura.")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Column(name = "fecha_sesion", nullable = false)
    private LocalDate fechaSesion;

    // Paquete comercial seleccionado por el cliente.
    @NotBlank(message = "Seleccione un paquete.")
    @Column(nullable = false, length = 40)
    private String paquete;

    // Comentarios adicionales sobre la sesion.
    @Size(max = 180, message = "Las observaciones no pueden superar 180 caracteres.")
    @Column(length = 180)
    private String observaciones;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getServicio() {
        return servicio;
    }

    public void setServicio(String servicio) {
        this.servicio = servicio;
    }

    public LocalDate getFechaSesion() {
        return fechaSesion;
    }

    public void setFechaSesion(LocalDate fechaSesion) {
        this.fechaSesion = fechaSesion;
    }

    public String getPaquete() {
        return paquete;
    }

    public void setPaquete(String paquete) {
        this.paquete = paquete;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }
}
