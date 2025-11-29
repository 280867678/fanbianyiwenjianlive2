package cc.shinichi.library.p029b.p030a;

import android.os.Handler;
import android.os.Message;
import java.lang.ref.WeakReference;

/* renamed from: cc.shinichi.library.b.a.a */
/* loaded from: classes2.dex */
public final class C1017a {
    private C1017a() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: cc.shinichi.library.b.a.a$a */
    /* loaded from: classes2.dex */
    public static class HandlerC1018a extends Handler {

        /* renamed from: a */
        WeakReference<Handler.Callback> f3039a;

        public HandlerC1018a(Handler.Callback callback) {
            this.f3039a = new WeakReference<>(callback);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            WeakReference<Handler.Callback> weakReference = this.f3039a;
            if (weakReference != null && weakReference.get() != null) {
                this.f3039a.get().handleMessage(message);
            }
        }
    }
}
