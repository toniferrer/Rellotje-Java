package com.mycompany.ferrer_sanchez_antoni_di03_tasca;

import java.util.EventListener;

/**
 *
 * @author toniferrer
 */
public interface AlarmaListener extends EventListener {
    void alarmPerformed(AlarmaEvent evt);
}
