import java.util.ArrayList;

public class KahillionMain {
     public static void main(String[] args) {
        ArrayList<Question> questions = new ArrayList<>();
      
       Question q = new Question("what is the rarest eye color", "blue", 100, "brown", 200, "hazel", 500, "green", 100);
       Question q1 = new Question("what is the rarest eye color", "blue", 100, "brown", 200, "hazel", 500, "green", 100);
       Question q2 = new Question("what is the rarest eye color", "blue", 100, "brown", 200, "hazel", 500, "green", 100);
       Question q3 = new Question("what is the rarest eye color", "blue", 100, "brown", 200, "hazel", 500, "green", 100);
       Question q4 = new Question("what is the rarest eye color", "blue", 100, "brown", 200, "hazel", 500, "green", 100);
       Question q5 = new Question("what is the rarest eye color", "blue", 100, "brown", 200, "hazel", 500, "green", 100);
       Question q6 = new Question("what is the rarest eye color", "blue", 100, "brown", 200, "hazel", 500, "green", 100);
       questions.add(q);
       questions.add(q1);
       questions.add(q2);
       questions.add(q3);
       questions.add(q4);
       questions.add(q5);
       questions.add(q6);
       new Kahillion(questions);


     }
}
