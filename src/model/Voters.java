package src.model;

public class Voters {
    private String id;
    private String name;
    private Boolean active;
    private Boolean use;

    public Voters(String id , String name , Boolean active) {
        this.id = id;
        this.name = name;
        this.active = active;
        this.use = false;
    }

    void swipActive(){
        this.active = !this.active;
    }

    boolean getActive(){
        return this.active;
    }

    boolean isUse(){
        return this.use;
    }

    void setUse(boolean use){
        this.use = use;
    }
}
