package Encapsulation_150126;

/**
 * Nama : AL FAYYADH BIN BOMIEDIN
 * Tarikh : 15 Jan 2026
 * Masa : 9:28:52 am
 */
public class ProjekBerkumpulan_3 {
    
   //Declaration data
   public String name;
   private String idBank;
   private double bakiWang;
   public String bankSemasa;
   
   //Method SET (Perlu ada parameter, guna method void (takde return))
   public void setName(String nama){
       name = nama;
   }
   public void setIdBank(String BankId){
       idBank = BankId;
   }
   public void setBakiWang(double balance){
       bakiWang = balance;
   }
   public void setBankSemasa(String currentBank){
       bankSemasa = currentBank;
   }
   
   //Method GET (Tak perlu parameter, guna method jenis data (ada return))
   public String getName(){
       return name;
   }
   public String getIdBank(){
       return idBank;
   }
   public double getBakiWang(){
       return bakiWang;
   }
   public String getBankSemasa(){
       return bankSemasa;
   }
   
    //Paparkan semua yang dah set
    public static void main(String[] args) {
        
        //TEMPLATE: namaClass namaObjek = new namaClass();
        //Declare objek dahulu
        ProjekBerkumpulan_3 data = new ProjekBerkumpulan_3();
        
        //Panggil method SET untuk tetapkan data
        //Tetapkan dalam parameter, takde sama dengan (=)
        data.setName("Azhar Ghani");
        data.setIdBank("BS101");
        data.setBakiWang(10000.0);
        data.setBankSemasa("May Bank");
        
        //Panggil method GET untuk paparkan data yang telah di-set
        System.out.println(data.getName()+" "+data.getIdBank()+" "+data.getBakiWang()+" "+data.getBankSemasa());
    }
}
