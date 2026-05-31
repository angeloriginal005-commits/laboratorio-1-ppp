public class Toyota implements IVehicleMaker {

    // Singleton:
    // garante apenas uma instância da Toyota.
    private static Toyota instance;

    private Toyota() {
    }

    public static Toyota getInstance() {

        if (instance == null) {
            instance = new Toyota();
        }

        return instance;
    }

    // Factory Method:
    // responsável por criar veículos da Toyota.
    @Override
    public IVehicle makeVehicle(String modelo) {

        if (modelo.equals("Corolla"))
            return new Corolla();

        if (modelo.equals("Hilux"))
            return new Hilux();

        if (modelo.equals("Etios"))
            return new Etios();

        return null;
    }
}
