import java.util.ArrayList;

public class KahillionMain {
     public static void main(String[] args) {
        ArrayList<Question> questions = new ArrayList<>();
      
       Question q = new Question("what is the rarest blood type", "O+", 100, "A+", 200, "AB-", 500, "Rh-null", 1000);
       Question q1 = new Question("what is the rarest car", "Toyota Corolla", 100, "Honda S2000", 200, "Lexus LFA", 500, "McLaren F1", 1000);
       Question q2 = new Question("what is the rarest eye color", "Blue", 100, "Brown", 200, "Hazel", 500, "Green", 1000);
       Question q3 = new Question("which physial trait is rarest", "being left handed", 100, "synsthesia", 200, "red hair", 500, " different colored eyes", 1000);
       Question q4 = new Question("which baseball feat is rarest", "hitting for the cycle", 100, "no hitter", 200, "perfect game", 500, "unassisted triple play", 1000);
       Question q5 = new Question("Which language has the least native speakers", "Mandarin", 100, "Spanish", 200, "English", 500, "French", 1000);
       Question q6 = new Question("which continent has the fewest recognized sovereign countries", "Africa", 100, "Asia", 200, "North America", 500, "South America", 1000);
       questions.add(q);
       questions.add(q1);
       questions.add(q2);
       questions.add(q3);
       questions.add(q4);
       questions.add(q5);
       questions.add(q6);
       for (Question question : questions) {
    question.ShuffleAnswers();}
       new Kahillion(questions);


     
     }
}
