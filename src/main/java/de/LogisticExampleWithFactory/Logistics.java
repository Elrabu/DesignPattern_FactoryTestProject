package de.LogisticExampleWithFactory;

abstract class Logistics {
    //gibt ein Objekt vom Typ Transport zurück
    abstract Transport createTransport();
    //konkrete Methode, Logik für Unterklassen
    void planDelivery() {
        //konkretes Transport Objekt erstellt
        Transport t = createTransport();
        t.deliver();
    }
}
