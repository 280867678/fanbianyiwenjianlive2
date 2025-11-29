package com.seven.movie.lvideo.mvp.view;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.View.OnTouchListener;

class LVideoView$2 implements OnTouchListener {
    final /* synthetic */ LVideoView this$0;

    LVideoView$2(LVideoView lVideoView) {
        this.this$0 = lVideoView;
    }

    public boolean onTouch(View view, MotionEvent motionEvent) {
        view = new Rect();
        LVideoView.access$000(this.this$0).getHitRect(view);
        if (motionEvent.getY() < ((float) (view.top - 500)) || motionEvent.getY() > ((float) (view.bottom + 500))) {
            return null;
        }
        float height = (float) (view.top + (view.height() / 2));
        float x = motionEvent.getX() - ((float) view.left);
        float width = x < 0.0f ? 0.0f : x > ((float) view.width()) ? (float) view.width() : x;
        return LVideoView.access$100(this.this$0).onTouchEvent(MotionEvent.obtain(motionEvent.getDownTime(), motionEvent.getEventTime(), motionEvent.getAction(), width, height, motionEvent.getMetaState()));
    }
}
