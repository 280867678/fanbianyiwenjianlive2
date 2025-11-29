package p006b.p058q;

import android.os.IBinder;

/* renamed from: b.q.k0 */
/* loaded from: classes.dex */
class C1294k0 implements AbstractC1304m0 {

    /* renamed from: a */
    private final IBinder f6227a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C1294k0(IBinder iBinder) {
        this.f6227a = iBinder;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C1294k0) && ((C1294k0) obj).f6227a.equals(this.f6227a);
    }

    public int hashCode() {
        return this.f6227a.hashCode();
    }
}
