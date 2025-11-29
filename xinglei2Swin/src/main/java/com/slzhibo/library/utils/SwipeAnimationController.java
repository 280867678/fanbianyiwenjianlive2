package com.slzhibo.library.utils;

import android.animation.ValueAnimator;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.AnticipateOvershootInterpolator;
import android.view.animation.LayoutAnimationController;
import android.widget.RelativeLayout;
import com.slzhibo.library.R;

public class SwipeAnimationController {
    private static final String TAG = "SwipeAnimationController";
    private Animation animation;
    private LayoutAnimationController controller;
    private boolean isMoving = false;
    private Context mContext;
    private float mInitX;
    private float mInitY;
    private float mScreenwidth;
    private float mTouchSlop;
    private ViewGroup mViewGroup;
    private ValueAnimator valueAnimator;

    public SwipeAnimationController(Context context, ViewGroup viewGroup) {
        this.mContext = context;
        this.mViewGroup = viewGroup;
        this.mScreenwidth = (float) context.getResources().getDisplayMetrics().widthPixels;
        this.mTouchSlop = (float) ViewConfiguration.get(context).getScaledTouchSlop();
        this.valueAnimator = new ValueAnimator();
        this.valueAnimator.setInterpolator(new AnticipateOvershootInterpolator());
        this.valueAnimator.setDuration(200);
        this.valueAnimator.addUpdateListener(new AnimatorUpdateListener() {
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                SwipeAnimationController.this.mViewGroup.setTranslationX((float) ((Integer) valueAnimator.getAnimatedValue()).intValue());
            }
        });
        this.animation = AnimationUtils.loadAnimation(this.mContext, R.anim.fq_anim_slice_in_right);
        this.animation.setDuration(150);
        this.animation.setInterpolator(new AccelerateDecelerateInterpolator());
        this.controller = new LayoutAnimationController(this.animation);
        this.controller.setOrder(1);
    }

    public void setAnimationView(RelativeLayout relativeLayout) {
        this.mViewGroup = relativeLayout;
    }

    public boolean isMoving() {
        return this.isMoving;
    }

    public boolean processEvent(MotionEvent motionEvent) {
        if (this.valueAnimator.isRunning()) {
            return true;
        }
        VelocityTracker obtain = VelocityTracker.obtain();
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    float rawX = motionEvent.getRawX() - this.mInitX;
                    motionEvent = motionEvent.getRawY() - this.mInitY;
                    if (!this.isMoving && Math.abs(rawX) > this.mTouchSlop && Math.abs(rawX) > Math.abs(motionEvent)) {
                        this.isMoving = true;
                    }
                } else if (action != 3) {
                }
            }
            action = (int) (motionEvent.getRawX() - this.mInitX);
            obtain.addMovement(motionEvent);
            obtain.computeCurrentVelocity(100);
            motionEvent = obtain.getXVelocity(-1);
            if (this.isMoving) {
                if (action < this.mContext.getResources().getDisplayMetrics().widthPixels / 5) {
                    if (motionEvent <= 1000.0f) {
                        if (action < 0 - (this.mContext.getResources().getDisplayMetrics().widthPixels / 5) && this.mViewGroup.getTranslationX() == null) {
                            this.valueAnimator.setIntValues(new int[]{0, -((int) this.mScreenwidth)});
                            this.valueAnimator.start();
                        }
                        this.isMoving = false;
                    }
                }
                if (this.mViewGroup.getTranslationX() < null) {
                    this.mViewGroup.setLayoutAnimation(null);
                    this.mViewGroup.setTranslationX((float) ((int) this.mScreenwidth));
                    this.mViewGroup.setLayoutAnimation(this.controller);
                    this.mViewGroup.startLayoutAnimation();
                    this.mViewGroup.setTranslationX(0.0f);
                }
                this.isMoving = false;
            }
            this.mInitX = 0.0f;
            this.mInitY = 0.0f;
            obtain.clear();
            obtain.recycle();
        } else {
            this.mInitX = motionEvent.getRawX();
            this.mInitY = motionEvent.getRawY();
            obtain.addMovement(motionEvent);
        }
        return true;
    }

    public void resetClearScreen() {
        if (this.mViewGroup.getTranslationX() < 0.0f) {
            this.mViewGroup.setLayoutAnimation(null);
            this.mViewGroup.setTranslationX((float) ((int) this.mScreenwidth));
            this.mViewGroup.setLayoutAnimation(this.controller);
            this.mViewGroup.startLayoutAnimation();
            this.mViewGroup.setTranslationX(0.0f);
            this.isMoving = false;
            this.mInitX = 0.0f;
            this.mInitY = 0.0f;
        }
    }

    public void onDestroy() {
        ValueAnimator valueAnimator = this.valueAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.valueAnimator.removeAllUpdateListeners();
        }
        Animation animation = this.animation;
        if (animation != null) {
            animation.cancel();
        }
    }
}
