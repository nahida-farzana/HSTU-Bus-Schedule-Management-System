package com.example.demo3;

public class Schedule {
    public Departure []HSTU = new Departure[34];
    public Departure []City = new Departure[32];

    Schedule()
    {
        HSTU[0]=new Departure("06:30","17","-1","-1","-1","-1");
        HSTU[1]=new Departure("07:30","4","20","-1","-1","-1");
        HSTU[2]=new Departure("07:50","8","-1","-1","-1","-1");
        HSTU[3]=new Departure("07:50","13","-1","-1","-1","-1");
        HSTU[4]=new Departure("08:00","micro1","micro2","micro3","micro5","-1");
        HSTU[5]=new Departure("08:30","14","17","-1","-1","-1");
        HSTU[6]=new Departure("09:00","8","13","19","-1","-1");
        HSTU[7]=new Departure("09:30","12","18","-1","-1","-1");
        HSTU[8]=new Departure("10:00","7","19","21","D2","-1");
        HSTU[9]=new Departure("10:30","13","20","-1","-1","-1");
        HSTU[10]=new Departure("11:00","12","D1","-1","-1","-1");
        HSTU[11]=new Departure("11:30","21","18","-1","-1","-1");
        HSTU[12]=new Departure("12:00","19","20","-1","-1","-1");
        HSTU[13]=new Departure("12:30","14","15","-1","-1","-1");
        HSTU[14]=new Departure("13:00","17","21","D2","18(FEMALE)","-1");
        HSTU[15]=new Departure("14:00","8","12","-1","-1","-1");
        HSTU[16]=new Departure("14:30","D1","-1","-1","-1","-1");
        HSTU[17]=new Departure("15:00","14","20","-1","-1","-1");
        HSTU[18]=new Departure("15:30","18","17","-1","-1","-1");
        HSTU[19]=new Departure("16:00","D2","-1","-1","-1","-1");
        HSTU[20]=new Departure("16:30","12","15","-1","-1","-1");
        HSTU[21]=new Departure("17:05","18","21","D1","14(FEMALE)","-1");
        HSTU[22]=new Departure("17:05","micro1","micro2","micro3","micro5","-1");
        HSTU[23]=new Departure("17:10","4","19","-1","-1","-1");
        HSTU[24]=new Departure("17:15","8","-1","-1","-1","-1");
        HSTU[25]=new Departure("17:30","17","20","-1","-1","-1");
        HSTU[26]=new Departure("18:00","12","14","-1","-1","-1");
        HSTU[27]=new Departure("18:10","2(TEACHER)","3(TEACHER)","4(TEACHER)","-1","-1");
        HSTU[28]=new Departure("18:30","8","19","-1","-1","-1");
        HSTU[29]=new Departure("19:00","15","21","-1","-1","-1");
        HSTU[30]=new Departure("19:30","D2","-1","-1","-1","-1");
        HSTU[31]=new Departure("20:00","D1","-1","-1","-1","-1");
        HSTU[32]=new Departure("20:30","D2","-1","-1","-1","-1");
        HSTU[33]=new Departure("21:00","D1","-1","-1","-1","-1");


        City[0]=new Departure("07:50","17","-1","-1","-1","-1");
        City[1]=new Departure("08:20","4","20","-1","-1","-1");
        City[2]=new Departure("08:15","8","-1","-1","-1","-1");
        City[3]=new Departure("08:20","D2","-1","-1","-1","-1");
        City[4]=new Departure("08:30","13","-1","-1","-1","-1");
        City[5]=new Departure("08:30","micro1","micro5","7","micro2","6");
        City[6]=new Departure("09:00","14","17","-1","-1","-1");
        City[7]=new Departure("09:30","D1","19","8","13","-1");
        City[8]=new Departure("10:00","12","18","-1","-1","-1");
        City[9]=new Departure("10:30","7","19","21","D2","-1");
        City[10]=new Departure("11:00","13","20","-1","-1","-1");
        City[11]=new Departure("11:30","12","D1","-1","-1","-1");
        City[12]=new Departure("12:00","21","18","-1","-1","-1");
        City[13]=new Departure("12:30","19","20","-1","-1","-1");
        City[14]=new Departure("13:00","14","15","-1","-1","-1");
        City[15]=new Departure("13:30","17","18","21","-1","-1");
        City[16]=new Departure("14:00","D2","-1","-1","-1","-1");
        City[17]=new Departure("14:30","8","12","-1","-1","-1");
        City[18]=new Departure("15:00","D1","-1","-1","-1","-1");
        City[19]=new Departure("15:30","14","20","-1","-1","-1");
        City[20]=new Departure("16:00","18","17","-1","-1","-1");
        City[21]=new Departure("16:30","D2","-1","-1","-1","-1");
        City[22]=new Departure("17:00","12","15","-1","-1","-1");
        City[23]=new Departure("17:30","14","21","-1","-1","-1");
        City[24]=new Departure("18:00","5","-1","-1","-1","-1");
        City[25]=new Departure("18:00","17","20","8(FEMALE)","-1","-1");
        City[26]=new Departure("18:30","18","D2","-1","-1","-1");
        City[29]=new Departure("18:40","2(TEACHER)","3(TEACHER)","4(TEACHER)","-1","-1");
        City[27]=new Departure("19:00","12","14","-1","-1","-1");
        City[28]=new Departure("19:30","8","19","-1","-1","-1");
        City[30]=new Departure("20:00","D2","15","-1","-1","-1");
        City[31]=new Departure("20:30","D1","21","-1","-1","-1");
    }


}
