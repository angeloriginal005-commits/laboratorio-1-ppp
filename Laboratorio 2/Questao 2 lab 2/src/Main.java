public class Main {

    public static void main(String[] args) {

        // Obtém a única instância da Toyota (Singleton)
        IVehicleMaker toyota = Toyota.getInstance();

        // Cria um Corolla através da fábrica (Factory Method)
        IVehicle corolla = toyota.makeVehicle("Corolla");

        corolla.start();
        corolla.drive();
        corolla.stop();

        System.out.println();

        // Obtém a única instância da Honda (Singleton)
        IVehicleMaker honda = Honda.getInstance();

        // Cria um Civic através da fábrica (Factory Method)
        IVehicle civic = honda.makeVehicle("Civic");

        civic.start();
        civic.drive();
        civic.stop();
    }
}
