public class Toshiba implements Laptop{
    private int volume= 50;
    private boolean ispowerOn = false;

    public void powerOn() {
        ispowerOn = true;
        System.out.println("Laptop nyala");
    }
    public void powerOff() {
        ispowerOn = false;
        System.out.println("Laptop mati");
    }
    public void volumeUp(){
        if (ispowerOn) {
            volume += 10;
            System.out.println("volume Asus :" + volume);
        }else {
            System.out.println("nyalakan laptop terlebih dahulu");
        }
    }
    public void volumeDown(){
        if (ispowerOn) {
            volume -= 10;
            System.out.println("volume Asus :" + volume);
        }else {
            System.out.println("nyalakan laptop terlebih dahulu");
        }
    }
}