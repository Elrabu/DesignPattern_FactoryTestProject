package de.LogisticExampleWithFactory;

public class LogisticsApp {
    public static void main(String[] args) {
        Logistics roadLogistics = new RoadLogisticsFactory();
        roadLogistics.planDelivery();

        System.out.println("----------------");

        Logistics seaLogistics = new SeaLogisticsFactory();
        seaLogistics.planDelivery();
    }
}
