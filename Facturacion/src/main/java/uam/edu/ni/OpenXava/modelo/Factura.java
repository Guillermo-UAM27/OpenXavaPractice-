package uam.edu.ni.OpenXava.modelo;


import Calculadores.CalculadorSiguienteNumeroParaanyo;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.GenericGenerator;
import org.openxava.annotations.*;
import org.openxava.calculators.CurrentYearCalculator;

import javax.persistence.*;
import javax.ws.rs.DefaultValue;
import java.time.LocalDate;
import java.util.Collection;

@Entity
@Getter
@Setter
public class Factura {
   @Id
   @GeneratedValue(generator = "system-uuid") // Identificador Universal Único (1)
   @Hidden
   @GenericGenerator(name = "system-uuid", strategy = "uuid")
   @Column(length = 32)
    String oid;




 @Required
    @DefaultValueCalculator(CurrentYearCalculator.class)
 LocalDate fecha;

    @DefaultValueCalculator(CurrentYearCalculator.class)
    @Column(length = 4)
    String anyo;


    @Column(length = 6)
    @DefaultValueCalculator(value= CalculadorSiguienteNumeroParaanyo.class,
            properties = @PropertyValue(name="anyo"))
    int numero;

 @ManyToOne(fetch = FetchType.LAZY, optional = false)
 Cliente cliente;

 @ElementCollection
         @ListProperties("producto.numero, producto.descripcion, cantidad")
 Collection<Detalle> detalles;


 @Stereotype("MEMO")
    String observaciones;
}
