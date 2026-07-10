package com.mastermind.mjavad_akbari;

import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.RotateAnimation;
import android.view.animation.ScaleAnimation;
import android.view.animation.TranslateAnimation;

public class AnimationHandler
{

    //animations for doing

    //translate animation Handler
    void doAnimation_translate(View view, int startOffSet, float fromX)
    {
        TranslateAnimation animation = new TranslateAnimation(fromX,0,-200,0);
        animation.setDuration(400);
        animation.setStartOffset(startOffSet);

        view.startAnimation(animation);
    }
    //scale animation Handler
    void doAnimation_scale(View view,int duration,int startOffSet,float from,float to)
    {
        ScaleAnimation scaleAnimation = new ScaleAnimation(from,to,from,to);
        scaleAnimation.setDuration(duration);
        scaleAnimation.setStartOffset(startOffSet);

        view.startAnimation(scaleAnimation);
    }
    //rotate animation Handler
    void doAnimation_rotate(View view,int duration,int startOffSet,float toDegrees)
    {
        RotateAnimation rotateAnimation = new RotateAnimation(0,toDegrees,100,100);
        rotateAnimation.setDuration(duration);
        rotateAnimation.setStartOffset(startOffSet);

        view.startAnimation(rotateAnimation);
    }
    //alpha animation Handler
    void doAnimation_alpha(View view,int duration,int startOffSet,float from,float to)
    {
        AlphaAnimation alphaAnimation = new AlphaAnimation(from,to);
        alphaAnimation.setDuration(duration);
        alphaAnimation.setStartOffset(startOffSet);

        view.startAnimation(alphaAnimation);

    }

}
