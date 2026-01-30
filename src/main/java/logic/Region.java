package logic;

import java.util.ArrayList;

import static java.lang.Math.round;

public class Region {
    private String name;
    private ArrayList<Player> playerList;
    private ArrayList<Quest> questList;

    public Region(String name){
        this.setName(name);
        this.playerList = new ArrayList<Player>();
        this.questList = new ArrayList<Quest>();
    }

    public int getPlayerCount(){
        return this.playerList.size();
    }

    public double getRegionRank(){
        if(this.playerList.isEmpty()) {
            return 0;
        } else {
            double totalRank = 0;
            double averageRank = 0;
            for(Player p : this.playerList){
                totalRank += p.getRank();
                averageRank = totalRank / this.playerList.size();
            }
            return Math.round(averageRank * 100.0) / 100.0;
        }
    }

    public ArrayList<Quest> getAvailableQuests(Player viewer){
        ArrayList<Quest> availableQuests = new ArrayList<Quest>();
        for(Quest q : this.questList){
            if(q.getStatus() == Status.AVAILABLE && q.getAuthor() != viewer){
                availableQuests.add(q);
            }
        }
        return availableQuests;
    }

    public void addPlayerToRegion(Player p){
        if(!this.playerList.contains(p)){
            this.playerList.add(p);
        }
    }

    public void addQuestToRegion(Quest q){
        if(!this.questList.contains(q)){
            this.questList.add(q);
        }
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if(name.isBlank()){
            this.name = "Nowhere";
            return;
        }
        this.name = name;
    }

    public ArrayList<Player> getPlayerList() {
        return playerList;
    }

    public void setPlayerList(ArrayList<Player> playerList) {
        this.playerList = playerList;
    }

    public ArrayList<Quest> getQuestList() {
        return questList;
    }

    public void setQuestList(ArrayList<Quest> questList) {
        this.questList = questList;
    }


}
