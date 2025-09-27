package jep507;

public class App {

    private void m1(Object obj){
        if (obj instanceof double i) {
            System.out.println("Number is: " + i);
        }
    }

    static void main(String[] args) {
        App app = new App();
        app.m1(34.56);
    }
}
