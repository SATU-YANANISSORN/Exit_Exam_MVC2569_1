package src.model;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class VoteCards {
    private String id;
    private String voter_id;
    private ArrayList<String> ranking;
    private Voters voter;
    private String status;

    public VoteCards(String id , String voter_id , ArrayList<String> ranking, Voters voter){
        this.id = id;
        this.voter_id = voter_id;
        this.ranking = ranking;
        this.voter = voter;
        this.status = "waitingforcheck";
    }

    public boolean isValid(){
        if(voter.getActive() == false || voter.isUse() == true || isDuplicate() ){
            return false;
        }
        return true;
    }

    public void setStatus(String newstatus){
        this.status = newstatus;
    }

    private boolean isDuplicate(){
        Set<String> newRanking = new HashSet<>(ranking);
        if (newRanking.size() == ranking.size()) {
            return false;
        }
        return true;
    }

    @Override
    public boolean equals(Object obj) {
        // 1. เช็คว่าเป็น Object ตัวเดียวกันใน Memory หรือไม่
        if (this == obj) return true;
        
        // 2. เช็คว่า obj เป็น null หรือเป็นคลาสคนละประเภทหรือไม่
        if (obj == null || getClass() != obj.getClass()) return false;
        
        // 3. แปลงร่าง (Cast) Object ให้เป็น VoteCards
        VoteCards other = (VoteCards) obj;
        
        // 4. เปรียบเทียบข้อมูลข้างในทีละฟิลด์
        // (List ของ Java มีคุณสมบัติเปรียบเทียบข้อมูลข้างในและลำดับให้อัตโนมัติอยู่แล้ว)
        return Objects.equals(id, other.id) &&
               Objects.equals(voter_id, other.voter_id) &&
               Objects.equals(ranking, other.ranking);
    }
}
