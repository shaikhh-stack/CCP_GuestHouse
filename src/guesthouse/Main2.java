// Source code is decompiled from a .class file using FernFlower decompiler (from Intellij IDEA).
package guesthouse;

public class Main2 {
   public Main2() {
   }

   public static void main(String[] var0) {
      System.out.println("=== Q2 TEST START ===");
      System.out.println("\n-- Running BEFORE (messy) version --");
      ReservationFormBefore var1 = new ReservationFormBefore();
      var1.confirmReservationButtonActionPerformed();
      System.out.println("\n-- Running AFTER (refactored) version --");
      ReservationForm var2 = new ReservationForm();
      var2.confirmReservationButtonActionPerformed();
      System.out.println("\n=== Q2 TEST END ===");
   }
}
