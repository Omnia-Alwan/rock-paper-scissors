import java.util.Scanner;
class ino{
    private int age;
    public void hello(int x){
        age=x;
    }
    public void hello(){
        System.out.println(age);
    }
}
class sai extends ino{

}
public class Main  {

            public static void main(String args[]) {

                /*Scanner s= new Scanner(System.in);
                System.out.println("Enter your move (0.paper/1.scissors/2.rock)");
                String playerMove= s.nextLine();

                int computerMove= (int) (Math.random()*3);
                String cmove="";
                switch (computerMove){
                    case 0:
                        cmove="paper";
                        break;
                    case 1:
                        cmove="scissors";
                        break;
                    case 2:
                        cmove="rock";
                        break;
                    default:
                        break;
                }

                if(playerMove.equals(cmove)){
                    System.out.println("That's a draw!");
                }else if(playerMove.equals("paper")&&cmove.equals("rock")||
                        playerMove.equals("scissors")&&cmove.equals("paper")||
                        playerMove.equals("rock")&&cmove.equals("scissors")){
                    System.out.println("You won, NOT NEXT TIME THO!! >:(");
                }else{
                    System.out.println("I WON, HEHEHEHHEHEHE6^^^^^");
                }
                System.out.println("Computer chose "+cmove);*/
                sai s= new sai();
                s.hello(10);
                s.hello();
            }


}