package p063c.p118i.p119a.p120a.p165p2;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;

/* renamed from: c.i.a.a.p2.j0 */
/* loaded from: classes.dex */
public class C2461j0 implements AbstractC2452h {
    @Override // p063c.p118i.p119a.p120a.p165p2.AbstractC2452h
    /* renamed from: a */
    public long mo17511a() {
        return SystemClock.uptimeMillis();
    }

    @Override // p063c.p118i.p119a.p120a.p165p2.AbstractC2452h
    /* renamed from: b */
    public AbstractC2479r mo17510b(Looper looper, Handler.Callback callback) {
        return new C2463k0(new Handler(looper, callback));
    }

    @Override // p063c.p118i.p119a.p120a.p165p2.AbstractC2452h
    /* renamed from: c */
    public long mo17509c() {
        return SystemClock.elapsedRealtime();
    }
}
