import database.TabloOlusturucu;
import gui.GirisEkrani;

public class Main {
    public static void main(String[] args) {

        TabloOlusturucu.tablolariKur();


        GirisEkrani ekran = new GirisEkrani();
        ekran.setVisible(true);
    }
}