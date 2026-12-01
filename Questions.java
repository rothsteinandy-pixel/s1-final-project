public class Questions {

    private String q;
   ArrayList<Integer> Points  = new ArrayList<String>();
    ArrayList<String> Answers = new ArrayList<String>();
    
    public Questions(String q, String a, String b, String c, String d, int Ptsa, int Ptsb, int Ptsc, int Ptsd ){
        this.q = q; 
        Answers.add(a);
        Points.add(Ptsa);
        Answers.add(b);
        Points.add(Ptsb);
        Answers.add(c);
        Points.add(Ptsc);
        Answers.add(d);
        Points.add(Ptsd);
        
    }

    public void ShuffleAnswers(){
    int i = 0
        while(i< Answers.size()){
        int RandomIndex = (int)(Math.random()* answers.size());
        
        
        String tempAnswer = answers.get(i);
        Answers.set(i, answers.get(randomIndex));
        Answers.set(randomIndex, tempAnswer);

        
        int tempPoints = points.get(i);
        Points.set(i, points.get(randomIndex));
        Points.set(randomIndex, tempPoints);
        i++;
    }

    public String getQuestion(){
            return q;
        }

    public ArrayList<String> getAnswers(){
        return Answers
            }
        
    public int getPointsForChoice(int index) {
        return points.get(index);
    }
        
}
