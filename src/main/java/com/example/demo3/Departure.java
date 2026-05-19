package com.example.demo3;

public class Departure {
    String time;
    Bus []Allocation=new Bus[5];
    Departure(String time,String bus1,String bus2,String bus3,String bus4,String bus5)
    {
        this.time=time;
        Allocation[0]=new Bus(bus1);
        Allocation[1]=new Bus(bus2);
        Allocation[2]=new Bus(bus3);
        Allocation[3]=new Bus(bus4);
        Allocation[4]=new Bus(bus5);

    }
    String convertTo12(String time)
    {
        int hour=Integer.parseInt(time.substring(0,2));
        int minute=Integer.parseInt(time.substring(3,5));
        boolean pm=false;
        if(hour>=12)pm=true;
        if(hour>12){
            hour-=12;
        }
        return (hour+":"+((minute<10)?"0":"")+minute+" " +((pm)?"PM":"AM"));
    }
    @Override
    public String toString() {
        String out="";
        out=out+" "+convertTo12(time)+ "       ";
        for(int i=0;i<5;i++)
        {

            if(!Allocation[i].BusNo.equals("-1")) {
                if(i!=0) {
                    out += ", " + Allocation[i].BusNo;
                }
                else
                {
                    out += " " + Allocation[i].BusNo;
                }
            }
        }
        return out;
    }
}
