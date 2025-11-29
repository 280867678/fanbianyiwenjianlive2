package p063c.p118i.p195d.p215z.p216c;

import p063c.p118i.p195d.C2929q;

/* renamed from: c.i.d.z.c.i */
/* loaded from: classes.dex */
public final class C3063i {

    /* renamed from: a */
    private final boolean f12793a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3063i(boolean z) {
        this.f12793a = z;
    }

    /* renamed from: a */
    public void mo10457a(C2929q[] c2929qArr) {
        if (!this.f12793a || c2929qArr == null || c2929qArr.length < 3) {
            return;
        }
        C2929q c2929q = c2929qArr[0];
        c2929qArr[0] = c2929qArr[2];
        c2929qArr[2] = c2929q;
    }
}
