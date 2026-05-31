public class Main {

  public static void main(String[] args) {

    FabricanteCelular samsung = Samsung.getInstance();
    Celular g8 = samsung.constroiCelular("Galaxy8");

    g8.fazLigacao();
    g8.tiraFoto();

    FabricanteCelular apple = Apple.getInstance();
    Celular iphone = apple.constroiCelular("IPhoneX");

    iphone.fazLigacao();
    iphone.tiraFoto();
  }
}