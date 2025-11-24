package org.iesvdm.segurocoche.Model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class CotizacionSeguro {
    private Long id;
    private String nombre;
    private int edad;
    private int aniosCarnet;
    private String marca;
    private int anioMat;
    private String uso;
    private String modelo;
    private String tipoCobertura;
    private boolean asistencia;
    private boolean vehSustitucion;
    private BigDecimal precioTotal;
    private String nif;

}
