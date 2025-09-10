 class BadPaymentApp {

    public String makePayment(String type, double amount, String receiptType) {
        // Validation logic
        if (amount <= 0) {
            return "Invalid payment request.";
        }

        // Payment logic (all in one method)
        String result = "";
        if (type.equalsIgnoreCase("CARD")) {
            result = "Amount " + amount + " from Card Payment Method";
        } else if (type.equalsIgnoreCase("UPI")) {
            result = "Amount " + amount + " from UPI Payment Method";
        } else if (type.equalsIgnoreCase("NETBANKING")) {
            result = "Amount " + amount + " from Net Banking Payment Method";
        } else if (type.equalsIgnoreCase("CRYPTO")) {
            //  new feature → modify this class every time
            result = "Amount " + amount + " from Crypto Payment Method";
        } else {
            return "Unsupported payment type: " + type;
        }

        // Receipt logic (all hardcoded here too)
        String receipt = "";
        if (receiptType.equalsIgnoreCase("PDF")) {
            receipt = "/----Receipt Pdf------/\n" + result + "\n/----End of Receipt----/";
        } else if (receiptType.equalsIgnoreCase("EMAIL")) {
            // new feature → again modify this class
            receipt = "[Email Receipt]\n" + result + "\n[End of Email]";
        } else if (receiptType.equalsIgnoreCase("SMS")) {
            // again add here
            receipt = "SMS Receipt :: " + result;
        } else {
            return "Unsupported receipt type: " + receiptType;
        }

        return receipt;
    }
}

public class PaymentAppWithout {
    public static void main(String[] args) {
        BadPaymentApp app = new BadPaymentApp();

        String cardReceipt = app.makePayment("CARD", 2500.0, "PDF");
        String upiReceipt = app.makePayment("UPI", 1500.0, "EMAIL");
        String cryptoReceipt = app.makePayment("CRYPTO", 8000.0, "SMS");
        String invalid = app.makePayment("CARD", -500.0, "PDF");

        // Here we have the results in variables
        // but all logic lives in one single god-class.
    }
}

