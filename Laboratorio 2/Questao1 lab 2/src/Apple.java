class Apple implements FabricanteCelular {

    private static Apple instancia;

    private Apple() {}

    public static Apple getInstance() {
        if(instancia == null) {
            instancia = new Apple();
        }
        return instancia;
    }

    @Override
    public Celular constroiCelular(String modelo) {

        if(modelo.equals("IPhoneX"))
            return new IPhoneX();

        if(modelo.equals("IPhoneS"))
            return new IPhoneS();

        return null;
    }
}
