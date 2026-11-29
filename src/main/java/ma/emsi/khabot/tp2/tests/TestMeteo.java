package ma.emsi.khabot.tp2.tests;

import ma.emsi.khabot.tp2.outil.meteo.MeteoTool;

public class TestMeteo {
    public static void main(String[] args) {
        MeteoTool outil = new MeteoTool();
        System.out.println("Pluie prévue à Rabat aujourd'hui et les deux jours suivants : "
                + outil.isPluiePrevue(34.0209, -6.8416, 0, 3));
        System.out.println("Pluie prévue à Rabat à partir de demain pendant trois jours : "
                + outil.isPluiePrevue(34.0209, -6.8416, 1, 3));
    }
}
