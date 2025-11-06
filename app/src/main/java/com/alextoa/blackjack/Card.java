package com.alextoa.blackjack;

import android.media.Image;

public class Card {

    private String name;
    private String type;
    private int value;
    private int imageResource;

    public Card(String name, String type, int value, int imageResource) {
        this.name = name;
        this.type = type;
        this.value = value;
        this.imageResource = imageResource;
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    public int getValue() {
        return value;
    }

    public int getImageResource() {
        return imageResource;
    }
}
