package cc.shinichi.library.b.a.a;

import android.os.Handler;
import android.os.Message;
import java.lang.ref.WeakReference;

/* compiled from: HandlerUtils.java */
/* loaded from: classes.dex */
public final class a {

    /* compiled from: HandlerUtils.java */
    /* renamed from: cc.shinichi.library.b.a.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class HandlerC0105a extends Handler {

        /* renamed from: a  reason: collision with root package name */
        WeakReference<Handler.Callback> f2840a;

        public HandlerC0105a(Handler.Callback callback) {
            this.f2840a = new WeakReference<>(callback);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            WeakReference<Handler.Callback> weakReference = this.f2840a;
            if (weakReference != null && weakReference.get() != null) {
                this.f2840a.get().handleMessage(message);
            }
        }
    }

    private a() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }
}
