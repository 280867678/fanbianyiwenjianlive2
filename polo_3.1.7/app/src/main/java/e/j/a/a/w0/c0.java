package e.j.a.a.w0;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.support.annotation.Nullable;

/* compiled from: SystemClock.java */
/* loaded from: classes.dex */
public final class c0 implements g {
    @Override // e.j.a.a.w0.g
    public long a() {
        return SystemClock.uptimeMillis();
    }

    @Override // e.j.a.a.w0.g
    public long b() {
        return SystemClock.elapsedRealtime();
    }

    @Override // e.j.a.a.w0.g
    public n a(Looper looper, @Nullable Handler.Callback callback) {
        return new d0(new Handler(looper, callback));
    }
}
