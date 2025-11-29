package cc.shinichi.library.p072b.p073a.p074a;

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
    public static class HandlerC1234a extends Handler {

        /* renamed from: a */
        WeakReference<Handler.Callback> f8606a;

        public HandlerC1234a(Handler.Callback callback) {
            this.f8606a = new WeakReference<>(callback);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            WeakReference<Handler.Callback> weakReference = this.f8606a;
            if (weakReference != null && weakReference.get() != null) {
                this.f8606a.get().handleMessage(message);
            }
        }
    }
}
