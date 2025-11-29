package com.seven.movie.lvideo.mvp.ui.activity;

import android.view.GestureDetector.SimpleOnGestureListener;
import android.view.MotionEvent;

class UpInfoActivity$6 extends SimpleOnGestureListener {
    final /* synthetic */ UpInfoActivity this$0;

    UpInfoActivity$6(UpInfoActivity upInfoActivity) {
        this.this$0 = upInfoActivity;
    }

    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        f = motionEvent.getX() - motionEvent2.getX();
        if (this.this$0.nowPagePos != null || motionEvent.getX() - motionEvent2.getX() >= -200.0f || Math.abs(f) <= Math.abs(motionEvent.getY() - motionEvent2.getY())) {
            return null;
        }
        UpInfoActivity.access$300(this.this$0);
        return true;
    }
}
