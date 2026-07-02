//passing arguments
public class arg {
    public static int calculate(int strength){
        return strength*2;
    }
    public static void main(String[] args) {
        int strength=20;
        int villianhealth=100;
        int rem_health=villianhealth-calculate(strength);
        System.out.println(rem_health);
    }
}
