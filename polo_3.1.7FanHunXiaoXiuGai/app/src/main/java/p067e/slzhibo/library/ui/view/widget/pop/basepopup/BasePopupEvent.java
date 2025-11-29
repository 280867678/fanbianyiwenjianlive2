package p067e.slzhibo.library.ui.view.widget.pop.basepopup;

import android.os.Message;

/* renamed from: e.t.a.h.f.k.y.a.a */
/* loaded from: classes2.dex */
public class BasePopupEvent {

    /* compiled from: BasePopupEvent.java */
    /* renamed from: e.t.a.h.f.k.y.a.a$a */
    /* loaded from: classes2.dex */
    public interface AbstractC5935a {
        /* renamed from: a */
        void mo1794a(Message message);
    }

    /* renamed from: a */
    public static Message m1822a(int i) {
        Message obtain = Message.obtain();
        obtain.what = i;
        return obtain;
    }
}
