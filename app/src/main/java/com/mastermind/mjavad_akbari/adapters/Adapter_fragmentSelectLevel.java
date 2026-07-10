package com.mastermind.mjavad_akbari.adapters;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.app.Dialog;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.InsetDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;

import com.mastermind.mjavad_akbari.FinalVariables;
import com.mastermind.mjavad_akbari.PreferenceManager;
import com.mastermind.mjavad_akbari.R;
import com.mastermind.mjavad_akbari.databases.DB_Handler_Played;
import com.mastermind.mjavad_akbari.fragments.Fragment_game;

public class Adapter_fragmentSelectLevel extends RecyclerView.Adapter<Adapter_fragmentSelectLevel.ViewHolder>
{
    //level that we have played till now
    private int               currentLevel;
    private FragmentActivity  activity;
    private ViewGroup         underLayout;
    private TextView          tvRateValue_selectLevel;
    private DB_Handler_Played db_played ;

    public Adapter_fragmentSelectLevel(FragmentActivity activity,ViewGroup underLayout,TextView tvRateValue_selectLevel) {
        //filling current  level
        currentLevel = new PreferenceManager(activity)
                .getLevelValue();

        //initialize db_played
        db_played = new DB_Handler_Played(activity);

        this.activity                = activity;
        this.underLayout             = underLayout;
        this.tvRateValue_selectLevel = tvRateValue_selectLevel;

    }


    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.layout_recyclerview_select_level,parent,false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, @SuppressLint("RecyclerView") final int position) {

        //if this item be current Level or fewer
        if ((position+1) <= currentLevel) {

            //set background : colors
            setBackground(position+1,holder);

            //handle visibility : text number = visible & lock icon = gone
            holder.tvLevelText.setVisibility(View.VISIBLE);
            holder.ivLock_icon.setVisibility(View.GONE);

            //set text level number
            holder.tvLevelText.setText((position+1)+"");

            int starsCount  = 0 ;

            if (position+1 < currentLevel) {
                //handle star count : after that handle star color
                starsCount = db_played.getStarCount(position + 1);
            }

            //set color for star : wins= yellow & no win= white
            switch (starsCount)
            {
                case 3:
                    //yellow
                    holder.vLeftStar_icon.getBackground().setTint(Color.parseColor("#FFEB3B"));
                    holder.vTopStar_icon.getBackground().setTint(Color.parseColor("#FFEB3B"));
                    holder.vRightStar_icon.getBackground().setTint(Color.parseColor("#FFEB3B"));
                    break;

                case 2:
                    //yellow
                    holder.vLeftStar_icon.getBackground().setTint(Color.parseColor("#FFEB3B"));
                    holder.vTopStar_icon.getBackground().setTint(Color.parseColor("#FFEB3B"));
                    //white1
                    holder.vRightStar_icon.getBackground().setTint(Color.parseColor("#ffffff"));
                    break;


                case 1:
                    //yellow
                    holder.vLeftStar_icon.getBackground().setTint(Color.parseColor("#FFEB3B"));
                    //white
                    holder.vTopStar_icon.getBackground().setTint(Color.parseColor("#ffffff"));
                    holder.vRightStar_icon.getBackground().setTint(Color.parseColor("#ffffff"));
                    break;

                // this is for current level
                case 0 :
                    //white
                    holder.vLeftStar_icon.getBackground().setTint(Color.parseColor("#ffffff"));
                    holder.vTopStar_icon.getBackground().setTint(Color.parseColor("#ffffff"));
                    holder.vRightStar_icon.getBackground().setTint(Color.parseColor("#ffffff"));
                    break;

            }

            holder.flBackground.setOnClickListener(v -> {
                //start fragmentGame
                activity.getSupportFragmentManager().beginTransaction()
                        .addToBackStack(null)
                        .setCustomAnimations(android.R.anim.slide_in_left,android.R.anim.slide_out_right)
                        .replace(R.id.fragmentSelectLevel_frameLayout,new Fragment_game(underLayout,FinalVariables.START_OR_CONTINUE__START,
                                position+1,tvRateValue_selectLevel))
                        .commit();

                //show animation exit for fragmentSelected
                animationForExit();

            });

        }
        else {
            //handle visibility : lock icon = visible & text number = gone
            holder.ivLock_icon.setVisibility(View.VISIBLE);
            holder.tvLevelText.setVisibility(View.GONE);

            // handle color for star : all stars white
            holder.vLeftStar_icon.getBackground().setTint(Color.parseColor("#ffffff"));
            holder.vTopStar_icon.getBackground().setTint(Color.parseColor("#ffffff"));
            holder.vRightStar_icon.getBackground().setTint(Color.parseColor("#ffffff"));


        }

    }

    @Override
    public int getItemCount() {
        return FinalVariables.total_levelCount;
    }

    //handle background style and color : every item has different Color
    private void setBackground(int itemNo,ViewHolder holder) {

        if (itemNo %9 == 0 ) {
            holder.flBackground.setBackground(activity.getDrawable(R.drawable.ic_select_level_light_violet));
        } else if (itemNo %8 == 0) {
            holder.flBackground.setBackground(activity.getDrawable(R.drawable.ic_select_level_violet));
        } else if (itemNo %7 == 0) {
            holder.flBackground.setBackground(activity.getDrawable(R.drawable.ic_select_level_dark_blue));
        } else if (itemNo %6 == 0) {
            holder.flBackground.setBackground(activity.getDrawable(R.drawable.ic_select_level_dark_light_blue));
        } else if (itemNo %5 == 0) {
            holder.flBackground.setBackground(activity.getDrawable(R.drawable.ic_select_level_lisht_green));
        } else if (itemNo %4 == 0) {
            holder.flBackground.setBackground(activity.getDrawable(R.drawable.ic_select_level_green));
        } else if (itemNo %3 == 0) {
            holder.flBackground.setBackground(activity.getDrawable(R.drawable.ic_select_level_dark_orange));
        } else if (itemNo %2 == 0) {
            holder.flBackground.setBackground(activity.getDrawable(R.drawable.ic_select_level_orange));
        } else if (itemNo %1 == 0) {
            holder.flBackground.setBackground(activity.getDrawable(R.drawable.ic_select_level_red));
        }

    }

    //for when other fragment inflate on this layout : fragmentGame
    private void animationForExit() {
        underLayout.startAnimation(AnimationUtils.loadAnimation(activity,R.anim.slide_out_down_layouts));

    }

    //show lose dialog while user lose game
    private void showLoseDialog() {
        View dialogView =LayoutInflater.from(activity).inflate(R.layout.layout_win_dialog,null,false);
        //views in dialog :
        TextView tvWinLose_text = dialogView.findViewById(R.id.layoutWinDialog_winText);
        TextView tvRateValue    = dialogView.findViewById(R.id.layoutWinDialog_tvIncreaseRateValue);
        TextView leftStar       = dialogView.findViewById(R.id.layoutWinDialog_tvLeftStar);
        TextView centerStar     = dialogView.findViewById(R.id.layoutWinDialog_tvCenterStar);
        TextView rightStar      = dialogView.findViewById(R.id.layoutWinDialog_tvRightStar);
        Button   btnNextLevel   = dialogView.findViewById(R.id.layoutWinDialog_btnNextLevel);
        Button   btnRestartGame = dialogView.findViewById(R.id.layoutWinDialog_btnRestartGame);
        Button   btnHome        = dialogView.findViewById(R.id.layoutWinDialog_btnHome);

        Dialog dialog = new AlertDialog.Builder(activity)
                .setCancelable(false)
                .setView(dialogView)
                .create();

        InsetDrawable insetDrawable = new InsetDrawable(new ColorDrawable(Color.TRANSPARENT),100);
        dialog.getWindow().setBackgroundDrawable(insetDrawable);

        //setup animation for dialog : in and out
        dialog.getWindow().setWindowAnimations(R.style.dialogAnimation_style);
        dialog.show();


        tvWinLose_text.setText(R.string.you_lose);
        tvRateValue.setText(0+"");
        leftStar.setBackgroundColor(Color.GRAY);
        centerStar.setBackgroundColor(Color.GRAY);
        rightStar.setBackgroundColor(Color.GRAY);
        btnNextLevel.setVisibility(View.GONE);
        btnHome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

            }
        });
        btnRestartGame.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

            }
        });



    }


    class ViewHolder extends RecyclerView.ViewHolder {

        private final View vTopStar_icon ,
                vLeftStar_icon ,
                vRightStar_icon;
        private TextView tvLevelText;
        private final ImageView ivLock_icon;
        private final FrameLayout flBackground;


        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            //stars in top of main icon
            vTopStar_icon = itemView.findViewById(R.id.layoutRecyclerviewSelectLevel_vTopStar);
            vLeftStar_icon = itemView.findViewById(R.id.layoutRecyclerviewSelectLevel_vLeftStar);
            vRightStar_icon = itemView.findViewById(R.id.layoutRecyclerviewSelectLevel_vRightStar);

            //the icon
            flBackground = itemView.findViewById(R.id.layoutRecyclerviewSelectLevel_relativeLayout);

            //inside of icon
            tvLevelText = itemView.findViewById(R.id.layoutRecyclerviewSelectLevel_tvLevelValue);
            ivLock_icon = itemView.findViewById(R.id.layoutRecyclerviewSelectLevel_lockIcon);


        }

    }

}
