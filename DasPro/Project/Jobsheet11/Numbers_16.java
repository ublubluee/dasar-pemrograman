import java.util.Arrays;
public class Numbers_16 {
    public static void main(String[] args) {
        
        int[][] myNumbers = new int[3][];        
        myNumbers[0] = new int[7];

        int[][] salinan = myNumbers;
        salinan[0][0] = 99;
        System.out.println(myNumbers[0][0]);

    }
}
