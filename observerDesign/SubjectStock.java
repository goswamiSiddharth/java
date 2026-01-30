  import java.util.*;

  abstract interface SubjectStock{
    void addObservers(Observer o);
    void removeObservers(Observer o);
    void notifyObservers();
}

  interface Observer{
    void updateObserver(double price);
}

class Stock implements SubjectStock{
     List<Observer> list = new ArrayList<>();
     double price;

      public double getPrice(){
        return price;
      }

      public void setPrice(double price){
        this.price = price;
        notifyObservers();
      }

      public void addObservers(Observer o){
        list.add(o);
      }

      public void removeObservers(Observer o){
        list.remove(o);
      }

      public void notifyObservers(){
        for(Observer o : list){
            o.updateObserver(price);
        }
      }

       static class InvestorA implements Observer{
        public void updateObserver(double price){
            System.out.println("Inverstor A notified with updated stock price "+price);
        }
      }

       static class InvestorB implements Observer{
        public void updateObserver(double price){
            System.out.println("Inverstor B notified with updated stock price "+price);
        }
      }

      class Main{

        public static void main(String args[]){
            Stock stock = new Stock();
            Observer inv1 = new InvestorA();
            Observer inv2 = new InvestorB();

            stock.addObservers(inv1);
            stock.addObservers(inv2);

            stock.setPrice(100.0);
            
            // stock.getPrice();
            
            stock.removeObservers(inv2);
            stock.setPrice(120.0);

            // stock.notifyObservers();
        }
      }
}