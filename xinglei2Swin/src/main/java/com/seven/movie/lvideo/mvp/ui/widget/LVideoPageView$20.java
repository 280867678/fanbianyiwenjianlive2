package com.seven.movie.lvideo.mvp.ui.widget;

import android.os.Handler;
import android.os.Message;

class LVideoPageView$20 extends Handler {
    final /* synthetic */ LVideoPageView this$0;

    LVideoPageView$20(LVideoPageView lVideoPageView) {
        this.this$0 = lVideoPageView;
    }

    public void handleMessage(Message message) {
        if (message.what == 1) {
            message = this.this$0;
            message.enableTouchHeart = false;
            message.timeHandler.removeCallbacksAndMessages(null);
        }
    }
}
