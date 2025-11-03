package uam.edu.ni.OpenXava.modelo;


import lombok.Getter;
import lombok.Setter;

import javax.persistence.Embeddable;
import javax.persistence.FetchType;
import javax.persistence.ManyToMany;
import javax.persistence.ManyToOne;

@Embeddable
@Getter
@Setter
public class Detalle {

    int Cantidad;

    @ManyToOne(fetch = FetchType.LAZY, optional = true)
    Producto producto;
}
