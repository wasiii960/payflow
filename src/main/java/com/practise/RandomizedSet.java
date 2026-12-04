package com.practise;

import java.util.*;

public class RandomizedSet<K> {
    List<K> list;
    Map<K,Integer> map;
    private final Random random = new Random();
    public RandomizedSet() {
        list=new ArrayList<K>();
        map=new HashMap<K,Integer>();
    }
    public boolean insert(K key){
        if(map.containsKey(key)){
            return false;
        }
        list.add(key);
        map.put(key,list.size()-1);
        return true;
    }
    public boolean remove(K key){
        if(!map.containsKey(key))return false;
        if(map.get(key)==list.size()-1){
            map.remove(key);
            list.remove(list.size()-1);
            return  true;
        }
        //get the index to delete
        int index = map.get(key);
        // save the elements to swap
        K lastKey = list.get(list.size()-1);
        K elementToDelete = list.get(index);
        // remove from the map
        map.remove(list.get(index));
        //update the map with newer value and the deleted index
        map.put(lastKey,index);

        list.set(index,lastKey);
        list.set(list.size()-1,elementToDelete);
        list.remove(list.size()-1);
        return true;
    }
    public K getRandom(){
    int index = random.nextInt(list.size());
    return list.get(index);
    }
}
