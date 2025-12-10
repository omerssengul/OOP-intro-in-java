public class Television {

    private int channel;
    private int volume;
    private boolean isOpen;

    public void on() {
        if(isOpen == false) {
            System.out.println("Television is turning on.");
        }else
            System.out.println("Tv is already on.");
        isOpen = true;
    }
    public void off() {
        if(isOpen == true) {
            System.out.println("Television is turning off.");
        }else
            System.out.println("Tv is already off.");
        isOpen = false;
    }

    public int getChannel() {
        return channel;
    }

    public int getVolume() {
        return volume;
    }

    public void setChannel(int newChannelNumber) {
        if(isOpen && newChannelNumber > 0 && newChannelNumber < 500) {
            channel = newChannelNumber;
        }else
            System.out.println("Tv is off or you have entered invalid channel number!");
    }
    public void setVolume(int volume) {
        if(isOpen && volume > 0 && volume < 20){
            this.volume = volume;
        }else
            volume = 1;

    }

    public void show() {
        System.out.println("Tv is on: " + isOpen + " " + "Channel number is: " + channel + "Volume level is: " + volume);
    }
}