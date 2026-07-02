public class car{
    int speed;
    String color;
    void display(){
        System.out.println("the color of car is:"+color+"with speed of:"+speed);
    }
    public static void main(String[] args) {
        car car1=new car();
        car1.color="red";
        car1.speed=80;
        car car2=new car();
        car2.color="blue";
        car2.speed=110;
        car1.display();
        car2.display();
    }
}