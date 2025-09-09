
package guesthouse;

import java.util.Date;

public class ReservationFormBefore {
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
   private Object guestHouseName;
   private Object roomType;
   private Object multiLineAddress;

   public ReservationFormBefore() {
   }

   public void confirmReservationButtonActionPerformed() {
      if (this.startDate != null && this.endDate != null) {
         if (this.reserverName.equals("")) {
            System.out.println("Before: Enter valid name");
            System.out.println("Before: customerNameField.requestFocus()");
         } else if (this.address.equals("")) {
            System.out.println("Before: Enter valid address");
            System.out.println("Before: customerAddressTextArea.requestFocus()");
         } else if (this.existingAddresses == null && !this.isValidCreditCardNumberFormat(this.creditCardNo)) {
            System.out.println("Before: " + this.creditCardNumberFormatError(this.creditCardNo));
            System.out.println("Before: creditCardNumberField.selectAll(); creditCardNumberField.requestFocus()");
         } else {
            String var1 = this.makeReservation(this.guestHouseName, this.startDate, this.endDate, this.roomType, this.reserverName, this.multiLineAddress, this.creditCardNo);
            System.out.println("Before: " + var1);
            if (var1 != null && var1.length() >= 9 && var1.substring(0, 9).equals("Confirmed")) {
               System.out.println("Before: setEnabledMakeReservationPanel(false)");
            }
         }
      } else {
         System.out.println("Before: Enter valid dates");
      }

   }

   private boolean isValidCreditCardNumberFormat(String var1) {
      return var1 != null && var1.length() >= 5;
   }

   private String creditCardNumberFormatError(String var1) {
      return "Invalid credit card format for: " + var1;
   }

   private String makeReservation(Object var1, Date var2, Date var3, Object var4, String var5, Object var6, String var7) {
      return "Confirmed: Reservation (simulated)";
   }
}
