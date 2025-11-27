package adapter;

import Computer.Hdmi;
import Computer.TV;
import Computer.Vga;

public class HdmiVgaAdapter implements Vga {
    //on utiliser la composition pour faire la communication entre les le TV et UniteCentral
    private Hdmi hdmi;
    @Override
    public void print(String message) {
        System.out.println("==============Adapter===========");
        byte[] data=message.getBytes();
          hdmi.view(data);
        System.out.println("===============/ Adapter=============");


    }

    public void setHdmi(Hdmi hdmi) {
        this.hdmi = hdmi;
    }
}
