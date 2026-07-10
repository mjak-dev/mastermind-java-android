package com.mastermind.mjavad_akbari.models;

public class Model_GameResults
{
    private int levelNo,number1,number2,number3,number4;
    private Model_min_and_max minAndMaxNumber1,minAndMaxNumber2
            ,minAndMaxNumber3,minAndMaxNumber4;
    private int minimumRange,maximumRange;

    public Model_GameResults() {
    }

    public Model_GameResults(int questionNo,int number1, int number2, int number3, int number4, Model_min_and_max minAndMaxNumber1, Model_min_and_max minAndMaxNumber2,
                             Model_min_and_max minAndMaxNumber3, Model_min_and_max minAndMaxNumber4, int minimumRange, int maximumRange) {
        this.levelNo = questionNo;
        this.number1 = number1;
        this.number2 = number2;
        this.number3 = number3;
        this.number4 = number4;
        this.minAndMaxNumber1 = minAndMaxNumber1;
        this.minAndMaxNumber2 = minAndMaxNumber2;
        this.minAndMaxNumber3 = minAndMaxNumber3;
        this.minAndMaxNumber4 = minAndMaxNumber4;
        this.minimumRange = minimumRange;
        this.maximumRange = maximumRange;
    }



    public void setLevelNo(int levelNo) {
        this.levelNo = levelNo;
    }

    public void setNumber1(int number1) {
        this.number1 = number1;
    }

    public void setNumber2(int number2) {
        this.number2 = number2;
    }

    public void setNumber3(int number3) {
        this.number3 = number3;
    }

    public void setNumber4(int number4) {
        this.number4 = number4;
    }


    public void setMinAndMaxNumber1(Model_min_and_max minAndMaxNumber1) {
        this.minAndMaxNumber1 = minAndMaxNumber1;
    }

    public void setMinAndMaxNumber2(Model_min_and_max minAndMaxNumber2) {
        this.minAndMaxNumber2 = minAndMaxNumber2;
    }

    public void setMinAndMaxNumber3(Model_min_and_max minAndMaxNumber3) {
        this.minAndMaxNumber3 = minAndMaxNumber3;
    }

    public void setMinAndMaxNumber4(Model_min_and_max minAndMaxNumber4) {
        this.minAndMaxNumber4 = minAndMaxNumber4;
    }


    public void setMinimumRange(int minimumRange) {
        this.minimumRange = minimumRange;
    }

    public void setMaximumRange(int maximumRange) {
        this.maximumRange = maximumRange;
    }



    public int getLevelNo() {
        return levelNo;
    }

    public int getNumber1() {
        return number1;
    }

    public int getNumber2() {
        return number2;
    }

    public int getNumber3() {
        return number3;
    }

    public int getNumber4() {
        return number4;
    }


    public Model_min_and_max getMinAndMaxNumber1() {
        return minAndMaxNumber1;
    }

    public Model_min_and_max getMinAndMaxNumber2() {
        return minAndMaxNumber2;
    }

    public Model_min_and_max getMinAndMaxNumber3() {
        return minAndMaxNumber3;
    }

    public Model_min_and_max getMinAndMaxNumber4() {
        return minAndMaxNumber4;
    }


    public int getMinimumRange() {
        return minimumRange;
    }

    public int getMaximumRange() {
        return maximumRange;
    }
}
