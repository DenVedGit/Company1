public class Company {

   private String title;
   private int debit;
   private int credit;
   private int taxSystem;

   public Company(String t, int d, int c, int tx) {
       this.title = t;
       this.debit = d;
       this.credit = c;
       this.taxSystem = tx;
   }

   public String getTitle() {
       return title;
   }


}

