// Abstract creator
public abstract class Logistics {
    // Factory Method
    public abstract Transport createTransport();

    // Business logic that uses the product
    public void planDelivery() {
        Transport transport = createTransport();
        transport.deliver();
    }
}

