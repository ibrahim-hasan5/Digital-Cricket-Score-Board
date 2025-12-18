
package digitalcricketscoreboard;

public class Team extends RunOverWicket{
    public String teamName;
    
    public String setName(String n){
        teamName=n;
        return teamName;
    }
    
    public String getRun(){
        return String.format("%d",Run);
    }
    
    public String getOver(){
        return String.format("%d.%d",Over,Ball);
    }
    
    public String getWickets(){
        return String.format("%d",Wicket);
    }
    
    public String getExtraRun(){
        return String.format("%d",ExtraRun);
    }
    
    public void addRun(int r){
        Run=Run+r;
    }
    
    public void addWicket(){
        Wicket=Wicket+1;
    }
    
    public void addOver(){
        Over=Over+1;
    }
    public void addball(){
        Ball=Ball+1;
       
        if(Ball==6){
            addOver();
            Ball=0;
        }

    }
    
    public void addExtraRun(int exR){
        ExtraRun = ExtraRun+exR;
    }
    
    public void addRun(String s, int r){
        Run=Run+r;
    }
    
    public String Target(){
        int target= Run+1;
        return String.format("%d",target);
    }
    
    public String setThisOver(String sto){
         if(perballForwideNo==0&&perBall==0){
             s="";
         }

        String pb=sto;
        s=s+pb;
        perBall++;
        perballForwideNo=1;
         if(perBall==6){
            perBall=0;
            perballForwideNo=0;
        }
        
        return s;
        
    }
     public String setThisOver2(String sto, String sto2){
         if(perballForwideNo==0){
             s="";
             perballForwideNo=1;
         }
        String pb=sto+sto2;
        s=s+pb;

        return s;
        
    }
}
