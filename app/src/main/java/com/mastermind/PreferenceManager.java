package com.mastermind;

import android.content.Context;
import android.content.SharedPreferences;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class PreferenceManager
{
    private SharedPreferences preferences;

    public PreferenceManager(Context context)
    {
        preferences = context.getSharedPreferences(FinalVariables.PREFERENCE_KEY_NAME,Context.MODE_PRIVATE);
    }

    public boolean isFirstSign() {
        boolean isFirst = preferences.getBoolean(FinalVariables.PREFERENCE_KEY_IS_FIRST,true);
        setNo_IsFirstSign();

        return isFirst;
    }
    private void setNo_IsFirstSign() {
        preferences.edit()
                .putBoolean(FinalVariables.PREFERENCE_KEY_IS_FIRST,false)
                .apply();
    }


    //get value that saved in SharedPreference
    public int getLevelValue() {
        return preferences.getInt(FinalVariables.PREFERENCE_KEY_LEVEL_NO,1);
    }
    //for increase one to win Value : win = win + 1
    public void winPlusOne() {
        //get before value of win count
        int lastWinValue = getLevelValue();

        //set win +1 in preference
        preferences.edit()
                .putInt(FinalVariables.PREFERENCE_KEY_LEVEL_NO,lastWinValue+1)
                .apply();

    }


    //get value of player rate
    public int getRateValue() {
        return preferences.getInt(FinalVariables.PREFERENCE_KEY_RATE,15);
    }
    //increase to rate of player for example when user win in a level
    public void increaseRate(int increaseValue) {
        //get last value of rate : saved rate
        int lastValue = getRateValue();

        //increase value of rate
        lastValue+= increaseValue;

        //save value of rate
        preferences.edit()
                .putInt(FinalVariables.PREFERENCE_KEY_RATE,lastValue)
                .apply();

    }
    //mines value of rate for example when user use helps in app
    public void minesRate(int minesValue) {
        //get last value of rate : saved rate
        int lastValue = getRateValue();

        //increase value of rate
        lastValue-= minesValue;

        //save value of rate
        preferences.edit()
                .putInt(FinalVariables.PREFERENCE_KEY_RATE,lastValue)
                .apply();

    }

    //save base of chronometer for continue game
    public void saveChronometerBase(long base) {
        preferences.edit()
                .putLong(FinalVariables.PREFERENCE_KEY_CHRONOMETER_BASE,base)
                .apply();

    }
    //get value of chronometer base
    public long getChronometerBase() {
        return preferences.getLong(FinalVariables.PREFERENCE_KEY_CHRONOMETER_BASE,0);
    }

    //saving editText continue values
    public void saveEditTextsValue(List<String> list) {

        String saveValue = "";
        for (String value:list) {
            saveValue += value+"\n";
        }

        preferences.edit()
                .putString(FinalVariables.PREFERENCE_KEY_ET_CONTINUE_VALUES,saveValue)
                .apply();

    }
    //get editText continue values
    public List<String> getEditTextValues() {
        List<String> list = new ArrayList<>();

        String savedValue = preferences.getString(FinalVariables.PREFERENCE_KEY_ET_CONTINUE_VALUES,"");


        String listItem = "";
        for (int i =0;i<savedValue.length();i++)
        {
            if (savedValue.charAt(i) != '\n') {
                listItem += savedValue.charAt(i)+"";
            }
            else {
                list.add(listItem);
                listItem = "";
            }
        }

        return list;
    }

    //saving canContinue or not
    public void save_canContinue(boolean canContinue ){
        preferences.edit()
                .putBoolean(FinalVariables.PREFERENCE_KEY_CAN_CONTINUE,canContinue)
                .apply();
    }
    //get canContinue in preference
    public boolean canContinue() {
        return preferences.getBoolean(FinalVariables.PREFERENCE_KEY_CAN_CONTINUE,false);
    }



}
