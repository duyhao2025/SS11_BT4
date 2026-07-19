package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Device[] devices = {
                new SmartPhone(1, "Samsung Galaxy"),
                new Laptop(2, "Dell Inspiron"),
                new Television(3, "Sony Bravia")
        };

        for (Device d : devices) {

            d.turnOn();

            if (d instanceof Connectable) {
                ((Connectable) d).connectWifi();
            }

            if (d instanceof Chargeable) {
                ((Chargeable) d).charge();
            }

            d.turnOff();

            System.out.println("------------------------");
        }
    }
}
