package com.slzhibo.library.p115ui.view.widget.pop.basepopup;

import android.os.Message;

/* renamed from: com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupEvent */
/* loaded from: classes11.dex */
class BasePopupEvent {
    public static final int EVENT_ALIGN_KEYBOARD = 3;
    public static final int EVENT_DISMISS = 2;
    public static final int EVENT_SHOW = 1;

    /* renamed from: com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupEvent$EventObserver */
    /* loaded from: classes11.dex */
    public interface EventObserver {
        void onEvent(Message message);
    }

    BasePopupEvent() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Message getMessage(int i) {
        Message obtain = Message.obtain();
        obtain.what = i;
        return obtain;
    }
}
