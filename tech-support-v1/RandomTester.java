import java.util.Random;
import java.util.ArrayList;

/**
 * Write a description of class RandomTester here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class RandomTester
{
    // instance variables - replace the example below with your own
    private Random r;

    /**
     * Constructor for objects of class RandomTester
     */
    public RandomTester()
    {
        // initialise instance variables
        r = new Random();
    }

    /**
     * An example of a method - replace this comment with your own
     *
     * @param  y  a sample parameter for a method
     * @return    the sum of x and y
     */
    public void printOneRandom()
    {
        // put your code here
        System.out.println(r.nextInt());
    }
    public void printMultiRandom(int howMany){
        for(int i=0;i<howMany;i++){
            System.out.println(r.nextInt());
        }
    }
    public void randomRandoms(){
        printMultiRandom(r.nextInt(10));
    }
    public int throwDice(){
        return r.nextInt(6)+1;
    }
    public String getResponse(){
        ArrayList<String> responses = new ArrayList<>();
        responses.add("yes");
        responses.add("no");
        responses.add("maybe");
        return responses.get(r.nextInt(responses.size()));
    }
    public int randomIncludeMax(int max){
        return r.nextInt(max)+1;
    }
    public int randomIncludeMaxMin(int min,int max){
        return r.nextInt(max+1-min)+min;
    }
}
