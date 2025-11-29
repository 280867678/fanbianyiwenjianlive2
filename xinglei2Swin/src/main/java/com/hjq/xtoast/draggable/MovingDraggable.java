package com.hjq.xtoast.draggable;

import android.annotation.SuppressLint;
import android.view.MotionEvent;
import android.view.View;

public class MovingDraggable extends BaseDraggable {
    private float mViewDownX;
    private float mViewDownY;

    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouch(View view, MotionEvent motionEvent) {
        view = motionEvent.getAction();
        if (view == null) {
            this.mViewDownX = motionEvent.getX();
            this.mViewDownY = motionEvent.getY();
        } else if (view == 1) {
            return isTouchMove(this.mViewDownX, motionEvent.getX(), this.mViewDownY, motionEvent.getY());
        } else {
            if (view == 2) {
                updateLocation((motionEvent.getRawX() - ((float) getWindowInvisibleWidth())) - this.mViewDownX, (motionEvent.getRawY() - ((float) getWindowInvisibleHeight())) - this.mViewDownY);
            }
        }
        return null;
    }
}
