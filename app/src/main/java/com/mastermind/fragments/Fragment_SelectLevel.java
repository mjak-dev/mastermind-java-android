package com.mastermind.fragments;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.TextView;

import com.mastermind.Activity_Home;
import com.mastermind.PreferenceManager;
import com.mastermind.R;
import com.mastermind.adapters.Adapter_fragmentSelectLevel;

public class Fragment_SelectLevel extends Fragment implements View.OnClickListener {

    private View layout,underLayout;
    private ViewGroup container;

    //constructor
    public Fragment_SelectLevel(View underLayout) {
        //inVisible
        underLayout.setVisibility(View.GONE);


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
        container.startAnimation(AnimationUtils.loadAnimation(getContext(),R.anim.slide_out_fragment));
        underLayout.setVisibility(View.VISIBLE);
        underLayout.startAnimation(AnimationUtils.loadAnimation(getContext(),R.anim.slide_in_right));
    }

}