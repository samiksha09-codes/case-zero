package miniproject;

public class CrimeGame {
    public static void main(String[] args) throws Exception {
        WebServer.start();
        Thread.currentThread().join();
    }
}