public class hello{
    public static void main(String[] args){
        String name="charlie";
        int length=name.length();
        char letter=name.charAt(2);
        System.out.println("your name has"+length+"with"+letter);
    String part=name.substring(1,4);
    System.out.println(""+part);
    String f1="banana";
    String f2="BANANA";
    boolean res=f1.equals(f2);
    System.out.println(""+res);
    //replace
    String fruit1=f1.replace("banana","rambutan");
    System.out.println(""+fruit1);
    }
}