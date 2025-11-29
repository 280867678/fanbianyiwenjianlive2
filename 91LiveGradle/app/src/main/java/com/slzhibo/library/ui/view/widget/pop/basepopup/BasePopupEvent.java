package com.slzhibo.library.ui.view.widget.pop.basepopup;

import android.os.Message;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public class BasePopupEvent {

    /* loaded from: classes3.dex */
    public interface EventObserver {
        void onEvent(Message message);
    }

    public static Message getMessage(int i) {
        Message obtain = Message.obtain();
        obtain.what = i;
        return obtain;
    }
}
