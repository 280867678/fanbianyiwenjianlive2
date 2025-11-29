package com.slzhibo.library.ui.interfaces;

import android.view.MotionEvent;
import android.view.View;
import android.view.View.OnTouchListener;

public class OnClickWebViewListener implements OnTouchListener {
    public static final int FINGER_DRAGGING = 2;
    public static final int FINGER_RELEASED = 0;
    public static final int FINGER_TOUCHED = 1;
    public static final int FINGER_UNDEFINED = 3;
    private int fingerState = 0;

    public void onClick(View view) {
    }

    public boolean onTouch(View view, MotionEvent motionEvent) {
        motionEvent = motionEvent.getAction();
        if (motionEvent != null) {
            if (motionEvent == 1) {
                motionEvent = this.fingerState;
                if (motionEvent != 2) {
                    this.fingerState = 0;
                    onClick(view);
                } else if (motionEvent == 2) {
                    this.fingerState = 0;
                } else {
                    this.fingerState = 3;
                }
            } else if (motionEvent != 2) {
                this.fingerState = 3;
            } else {
                view = this.fingerState;
                if (view != 1) {
                    if (view != 2) {
                        this.fingerState = 3;
                    }
                }
                this.fingerState = 2;
            }
        } else if (this.fingerState == null) {
            this.fingerState = 1;
        } else {
            this.fingerState = 3;
        }
        return false;
    }
}
