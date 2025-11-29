package tencent.p774y6;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;

/* compiled from: SystemClock.java */
/* renamed from: tencent.y6.i0 */
/* loaded from: classes.dex */
public class C6954i0 implements AbstractC6953h {
    @Override // tencent.p774y6.AbstractC6953h
    /* renamed from: a */
    public long mo678a() {
        return SystemClock.uptimeMillis();
    }

    @Override // tencent.p774y6.AbstractC6953h
    /* renamed from: b */
    public HandlerWrapper mo677b(Looper looper, Handler.Callback callback) {
        return new SystemHandlerWrapper(new Handler(looper, callback));
    }

    @Override // tencent.p774y6.AbstractC6953h
    /* renamed from: c */
    public void mo676c() {
    }

    @Override // tencent.p774y6.AbstractC6953h
    /* renamed from: d */
    public long mo675d() {
        return SystemClock.elapsedRealtime();
    }
}
