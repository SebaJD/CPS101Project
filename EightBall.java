import java.util.Scanner;
import javax.swing.JOptionPane;

public class EightBall {
    public static void main(String[] args) {

        Scanner question = new Scanner(System.in);

        String[] response = new String[6];

        response[0] = "Yes";
        response[1] = "Most Likely";
        response[2] = "Maybe";
        response[3] = "Ask Again Later";
        response[4] = "Don't Count On It";
        response[5] = "No";

        


        //prompt loop
        for(int i=0; i<21; i++) {

            String randomResponse = response[(int) (Math.floor(Math.random() * (response.length)))];

           
            var asker = JOptionPane.showInputDialog("Ask a question or leave blank to close");

           
            if(response.length == 21 || asker.contains("")) {

                System.out.println("end");
                break;
            }

             
            JOptionPane.showMessageDialog(null, randomResponse);

        }
        
    }
}