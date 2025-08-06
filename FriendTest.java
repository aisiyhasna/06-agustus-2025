//Driver Class --> butuh butuh main method
public class FriendTest {
    public static void main(String[] args) {
        //membuat object
        Friend adi = new Friend("adi",15,  "programmer", "renang");
        adi.print();

        Friend jasmine = new Friend("jasmine",15, "orang kaya", "main game");
        Friend jane = new Friend( "jane", 15, "pianis", "badminton, berenang");
        Friend zizi = new Friend( "zizi", 16, "ahli it software", "nonton drakor");
        Friend gita = new Friend("gita",  16,  "bekerja diluar negeri",  "mendengarkan music" );
        Friend loren = new Friend( "loren", 15, "pengusaha sukses","bersepeda");
        jasmine.print();
        jane.print();
        zizi.print();
        gita.print();
        loren.print();


    }
}
    