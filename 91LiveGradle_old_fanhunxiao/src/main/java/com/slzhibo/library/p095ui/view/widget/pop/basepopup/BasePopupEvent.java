package com.slzhibo.library.p095ui.view.widget.pop.basepopup;

import android.os.Message;

/* access modifiers changed from: package-private */
/* renamed from: com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupEvent */
public class BasePopupEvent {

    /* renamed from: com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupEvent$EventObserver */
    public interface EventObserver {
        void onEvent(Message message);
    }

    static Message getMessage(int i) {
        Message obtain = Message.obtain();
        obtain.what = i;
        return obtain;
    }
}
