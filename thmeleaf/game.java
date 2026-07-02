import java.util.Scanner;
public class game {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int guessNumber=8;
        int guess=0;
        while(guess!=guessNumber){
            System.out.println("guess the number");
                   guess=sc.nextInt();
            if(guess!=guessNumber){
                System.out.println("wrong guess");
            }
        }

        System.out.println("congratulations you passed");
        
    }
    
}
