package com.skillsoft.inheritance;

public class Inheritance {

    public static void main(String[] args) {
        WashingMachine washingMachine = new WashingMachine();
        FrontLoadingAutomatic frontLoadingAutomatic = new FrontLoadingAutomatic();
        FrontLoadingManual frontLoadingManual = new FrontLoadingManual();
        FrontLoadingSemiAutomatic frontLoadingSemiAutomatic = new FrontLoadingSemiAutomatic();

        System.out.println("WashingMachine loadingType: " + washingMachine.loadingType);
        System.out.println("FrontLoadingAutomatic loadingType: " + frontLoadingAutomatic.loadingType);
        System.out.println("FrontLoadingManual loadingType: " + frontLoadingManual.loadingType);
        System.out.println("FrontLoadingSemiAutomatic loadingType: " + frontLoadingSemiAutomatic.loadingType);
    }
}
