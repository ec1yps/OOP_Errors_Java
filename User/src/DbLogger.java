public class DbLogger implements Logger{
    public void log(String msg) {
        System.out.println("DB: " + msg);
    }
}