public class Phone {

    private String brand;
    private String model;
    private int battery;
    private int volume;
    private int brightness;
    private int appCount;
    private boolean isOn;
    private boolean isCharging;

    public Phone(String brand, String model) {
        this.brand = brand;
        this.model = model;
        this.battery = 100;
        this.volume = 20;
        this.brightness = 10;
        this.appCount = 10;
        this.isOn = false;
        this.isCharging = false;

    }

   public String getBrand() {
        return brand;
   }
   public String getModel() {
       return model;
   }
   public int getBattery() {
        return battery;
   }
   public int getVolume() {
        return volume;
   }
   public int getBrightness() {
        return brightness;
   }
   public int getAppCount() {
        return appCount;
   }
   public boolean isOn() {
        return isOn;
   }
   public boolean isCharging() {
        return isCharging;
   }

    private void chargeBattery(int amount) {
        battery += amount;

        if(battery > 100) {
            battery = 100;
        }else if (battery < 0 ) {
            battery = 0;

        }
    }
    public void on() {
        if (battery == 0) {
            System.out.println("Battery is empty, please charge your phone!");
            return;
        }
        if(!isOn) {
            System.out.println("Turning on" + brand + " " + model + "...");
            isOn = true;
            chargeBattery(-2);
        }else
            System.out.println("Phone is already on!");

    }
    public void off() {
        if(isOn) {
            System.out.println("Turning off " + brand + " " + model + "...");
            isOn = false;
        }else
            System.out.println("Phone is already off!");
    }
    public void setVolume(int newVolume) {
        if(isOn && newVolume >= 0 && newVolume <= 20) {
            this.volume = newVolume;
            System.out.println("Volume set to: " + volume);
        }else
            System.out.println("Invalid volume value!");
    }
    public void volumeUp() {
        setVolume(volume + 1);
    }
    public void volumeDown() {
        setVolume(volume - 1);
    }

    public void setBrightness(int newBrightness) {
        if(isOn && newBrightness >= 0 && newBrightness <= 10) {
            this.brightness = newBrightness;
            System.out.println("Brightxness set to: " + brightness);
        }else
            System.out.println("Invalid brightness value!");
    }
    public void brightnessUp() {
        setBrightness(brightness + 1);
    }
    public void brightnessDown() {
        setBrightness(brightness - 1);
    }

    public void charge(int amount) {
        if(amount <= 0 ) {
            System.out.println("Charging amount must be positive!");
            return;
        }
        isCharging = true;
        chargeBattery(amount);
        System.out.println("Charging... Battery Level: " + battery + "%");
        isCharging = false;
    }

    public void setAppCount(int newCount) {
        if(!isOn) {
            System.out.println("Phone is off! Cannot change app count!");
            return;
        }
        if (newCount >= 0 && newCount <= 10) {
            this.appCount = newCount;
        }else
            System.out.println("Invalid app count!");
    }

    public void showStatus() {
        System.out.println("===Phone Status===");
        System.out.println("Model        :" + brand + " " + model);
        System.out.println("On           :" + isOn);
        System.out.println("Battery      : " + battery + "%");
        System.out.println("Volume       :" + volume);
        System.out.println("Brightness   :" + brightness);
        System.out.println("App count    :" + appCount);
        System.out.println();
    }
}
