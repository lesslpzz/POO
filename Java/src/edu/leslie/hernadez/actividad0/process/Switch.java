package edu.leslie.hernadez.actividad0.process;

public class Switch {

    private boolean isOn;

    public void prenderSwitch(){
        this.isOn = true;
    }

    private void apagarSwitch(){this.isOn = false; }

    public boolean isOn(){
        return this.isOn;
    }
}
