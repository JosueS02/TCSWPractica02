package org.uv.tcswpractica02;

import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author josue
 */
public class SaludoI implements IMensaje{

    @Override
    public void imprimir() {
        Logger.getLogger(SaludoI.class.getName()).log(Level.SEVERE, "Hola mundo..");    
    }
    
}
