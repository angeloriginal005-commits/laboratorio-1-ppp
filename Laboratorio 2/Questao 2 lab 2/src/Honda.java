public class Honda implements IVehicleMaker {

    // Singleton:
    // garante apenas uma instância da Honda.
    private static Honda instance;

    private Honda() {
    }

    public static Honda getInstance() {

        if (instance == null) {
            instance = new Honda();
        }

        return instance;
    }

    // Factory Method:
    // responsável por criar veículos da Honda.
    @Override
    public IVehicle makeVehicle(String modelo) {

        if (modelo.equals("City"))
            return new City();

        if (modelo.equals("Civic"))
            return new Civic();

        if (modelo.equals("Fit"))
            return new Fit();

        return null;
    }
}
