// Source code is decompiled from a .class file using FernFlower decompiler (from Intellij IDEA).
package guesthouse;

import java.util.Date;

public class ReservationForm {
   private Date startDate;
   private Date endDate;
   private String reserverName = "";
   private String address = "";
   private String creditCardNo = "";
   private Object existingAddresses;
   private Object reservationFeedbackField;
   private Object customerNameField;
   private Object customerAddressTextArea;
   private Object creditCardNumberField;
   private static final String MSG_INVALID_DATES = "Enter valid dates";
   private static final String MSG_INVALID_NAME = "Enter valid name";
   private static final String MSG_INVALID_ADDRESS = "Enter valid address";

   public ReservationForm() {
   }

   public void confirmReservationButtonActionPerformed() {
      if (this.isValidDates(this.startDate, this.endDate)) {
         if (this.isValidName(this.reserverName)) {
            if (this.isValidAddress(this.address)) {
               if (this.isValidCreditCard(this.existingAddresses, this.creditCardNo)) {
                  String var1 = "Confirmed: Reservation (simulated)";
                  System.out.println("After: " + var1);
                  if (var1 != null && var1.startsWith("Confirmed")) {
                     System.out.println("After: setEnabledMakeReservationPanel(false)");
                  }

               }
            }
         }
      }
   }

   private boolean isValidDates(Date var1, Date var2) {
      if (var1 != null && var2 != null) {
         return true;
      } else {
         System.out.println("Enter valid dates");
         return false;
      }
   }

   private boolean isValidName(String var1) {
      if (var1 != null && !var1.trim().isEmpty()) {
         return true;
      } else {
         System.out.println("Enter valid name");
         System.out.println("After: customerNameField.requestFocus()");
         return false;
      }
   }

   private boolean isValidAddress(String var1) {
      if (var1 != null && !var1.trim().isEmpty()) {
         return true;
      } else {
         System.out.println("Enter valid address");
         System.out.println("After: customerAddressTextArea.requestFocus()");
         return false;
      }
   }

   private boolean isValidCreditCard(Object var1, String var2) {
      if (var1 != null || var2 != null && var2.length() >= 5) {
         return true;
      } else {
         System.out.println("Invalid credit card");
         System.out.println("After: creditCardNumberField.selectAll(); creditCardNumberField.requestFocus()");
         return false;
      }
   }
}
