package com.slzhibo.library.ui.view.widget.pickView.timer;

import android.os.Handler;
import android.os.Message;
import com.slzhibo.library.ui.view.widget.pickView.view.WheelView;
import com.slzhibo.library.ui.view.widget.pickView.view.WheelView.ACTION;

public final class MessageHandler extends Handler {
    public static final int WHAT_INVALIDATE_LOOP_VIEW = 1000;
    public static final int WHAT_ITEM_SELECTED = 3000;
    public static final int WHAT_SMOOTH_SCROLL = 2000;
    private final WheelView wheelView;

    public MessageHandler(WheelView wheelView) {
        this.wheelView = wheelView;
    }

    public final void handleMessage(Message message) {
        message = message.what;
        if (message == 1000) {
            this.wheelView.invalidate();
        } else if (message == 2000) {
            this.wheelView.smoothScroll(ACTION.FLING);
        } else if (message == 3000) {
            this.wheelView.onItemSelected();
        }
    }
}
