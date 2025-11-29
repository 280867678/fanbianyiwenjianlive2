package com.seven.movie.lvideo.mvp.ui.fragment;

import android.view.GestureDetector.SimpleOnGestureListener;
import android.view.MotionEvent;

class LVideoFragment$6 extends SimpleOnGestureListener {
    final /* synthetic */ LVideoFragment this$0;

    LVideoFragment$6(LVideoFragment lVideoFragment) {
        this.this$0 = lVideoFragment;
    }

    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        if (this.this$0.isVisible() != null) {
            if (LVideoFragment.access$300(this.this$0) == null) {
                f = motionEvent.getX() - motionEvent2.getX();
                if (this.this$0.vpLvContainer.getCurrentItem() == LVideoFragment.access$000(this.this$0).size() - 1 && f > 200.0f && f > Math.abs(motionEvent.getY() - motionEvent2.getY())) {
                    ((LVRecommendFragment) ((LittleVideoTab) LVideoFragment.access$000(this.this$0).get(this.this$0.vpLvContainer.getCurrentItem())).tabFragment).onUserInfo();
                    LVideoFragment.access$302(this.this$0, true);
                    return true;
                }
            }
        }
        return false;
    }
}
