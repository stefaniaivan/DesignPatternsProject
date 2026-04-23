package ro.digitalstack.betfair.observer;

public class User implements Observer{
    private String name;
    public User(String name){
        this.name = name;
    }
    @Override
    public void getNotified(String notification) {
        System.out.println("[USER " + name + "] " + notification);
    }
}
