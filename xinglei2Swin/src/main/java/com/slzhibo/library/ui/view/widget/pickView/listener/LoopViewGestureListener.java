package com.slzhibo.library.ui.view.widget.pickView.listener;

import android.view.GestureDetector.SimpleOnGestureListener;
import android.view.MotionEvent;
import com.slzhibo.library.ui.view.widget.pickView.view.WheelView;

public final class LoopViewGestureListener extends SimpleOnGestureListener {
    private final WheelView wheelView;

    public LoopViewGestureListener(WheelView wheelView) {
        this.wheelView = wheelView;
    }

    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        this.wheelView.scrollBy(f2);
        return true;
    }
}
