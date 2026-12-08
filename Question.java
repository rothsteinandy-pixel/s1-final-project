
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
        ShuffleAnswers();
        
    }

    public void ShuffleAnswers(){
    int i = 0;
        while(i< Answers.size()){
        int RandomIndex = (int)(Math.random()* Points.size());
        
        
        String tempAnswer = Answers.get(i);
        Answers.set(i, Answers.get(RandomIndex));
        Answers.set(RandomIndex, tempAnswer);

        
        int tempPoints = Points.get(i);
        Points.set(i, Points.get(RandomIndex));
        Points.set(RandomIndex, tempPoints);
        i++;
    }
}

    public String getQuestion(){
            return q;
        }

    public ArrayList<String> getAnswers(){
        return Answers;
            }
        
    public int getPointsForChoice(int index) {
        return Points.get(index);
    }
    
        
}
