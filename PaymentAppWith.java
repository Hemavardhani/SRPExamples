interface PaymentMethod{
    String pay(double amount);
}
class CardPayment implements PaymentMethod{
    @Override
    public String pay(double amount)
    {
        return "Amount "+amount+" from Card Payment Method";
    }

}
class UPIPayment implements PaymentMethod{
    @Override
    public String pay(double amount)
    {
        return "Amount "+amount+" from UPI Payment Method";
    }

}
class NetBankingPayment implements PaymentMethod{
    @Override
    public String pay(double amount)
    {
        return "Amount "+amount+" from Net Banking Payment Method";
    }

}
interface PaymentValidator{
    boolean isValid(double amount);
}
class BasicPaymentValidator implements PaymentValidator{
    @Override
    public boolean isValid(double amount)
    {
        return amount>0;
    }


}
interface ReceiptGenerator{
    String generateSlip(String details);
}
class PdfGenerator implements ReceiptGenerator{
    @Override
    public String generateSlip(String details)
    {
        return "/----Receipt Pdf------/"+details+"/----End of Receipt----/";
    }

}
class EmailReceiptGenerator implements ReceiptGenerator {
    @Override
    public String generateSlip(String details) {
        return "Email Receipt: " + details;
    }
}

class PaymentService {
    private PaymentMethod paymentMethod;
    private PaymentValidator validator;
    private ReceiptGenerator receiptGenerator;

    public PaymentService(PaymentMethod paymentMethod, PaymentValidator validator, ReceiptGenerator receiptGenerator) {
        this.paymentMethod = paymentMethod;
        this.validator = validator;
        this.receiptGenerator = receiptGenerator;
    }

    public void makePayment(double amount) {
        if (validator.isValid(amount)) {
            String result = paymentMethod.pay(amount);
            String receipt = receiptGenerator.generateSlip(result);
            System.out.println(receipt);
        } else {
            System.out.println("Invalid payment request.");
        }
    }
}



public class PaymentAppWith {
    public static void main(String[] args) {
        // Create common validator and receipt generator
        PaymentValidator validator = new BasicPaymentValidator();
        ReceiptGenerator receiptGenerator = new PdfGenerator();

        //  Card Payment
        PaymentService cardService = new PaymentService(new CardPayment(), validator, receiptGenerator);
        cardService.makePayment(2500.0);

        //  UPI Payment
        PaymentService upiService = new PaymentService(new UPIPayment(), validator, receiptGenerator);
        upiService.makePayment(1500.0);

        //  NetBanking Payment
        PaymentService netBankingService = new PaymentService(new NetBankingPayment(), validator, receiptGenerator);
        netBankingService.makePayment(3000.0);

        //  Invalid Payment (just to test validator)
        PaymentService invalidService = new PaymentService(new CardPayment(), validator, receiptGenerator);
        invalidService.makePayment(-500.0);
    }
}
