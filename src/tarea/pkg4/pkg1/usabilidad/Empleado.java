/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tarea.pkg4.pkg1.usabilidad;

import java.time.LocalDate;
import java.util.ArrayList;

/**
 *
 * @author pablo
 */
public class Empleado {
    private String DNI;
    private String nombreApellidos;
    private String telefono;
    private String departamento;
    private String tipoContrato;
    private LocalDate fechaAlta;

    public Empleado() {
    }

    public Empleado(String DNI, String nombreApellidos, String telefono, String departamento, String tipoContrato, LocalDate fechaAlta) {
        this.DNI = DNI;
        this.nombreApellidos = nombreApellidos;
        this.telefono = telefono;
        this.departamento = departamento;
        this.tipoContrato = tipoContrato;
        this.fechaAlta = fechaAlta;
    }

    public String getDNI() {
        return DNI;
    }

    public void setDNI(String DNI) {
        this.DNI = DNI;
    }

    public String getNombreApellidos() {
        return nombreApellidos;
    }

    public void setNombreApellidos(String nombreApellidos) {
        this.nombreApellidos = nombreApellidos;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    public String getTipoContrato() {
        return tipoContrato;
    }

    public void setTipoContrato(String tipoContrato) {
        this.tipoContrato = tipoContrato;
    }

    public LocalDate getFechaAlta() {
        return fechaAlta;
    }

    public void setFechaAlta(LocalDate fechaAlta) {
        this.fechaAlta = fechaAlta;
    }
    
    static public String[] getNombresCampos() {
        return new String[]{"DNI","Apellidos, nombre","Telefono","Departamento","Tipo Contrato","Fecha Alta"};
    }
    
    public String[] getValores() {
        return new String[] {DNI,nombreApellidos,telefono,departamento,tipoContrato,fechaAlta.toString()};
    }

    @Override
    public String toString() {
        return "Empleado{" + "DNI=" + DNI + ", nombreApellidos=" + nombreApellidos + ", telefono=" + telefono + ", departamento=" + departamento + ", tipoContrato=" + tipoContrato + ", fechaAlta=" + fechaAlta + '}';
    }
    
    
    
    
}
