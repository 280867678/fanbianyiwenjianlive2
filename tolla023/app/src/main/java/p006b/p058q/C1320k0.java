package p006b.p058q;

import android.os.IBinder;

/* renamed from: b.q.k0 */
/* loaded from: classes.dex */
class C1320k0 implements AbstractC1330m0 {

    /* renamed from: a */
    private final IBinder f6220a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C1320k0(IBinder iBinder) {
        this.f6220a = iBinder;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C1320k0) && ((C1320k0) obj).f6220a.equals(this.f6220a);
    }

    public int hashCode() {
        return this.f6220a.hashCode();
    }
}
