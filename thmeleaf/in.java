public class in{
    static double side;

    public static void side(){
        side=4.6;

    }
    public static  double area(){
       double area=side*side;
       return area;
    }
    public static void main(String[] args) {
        side();
        double area=area();
        System.out.println("the area of square is:"+area);
    }
}