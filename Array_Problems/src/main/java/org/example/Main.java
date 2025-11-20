package org.example;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

public class Main {
    public static void main(String[] args) {

//        // file safe
        List <Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);

         ListIterator li = list.listIterator();

         while (li.hasNext()){
             System.out.println(li.next());
                list.add(4); // ConcurrentModificationException
         }

         while (li.hasPrevious()){
             System.out.println(li.previous());
         }

        CopyOnWriteArrayList <Integer> copyOnWriteArrayList = new CopyOnWriteArrayList();
        copyOnWriteArrayList.add(1);
        copyOnWriteArrayList.add(2);
        copyOnWriteArrayList.add(3);
        copyOnWriteArrayList.add(4);

        Iterator it = copyOnWriteArrayList.iterator();

        while (it.hasNext()){
            System.out.println(it.next());
            copyOnWriteArrayList.add(5);

        }

        Map <Integer , Integer> map = new HashMap<>();
        map.put(1,2);
        map.put(2,3);
        map.put(3,5);

        Iterator it = map.keySet().iterator();

        while (it.hasNext()){
            Integer key = (Integer)it.next();
            System.out.println("Key : " + key + " Value : " + map.get(key));
         // ConcurrentModificationException
        }
    }
}