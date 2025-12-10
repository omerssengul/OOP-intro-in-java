public class PhoneEncapsulation {
    public static void main(String[] args) {
        Phone p = new Phone("Apple", "iPhone 16");

        p.on();
        p.setVolume(10);
        p.setBrightness(10);
        p.setAppCount(5);
        p.showStatus();
        p.off();
    }
}