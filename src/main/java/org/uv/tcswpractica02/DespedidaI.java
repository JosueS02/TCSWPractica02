package org.uv.tcswpractica02;

import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author josue
 */
public class DespedidaI implements IMensaje{

    @Override
    public void imprimir() {
        Logger.getLogger(DespedidaI.class.getName()).log(Level.SEVERE, "Adios mundo...");    
    }
    
}
