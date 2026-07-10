package com.mastermind.mjavad_akbari.databases.create_results;

import android.content.Context;

import com.mastermind.mjavad_akbari.models.Model_GameResults;
import com.mastermind.mjavad_akbari.models.Model_min_and_max;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class GenerateGameLevels
{
    private DB_Connector db ;

    public GenerateGameLevels(Context context) {
        db           = new DB_Connector(context);


        //for delete table content if exist
        db.deleteAllRecords();

        //for generating result model and save that in database
        generateLevels();
    }


    //main method for generating Level numbers and ranges and save that in database
    private void generateLevels () {

        List<Model_GameResults> results = new ArrayList<>();

        //for generating number result 1 to result 100
        for (int levelValue=1;levelValue<=100;levelValue++)
        {
            int generatedNumber_1 = generateRandomNumber(levelValue);
            int minValue_1        = generatedMinimumValue(generatedNumber_1);
            int maxValue_1        = generatedMaximumValue(generatedNumber_1);

            int generatedNumber_2 = generateRandomNumber(levelValue);
            int minValue_2        = generatedMinimumValue(generatedNumber_2);
            int maxValue_2        = generatedMaximumValue(generatedNumber_2);

            int generatedNumber_3 = generateRandomNumber(levelValue);
            int minValue_3        = generatedMinimumValue(generatedNumber_3);
            int maxValue_3        = generatedMaximumValue(generatedNumber_3);

            int generatedNumber_4 = generateRandomNumber(levelValue);
            int minValue_4        = generatedMinimumValue(generatedNumber_4);
            int maxValue_4        = generatedMaximumValue(generatedNumber_4);

            int minimum_then_all  = minimumValueOfAll(new int[]{minValue_1,minValue_2,minValue_3,minValue_4});
            int maximum_then_all  = maximumValueOfAll(new int[]{maxValue_1,maxValue_2,maxValue_3,maxValue_4});

            Model_GameResults gameResults = new Model_GameResults(levelValue,generatedNumber_1,generatedNumber_2,generatedNumber_3,generatedNumber_4,
                    new Model_min_and_max(minValue_1,maxValue_1),new Model_min_and_max(minValue_2,maxValue_2),new Model_min_and_max(minValue_3,maxValue_3) ,
                    new Model_min_and_max(minValue_4,maxValue_4),minimum_then_all,maximum_then_all);

            db.addLevel(gameResults);

        }

    }

    //for generating random number based on levelValue
    private int generateRandomNumber(int levelValue) {
        Random random = new Random();

        // range for generating random number based on level :
        // levels :  1-7    8-15    16-30     31-50     51-70       71-100
        // range  :  1-10   10-70   50-100    60-200    0-1,000     0-100,000

        int generatedNumber = 5 ; // this variable is result of this method and 5 = default value

        if (levelValue >=1 && levelValue <=7 ) {
            //between 1-10
            generatedNumber = random.nextInt(10-1)+1;
        } else if (levelValue >=8 && levelValue <= 15 ) {
            //between 10-70
            generatedNumber = random.nextInt(70-10)+10;
        } else if (levelValue >= 16 && levelValue <= 30) {
            //between 50-100
            generatedNumber = random.nextInt(100-50)+50;
        } else if (levelValue >= 31 && levelValue <= 50) {
            //between 60-200
            generatedNumber = random.nextInt(200-60)+60;
        } else if (levelValue >= 51 && levelValue <= 70) {
            //between 0-1,000
            generatedNumber = random.nextInt(1000);
        } else if (levelValue >= 71 && levelValue <= 100) {
            //between 0-100,000
            generatedNumber = random.nextInt(100000);
        }

        return generatedNumber;

    }

    //for getting minimum Value of Number
    private int generatedMinimumValue(int number) {
        return number-(number/2);  // minValue Formula = x-x/2 // for example if number be 5 minValue = 3
    }

    //for getting maximum Value of Number
    private int generatedMaximumValue(int number) {
        return number+(number/2);  // minValue Formula = x-x/2 // for example if number be 5 minValue = 3
    }

    //for getting minimum Value of allNumbers
    private int minimumValueOfAll(int[] minimums) {

        int minNumber = minimums[0];
        for (int i=1;i<minimums.length;i++)
        {
            if (minimums[i] < minNumber) {
                minNumber = minimums[i];
            }

        }
        return minNumber;
    }

    //for getting maximum Value of allNumbers
    private int maximumValueOfAll(int[] maximums) {
        int maxNumber = maximums[0];
        for (int i=1;i<maximums.length;i++)
        {
            if (maximums[i] > maxNumber) {
                maxNumber = maximums[i];
            }
        }
        return maxNumber;
    }




}
