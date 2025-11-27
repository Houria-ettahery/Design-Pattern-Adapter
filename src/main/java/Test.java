import Computer.*;
import adapter.HdmiVgaAdapter;
import adapter.HdmiVgaAdapterH;

public class Test {
    public static void main(String[] args) {
        UniteCentre uniteCentre=new UniteCentre();
        uniteCentre.setVga(new Ecran());
        uniteCentre.print("Bonjour");
        uniteCentre.setVga(new VideoProjecteur());
        uniteCentre.print("Bonjour");


        HdmiVgaAdapter hdmiVgaAdapter=new HdmiVgaAdapter();

        hdmiVgaAdapter.setHdmi(new TV());
        System.out.println( hdmiVgaAdapter);
        uniteCentre.setVga(new HdmiVgaAdapter());
        hdmiVgaAdapter.print("Bonsoir Master II-BDCC Design pattern");




        HdmiVgaAdapterH hdmiVgaAdapterH=new HdmiVgaAdapterH();
        uniteCentre.setVga(hdmiVgaAdapterH);
        hdmiVgaAdapterH.print("Test");

        uniteCentre.setVga(new SuperVP());
        uniteCentre.print("Hello");

        HdmiVgaAdapter hdmiVgaAdapter1=new HdmiVgaAdapter();
        hdmiVgaAdapter1.setHdmi(new SuperVP());
        uniteCentre.setVga(hdmiVgaAdapter1 );
        System.out.println("Bonjour");






    }

}
