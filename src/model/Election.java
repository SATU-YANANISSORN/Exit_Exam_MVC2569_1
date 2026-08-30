package src.model;

import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.annotations.SerializedName;

public class Election {
    private String id ;
    private String title;
    private String status;
    private ArrayList<Integer> ranking_points;
    private int duplicate_pattern_threshold;
    private ElectionData electionData;
    private Map<VoteCards, Integer> inventory;
    private ArrayList<VoteCards> checking;
    private ArrayList<VoteCards> approved;


   public Election(String id , String title , String status , ArrayList<Integer> ranking_points , int duplicate_pattern_threshold){
        this.id = id;
        this.title = title;
        this.status = status;
        this.ranking_points = ranking_points;
        this.duplicate_pattern_threshold = duplicate_pattern_threshold;
        this.inventory = new HashMap<>();
        this.checking = new ArrayList<>();
        this.approved = new ArrayList<>();
   }

   public Election(){}
   
    public class ElectionData {
        private Election election;
        private List<Officers> officers;
        private List<Candidates> candidates;
        private List<Voters> voters;
        @SerializedName("ballots")
        private List<VoteCards> voteCards;

        public List<Officers> getOfficers(){
            return this.officers;
        }
        public List<Voters> getVoters(){
            return this.voters;
        }
        public List<VoteCards> getVoteCards(){
            return this.voteCards;
        }
        public List<Candidates> getCandidates(){
            return this.candidates;
        }
        
    }


   public void transfromJson(){
        Gson gson = new Gson();

        // ระบุที่อยู่ของไฟล์ JSON
        try (Reader reader = new FileReader("data/seed_data.json")) {
            
            // แปลงข้อมูลจากไฟล์ให้อยู่ในรูปของ Class User
            electionData = gson.fromJson(reader, ElectionData.class);
            // System.out.println(data.toString());
            // Gson prettyGson = new GsonBuilder().setPrettyPrinting().create();
            // System.out.println(prettyGson.toJson(data));

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void setStatus(String status){
        this.status = status;
    }

    public void createInventory(){
        for(int i = 0 ; i < electionData.getVoteCards().size(); i++){
            VoteCards card = electionData.getVoteCards().get(i);
            int count = 1;
            if(!card.isValid()){
                continue;
            }
            for (Map.Entry<VoteCards, Integer> entry : inventory.entrySet()) {
                if (card.equals(entry.getKey())) {
                    entry.setValue(entry.getValue() + 1);
                    count++;
                }
            }
            inventory.put(card,count);
        }
    }

    public void createchecking(){
        for (Map.Entry<VoteCards, Integer> entry : inventory.entrySet()) {
            if(entry.getValue() < this.duplicate_pattern_threshold){
                entry.getKey().setStatus("approved");
                approved.add(entry.getKey());
            }
            else if (entry.getValue() >= this.duplicate_pattern_threshold){
                checking.add(entry.getKey());
            }
        }
    }


    
    


}
