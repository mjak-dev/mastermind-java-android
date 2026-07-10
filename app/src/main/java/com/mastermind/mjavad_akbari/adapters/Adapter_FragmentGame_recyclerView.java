package com.mastermind.mjavad_akbari.adapters;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.rewarded.RewardedAd;
import com.google.android.gms.ads.rewarded.RewardedAdLoadCallback;
import com.mastermind.mjavad_akbari.FinalVariables;
import com.mastermind.mjavad_akbari.PreferenceManager;
import com.mastermind.mjavad_akbari.R;
import com.mastermind.mjavad_akbari.fragments.Fragment_game;
import com.mastermind.mjavad_akbari.models.Model_GameResults;
import com.mastermind.mjavad_akbari.models.Model_min_and_max;

import java.util.ArrayList;
import java.util.List;

public class Adapter_FragmentGame_recyclerView extends RecyclerView.Adapter<Adapter_FragmentGame_recyclerView.View_Holder> implements View.OnClickListener {

    private List<Model_GameResults> gameResults = new ArrayList();
    private TextView tvMinimumRangeNumber,tvMaximumRangeNumber;
    private Context    context;
    private View_Holder holder;

    private Fragment_game.OnContinueListener onContinueListener;

    //the event that after game end do
    private Fragment_game.OnWinGameListener onWinListener ;
    //the event wen user lose game
    private Fragment_game.OnLoseGameListener onLoseGameListener;

    public Adapter_FragmentGame_recyclerView(Context context, Model_GameResults gameResults, TextView tvMinimumRangeNumber, TextView tvMaximumRangeNumber) {
        this.context = context;
        this.tvMinimumRangeNumber = tvMinimumRangeNumber;
        this.tvMaximumRangeNumber = tvMaximumRangeNumber;
        this.gameResults.add(gameResults);
    }



    @NonNull
    @Override
    public View_Holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.layout_recyclerview_game,null,false);
        holder = new View_Holder(view);
        return holder;
    }


    @Override
    public void onBindViewHolder(@NonNull final View_Holder holder, @SuppressLint("RecyclerView") final int position) {

        //setup lose dialog if player lose
        if ((position+1) == 5 ) {
            onLoseGameListener
                    .onLoseGame();
            return;
        }


        //handle onClick for btn Ok
            holder.btnOk.setOnClickListener(v -> {
                //if all numbers filled and clicked button be last view in list
                if (holder.editText1.getText().toString().length() != 0 && holder.editText2.getText().toString().length() != 0
                        && holder.editText3.getText().toString().length() != 0 && holder.editText4.getText().toString().length() != 0 && position+1 == getItemCount() ) {
                    //editTexts numbers inputted
                    int number_et1 = Integer.parseInt(holder.editText1.getText().toString());
                    int number_et2 = Integer.parseInt(holder.editText2.getText().toString());
                    int number_et3 = Integer.parseInt(holder.editText3.getText().toString());
                    int number_et4 = Integer.parseInt(holder.editText4.getText().toString());


                    //initialize the boolean variables for checking win or not
                    boolean checkNumber1 = false;
                    boolean checkNumber2 = false;
                    boolean checkNumber3 = false;
                    boolean checkNumber4 = false;


                    //position = getItemCount-1

                    //check number that is true or not : for number 1
                    if (number_et1 == gameResults.get(position).getNumber1()) {
                        checkNumber1 = true;

                        //set Background blue
                        holder.editText1.setBackground(getBackground(FinalVariables.RECYCLERVIEW_MODE_WIN));
                        //disable can write for editText
                        holder.editText1.setEnabled(false);
                    } else {
                        if (number_et1 == gameResults.get(position).getNumber2() ||
                                number_et1 == gameResults.get(position).getNumber3() || number_et1 == gameResults.get(position).getNumber4()) {
                            //set Background ... (اسن عدد در یک خانه دیگر است)
                            holder.editText1.setBackground(getBackground(FinalVariables.RECYCLERVIEW_MODE_ALTER));
                        } else {
                            //set Background red (این عدد اصلا در هیچ کدام از فیلد ها نیست)
                            holder.editText1.setBackground(getBackground(FinalVariables.RECYCLERVIEW_MODE_LOSE));
                        }
                    }

                    //check number that is true or not : for number 2
                    if (number_et2 == gameResults.get(position).getNumber2()) {
                        checkNumber2 = true;

                        //set Background blue
                        holder.editText2.setBackground(getBackground(FinalVariables.RECYCLERVIEW_MODE_WIN));
                        //disable can write for editText
                        holder.editText2.setEnabled(false);
                    } else {
                        if (number_et2 == gameResults.get(position).getNumber1() ||
                                number_et2 == gameResults.get(position).getNumber3() || number_et2 == gameResults.get(position).getNumber4()) {
                            //set Background ... (اسن عدد در یک خانه دیگر است)
                            holder.editText2.setBackground(getBackground(FinalVariables.RECYCLERVIEW_MODE_ALTER));
                        } else {
                            //set Background red (این عدد اصلا در هیچ کدام از فیلد ها نیست)
                            holder.editText2.setBackground(getBackground(FinalVariables.RECYCLERVIEW_MODE_LOSE));
                        }
                    }

                    //check number that is true or not : for number 3
                    if (number_et3 == gameResults.get(position).getNumber3()) {
                        checkNumber3 = true;

                        //set Background blue
                        holder.editText3.setBackground(getBackground(FinalVariables.RECYCLERVIEW_MODE_WIN));
                        //disable can write for editText
                        holder.editText3.setEnabled(false);
                    } else {
                        if (number_et3 == gameResults.get(position).getNumber1() ||
                                number_et3 == gameResults.get(position).getNumber2() || number_et3 == gameResults.get(position).getNumber4()) {
                            //set Background ... (اسن عدد در یک خانه دیگر است)
                            holder.editText3.setBackground(getBackground(FinalVariables.RECYCLERVIEW_MODE_ALTER));
                        } else {
                            //set Background red (این عدد اصلا در هیچ کدام از فیلد ها نیست)
                            holder.editText3.setBackground(getBackground(FinalVariables.RECYCLERVIEW_MODE_LOSE));
                        }
                    }

                    //check number that is true or not : for number 4
                    if (number_et4 == gameResults.get(position).getNumber4()) {
                        checkNumber4 = true;

                        //set Background blue
                        holder.editText4.setBackground(getBackground(FinalVariables.RECYCLERVIEW_MODE_WIN));
                        //disable can write for editText
                        holder.editText4.setEnabled(false);
                    } else {
                        if (number_et4 == gameResults.get(position).getNumber1() ||
                                number_et4 == gameResults.get(position).getNumber2() || number_et4 == gameResults.get(position).getNumber3()) {
                            //set Background ... (اسن عدد در یک خانه دیگر است)
                            holder.editText4.setBackground(getBackground(FinalVariables.RECYCLERVIEW_MODE_ALTER));
                        } else {
                            //set Background red (این عدد اصلا در هیچ کدام از فیلد ها نیست)
                            holder.editText4.setBackground(getBackground(FinalVariables.RECYCLERVIEW_MODE_LOSE));
                        }
                    }


                    //if win
                    if (checkNumber1 && checkNumber2 && checkNumber3 && checkNumber4) {
                        //go to next level
                        if (onWinListener != null)
                            onWinListener.onWinGameListener();

                    } else {
                        //disable can write for editTexts
                        holder.editText1.setEnabled(false);
                        holder.editText2.setEnabled(false);
                        holder.editText3.setEnabled(false);
                        holder.editText4.setEnabled(false);

                        //add new to list
                        gameResults.add(gameResults.get(position));
                        notifyDataSetChanged();
                    }

                }
            });

            if (onContinueListener != null) {
                onContinueListener.onContinueListener();
            }


        //handle TextChange for editTexts :   set minimumRange and maximumRange in ui
        holder.editText1.setOnFocusChangeListener(new OnTextChanged(gameResults.get(position).getMinAndMaxNumber1()));
        holder.editText2.setOnFocusChangeListener(new OnTextChanged(gameResults.get(position).getMinAndMaxNumber2()));
        holder.editText3.setOnFocusChangeListener(new OnTextChanged(gameResults.get(position).getMinAndMaxNumber3()));
        holder.editText4.setOnFocusChangeListener(new OnTextChanged(gameResults.get(position).getMinAndMaxNumber4()));
    }

    @Override
    public int getItemCount() {
        return gameResults.size();
    }


    //for when button CompleteStar or HalfStar pressed  (call this method in fragmentGame)
    public void helpUserWithRate (short button) {
        PreferenceManager preferenceManager = new PreferenceManager(context);

        switch (button)
        {
            case FinalVariables.ANSWER_USER_WITH_RATE_BUTTON_COMPLETE_STAR :

                //check rate value and mines that ..........
                if (preferenceManager.getRateValue() < 40) {

                    View inflatedRateView = LayoutInflater.from(context).inflate(R.layout.free_rate_dialog,null);
                    ((ImageView)inflatedRateView.findViewById(R.id.freeRateDialog_ivRateIcon)).setImageResource(R.drawable.ic_star_complete);
                    ((Button)inflatedRateView.findViewById(R.id.freeRateDialog_btnGetRate)).setOnClickListener(this);
                    AlertDialog dialog = new AlertDialog.Builder(context)
                            .setCancelable(true)
                            .setView(inflatedRateView)
                            .setCancelable(true)
                            .create();
                    //set null background for round background corner radius
                    dialog.getWindow()
                            .setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
                    dialog.show();

                    return;
                }
                preferenceManager.minesRate(40);


                //set text the true result for theme
                holder.editText1.setText(gameResults.get(0).getNumber1()+"");
                holder.editText2.setText(gameResults.get(0).getNumber2()+"");
                holder.editText3.setText(gameResults.get(0).getNumber3()+"");
                holder.editText4.setText(gameResults.get(0).getNumber4()+"");

                //disable can write for theme
                holder.editText1.setEnabled(false);
                holder.editText2.setEnabled(false);
                holder.editText3.setEnabled(false);
                holder.editText4.setEnabled(false);

                break;

            case FinalVariables.ANSWER_USER_WITH_RATE_BUTTON_HALF_STAR:

                //check rate value and mines that ..........
                if (preferenceManager.getRateValue() < 10) {
                    View inflatedRateView = LayoutInflater.from(context).inflate(R.layout.free_rate_dialog,null);
                    ((ImageView)inflatedRateView.findViewById(R.id.freeRateDialog_ivRateIcon)).setImageResource(R.drawable.ic_star_half);
                    ((Button)inflatedRateView.findViewById(R.id.freeRateDialog_btnGetRate)).setOnClickListener(this);
                    AlertDialog dialog = new AlertDialog.Builder(context)
                            .setCancelable(true)
                            .setView(inflatedRateView)
                            .create();
                    //set null background for round background corner radius
                    dialog.getWindow()
                            .setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
                    dialog.show();


                    return;
                }
                preferenceManager.minesRate(10);



                //number in editTexts
                int editText_1_Number = -1;
                int editText_2_Number = -1;
                int editText_3_Number = -1;
                int editText_4_Number = -1;

                //fill numbers
                if (holder.editText1.getText().toString().length() != 0 ) {
                    editText_1_Number = Integer.parseInt(holder.editText1.getText().toString());
                }
                if (holder.editText2.getText().toString().length() != 0 ) {
                    editText_2_Number = Integer.parseInt(holder.editText2.getText().toString());
                }
                if (holder.editText3.getText().toString().length() != 0) {
                    editText_3_Number = Integer.parseInt(holder.editText3.getText().toString());
                }
                if (holder.editText4.getText().toString().length() != 0 ) {
                    editText_4_Number  = Integer.parseInt(holder.editText4.getText().toString());
                }

                // check every of theme no have true value fill that
                if (editText_1_Number != gameResults.get(0).getNumber1()) {
                    holder.editText1.setText(gameResults.get(0).getNumber1()+"");
                    holder.editText1.setEnabled(false);
                    return;
                } else if (editText_2_Number != gameResults.get(0).getNumber2()) {
                    holder.editText2.setText(gameResults.get(0).getNumber2()+"");
                    holder.editText2.setEnabled(false);
                    return;
                } else if (editText_3_Number != gameResults.get(0).getNumber3()) {
                    holder.editText3.setText(gameResults.get(0).getNumber3()+"");
                    holder.editText3.setEnabled(false);
                    return;
                } else if (editText_4_Number != gameResults.get(0).getNumber4()) {
                    holder.editText4.setText(gameResults.get(0).getNumber4()+"");
                    holder.editText4.setEnabled(false);
                    return;
                }




                break;

        }


    }

    //for get the background (getBackground Blue,getBackground Yellow,getBackground Red)
    private Drawable getBackground (int mode) {

        Drawable drawable = context.getDrawable(R.drawable.circle);

        switch (mode) {
            case FinalVariables.RECYCLERVIEW_MODE_WIN:
                //color = green
                drawable.setTint(Color.parseColor("#28C32F"));
                break;

            case FinalVariables.RECYCLERVIEW_MODE_ALTER:
                //color = blue
                drawable.setTint(Color.parseColor("#4791F2"));
                break;

            case FinalVariables.RECYCLERVIEW_MODE_LOSE:
                //color = red
                drawable.setTint(Color.parseColor("#FFFF0000"));
                break;

        }

        return drawable;
    }

    public EditText getEditTexts_holder(int position) {

        switch (position)
        {
            case 4:
                return holder.editText4;

            case 3:
                return holder.editText3;

            case 2:
                return holder.editText2;

            case 1:
                return holder.editText1;
        }

        return null;
    }


    //onWinGameListener setter
    public void setOnWinListener(Fragment_game.OnWinGameListener onWinListener) {
        this.onWinListener = onWinListener;
    }

    //onContinueListener setter
    public void setOnContinueListener(Fragment_game.OnContinueListener onContinueListener) {
        this.onContinueListener = onContinueListener;
    }

    //onLoseListener setter
    public void setOnLoseGameListener(Fragment_game.OnLoseGameListener onLoseGameListener) {
        this.onLoseGameListener = onLoseGameListener;
    }


    @Override
    public void onClick(View v) {
        switch (v.getId())
        {
            //for getting free rate (adMob service)
            case R.id.freeRateDialog_btnGetRate:
                RewardedAd.load(
                        context,
                        context.getString(R.string.dialog_getFreeRate_reward),
                        new AdRequest.Builder().build(),
                        new RewardedAdLoadCallback() {
                            @Override
                            public void onAdLoaded(@NonNull RewardedAd rewardedAd) {
                                super.onAdLoaded(rewardedAd);

                                int addedRateValue = 9;
                                new PreferenceManager(context).increaseRate(addedRateValue);

                                String msg = context.getString(R.string.congratulation)+" "+addedRateValue+" "+context.getString(R.string.rate_added_to_you);
                                Toast.makeText(context, msg, Toast.LENGTH_SHORT).show();


                            }
                        }
                );

                break;
        }
    }

    //class ViewHolder for views
    class View_Holder extends RecyclerView.ViewHolder {

        private CardView layoutEditTexts;
        private Button   btnOk;
        private EditText editText1,editText2,editText3,editText4;


        public View_Holder(@NonNull View itemView) {
            super(itemView);

            //finding layout
            layoutEditTexts = itemView.findViewById(R.id.layoutRecyclerviewGame_cardViewLayoutEditTexts);

            //finding button Ok in layout
            btnOk = itemView.findViewById(R.id.layoutRecyclerViewGame_btnOk);

            //finding EditTexts in layout
            editText1 = itemView.findViewById(R.id.layoutRecyclerviewGame_editText1);
            editText2 = itemView.findViewById(R.id.layoutRecyclerviewGame_editText2);
            editText3 = itemView.findViewById(R.id.layoutRecyclerviewGame_editText3);
            editText4 = itemView.findViewById(R.id.layoutRecyclerviewGame_editText4);

        }

    }

    //class OnTextChange : for set the value of minimum and maximum number range in ui layout and check inputted number is true or not
    class OnTextChanged implements View.OnFocusChangeListener {

        private Model_min_and_max minAndMax;

        public OnTextChanged(Model_min_and_max min_and_max) {
            this.minAndMax = min_and_max;
        }

        @Override
        public void onFocusChange(View v, boolean hasFocus) {
            //set ui minimum and maximum  (number Range)
            tvMinimumRangeNumber.setText(minAndMax.getMinimum()+"");
            tvMaximumRangeNumber.setText(minAndMax.getMaximum()+"");

        }
    }

}
