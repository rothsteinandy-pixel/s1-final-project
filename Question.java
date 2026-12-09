import java.util.Collections;
import java.util.ArrayList;
public class Question {

    private String q;
   ArrayList<Integer> Points  = new ArrayList<Integer>();
   ArrayList<String> Answers = new ArrayList<String>();
    
    public Question(String q, String a,  int Ptsa, String b,int Ptsb, String c,   int Ptsc, String d,  int Ptsd ){
        this.q = q; 
        Answers.add(a);
        Points.add(Ptsa);
        Answers.add(b);
        Points.add(Ptsb);
        Answers.add(c);
        Points.add(Ptsc);
        Answers.add(d);
        Points.add(Ptsd);
        Answers.add(q);
        
        
    }

   public void ShuffleAnswers() {
    for (int i = Points.size() - 1; i > 0; i--) {
        int randomIndex = (int) (Math.random() * (i + 1));
        Collections.swap(Answers, i, randomIndex);
        Collections.swap(Points, i, randomIndex);
    }
}


        
}
