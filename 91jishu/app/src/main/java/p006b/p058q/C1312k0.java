package p006b.p058q;

import android.os.IBinder;

/* renamed from: b.q.k0 */
/* loaded from: classes.dex */
class C1312k0 implements AbstractC1322m0 {

    /* renamed from: a */
    private final IBinder f6233a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C1312k0(IBinder iBinder) {
        this.f6233a = iBinder;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C1312k0) && ((C1312k0) obj).f6233a.equals(this.f6233a);
    }

    public int hashCode() {
        return this.f6233a.hashCode();
    }
}
