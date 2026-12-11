package com.practise;

import java.util.ArrayDeque;
import java.util.Deque;

public class AsteroidCollision {
    public static int[] asteroidCollision(int[] asteroids){
        Deque<Integer> stack = new ArrayDeque<>();
        for(int i=0;i<asteroids.length;i++){
            boolean isAlive = true;
            if(stack.isEmpty()) stack.push(asteroids[i]);
            else if((stack.peek()<0 && asteroids[i]<0) || (stack.peek()>0 && asteroids[i]>0) || (stack.peek()<0 && asteroids[i]>0)  ){
                stack.push(asteroids[i]);
            }else{
                while(isAlive && !stack.isEmpty() && stack.peek() > 0 && asteroids[i] < 0){
                    int top = stack.peek();
                    if (top < -asteroids[i]) {
                        stack.pop();
                    } else if (top == -asteroids[i]) {
                        stack.pop();
                        isAlive = false;
                    } else {                   
                        isAlive = false;
                    }
                }
                if(isAlive){
                    stack.push(asteroids[i]);
                }
            }
        }
        if(!stack.isEmpty()){
            int [] result = new int[stack.size()];
            int i=result.length-1;
            while(!stack.isEmpty()){
                result[i]=stack.pop();
                i--;
            }
            return result;
        }else{
            return new int[0];
        }
    }
}
