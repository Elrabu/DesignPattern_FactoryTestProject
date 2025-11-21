package de.LogisticExampleWithFactory;

class RoadLogisticsFactory extends Logistics {
    @Override
    Transport createTransport() {
        return new Truck();
    }
}


