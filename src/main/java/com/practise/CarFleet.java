package com.practise;

import java.util.Arrays;

public class CarFleet {
    public static int carFleet(int target, int[] position, int[] speed){
        int[][] fleet = new int[position.length][2];
        double previousTime = -1;
        int fleetNumber=0;
        for(int i=0;i<position.length;i++){
            fleet[i][0]=position[i];
            fleet[i][1]=speed[i];
        }
        Arrays.sort(fleet,(a,b)->Integer.compare(b[0],a[0]));
        for(int i=0;i<fleet.length;i++){
            double currentTime = (double)(target-fleet[i][0])/fleet[i][1];
            if(currentTime>previousTime){
                fleetNumber++;
                previousTime=currentTime;
            }
        }
        return fleetNumber;
    }
    public static void main(String[] args) {
    System.out.println(carFleet(10,new int[]{7,1}, new int[]{2,5}));
    }
}
