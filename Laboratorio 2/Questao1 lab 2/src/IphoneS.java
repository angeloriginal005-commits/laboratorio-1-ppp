class IPhoneS implements Celular {

    @Override
    public void fazLigacao() {
        System.out.println("IPhoneS realizando ligação");
    }

    @Override
    public void tiraFoto() {
        System.out.println("IPhoneS tirando foto");
    }
}
