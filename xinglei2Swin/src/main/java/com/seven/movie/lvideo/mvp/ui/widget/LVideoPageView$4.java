package com.seven.movie.lvideo.mvp.ui.widget;

import android.view.MotionEvent;
import android.view.View;
import android.view.View.OnTouchListener;

class LVideoPageView$4 implements OnTouchListener {
    final /* synthetic */ LVideoPageView this$0;

    LVideoPageView$4(LVideoPageView lVideoPageView) {
        this.this$0 = lVideoPageView;
    }

    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == null) {
            view = this.this$0;
            if (view.enableTouchHeart && LVideoPageView.access$100(view) == null) {
                view = motionEvent.getX();
                motionEvent = motionEvent.getY();
                this.this$0.timeHandler.removeCallbacksAndMessages(null);
                this.this$0.addHeartView(Float.valueOf(view), Float.valueOf(motionEvent));
                this.this$0.timeHandler.sendEmptyMessageDelayed(1, 500);
                return true;
            }
        }
        return null;
    }
}
