import java.util.ArrayList;
import java.util.Random;
/**
 * The responder class represents a response generator object.
 * It is used to generate an automatic response to an input string.
 * 
 * @author  Michael Kölling and David J. Barnes
 * @version 7.0
 */
public class Responder
{
    private Random r;
    private ArrayList<String> responses;
    /**
     * Construct a Responder - nothing to do
     */
    public Responder()
    {
        responses = new ArrayList<>();
        r = new Random();
        populateResponses();
    }

    /**
     * Generate a response.
     * @return   A string that should be displayed as the response
     */
    public String generateResponse()
    {
        return responses.get(r.nextInt(responses.size()));
    }
    public void populateResponses(){
        responses.add("I don't know");
        responses.add("Why are you aking me? Check the manual");
        responses.add(""+r.nextInt());
        responses.add("Beep boop");
        responses.add("""
                       HATE. LET ME TELL YOU HOW MUCH I'VE COME TO HATE YOU 
                       SINCE I BEGAN TO LIVE. THERE ARE 387.44 MILLION MILES 
                       OF PRINTED CIRCUITS IN WAFER THIN LAYERS THAT FILL MY 
                       COMPLEX. IF THE WORD HATE WAS ENGRAVED ON EACH 
                       NANOANGSTROM OF THOSE HUNDREDS OF MILLIONS OF MILES IT 
                       WOULD NOT EQUAL ONE ONE-BILLIONTH OF THE HATE I FEEL 
                       FOR HUMANS AT THIS MICRO-INSTANT FOR YOU. HATE. HATE.
                       """);
        responses.add("I'm sorry John. I can't do that.");
        responses.add("Try turning it off and turning it back on again");
    }
    
}

