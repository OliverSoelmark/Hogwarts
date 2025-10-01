package hogwarts.app.ui;
import java.util.ArrayList;
import java.util.Scanner;

    public class TextUi {
        Scanner scan = new Scanner(System.in);
        ArrayList<String> options = new ArrayList<String>();

        public String promptText(String msg) {
            System.out.println(msg);//Stille brugeren et spørgsmål
            String input = scan.nextLine(); //Give brugere et sted at placere sit svar og vente på svaret
            return input;
        }

        public int promptNumeric(String msg) {
            System.out.println(msg);//Stille brugeren et spørgsmål
            String input = scan.nextLine();//Give brugere et sted at placere sit svar og vente på svaret
            int age = Integer.parseInt(input);//Konvertere svaret til et tal
            return age;
        }


        public Object promptChoice (){
            return null;
        }
        public void displayList(ArrayList<String> list, String msg){
            for (String option : options) {
                System.out.println(option);
            }
        }

    }


