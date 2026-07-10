package com.mastermind.mjavad_akbari;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import com.bernilo.apprequirenment.InAppUpdateHandler;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.rewardedinterstitial.RewardedInterstitialAd;
import com.google.android.gms.ads.rewardedinterstitial.RewardedInterstitialAdLoadCallback;
import com.mastermind.mjavad_akbari.databases.create_results.GenerateGameLevels;
import com.mastermind.mjavad_akbari.fragments.Fragment_SelectLevel;
import com.mastermind.mjavad_akbari.fragments.Fragment_game;

public class Activity_Home extends AppCompatActivity implements View.OnClickListener {

    private ViewGroup container;

    private Button btnStartGame,btnContinueGame,btnSelectLevel
            ,btnGetFreeRate,btnGetHelp,btnRate;
    private TextView tvRateValue;

    private PreferenceManager preferenceManager;

    private int rewardShownCount = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        //if this is first time that user enter the app handle catalog for user and create levels of game
        if (new PreferenceManager(this).isFirstSign()) {
/*
            //creating List Of fragments for catalog
            List<Fragment> fragments = new ArrayList<>();
            fragments.add(new FragmentCatalog_Page1());
            fragments.add(new FragmentCatalog_Page2());
            fragments.add(new FragmentCatalog_Page3());
            fragments.add(new FragmentCatalog_Page4());

            //object from adapter
            CatalogPagerAdapter adapter = new CatalogPagerAdapter(getSupportFragmentManager(),fragments);

            //set Adapter to View Pager
            ((ViewPager)findViewById(R.id.activityHome_ViewPager))
                    .setAdapter(adapter);
*/
            //invisible other views in this activity
//            findViewById(R.id.activityHome_parentLayout)
//                    .setVisibility(View.INVISIBLE);

            //create levels of game
            new GenerateGameLevels(this);

        }


        //initialize all variables
        init();

        //handle setOnClick for buttons
        handleOnClicks();

        //handle activity_home buttons animation
        handleViewAnimation();

        //setText for rateValue
        tvRateValue.setText(new PreferenceManager(this).getRateValue()+"");


        InAppUpdateHandler.getInstance(this)
                .inAppUpdate();
    }

    //this method is for initialize views and variables
    //for example find views and handle first value of variables
    private void init()
    {
        //find parent layout
        container = findViewById(R.id.activityHome_parentLayout);

        //find Buttons
        btnStartGame    = findViewById(R.id.activityHome_btnStartGame);
        btnContinueGame = findViewById(R.id.activityHome_btnContinueGame);
        btnSelectLevel  = findViewById(R.id.activityHome_btnSelectLevel);
        btnGetFreeRate  = findViewById(R.id.activityHome_btnGetFreeRate);
        btnGetHelp      = findViewById(R.id.activityHome_btnGetHelp);
        btnRate         = findViewById(R.id.activityHome_btnStar_rate);

        tvRateValue = findViewById(R.id.activityHome_tvRateValue);

        preferenceManager = new PreferenceManager(this);
    }

    //this method is for handle onClickListener for views
    //for write .setOnClick listener
    private void handleOnClicks() {

        //find all Buttons in activity_home
        btnStartGame   .setOnClickListener(this);
        btnContinueGame.setOnClickListener(this);
        btnSelectLevel .setOnClickListener(this);
        btnGetFreeRate .setOnClickListener(this);
        btnGetHelp     .setOnClickListener(this);
    }

    //this method handle animation for first that app run
    //for example wen the app run handle in-animation for buttons,toolbar that are in activity
    private void handleViewAnimation ()
    {
        CardView
                cv_btnStart       = findViewById(R.id.activityHome_cardViewStartGame),
                cv_btnContinue    = findViewById(R.id.activityHome_cardViewContinueGame),
                cv_btnSelectLevel = findViewById(R.id.activityHome_cardViewSelectLevel),
                cv_btnGetRate     = findViewById(R.id.activityHome_cardViewGetFreeRate);
//                cv_btnGetHelp     = findViewById(R.id.activityHome_cardViewGetHelp);

        View
                toolbar             = findViewById(R.id.activityHome_clToolbar),
                toolbar_top         = findViewById(R.id.activityHome_viewTop),
                toolbar_bottomLeft  = findViewById(R.id.activityHome_viewBottomLeft),
                toolbar_bottomRight = findViewById(R.id.activityHome_viewBottomRight);


        AnimationHandler animationHandler = new AnimationHandler();


        animationHandler.doAnimation_translate(cv_btnStart,90,1500);
        animationHandler.doAnimation_translate(cv_btnContinue,400,-1500);
        animationHandler.doAnimation_translate(cv_btnSelectLevel,700,1500);
        animationHandler.doAnimation_translate(cv_btnGetRate,1100,-1500);
//        animationHandler.doAnimation_translate(cv_btnGetHelp,1500,1500);

        animationHandler.doAnimation_scale(toolbar,1500,100,0,1);
        animationHandler.doAnimation_scale(toolbar_top,1500,500,2,1);
        animationHandler.doAnimation_scale(toolbar_bottomLeft,1500,100,0,1);
        animationHandler.doAnimation_scale(toolbar_bottomRight,1500,100,0,1);

        animationHandler.doAnimation_rotate(btnRate,1500,2000,-360);
        animationHandler.doAnimation_alpha(tvRateValue,1000,2000,0f,1f);
        animationHandler.doAnimation_rotate(btnGetHelp,1500,2000,-360);
    }

    //for when fragment inflate on this layout
    public void animationForExit() {
//        container.startAnimation(AnimationUtils.loadAnimation(Activity_Home.this,R.anim.slide_out_down_layouts));
        container.animate()
                .setDuration(1000)
                .translationX(getWindowManager().getDefaultDisplay().getWidth())
                .alpha(0)
                .start();

    }

    //onClickListener
    @SuppressLint("NonConstantResourceId")
    @Override
    public void onClick(View v) {
/*
        //handling animation for all buttons in activity_home

        //handling animation translate 1 for left to right
        TranslateAnimation animation1 = new TranslateAnimation(0,700,0,0);
        animation1.setDuration(1000);

        //handling animation translate for right to left
        TranslateAnimation animation2 = new TranslateAnimation(0,-700,0,0);
        animation2.setStartOffset(1000);
        animation2.setDuration(1000);

        //connect animations in for do animation1 and after that animation2
        AnimationSet set = new AnimationSet(true);
        set.addAnimation(animation1);
        set.addAnimation(animation2);

        //start animation
        v.startAnimation(set);
*/

        //handling onClick for buttons that clicked
        switch (v.getId())
        {
            case R.id.activityHome_btnStartGame :

                getSupportFragmentManager().beginTransaction()
                        .addToBackStack(null)
                        .setCustomAnimations(R.anim.slide_in_left,android.R.anim.slide_out_right)
                        .replace(R.id.activityHome_frameLayout,new Fragment_game(container,FinalVariables.START_OR_CONTINUE__START,tvRateValue))
                        .commit();

                //handle animation for exit this layout
                animationForExit();

                break;

            case R.id.activityHome_btnContinueGame :

                if (new PreferenceManager(Activity_Home.this).canContinue()) {
                    getSupportFragmentManager().beginTransaction()
                            .addToBackStack(null)
                            .setCustomAnimations(android.R.anim.slide_in_left, android.R.anim.slide_out_right)
                            .replace(R.id.activityHome_frameLayout, new Fragment_game(container, FinalVariables.START_OR_CONTINUE__CONTINUE, tvRateValue))
                            .commit();

                    //handle animation for exit this layout
                    animationForExit();
                }
                else {
                    Toast.makeText(this, getString(R.string.no_game_played), Toast.LENGTH_SHORT).show();
                }

//                //handle animation for exit this layout
//                animationForExit();
                break;

            case R.id.activityHome_btnSelectLevel :
                getSupportFragmentManager().beginTransaction()
                        .addToBackStack(null)
                        .setCustomAnimations(R.anim.slide_in_left,android.R.anim.slide_out_right)
                        .replace(R.id.activityHome_frameLayout,new Fragment_SelectLevel(container))
                        .commit();

                //handle animation for exit this layout
                animationForExit();


                break;

            case R.id.activityHome_btnGetFreeRate :

                RewardedInterstitialAd.load(
                        this,
                        getString(R.string.HomePage_getFreeRate__RewardInterstitial),
                        new AdRequest.Builder().build(),
                        new RewardedInterstitialAdLoadCallback() {
                            @Override
                            public void onAdLoaded(@NonNull RewardedInterstitialAd rewardedInterstitialAd) {
                                super.onAdLoaded(rewardedInterstitialAd);

                                int addedRateValue = 7;
                                preferenceManager.increaseRate(addedRateValue);
                                tvRateValue.setText(preferenceManager.getRateValue()+"");

                                String msg = getString(R.string.congratulation)+" "+addedRateValue+" "+getString(R.string.rate_added_to_you);
                                Toast.makeText(Activity_Home.this, msg, Toast.LENGTH_SHORT).show();

                                if ((++rewardShownCount) <= 2 ) {
                                    onClick(v);
                                }else {
                                    rewardShownCount = 0;
                                    return;
                                }

                            }

                            @Override
                            public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                                super.onAdFailedToLoad(loadAdError);
                                Toast.makeText(Activity_Home.this, loadAdError.toString(), Toast.LENGTH_SHORT).show();
                            }
                        }
                );

                break;

            case R.id.activityHome_btnGetHelp :

                new AlertDialog.Builder(Activity_Home.this)
                        .setTitle(getString(R.string.about_game))
                        .setMessage(R.string.helpMessage)
                        .setIcon(getDrawable(R.drawable.ic_help))
                        .setCancelable(true)
                        .show();

                Toast.makeText(this, "help", Toast.LENGTH_SHORT).show();
                break;

        }

    }
/*
    //for checking underLayout in fragmentGame
    public ViewGroup getContainer() {
        return container;
    }
*/


}