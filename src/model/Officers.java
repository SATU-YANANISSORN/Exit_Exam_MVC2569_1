package src.model;

public class Officers {
    private String id;
    private String name;
    
    public Officers(String id , String name){
        this.id = id;
        this.name = name;
    }

    public String getId(){
        return this.id;
    }

    public String getName(){
        return this.name;
    }
}
