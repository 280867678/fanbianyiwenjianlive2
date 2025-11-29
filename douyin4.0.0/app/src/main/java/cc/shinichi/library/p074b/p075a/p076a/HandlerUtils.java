package cc.shinichi.library.p074b.p075a.p076a;

import android.os.Handler;
import android.os.Message;
import java.lang.ref.WeakReference;

/* renamed from: cc.shinichi.library.b.a.a.a */
/* loaded from: classes.dex */
public final class HandlerUtils {
    private HandlerUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* compiled from: HandlerUtils.java */
    /* renamed from: cc.shinichi.library.b.a.a.a$a */
    /* loaded from: classes.dex */
    public static class HandlerC1439a extends Handler {

        /* renamed from: a */
        WeakReference<Handler.Callback> f10130a;

        public HandlerC1439a(Handler.Callback callback) {
            this.f10130a = new WeakReference<>(callback);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            WeakReference<Handler.Callback> weakReference = this.f10130a;
            if (weakReference != null && weakReference.get() != null) {
                this.f10130a.get().handleMessage(message);
            }
        }
    }
}
