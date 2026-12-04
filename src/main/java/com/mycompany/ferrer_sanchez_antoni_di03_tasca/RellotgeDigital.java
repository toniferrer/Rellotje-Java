package com.mycompany.ferrer_sanchez_antoni_di03_tasca;

import java.awt.*;
import java.io.Serializable;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import javax.swing.*;

/**
 *
 * @author toniferrer
 */

public class RellotgeDigital extends JPanel implements Serializable{
    private boolean format24h = true;
    private boolean alarmaActiva = false;
    private int horaAlarma = 0;
    private int minutAlarma = 0;
    private String missatgeAlarma = "Alarma activada";
    private boolean alarmaDisparada = false;
    private JLabel rellotge;
    private JLabel indicador;

    public RellotgeDigital(){
        setLayout(new BorderLayout());
        setBackground(Color.BLACK);
        setPreferredSize(new Dimension(340, 100));

        rellotge = new JLabel("", SwingConstants.CENTER);
        rellotge.setFont(new Font("Monospaced", Font.BOLD, 48));
        rellotge.setForeground(new Color(0, 255, 128));

        indicador = new JLabel("", SwingConstants.CENTER);
        indicador.setForeground(Color.YELLOW);

        add(rellotge, BorderLayout.CENTER);
        add(indicador, BorderLayout.SOUTH);

        Timer timer = new Timer(1000, e -> actualitzar());
        timer.start();

        actualitzar();
    }

    private void actualitzar(){
        LocalTime ara = LocalTime.now();

        String format = format24h ? "HH:mm:ss" : "hh:mm:ss a";

        rellotge.setText(ara.format(DateTimeFormatter.ofPattern(format)));

        if(alarmaActiva){
            indicador.setText(String.format("Alarma: %02d:%02d", horaAlarma, minutAlarma));
        }else{
            indicador.setText("");
        }
        comprovaAlarma(ara);
    }

    private void comprovaAlarma(LocalTime ara) {
        if(alarmaActiva && ara.getHour() == horaAlarma && ara.getMinute() == minutAlarma){
            if(!alarmaDisparada){
                alarmaDisparada = true;

                AlarmaEvent event = new AlarmaEvent(this, missatgeAlarma, horaAlarma, minutAlarma);

                for(AlarmaListener listener : listenerList.getListeners(AlarmaListener.class)){
                    listener.alarmPerformed(event);
                }
            }
        }else{
            alarmaDisparada = false;
        }
    }

    // Gestió de esdeveniments
    public void addAlarmListener(AlarmaListener listener){
        listenerList.add(AlarmaListener.class, listener);
    }

    public void removeAlarmListener(AlarmaListener listener){
        listenerList.remove(AlarmaListener.class, listener);
    }

    // Getters i setters
    public boolean isFormat24h(){
        return format24h;
    }

    public void setFormat24h(boolean format24h){
        boolean anterior = this.format24h;
        this.format24h = format24h;
        firePropertyChange("format24h", anterior, format24h);
        actualitzar();
    }

    public boolean isAlarmaActiva(){
        return alarmaActiva;
    }

    public void setAlarmaActiva(boolean alarmaActiva){
        boolean anterior = this.alarmaActiva;
        this.alarmaActiva = alarmaActiva;
        firePropertyChange("alarmaActiva", anterior, alarmaActiva);
        actualitzar();
    }

    public int getHoraAlarma(){
        return horaAlarma;
    }

    public void setHoraAlarma(int horaAlarma){
        int anterior = this.horaAlarma;
        this.horaAlarma = Math.max(0, Math.min(23, horaAlarma));
        firePropertyChange("horaAlarma", anterior, this.horaAlarma);
    }

    public int getMinutAlarma(){
        return minutAlarma;
    }

    public void setMinutAlarma(int minutAlarma){
        int anterior = this.minutAlarma;
        this.minutAlarma = Math.max(0, Math.min(59, minutAlarma));
        firePropertyChange("minutAlarma", anterior, this.minutAlarma);
    }

    public String getMissatgeAlarma(){
        return missatgeAlarma;
    }

    public void setMissatgeAlarma(String missatgeAlarma){
        String anterior = this.missatgeAlarma;
        this.missatgeAlarma = missatgeAlarma;
        firePropertyChange("missatgeAlarma", anterior, missatgeAlarma);
    }
}