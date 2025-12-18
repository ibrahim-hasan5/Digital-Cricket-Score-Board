package digitalcricketscoreboard;

import java.awt.Color;
import java.awt.Container;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;


public class myScoreBoard extends JFrame implements ActionListener {
   
    Team teamNum1=new Team();
    Team teamNum2=new Team();
    int c=0;
    int c2=0;
   
    JLabel team1, team2, batting,balling,run,wickets,thisover,over,extra,options,target,summary,winner,score;
    JButton start,b0,b1,b2,b3,b4,b5,b6,w,wd0,wd1,wd2,wd3,wd4,n0,n1,n2,n3,n4,n5,n6,newmatch,secIng;
    JTextField t1,t2,bat,ball,r,wic,to,o,er,tar,win,sumteam1,sumteam2;
   
   
    public myScoreBoard(){
        super("SCORE BOARD");
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        setBounds(200,80,900,600);
        Container c=getContentPane();
        c.setBackground(Color.gray);
       
        //line1
        team1=new JLabel("TEAM:1");
        t1=new JTextField();
        team2=new JLabel("TEAM:2");
        t2=new JTextField();
        start=new JButton("START");
        add(team1);
        add(team2);
        add(t1);
        add(t2);
        add(start);
        team1.setBounds(220, 180, 100, 60);
        t1.setBounds(270, 180, 120, 50);
        team2.setBounds(450, 180, 100, 60);
        t2.setBounds(500, 180, 120, 50);
        start.setBounds(380, 280, 100, 60);
       
        score=new JLabel("CRICKET SCORE BOARD");
        add(score);
        score.setBounds(360, 10, 700, 40);
       
       
        //line2
        batting=new JLabel("BATTING:");
        bat=new JTextField();
        balling=new JLabel("BALLING:");
        ball=new JTextField();
        add(batting);
        add(bat);
        add(balling);
        add(ball);
        bat.setEditable(false);
        ball.setEditable(false);
        batting.setBounds(10, 60, 90, 40);
        bat.setBounds(70, 60, 70, 30);
        balling.setBounds(460, 60, 100, 40);
        ball.setBounds(520, 60, 70, 30);
       
       
       
        //line3
        run=new JLabel("RUN:");
        r=new JTextField();
        wickets=new JLabel("WICKETS:");
        wic=new JTextField();
        thisover=new JLabel("THIS OVER:");
        to=new JTextField();
        add(run);
        add(r);
        add(wickets);
        add(wic);
        add(thisover);
        add(to);
        run.setBounds(10, 100, 80,30 );
        r.setBounds(50,100,70,30);
        wickets.setBounds(130,100,80,30);
        wic.setBounds(190,100,70,30);
        thisover.setBounds(460,100,120,30);
        to.setBounds(530,100,280,30);
        r.setEditable(false);
        wic.setEditable(false);
        to.setEditable(false);
       
        //line4
        over=new JLabel("OVER:");
        o=new JTextField();
        extra =new JLabel("EXTRA RUN:");
        er=new JTextField();
        add(over);
        add(o);
        add(extra);
        add(er);
        over.setBounds(10,140,80,30);
        o.setBounds(50,140,70,30);
        extra.setBounds(460,140,120,30);
        er.setBounds(535,140,70,30);
        o.setEditable(false);
        er.setEditable(false);
       
        //options
        options=new JLabel("OPTIONS:");
        b0=new JButton("0");
        b1=new JButton("1");
        b2=new JButton("2");
        b3=new JButton("3");
        b4=new JButton("4");
        b5=new JButton("5");
        b6=new JButton("6");
        wd0=new JButton("WD0");
        wd1=new JButton("WD1");
        wd2=new JButton("WD2");
        wd3=new JButton("WD3");
        wd4=new JButton("WD4");
        n0=new JButton("NB0");
        n1=new JButton("NB1");
        n2=new JButton("NB2");
        n3=new JButton("NB3");
        n4=new JButton("NB4");
        n5=new JButton("NB5");
        n6=new JButton("NB6");
        w=new JButton("WICKET");
        add(options);
        add(b0);
        add(b1);
        add(b2);
        add(b3);
        add(b4);
        add(b5);
        add(b6);
        add(wd0);
        add(wd1);
        add(wd2);
        add(wd3);
        add(wd4);
        add(n0);
        add(n1);
        add(n2);
        add(n3);
        add(n4);
        add(n5);
        add(n6);
        add(w);
        options.setBounds(10,220,80,30);
        b0.setBounds(10,260,50,50);
        b1.setBounds(70,260,50,50);
        b2.setBounds(130,260,50,50);
        b3.setBounds(190,260,50,50);
        b4.setBounds(250,260,50,50);
        b5.setBounds(10,320,50,50);
        b6.setBounds(70,320,50,50);
        w.setBounds(130,320,80,50);
        wd0.setBounds(10,380,70,50);
        wd1.setBounds(90,380,70,50);
        wd2.setBounds(170,380,70,50);
        wd3.setBounds(250,380,70,50);
        wd4.setBounds(330,380,70,50);
        n0.setBounds(10,440,70,50);
        n1.setBounds(90,440,70,50);
        n2.setBounds(170,440,70,50);
        n3.setBounds(250,440,70,50);
        n4.setBounds(330,440,70,50);
        n5.setBounds(10,500,70,50);
        n6.setBounds(90,500,70,50);
       
        //others
        target = new JLabel("TARGET:");
        tar = new JTextField();
        add(target);
        add(tar);
        target.setBounds(460,220,80,30);
        tar.setBounds(530,220,70,30);
        tar.setEditable(false);
       
        summary = new JLabel("SUMMARY:");
        add(summary);
        summary.setBounds(460,250,80,30);
       
        sumteam1 = new JTextField();
        sumteam2 = new JTextField();
        add(sumteam1);
        add(sumteam2);
        sumteam1.setBounds(480,280,280,30);
        sumteam2.setBounds(480,320,280,30);
        sumteam1.setEditable(false);
        sumteam2.setEditable(false);
       
        winner = new JLabel("WINNER:");
        win = new JTextField();
        add(winner);
        add(win);
        winner.setBounds(530,380,100,30);
        win.setBounds(585,380,80,30);
        win.setEditable(false);
       
        newmatch=new JButton("NEW MATCH");
        add(newmatch);
        newmatch.setBounds(680,480,150,50);
       
        secIng= new JButton("START SEC INNINGS");
        add(secIng);
        secIng.setVisible(false);
       
       
        //actionListen
        start.addActionListener(this);
        b0.addActionListener(this);
        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);
        b4.addActionListener(this);
        b5.addActionListener(this);
        b6.addActionListener(this);
        w.addActionListener(this);
        wd0.addActionListener(this);
        wd1.addActionListener(this);
        wd2.addActionListener(this);
        wd3.addActionListener(this);
        wd4.addActionListener(this);
        n0.addActionListener(this);
        n1.addActionListener(this);
        n2.addActionListener(this);
        n3.addActionListener(this);
        n4.addActionListener(this);
        n5.addActionListener(this);
        n6.addActionListener(this);
        newmatch.addActionListener(this);
        secIng.addActionListener(this);
       

        SetVisibleFalse();
        summary.setVisible(false);
        sumteam1.setVisible(false);
        sumteam2.setVisible(false);
        winner.setVisible(false);
        win.setVisible(false);
        newmatch.setVisible(false);
       
    }
   
     public void actionPerformed(ActionEvent e){
       
        if(e.getSource()==start){
           bat.setText( teamNum1.setName(t1.getText()));
           ball.setText( teamNum2.setName(t2.getText()));
           r.setText(teamNum1.getRun());
           wic.setText(teamNum1.getWickets());
           o.setText(teamNum1.getOver());
           er.setText(teamNum1.getExtraRun());
           c=0;
           c2=0;
           
           
            batting.setVisible(true);
            bat.setVisible(true);
            balling.setVisible(true);
            ball.setVisible(true);
            run.setVisible(true);
            r.setVisible(true);
            wickets.setVisible(true);
            wic.setVisible(true);
            thisover.setVisible(true);
            to.setVisible(true);
            over.setVisible(true);
            o.setVisible(true);
            extra.setVisible(true);
            er.setVisible(true);
            options.setVisible(true);
            b0.setVisible(true);
            b1.setVisible(true);
            b2.setVisible(true);
            b3.setVisible(true);
            b4.setVisible(true);
            b5.setVisible(true);
            b6.setVisible(true);
            w.setVisible(true);
            wd0.setVisible(true);
            wd1.setVisible(true);
            wd2.setVisible(true);
            wd3.setVisible(true);
            wd4.setVisible(true);
            n0.setVisible(true);
            n1.setVisible(true);
            n2.setVisible(true);
            n3.setVisible(true);
            n4.setVisible(true);
            n5.setVisible(true);
            n6.setVisible(true);
            target.setVisible(true);
            tar.setVisible(true);
            summary.setVisible(true);
            sumteam1.setVisible(true);
            sumteam2.setVisible(true);
            winner.setVisible(true);
            win.setVisible(true);
            newmatch.setVisible(true);
           
           
            team1.setVisible(false);
            team2.setVisible(false);
            t1.setVisible(false);
            t2.setVisible(false);
            start.setVisible(false);
           
            summary.setBounds(460,250,80,30);
            sumteam1.setBounds(480,280,280,30);
            sumteam2.setBounds(480,320,280,30);
            winner.setBounds(530,380,100,30);
            win.setBounds(585,380,80,30);
        }
        else if(e.getSource()==newmatch){
            teamNum1.Ball=0;
            teamNum1.ExtraRun=0;
            teamNum1.Over=0;
            teamNum1.Run=0;
            teamNum1.Wicket=0;
            teamNum1.perBall=0;
            teamNum1.perballForwideNo=0;
            teamNum1.s="";
            teamNum1.teamName="";
           
            teamNum2.Ball=0;
            teamNum2.ExtraRun=0;
            teamNum2.Over=0;
            teamNum2.Run=0;
            teamNum2.Wicket=0;
            teamNum2.perBall=0;
            teamNum2.perballForwideNo=0;
            teamNum2.s="";
            teamNum2.teamName="";
            t1.setText("");
            t2.setText("");
            to.setText("");
            tar.setText("");
            sumteam1.setText("");
            sumteam2.setText("");
            win.setText("");
           
           
            team1.setVisible(true);
            team2.setVisible(true);
            t1.setVisible(true);
            t2.setVisible(true);
            start.setVisible(true);
           
            SetVisibleFalse();
           
            summary.setVisible(false);
            sumteam1.setVisible(false);
            sumteam2.setVisible(false);
            winner.setVisible(false);
            win.setVisible(false);
            newmatch.setVisible(false);
            secIng.setVisible(false);
           
        }
       
        //forTeam1
        else if((teamNum1.Wicket!=5||teamNum1.Over!=4)&&c==0){
        if(e.getSource()==b0){
           
            teamNum1.addRun(0);
            teamNum1.addball();
            to.setText(teamNum1.setThisOver("0, "));
           
        }
       
       
        else if(e.getSource()==b1){
            teamNum1.addRun(1);
            teamNum1.addball();
            to.setText(teamNum1.setThisOver("1, "));
        }
       
       
        else if(e.getSource()==b2){
            teamNum1.addRun(2);
            teamNum1.addball();
           to.setText(teamNum1.setThisOver("2, "));
        }
       
       
        else if(e.getSource()==b3){
            teamNum1.addRun(3);
            teamNum1.addball();
            to.setText(teamNum1.setThisOver("3, "));
        }
       
       
        else if(e.getSource()==b4){
            teamNum1.addRun(4);
            teamNum1.addball();
            to.setText(teamNum1.setThisOver("4, "));
        }
       
       
        else if(e.getSource()==b5){
            teamNum1.addRun(5);
            teamNum1.addball();
            to.setText(teamNum1.setThisOver("5, "));
        }
       
       
        else if(e.getSource()==b6){
            teamNum1.addRun(6);
            teamNum1.addball();
            to.setText(teamNum1.setThisOver("6, "));
        }
        else if(e.getSource()==w){
            teamNum1.addWicket();
            teamNum1.addball();
            to.setText(teamNum1.setThisOver("W, "));
        }
        else if(e.getSource()==wd0){
            teamNum1.addRun("wd", 1);
            teamNum1.addExtraRun(1);
            to.setText(teamNum1.setThisOver2("Wd","0 ,"));
        }
       
        else if(e.getSource()==wd1){
            teamNum1.addRun("wd", 2);
            teamNum1.addExtraRun(2);
            to.setText(teamNum1.setThisOver2("Wd","1 ,"));
        }
       
        else if(e.getSource()==wd2){
            teamNum1.addRun("wd", 3);
            teamNum1.addExtraRun(3);
            to.setText(teamNum1.setThisOver2("Wd","2 ,"));
        }
        else if(e.getSource()==wd3){
            teamNum1.addRun("wd", 4);
            teamNum1.addExtraRun(4);
            to.setText(teamNum1.setThisOver2("Wd","3 ,"));
        }
        else if(e.getSource()==wd4){
            teamNum1.addRun("wd", 5);
            teamNum1.addExtraRun(5);
            to.setText(teamNum1.setThisOver2("Wd","4 ,"));
        }
        else if(e.getSource()==n0){
            teamNum1.addRun("no", 1);
            teamNum1.addExtraRun(1);
            to.setText(teamNum1.setThisOver2("Nb","0 ,"));
        }
        else if(e.getSource()==n1){
            teamNum1.addRun("no", 2);
            teamNum1.addExtraRun(2);
            to.setText(teamNum1.setThisOver2("Nb","1 ,"));
        }
        else if(e.getSource()==n2){
            teamNum1.addRun("no", 3);
            teamNum1.addExtraRun(3);
            to.setText(teamNum1.setThisOver2("Nb","2 ,"));
        }
        else if(e.getSource()==n3){
            teamNum1.addRun("no", 4);
            teamNum1.addExtraRun(4);
            to.setText(teamNum1.setThisOver2("Nb","3 ,"));
        }
        else if(e.getSource()==n4){
            teamNum1.addRun("no", 5);
            teamNum1.addExtraRun(5);
            to.setText(teamNum1.setThisOver2("Nb","4 ,"));
        }
        else if(e.getSource()==n5){
            teamNum1.addRun("no", 6);
            teamNum1.addExtraRun(6);
            to.setText(teamNum1.setThisOver2("Nb","5 ,"));
        }
        else if(e.getSource()==n6){
            teamNum1.addRun("no", 7);
            teamNum1.addExtraRun(7);
            to.setText(teamNum1.setThisOver2("Nb","6 ,"));
        }
       
         addAndSet();
       

        if(teamNum1.Wicket==5||(teamNum1.Over==4&&teamNum1.Ball==0)){
                tar.setText(teamNum1.Target());
                sumteam1.setText(teamNum1.teamName+": "+teamNum1.getRun()+"/"+teamNum1.getWickets()+" (Over: "+teamNum1.getOver()+") "+" (Extra Run: "+teamNum1.getExtraRun()+")");
                bat.setText( teamNum2.setName(t2.getText()));
                ball.setText( teamNum1.setName(t1.getText()));
                r.setText(teamNum2.getRun());
                wic.setText(teamNum2.getWickets());
                o.setText(teamNum2.getOver());
                er.setText(teamNum2.getExtraRun());
                to.setText("");
                c++;
                SetVisibleFalse();
                summary.setVisible(true);
                sumteam1.setVisible(true);
                sumteam2.setVisible(false);
                winner.setVisible(false);
                win.setVisible(false);
                newmatch.setVisible(false);
                target.setVisible(true);
                tar.setVisible(true);
                secIng.setVisible(true);
                newmatch.setVisible(true);
               
                summary.setBounds(380,140,80,30);
                sumteam1.setBounds(330,180,280,30);
                target.setBounds(380,220,80,30);
                tar.setBounds(450,220,70,30);
                secIng.setBounds(360,270,150,40);
            }
        }
       
        else if(e.getSource()==secIng){
           
            batting.setVisible(true);
            bat.setVisible(true);
            balling.setVisible(true);
            ball.setVisible(true);
            run.setVisible(true);
            r.setVisible(true);
            wickets.setVisible(true);
            wic.setVisible(true);
            thisover.setVisible(true);
            to.setVisible(true);
            over.setVisible(true);
            o.setVisible(true);
            extra.setVisible(true);
            er.setVisible(true);
            options.setVisible(true);
            b0.setVisible(true);
            b1.setVisible(true);
            b2.setVisible(true);
            b3.setVisible(true);
            b4.setVisible(true);
            b5.setVisible(true);
            b6.setVisible(true);
            w.setVisible(true);
            wd0.setVisible(true);
            wd1.setVisible(true);
            wd2.setVisible(true);
            wd3.setVisible(true);
            wd4.setVisible(true);
            n0.setVisible(true);
            n1.setVisible(true);
            n2.setVisible(true);
            n3.setVisible(true);
            n4.setVisible(true);
            n5.setVisible(true);
            n6.setVisible(true);
            target.setVisible(true);
            tar.setVisible(true);
            summary.setVisible(true);
            sumteam1.setVisible(true);
            sumteam2.setVisible(true);
            winner.setVisible(true);
            win.setVisible(true);
            newmatch.setVisible(true);
           
            summary.setBounds(460,250,80,30);
            sumteam1.setBounds(480,280,280,30);
            sumteam2.setBounds(480,320,280,30);
            winner.setBounds(530,380,100,30);
            win.setBounds(585,380,80,30);
           
            secIng.setVisible(false);
           
           
        }
       
        //forteam2
        else{
        if((teamNum2.Wicket!=5||teamNum2.Over!=4)&&c2==0){
            if(e.getSource()==b0){
                 teamNum2.addRun(0);
                 teamNum2.addball();
                 to.setText(teamNum2.setThisOver("0, "));
        }
       
       
        else if(e.getSource()==b1){
                 teamNum2.addRun(1);
                 teamNum2.addball();
                 to.setText(teamNum2.setThisOver("1, "));
        }
       
       
        else if(e.getSource()==b2){
                 teamNum2.addRun(2);
                 teamNum2.addball();
                 to.setText(teamNum2.setThisOver("2, "));
        }
       
       
        else if(e.getSource()==b3){
                 teamNum2.addRun(3);
                 teamNum2.addball();
                 to.setText(teamNum2.setThisOver("3, "));
        }
        else if(e.getSource()==b4){
                 teamNum2.addRun(4);
                 teamNum2.addball();
                 to.setText(teamNum2.setThisOver("4, "));
        }
        else if(e.getSource()==b5){
                 teamNum2.addRun(5);
                 teamNum2.addball();
                 to.setText(teamNum2.setThisOver("5, "));
        }
        else if(e.getSource()==b6){
                 teamNum2.addRun(6);
                 teamNum2.addball();
                 to.setText(teamNum2.setThisOver("6, "));
        }
        else if(e.getSource()==w){
                 teamNum2.addWicket();
                 teamNum2.addball();
                 to.setText(teamNum2.setThisOver("W, "));
        }
        else if(e.getSource()==wd0){
            teamNum2.addRun("wd", 1);
            teamNum2.addExtraRun(1);
            to.setText(teamNum2.setThisOver2("Wd","0 ,"));
        }
        else if(e.getSource()==wd1){
            teamNum2.addRun("wd", 2);
            teamNum2.addExtraRun(2);
            to.setText(teamNum2.setThisOver2("Wd","1 ,"));
        }
        else if(e.getSource()==wd2){
            teamNum2.addRun("wd", 3);
            teamNum2.addExtraRun(3);
            to.setText(teamNum2.setThisOver2("Wd","2 ,"));
        }
        else if(e.getSource()==wd3){
            teamNum2.addRun("wd", 4);
            teamNum2.addExtraRun(4);
            to.setText(teamNum2.setThisOver2("Wd","3 ,"));
        }
        else if(e.getSource()==wd4){
            teamNum2.addRun("wd", 5);
            teamNum2.addExtraRun(5);
            to.setText(teamNum2.setThisOver2("Wd","4 ,"));
        }
        else if(e.getSource()==n0){
            teamNum2.addRun("no", 1);
            teamNum2.addExtraRun(1);
            to.setText(teamNum2.setThisOver2("Nb","0 ,"));
        }
        else if(e.getSource()==n1){
            teamNum2.addRun("no", 2);
            teamNum2.addExtraRun(2);
            to.setText(teamNum2.setThisOver2("Nb","1 ,"));
        }
        else if(e.getSource()==n2){
            teamNum2.addRun("no", 3);
            teamNum2.addExtraRun(3);
            to.setText(teamNum2.setThisOver2("Nb","2 ,"));
        }
        else if(e.getSource()==n3){
            teamNum2.addRun("no", 4);
            teamNum2.addExtraRun(4);
            to.setText(teamNum2.setThisOver2("Nb","3 ,"));
        }
        else if(e.getSource()==n4){
            teamNum2.addRun("no", 5);
            teamNum2.addExtraRun(5);
            to.setText(teamNum2.setThisOver2("Nb","4 ,"));
        }
        else if(e.getSource()==n5){
            teamNum2.addRun("no", 6);
            teamNum2.addExtraRun(6);
            to.setText(teamNum2.setThisOver2("Nb","5 ,"));
        }
        else if(e.getSource()==n6){
            teamNum2.addRun("no", 7);
            teamNum2.addExtraRun(7);
            to.setText(teamNum2.setThisOver2("Nb","6 ,"));
        }
                       
       
       
        addAndSet2();
       
        if(teamNum2.Run>teamNum1.Run) {
            win.setText(teamNum2.teamName);
            c2++;
            sumteam2.setText(teamNum2.teamName+": "+teamNum2.getRun()+"/"+teamNum2.getWickets()+" (Over: "+teamNum2.getOver()+")"+" (Extra Run: "+teamNum2.getExtraRun()+")");
           
            SetVisibleFalse();
            summary.setBounds(380,140,80,30);
            sumteam1.setBounds(330,180,280,30);
            sumteam2.setBounds(330,220,280,30);
            winner.setBounds(380,260,100,30);
            win.setBounds(380,290,80,30);
        }
        else if(teamNum2.Wicket==5||(teamNum2.Over==4&&teamNum2.Ball==0)){
            if(teamNum2.Run>teamNum1.Run) {
                  win.setText(teamNum2.teamName);
                   c2++;
            sumteam2.setText(teamNum2.teamName+": "+teamNum2.getRun()+"/"+teamNum2.getWickets()+" (Over: "+teamNum2.getOver()+")"+" (Extra Run: "+teamNum2.getExtraRun()+")");
           
            SetVisibleFalse();
            summary.setBounds(380,140,80,30);
            sumteam1.setBounds(330,180,280,30);
            sumteam2.setBounds(330,220,280,30);
            winner.setBounds(380,260,100,30);
            win.setBounds(380,290,80,30);
           
            }
            else{
                win.setText(teamNum1.teamName);
                 c2++;
            sumteam2.setText(teamNum2.teamName+": "+teamNum2.getRun()+"/"+teamNum2.getWickets()+" (Over: "+teamNum2.getOver()+")"+" (Extra Run: "+teamNum2.getExtraRun()+")");
           
            SetVisibleFalse();
            summary.setBounds(380,140,80,30);
            sumteam1.setBounds(330,180,280,30);
            sumteam2.setBounds(330,220,280,30);
            winner.setBounds(380,260,100,30);
            win.setBounds(380,290,80,30);
           
            }
        }
        }
        }
       
    }
   
    public void addAndSet(){
       
        r.setText(teamNum1.getRun());
        wic.setText(teamNum1.getWickets());
        o.setText(teamNum1.getOver());
        er.setText(teamNum1.getExtraRun());
         
    }
   
        public void addAndSet2(){
       
        r.setText(teamNum2.getRun());
        wic.setText(teamNum2.getWickets());
        o.setText(teamNum2.getOver());
        er.setText(teamNum2.getExtraRun());
         
    }
       
        public void SetVisibleFalse(){
            batting.setVisible(false);
            bat.setVisible(false);
            balling.setVisible(false);
            ball.setVisible(false);
            run.setVisible(false);
            r.setVisible(false);
            wickets.setVisible(false);
            wic.setVisible(false);
            thisover.setVisible(false);
            to.setVisible(false);
            over.setVisible(false);
            o.setVisible(false);
            extra.setVisible(false);
            er.setVisible(false);
            options.setVisible(false);
            b0.setVisible(false);
            b1.setVisible(false);
            b2.setVisible(false);
            b3.setVisible(false);
            b4.setVisible(false);
            b5.setVisible(false);
            b6.setVisible(false);
            w.setVisible(false);
            wd0.setVisible(false);
            wd1.setVisible(false);
            wd2.setVisible(false);
            wd3.setVisible(false);
            wd4.setVisible(false);
            n0.setVisible(false);
            n1.setVisible(false);
            n2.setVisible(false);
            n3.setVisible(false);
            n4.setVisible(false);
            n5.setVisible(false);
            n6.setVisible(false);
            target.setVisible(false);
            tar.setVisible(false);
           
        }
}
