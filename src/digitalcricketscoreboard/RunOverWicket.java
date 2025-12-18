
package digitalcricketscoreboard;


abstract class RunOverWicket {
    public int Run=0;
    public int Wicket=0;
    public int Over=0;
    public int Ball=0;
    public int ExtraRun=0;
    public int perBall=0;
    public int perballForwideNo=0;
    public String s = "";
    
    public abstract void addRun(int r);
    public abstract void addWicket();
    public abstract void addball();
    public abstract void addExtraRun(int exR);
}