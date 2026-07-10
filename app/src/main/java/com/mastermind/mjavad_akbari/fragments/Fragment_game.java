package com.mastermind.mjavad_akbari.fragments;

import android.app.AlertDialog;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.InsetDrawable;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Chronometer;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.rewarded.RewardedAd;
import com.google.android.gms.ads.rewarded.RewardedAdLoadCallback;
import com.mastermind.mjavad_akbari.FinalVariables;
import com.mastermind.mjavad_akbari.PreferenceManager;
import com.mastermind.mjavad_akbari.R;
import com.mastermind.mjavad_akbari.adapters.Adapter_FragmentGame_recyclerView;
import com.mastermind.mjavad_akbari.databases.DB_Handler_Played;
import com.mastermind.mjavad_akbari.databases.create_results.DB_Connector;
import com.mastermind.mjavad_akbari.models.Model_GameResults;
import com.mastermind.mjavad_akbari.models.Model_StarsCount;

import java.util.ArrayList;
import java.util.List;

public class Fragment_game extends Fragment implements View.OnClickListener {


    private View layout, underLayout;
    private ViewGroup container;

    private short startOrContinue;

    private Button btnExit, btnRateComplete, btnRateHalf, btnHelp;
    private TextView tvLevelValue, tvMinimumNumbersRange, tvMaximumNumberRange, tvRateComplete, tvRateHalf;

    private Chronometer timer;

    private RecyclerView                      recyclerView;
    private Adapter_FragmentGame_recyclerView adapter;

    private DB_Connector db;
    private DB_Handler_Played db_played;
    private Model_GameResults model;
    private int levelValue = 0;

    private PreferenceManager preference;

    private boolean isContinue = true;

    //initialize when user win
    private AlertDialog winLoseDialog;

    private TextView tvRateValue_onUnderLayout;

    //constructor : called in Home_activity
    public Fragment_game(ViewGroup underLayout, short startOrContinue, TextView tvRateValue_onUnderLayout) {

        //inVisible
//        underLayout.setVisibility(View.GONE);

        this.underLayout = underLayout;
        this.startOrContinue = startOrContinue;
        this.tvRateValue_onUnderLayout = tvRateValue_onUnderLayout;
    }

    //constructor : called in selectLevel fragment
    public Fragment_game(ViewGroup underLayout, short startOrContinue, int levelValue, TextView tvRateValue_onUnderLayout) {
        //inVisible
//        underLayout.setVisibility(View.GONE);

        this.underLayout = underLayout;
        this.startOrContinue = startOrContinue;
        this.levelValue = levelValue;
        this.tvRateValue_onUnderLayout = tvRateValue_onUnderLayout;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        layout = inflater.inflate(R.layout.fragment_game, container, false);


        //initialize all variables
        init();

        //handle setOnClick for buttons
        handleOnClicks();

        //handling recyclerView :  adapter Model and LayoutManager
        handleRecyclerView();

        //handling chronometer : start that
        handleChronometer();


        //start new game or continue before game Handling
        if (startOrContinue == FinalVariables.START_OR_CONTINUE__CONTINUE && preference.canContinue()) {

            //for set values in layout
            adapter.setOnContinueListener(new OnContinueListener() {
                @Override
                public void onContinueListener() {
                    //handling editText values in layout
                    List<String> saved = preference.getEditTextValues();

                    adapter.getEditTexts_holder(1)
                            .setText(saved.get(0));
                    adapter.getEditTexts_holder(2)
                            .setText(saved.get(1));
                    adapter.getEditTexts_holder(3)
                            .setText(saved.get(2));
                    adapter.getEditTexts_holder(4)
                            .setText(saved.get(3));
                }
            });


            //handling timer continue
            timer.setBase(SystemClock.elapsedRealtime()-preference.getChronometerBase());

        }


        //set text level value in toolbar
        tvLevelValue.setText(levelValue + "");

        //set text minimum range and maximum range in down of layout
        tvMinimumNumbersRange.setText(model.getMinimumRange() + "");
        tvMaximumNumberRange.setText(model.getMaximumRange() + "");

        return layout;
    }

    //initialize Fragment
    private void init() {
        //find Buttons
        btnExit = layout.findViewById(R.id.fragmentGame_btnExit);
        btnRateComplete = layout.findViewById(R.id.fragmentGame_btnRateComplete);
        btnRateHalf = layout.findViewById(R.id.fragmentGame_btnRateHalf);
        btnHelp = layout.findViewById(R.id.fragmentGame_btnHelp);

        //find TextViews
        tvLevelValue = layout.findViewById(R.id.fragmentGame_levelValue);
        tvMinimumNumbersRange = layout.findViewById(R.id.fragmentGame_minimumNumberRange);
        tvMaximumNumberRange = layout.findViewById(R.id.fragmentGame_maximumNumberRange);
        tvRateComplete = layout.findViewById(R.id.fragmentGame_RateComplete);
        tvRateHalf = layout.findViewById(R.id.fragmentGame_RateHalf);

        //find Chronometer
        timer = layout.findViewById(R.id.fragmentGame_chronometer);

        //find recyclerView
        recyclerView = layout.findViewById(R.id.fragmentGame_recyclerView);

        //initialize DB_Connector : database for game all level info
        db = new DB_Connector(getContext());

        //initialize DB_Handler_Played : database for played game info (star count)
        db_played = new DB_Handler_Played(getContext());

        //get Level number from SharedPreference
        if (levelValue == 0) {
            this.levelValue = new PreferenceManager(getContext()).getLevelValue();
        }

        //handling model For results : use in adapter of RecyclerView
        this.model = db.getLevel(levelValue);

        //initialize PreferenceManager
        preference = new PreferenceManager(getContext());

        container = layout.findViewById(R.id.fragmentGame_parentLayout);
    }

    //handling onClick of variables (.setOnClickListener)
    private void handleOnClicks() {
        btnExit.setOnClickListener(this);
        btnRateComplete.setOnClickListener(this);
        btnRateHalf.setOnClickListener(this);
        btnHelp.setOnClickListener(this);
    }

    //handling recyclerView :  adapter Model and LayoutManager
    private void handleRecyclerView() {
        adapter = new Adapter_FragmentGame_recyclerView(getContext(), model, tvMinimumNumbersRange, tvMaximumNumberRange);

        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.setAdapter(adapter);

        //handle work when win
        adapter.setOnWinListener(() -> {
            underLayout.setVisibility(View.VISIBLE);

            //showing win dialog and handle rate value , star count in dialog
            setup_winDialog();

            //checking that the level that we have played is last level in sharedPreference or not : if yes add one to level value in sharedPreference
            if (levelValue == preference.getLevelValue()) {
                //add one to win count in SharedPreference
                preference.winPlusOne();
            }

            //stop continue of the timer
            timer.stop();

            //for handling onStop continue or end game
            preference.save_canContinue(false);
            isContinue = false;

            showAdvertiseToUserWhileWin();
        });

        //handle work wen lose
        adapter.setOnLoseGameListener(new OnLoseGameListener() {
            @Override
            public void onLoseGame() {
                underLayout.setVisibility(View.VISIBLE);

                View dialogView =LayoutInflater.from(getContext()).inflate(R.layout.layout_win_dialog,null,false);
                //views in dialog :
                TextView tvWinLose_text = dialogView.findViewById(R.id.layoutWinDialog_winText);
                TextView tvRateValue    = dialogView.findViewById(R.id.layoutWinDialog_tvIncreaseRateValue);
                TextView leftStar       = dialogView.findViewById(R.id.layoutWinDialog_tvLeftStar);
                TextView centerStar     = dialogView.findViewById(R.id.layoutWinDialog_tvCenterStar);
                TextView rightStar      = dialogView.findViewById(R.id.layoutWinDialog_tvRightStar);
                TextView tvLevelValue   = dialogView.findViewById(R.id.layoutWinDialog_tvLevelValue);
                Button   btnNextLevel   = dialogView.findViewById(R.id.layoutWinDialog_btnNextLevel);
                Button   btnRestartGame = dialogView.findViewById(R.id.layoutWinDialog_btnRestartGame);
                Button   btnHome        = dialogView.findViewById(R.id.layoutWinDialog_btnHome);

                Fragment_game.this.winLoseDialog= new AlertDialog.Builder(getContext())
                        .setCancelable(false)
                        .setView(dialogView)
                        .create();

                InsetDrawable insetDrawable = new InsetDrawable(new ColorDrawable(Color.TRANSPARENT),100);
                winLoseDialog.getWindow().setBackgroundDrawable(insetDrawable);

                //setup animation for dialog : in and out
                winLoseDialog.getWindow().setWindowAnimations(R.style.dialogAnimation_style);
                winLoseDialog.show();


                //set text you lose !!
                tvWinLose_text.setText(R.string.you_lose);
                //set 0 for rate value
                tvRateValue.setText(0+"");
                //set star colors : star left
                leftStar.getBackground().setTint(Color.GRAY);
                //set star colors : star center
                centerStar.getBackground().setTint(Color.GRAY);
                //set star colors : star right
                rightStar.getBackground().setTint(Color.GRAY);
                //set gone visibility of button button next level because dialog is for win dialog
                btnNextLevel.setVisibility(View.GONE);
                //onClick for button go home activity
                btnHome.setOnClickListener(Fragment_game.this);
                //onClick for button restart game
                btnRestartGame.setOnClickListener(Fragment_game.this);
                //setText levelValue
                tvLevelValue.setText(levelValue + "");


                //stop continue of the timer
                timer.stop();

                //for handling onStop continue or end game
                preference.save_canContinue(false);
                isContinue = false;


            }
        });

    }

    //handling chronometer : start that
    private void handleChronometer() {
        timer.start();
    }

    //showing win dialog : just show called in handleRecyclerView
    private void setup_winDialog() {
        View winDialog_layout = getLayoutInflater().inflate(R.layout.layout_win_dialog, null, false);

        this.winLoseDialog = new AlertDialog.Builder(getContext())
                .setView(winDialog_layout)
                .setCancelable(false)
                .create();
        this.winLoseDialog.getWindow()
                .setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        this.winLoseDialog.show();

        //onClick for button home in WinDialog
        winDialog_layout.findViewById(R.id.layoutWinDialog_btnHome)
                .setOnClickListener(this);

        //onClick for button restart in WinDialog
        winDialog_layout.findViewById(R.id.layoutWinDialog_btnRestartGame)
                .setOnClickListener(this);

        //onclick for button next Level in WinDialog
        winDialog_layout.findViewById(R.id.layoutWinDialog_btnNextLevel)
                .setOnClickListener(this);

        //calculate rate and setup star count  : gift value for win this game
        int rateValue = calculateRate();

        //setText levelValue
        ((TextView) winDialog_layout.findViewById(R.id.layoutWinDialog_tvLevelValue))
                .setText(levelValue + "");

        //setText rateValue
        ((TextView) winDialog_layout.findViewById(R.id.layoutWinDialog_tvIncreaseRateValue))
                .setText(rateValue + "");


        TextView leftStar   = winDialog_layout.findViewById(R.id.layoutWinDialog_tvLeftStar);
        TextView centerStar = winDialog_layout.findViewById(R.id.layoutWinDialog_tvCenterStar);
        TextView rightStar  = winDialog_layout.findViewById(R.id.layoutWinDialog_tvRightStar);


        int starCount = db_played.getStarCount(levelValue);
        switch (starCount) {
            case 1:
                //yellow
                leftStar.getBackground().setTint(Color.parseColor("#FFEB3B"));
                //white
                centerStar.getBackground().setTint(Color.parseColor("#FFFFFF"));
                rightStar.getBackground().setTint(Color.parseColor("#FFFFFF"));
                break;

            case 2:
                //yellow
                leftStar.getBackground().setTint(Color.parseColor("#FFEB3B"));
                centerStar.getBackground().setTint(Color.parseColor("#FFEB3B"));
                //white
                rightStar.getBackground().setTint(Color.parseColor("#FFFFFF"));
                break;

            case 3:
                //yellow
                leftStar.getBackground().setTint(Color.parseColor("#FFEB3B"));
                centerStar.getBackground().setTint(Color.parseColor("#FFEB3B"));
                rightStar.getBackground().setTint(Color.parseColor("#FFEB3B"));
                break;

        }

    }

    //delete this fragment : remove this fragment and doesn't show this fragment
    private void deleteThisFragment() {

        //removing this fragment : for back stack
        getActivity().getSupportFragmentManager().beginTransaction()
                .remove(Fragment_game.this)
                .commit();

    }

    //calculating rate Value for wining this game : this method calculate rate value after game end (called in setup_winDialog)
    private int calculateRate() {
        //rate value : gift value
        int rateValue = 0;
        int starCount = 0;

        //time of game = the time that elapsed - time of timer (زمان سپری شده در مل سیستم - z زمان تاینر)
        //elapsedTime = the time that late in day : total of today time
        int timeOfGame = (int) (SystemClock.elapsedRealtime() - timer.getBase()) / 1000;
        //checking time of game for rateValue and fill stars count
        if (timeOfGame <= (2 * 60)) // if time of game was 2 minutes or little then
        {
            // checking time of game for gift value : rate value
            if (timeOfGame < 40) {
                rateValue = 50;
            } else if (timeOfGame > 40 && timeOfGame <= 80) {
                rateValue = 40;
            } else if (timeOfGame > 80 && timeOfGame < 120) {
                rateValue = 35;
            }

            //fill star count
            starCount = 3;

        } else if (timeOfGame > (2 * 60) && timeOfGame <= (5 * 60)) // if time of game was between 2 minutes and 5 minutes
        {
            // checking time of game for gift value : rate value
            if (timeOfGame > 120 && timeOfGame <= 180) {
                rateValue = 30;
            } else if (timeOfGame > 180 && timeOfGame <= 240) {
                rateValue = 25;
            } else if (timeOfGame > 240 && timeOfGame <= 300) {
                rateValue = 20;
            }

            //fill star count
            starCount = 2;

        } else // if time of game was increase then 5 minutes
        {
            // checking time of game for gift value : rate value
            if (timeOfGame > 300 && timeOfGame <= 400) {
                rateValue = 15;
            } else if (timeOfGame > 400 && timeOfGame <= 500) {
                rateValue = 10;
            } else {
                rateValue = 7;
            }


            //fill star count
            starCount = 1;

        }

        // add rate value to sharedPreference
        preference.increaseRate(rateValue);

        // save star count in database
        if (preference.getLevelValue() == levelValue) {
            db_played.add_starStatus(new Model_StarsCount(levelValue, starCount));
        } else {
            db_played.update_starStatus(new Model_StarsCount(levelValue, starCount));
        }

        return rateValue;
    }

    //do in animation for underLayout and exit animation for this layout
    public void doExitAnimation() {
        /*
        container.animate()
                .setDuration(1000)
                .translationX(-1*(getActivity().getWindowManager().getDefaultDisplay().getWidth()))
                .alphaBy(1)
                .alpha(0)
                //underLayout animation
                .setListener(new Animator.AnimatorListener() {
                    @Override
                    public void onAnimationStart(Animator animator) {
                        underLayout.animate()
                                .setDuration(1000)
                                .translationXBy(getActivity().getWindow().getWindowManager().getDefaultDisplay().getWidth())
                                .translationX(0)
                                .alphaBy(0)
                                .alpha(1)
                                .start();
                    }

                    @Override
                    public void onAnimationEnd(Animator animator) {

                    }

                    @Override
                    public void onAnimationCancel(Animator animator) {

                    }

                    @Override
                    public void onAnimationRepeat(Animator animator) {

                    }
                })
                .start();
        */
        underLayout.animate()
                .setDuration(1000)
                .translationXBy(getActivity().getWindow().getWindowManager().getDefaultDisplay().getWidth())
                .translationX(0)
                .alphaBy(0)
                .alpha(1)
                .start();
    }

    //showing advertise to user wen user win one level
    private void showAdvertiseToUserWhileWin() {
        if (levelValue <= 2) {
            return;
        }
        RewardedAd.load(
                getContext(),
                getString(R.string.rewardWhileUserWin),
                new AdRequest.Builder().build(),
                new RewardedAdLoadCallback() {
                    @Override
                    public void onAdLoaded(@NonNull RewardedAd rewardedAd) {
                        super.onAdLoaded(rewardedAd);
                    }
                }
        );
    }


    //onClickListener
    @Override
    public void onClick(View v) {

        switch (v.getId()) {
            case R.id.fragmentGame_btnExit:
                //do onBackPressed
                getActivity().onBackPressed();
                break;

            case R.id.fragmentGame_btnRateComplete:
                adapter.helpUserWithRate(FinalVariables.ANSWER_USER_WITH_RATE_BUTTON_COMPLETE_STAR);
                break;

            case R.id.fragmentGame_btnRateHalf:
                adapter.helpUserWithRate(FinalVariables.ANSWER_USER_WITH_RATE_BUTTON_HALF_STAR);
                break;

            case R.id.fragmentGame_btnHelp:
                new AlertDialog.Builder(getContext())
                        .setTitle(getString(R.string.about_game))
                        .setMessage(R.string.helpMessage)
                        .setIcon(getActivity().getDrawable(R.drawable.circle))
                        .setCancelable(true)
                        .show();
                break;

            //in  dialog layout
            case R.id.layoutWinDialog_btnHome:
                winLoseDialog.dismiss();

                //finish the activity : under this layout
                getActivity().finish();
                //start this again
                startActivity(new Intent(getContext(), getActivity().getClass()));


                break;

            //in win dialog layout
            case R.id.layoutWinDialog_btnRestartGame:
                winLoseDialog.dismiss();

                //doesn't show this fragment : for back stack
                deleteThisFragment();

                //again show this fragment for again playing this game
                getActivity().getSupportFragmentManager().beginTransaction()
                        .addToBackStack(null)
                        .setCustomAnimations(android.R.anim.slide_in_left, android.R.anim.slide_out_right)
                        .replace(R.id.activityHome_frameLayout, new Fragment_game(((ViewGroup) underLayout), FinalVariables.START_OR_CONTINUE__START, levelValue, tvRateValue_onUnderLayout))
                        .commit();

                break;

            //in win dialog layout
            case R.id.layoutWinDialog_btnNextLevel:
                winLoseDialog.dismiss();

                //doesn't show this fragment : for back stack
                deleteThisFragment();

                //again show this fragment for playing new Game
                getActivity().getSupportFragmentManager().beginTransaction()
                        .addToBackStack(null)
                        .setCustomAnimations(android.R.anim.slide_in_left, android.R.anim.slide_out_right)
                        .replace(R.id.activityHome_frameLayout, new Fragment_game(((ViewGroup) underLayout), FinalVariables.START_OR_CONTINUE__START
                                , levelValue + 1, tvRateValue_onUnderLayout))
                        .commit();

                break;


        }

    }


    //for doing exiting fragment layout (animation and rateText ...)
    @Override
    public void onStop() {
        super.onStop();
//        layout.startAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.slide_out_fragment));
/*
        //visible underLayout and setup rate for underLayout
        underLayout.setVisibility(View.VISIBLE);
        underLayout.startAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.slide_in_right));
        //set value of rate in underLayout : Activity_Home or FragmentSelectLevel
        tvRateValue_onUnderLayout.setText(preference.getRateValue() + "");

        //saving editTexts values for continue this game
        if (isContinue &&
                  (adapter.getEditTexts_holder(1).getText().length() != 0 || adapter.getEditTexts_holder(2).getText().length() != 0
                || adapter.getEditTexts_holder(3).getText().length() != 0 || adapter.getEditTexts_holder(4).getText().length() != 0 ))
        {

            //saving chronometer base
            preference.saveChronometerBase(SystemClock.elapsedRealtime()-timer.getBase());

            //saving editTexts values

            //initialize Set for saving editText values
            List<String> saved = new ArrayList<>();
            saved.add(adapter.getEditTexts_holder(1).getText().toString()+"");
            saved.add(adapter.getEditTexts_holder(2).getText().toString()+"");
            saved.add(adapter.getEditTexts_holder(3).getText().toString()+"");
            saved.add(adapter.getEditTexts_holder(4).getText().toString()+"");


            //saving editTextValues
            preference.saveEditTextsValue(saved);

            //handle continue this game for next second
            preference.save_canContinue(true);

        }

*/
    }


    @Override
    public void onDestroy() {
        super.onDestroy();

        //do exit animation for this layout and do in animation for underLaout
        doExitAnimation();

        //set value of rate in underLayout : Activity_Home or FragmentSelectLevel
        tvRateValue_onUnderLayout.setText(preference.getRateValue() + "");

        //saving editTexts values for continue this game
        if (isContinue &&
                (adapter.getEditTexts_holder(1).getText().length() != 0 || adapter.getEditTexts_holder(2).getText().length() != 0
                        || adapter.getEditTexts_holder(3).getText().length() != 0 || adapter.getEditTexts_holder(4).getText().length() != 0 ))
        {

            //saving chronometer base
            preference.saveChronometerBase(SystemClock.elapsedRealtime()-timer.getBase());

            //saving editTexts values

            //initialize Set for saving editText values
            List<String> saved = new ArrayList<>();
            saved.add(adapter.getEditTexts_holder(1).getText().toString()+"");
            saved.add(adapter.getEditTexts_holder(2).getText().toString()+"");
            saved.add(adapter.getEditTexts_holder(3).getText().toString()+"");
            saved.add(adapter.getEditTexts_holder(4).getText().toString()+"");


            //saving editTextValues
            preference.saveEditTextsValue(saved);

            //handle continue this game for next second
            preference.save_canContinue(true);

        }
    }

    public interface OnWinGameListener {
        void onWinGameListener();
    }
    public interface OnContinueListener {
        void onContinueListener();
    }
    public interface OnLoseGameListener {
        void onLoseGame();
    }


}