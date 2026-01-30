interface Payment{
    void pay(double amount);
}

class RazorpayApi{
    public void makePayment(double amount){
        System.out.println("Payment of " + amount + " made using Razorpay.");
    }
}

class RazorpayAdapter implements Payment{
    RazorpayApi razorpayApi;
    RazorpayAdapter(RazorpayApi razorpayApi){
        this.razorpayApi = razorpayApi;
    }
    public void pay(double amount){
        razorpayApi.makePayment(amount);

    }
}

class Main{
    public static void main(String args[]){
        Payment payment = new RazorpayAdapter(new RazorpayApi());
        payment.pay(500.2);
    }
}