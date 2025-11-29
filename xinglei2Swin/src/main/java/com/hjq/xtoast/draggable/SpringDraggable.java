package com.hjq.xtoast.draggable;

import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;

public class SpringDraggable extends BaseDraggable {
    private final int mOrientation;
    private float mViewDownX;
    private float mViewDownY;

    public SpringDraggable() {
        this(0);
    }

    public SpringDraggable(int i) {
        this.mOrientation = i;
        i = this.mOrientation;
        if (i == 0) {
            return;
        }
        if (i != 1) {
            throw new IllegalArgumentException("You cannot pass in directions other than horizontal or vertical");
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouch(View view, MotionEvent motionEvent) {
        view = motionEvent.getAction();
        if (view == null) {
            this.mViewDownX = motionEvent.getX();
            this.mViewDownY = motionEvent.getY();
        } else if (view == 1) {
            view = motionEvent.getRawX() - ((float) getWindowInvisibleWidth());
            float rawY = motionEvent.getRawY() - ((float) getWindowInvisibleHeight());
            int i = this.mOrientation;
            float screenWidth;
            if (i == 0) {
                screenWidth = (float) getScreenWidth();
                if (view < screenWidth / 2.0f) {
                    screenWidth = 0.0f;
                }
                float f = this.mViewDownX;
                startHorizontalAnimation(view - f, screenWidth - f, rawY - this.mViewDownY);
            } else if (i == 1) {
                screenWidth = (float) getScreenHeight();
                if (rawY < screenWidth / 2.0f) {
                    screenWidth = 0.0f;
                }
                startVerticalAnimation(view - this.mViewDownX, rawY - this.mViewDownY, screenWidth);
            }
            return isTouchMove(this.mViewDownX, motionEvent.getX(), this.mViewDownY, motionEvent.getY());
        } else if (view == 2) {
            updateLocation((motionEvent.getRawX() - ((float) getWindowInvisibleWidth())) - this.mViewDownX, (motionEvent.getRawY() - ((float) getWindowInvisibleHeight())) - this.mViewDownY);
        }
        return null;
    }

    private int getScreenWidth() {
        WindowManager windowManager = getWindowManager();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.widthPixels;
    }

    private int getScreenHeight() {
        WindowManager windowManager = getWindowManager();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.heightPixels;
    }

    private void startHorizontalAnimation(float f, float f2, float f3) {
        f = ValueAnimator.ofFloat(new float[]{f, f2});
        f.setDuration(500);
        f.addUpdateListener(new SpringDraggable$1(this, f3));
        f.start();
    }

    private void startVerticalAnimation(float f, float f2, float f3) {
        f2 = ValueAnimator.ofFloat(new float[]{f2, f3});
        f2.setDuration(500);
        f2.addUpdateListener(new SpringDraggable$2(this, f));
        f2.start();
    }
}
