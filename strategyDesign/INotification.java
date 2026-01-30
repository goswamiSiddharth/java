abstract interface Ipayment{
    void pay(double amount);
}

abstract interface INotification{
    void notify(String text);
}

class UPI implements Ipayment{
    public void pay(double amount){
        System.out.println("Paying through Upi amt: "+amount);
    }
}

class DebitCard implements Ipayment{
    public void pay(double amount){
        System.out.println("Payment of "+amount+" processing thhrough Debit Card");
    }
}

class NetBanking implements Ipayment{
    public void pay(double amount){
        System.out.println(amount +" amount done using Net Banking");
    }
}

class SMS implements INotification{
    public void notify(String text){
        System.out.println("Sending SMS: "+text);
    }
}
class WhatsApp implements INotification{
    public void notify(String text){
        System.out.println("Sending WhatsApp message: "+text);
    }
}
class Email implements INotification{
    public void notify(String text){
        System.out.println("Sending Email: "+text);
    }
}

class Payment{
    Ipayment p;
    void setPayment(Ipayment p){
        this.p = p;
    }
    void execute(double amount){
        p.pay(amount);
    }
    INotification n;
    void setNotification(INotification n){
        this.n = n;
    }
    void notifier(String text){
        n.notify(text);
    }
}

class Main{
    public static void main(String args[]){
        Payment payment = new Payment();
        payment.setPayment(new UPI());
        payment.execute(250.19);
        payment.setPayment(new DebitCard());
        payment.execute(350.19);
        payment.setPayment(new NetBanking());
        payment.execute(450.19);
        payment.setNotification(new SMS());
        payment.notifier("Payment Done");
    }
}