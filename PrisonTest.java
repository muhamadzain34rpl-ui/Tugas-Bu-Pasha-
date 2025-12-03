public class PrisonTest {
    public static void main(String[] args) {

        // ================
        // Latihan 1 Bagian 1
        // ================
       Prisoner bubba = new Prisoner();    
       Prisoner twich = new Prisoner();

       System.out.println(bubba == twich);//false

       Camera remote1 = new Camera();
       remote1.menu();
       
       TV remote2 = new TV();
       remote2.menu();

       bubba.think();
    }//end method main
}//end class PrisonTest
