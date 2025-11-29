package p063c.p120j.p121a.p122a.p167p2;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;

/* renamed from: c.j.a.a.p2.j0 */
/* loaded from: classes.dex */
public class C2485j0 implements AbstractC2476h {
    @Override // p063c.p120j.p121a.p122a.p167p2.AbstractC2476h
    /* renamed from: a */
    public long mo18518a() {
        return SystemClock.uptimeMillis();
    }

    @Override // p063c.p120j.p121a.p122a.p167p2.AbstractC2476h
    /* renamed from: b */
    public AbstractC2503r mo18517b(Looper looper, Handler.Callback callback) {
        return new C2487k0(new Handler(looper, callback));
    }

    @Override // p063c.p120j.p121a.p122a.p167p2.AbstractC2476h
    /* renamed from: c */
    public long mo18516c() {
        return SystemClock.elapsedRealtime();
    }
}
