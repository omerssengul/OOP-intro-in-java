public class Encapsulation {
    public static void main(String[] args) {

        Television tv = new Television();
        tv.on();
        tv.setVolume(15);
        tv.setChannel(20);
        tv.off();

        tv.show();
    }
}