package p063c.p118i.p119a.p120a.p165p2;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;

/* renamed from: c.i.a.a.p2.j0 */
/* loaded from: classes.dex */
public class C2443j0 implements AbstractC2434h {
    @Override // p063c.p118i.p119a.p120a.p165p2.AbstractC2434h
    /* renamed from: a */
    public long mo8923a() {
        return SystemClock.uptimeMillis();
    }

    @Override // p063c.p118i.p119a.p120a.p165p2.AbstractC2434h
    /* renamed from: b */
    public AbstractC2461r mo8924b(Looper looper, Handler.Callback callback) {
        return new C2445k0(new Handler(looper, callback));
    }

    @Override // p063c.p118i.p119a.p120a.p165p2.AbstractC2434h
    /* renamed from: c */
    public long mo8925c() {
        return SystemClock.elapsedRealtime();
    }
}
