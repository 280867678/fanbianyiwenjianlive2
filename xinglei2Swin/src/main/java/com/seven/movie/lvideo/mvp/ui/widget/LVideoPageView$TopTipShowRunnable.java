package com.seven.movie.lvideo.mvp.ui.widget;

import android.widget.LinearLayout;

class LVideoPageView$TopTipShowRunnable implements Runnable {
    final /* synthetic */ LVideoPageView this$0;

    LVideoPageView$TopTipShowRunnable(LVideoPageView lVideoPageView) {
        this.this$0 = lVideoPageView;
    }

    public void run() {
        LinearLayout linearLayout = this.this$0.topTipContainer;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
        }
    }
}
