package com.mastermind.mjavad_akbari.models;

public class Model_StarsCount
{
    private int levelNo,starsCount;


    public Model_StarsCount(int levelNo, int starsCount) {
        this.levelNo = levelNo;
        this.starsCount = starsCount;
    }

    public int getLevelNo() {
        return levelNo;
    }

    public int getStarsCount() {
        return starsCount;
    }


}
