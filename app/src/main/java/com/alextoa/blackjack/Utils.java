package com.alextoa.blackjack;

import java.util.ArrayList;

public class Utils {

    public static ArrayList<Card> picas() {
        ArrayList<Card> items = new ArrayList<>();
        items.add(new Card("P","PA1",1,R.drawable.a));
        items.add( new Card("P","P2",2,R.drawable.c2));
        items.add( new Card("P","P3",3,R.drawable.c3));
        items.add( new Card("P","P4",4,R.drawable.c4));
        items.add( new Card("P","P5",5,R.drawable.c5));
        items.add( new Card("P","P6",6,R.drawable.c6));
        items.add( new Card("P","P7",7,R.drawable.c7));
        items.add( new Card("P","P8",8,R.drawable.c8));
        items.add( new Card("P","P9",9,R.drawable.c9));
        items.add( new Card("P","P10",10,R.drawable.c10));
        items.add(new Card("P","PA11",11,R.drawable.a));
        items.add( new Card("P","PJ",10,R.drawable.j));
        items.add( new Card("P","PK",10,R.drawable.k));
        items.add( new Card("P","PQ",10,R.drawable.q));
        return items;
    }

    public static ArrayList<Card> corazones() {
        ArrayList<Card> items = new ArrayList<>();
        items.add(new Card("C","CA",1,R.drawable.a));
        items.add( new Card("C","C2",2,R.drawable.c2));
        items.add( new Card("C","C3",3,R.drawable.c3));
        items.add( new Card("C","C4",4,R.drawable.c4));
        items.add( new Card("C","C5",5,R.drawable.c5));
        items.add( new Card("C","C6",6,R.drawable.c6));
        items.add( new Card("C","C7",7,R.drawable.c7));
        items.add( new Card("C","C8",8,R.drawable.c8));
        items.add( new Card("C","C9",9,R.drawable.c9));
        items.add( new Card("C","C10",10,R.drawable.c10));
        items.add( new Card("C","CJ",10,R.drawable.j));
        items.add( new Card("C","CK",10,R.drawable.k));
        items.add( new Card("C","CQ",10,R.drawable.q));
        return items;
    }

    public static ArrayList<Card> diamantes() {
        ArrayList<Card> items = new ArrayList<>();
        items.add(new Card("D","DA",1,R.drawable.a));
        items.add( new Card("D","D2",2,R.drawable.c2));
        items.add( new Card("D","D3",3,R.drawable.c3));
        items.add( new Card("D","D4",4,R.drawable.c4));
        items.add( new Card("D","D5",5,R.drawable.c5));
        items.add( new Card("D","D6",6,R.drawable.c6));
        items.add( new Card("D","D7",7,R.drawable.c7));
        items.add( new Card("D","D8",8,R.drawable.c8));
        items.add( new Card("D","D9",9,R.drawable.c9));
        items.add( new Card("D","D10",10,R.drawable.c10));
        items.add( new Card("D","DJ",10,R.drawable.j));
        items.add( new Card("D","DK",10,R.drawable.k));
        items.add( new Card("D","DQ",10,R.drawable.q));
        return items;
    }

    public static ArrayList<Card> treboles() {
        ArrayList<Card> items = new ArrayList<>();
        items.add(new Card("T","TA",1,R.drawable.a));
        items.add( new Card("T","T2",2,R.drawable.c2));
        items.add( new Card("T","T3",3,R.drawable.c3));
        items.add( new Card("T","T4",4,R.drawable.c4));
        items.add( new Card("T","T5",5,R.drawable.c5));
        items.add( new Card("T","T6",6,R.drawable.c6));
        items.add( new Card("T","T7",7,R.drawable.c7));
        items.add( new Card("T","T8",8,R.drawable.c8));
        items.add( new Card("T","T9",9,R.drawable.c9));
        items.add( new Card("T","T10",10,R.drawable.c10));
        items.add( new Card("T","TJ",10,R.drawable.j));
        items.add( new Card("T","TK",10,R.drawable.k));
        items.add( new Card("T","TQ",10,R.drawable.q));
        return items;
    }

}
