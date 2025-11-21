package de.LogisticExampleWithFactory;

class SeaLogisticsFactory extends Logistics {
    @Override
    Transport createTransport() {
        return new Ship();
    }
}
