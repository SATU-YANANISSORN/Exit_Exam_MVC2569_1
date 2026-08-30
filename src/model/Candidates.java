package src.model;

public class Candidates {
    private String id;
    private String name;
    private int score;

    public Candidates(String id , String name){
        this.id = id;
        this.name = name;
        this.score = 0;
    }

    public void addScore(int moreScore){
        this.score += moreScore;
    }

    public int getScore(){
        return this.score;
    }
}
