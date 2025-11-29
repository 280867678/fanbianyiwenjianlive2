package e.t.a.h.f.k.y.a;

import android.os.Message;

/* compiled from: BasePopupEvent.java */
/* loaded from: classes2.dex */
public class a {

    /* compiled from: BasePopupEvent.java */
    /* renamed from: e.t.a.h.f.k.y.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public interface AbstractC0158a {
        void a(Message message);
    }

    public static Message a(int i2) {
        Message obtain = Message.obtain();
        obtain.what = i2;
        return obtain;
    }
}
