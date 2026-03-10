public class Main {
   public static void main(String[] args) {
    ERyder bike1 = new ERyder("B729",60, true,5.2 , "user_jane","10000000000");
    bike1.printRideDetails(10);
    ERyder bike2 = new ERyder("B824",85,true,100.0f , 20 , 11.0 , "user_jerry" , "3000000000");
    bike2.ride();
    bike2.printRideDetails(20);
}
}




