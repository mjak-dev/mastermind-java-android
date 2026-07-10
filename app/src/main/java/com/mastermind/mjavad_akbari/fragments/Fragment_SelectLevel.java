package com.mastermind.mjavad_akbari.fragments;

import android.animation.Animator;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback;
import com.mastermind.mjavad_akbari.PreferenceManager;
import com.mastermind.mjavad_akbari.R;
import com.mastermind.mjavad_akbari.adapters.Adapter_fragmentSelectLevel;

public class Fragment_SelectLevel extends Fragment implements View.OnClickListener {

    private View layout,underLayout;
    private ViewGroup container;

    //constructor
    public Fragment_SelectLevel(View underLayout) {
        //inVisible
//        underLayout.setVisibility(View.GONE);


        this.underLayout = underLayout;
    }

    private TextView tvRateValue ;
    private Button   btnBack;

    private RecyclerView recyclerView;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        layout         = inflater.inflate(R.layout.fragment_select_level, container, false);

        //initialize all variables and Views
        init();

        //handling onClick
        handleOnClick();

        //handling RecyclerView : adapter and ..
        handleRecyclerView();

        //load interstitial ad while this layout started
        loadInterstitial();

        return layout;
    }

    //initialize all variables and Views
    private void init() {
        tvRateValue  = layout.findViewById(R.id.fragmentSelectLevel_tvRateValue);
        btnBack      = layout.findViewById(R.id.fragmentSelectLevel_btnBack);
        recyclerView = layout.findViewById(R.id.fragmentSelectLevel_recyclerView);

        //container = parent ConstraintLayout
        container = layout.findViewById(R.id.fragmentSelectLevel_parentLayout);

    }

    //handling onClick
    private void handleOnClick() {
        //onclick for button back in layout
        btnBack.setOnClickListener(this);

    }

    //handling RecyclerView : adapter and ...
    private void handleRecyclerView() {
        //setup recyclerView
        recyclerView.setLayoutManager(new GridLayoutManager(getContext(),4));
        recyclerView.setAdapter(new Adapter_fragmentSelectLevel(getActivity(), container,tvRateValue));
    }

    //load interstitial ad while this layout started
    private void loadInterstitial(){
        InterstitialAd.load(
                getContext(),
                getString(R.string.select_level_interstitial),
                new AdRequest.Builder().build(),
                new InterstitialAdLoadCallback() {
                    @Override
                    public void onAdLoaded(@NonNull InterstitialAd interstitialAd) {
                        super.onAdLoaded(interstitialAd);
                    }
                }
        );
    }

    //do slide in animation : wen this layout shown to user show in animation (used in onResume)
    public void doInAnimation() {
        container.animate()
                .setDuration(1000)
                .translationXBy(getActivity().getWindowManager().getDefaultDisplay().getWidth())
                .translationX(0)
                .start();
    }

    //do in animation for underLayout and exit animation for this layout
    public void doExitAnimation() {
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
    }

    @Override
    public void onClick(View v) {
        switch (v.getId())
        {
            case R.id.fragmentSelectLevel_btnBack :
                getActivity().onBackPressed();
                break;
        }

    }

    //for handling rate Value from SharedPreference
    @Override
    public void onResume() {
        super.onResume();

        //handling rate Value in layout from SharedPreference
        tvRateValue.setText(new PreferenceManager(getContext()).getRateValue()+"");

    }

    //for animation of this layout and under layout
    @Override
    public void onStop() {
        super.onStop();

//        container.startAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.slide_out_fragment));
//        underLayout.setVisibility(View.VISIBLE);
//        underLayout.startAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.slide_in_right));


//        AnimationSet containerAnimationSet = new AnimationSet(true);
//        containerAnimationSet.addAnimation(new TranslateAnimation(0,-100,0,0));
//        containerAnimationSet.addAnimation( new AlphaAnimation(1,0));
//
//        containerAnimationSet.setDuration(600);
//        containerAnimationSet.start();
//
//        AnimationSet underLayoutAnimationSet = new AnimationSet(true);
//        underLayoutAnimationSet.addAnimation(new TranslateAnimation(-100,0,0,0));
//        underLayoutAnimationSet.addAnimation( new AlphaAnimation(0,1));
//
//        underLayoutAnimationSet.setDuration(600);
//        underLayoutAnimationSet.start();
//
//        underLayoutAnimationSet.setAnimationListener(new Animation.AnimationListener() {
//            @Override
//            public void onAnimationStart(Animation animation) {
//                underLayout.setVisibility(View.VISIBLE);
//            }
//
//            @Override
//            public void onAnimationEnd(Animation animation) {
//
//            }
//
//            @Override
//            public void onAnimationRepeat(Animation animation) {
//
//            }
//        });

        //do exit animation for this layout and do in animation for underLaout
        doExitAnimation();

    }

}