package com.mycompany.ferrer_sanchez_antoni_di03_tasca;

import java.util.EventObject;
/**
 *
 * @author toniferrer
 */
public class AlarmaEvent extends EventObject{
    private final String missatge;
    private final int hora;
    private final int minut;

    public AlarmaEvent(Object source, String missatge, int hora, int minut){
        super(source);
        this.missatge = missatge;
        this.hora = hora;
        this.minut = minut;
    }

    public String getMissatge(){
        return missatge;
    }

    public int getHora(){
        return hora;
    }

    public int getMinut(){
        return minut;
    }
}
