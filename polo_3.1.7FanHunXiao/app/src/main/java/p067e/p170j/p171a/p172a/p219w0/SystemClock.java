package p067e.p170j.p171a.p172a.p219w0;

import android.os.Handler;
import android.os.Looper;
import android.support.annotation.Nullable;

/* renamed from: e.j.a.a.w0.c0 */
/* loaded from: classes.dex */
public final class SystemClock implements Clock {
    @Override // p067e.p170j.p171a.p172a.p219w0.Clock
    /* renamed from: a */
    public long mo6315a() {
        return android.os.SystemClock.uptimeMillis();
    }

    @Override // p067e.p170j.p171a.p172a.p219w0.Clock
    /* renamed from: b */
    public long mo6313b() {
        return android.os.SystemClock.elapsedRealtime();
    }

    @Override // p067e.p170j.p171a.p172a.p219w0.Clock
    /* renamed from: a */
    public HandlerWrapper mo6314a(Looper looper, @Nullable Handler.Callback callback) {
        return new SystemHandlerWrapper(new Handler(looper, callback));
    }
}
