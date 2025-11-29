package com.slzhibo.library.ui.view.widget.pop.basepopup;

import android.os.Message;

/* access modifiers changed from: package-private */
public class BasePopupEvent {
    public static final int EVENT_ALIGN_KEYBOARD = 3;
    public static final int EVENT_DISMISS = 2;
    public static final int EVENT_SHOW = 1;

    public interface EventObserver {
        void onEvent(Message message);
    }

    BasePopupEvent() {
    }

    static Message getMessage(int i) {
        Message obtain = Message.obtain();
        obtain.what = i;
        return obtain;
    }
}
