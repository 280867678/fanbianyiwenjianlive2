package p063c.p118i.p195d.p215z.p216c;

import p063c.p118i.p195d.C2947q;

/* renamed from: c.i.d.z.c.i */
/* loaded from: classes.dex */
public final class C3081i {

    /* renamed from: a */
    private final boolean f12799a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3081i(boolean z) {
        this.f12799a = z;
    }

    /* renamed from: a */
    public void m15187a(C2947q[] c2947qArr) {
        if (!this.f12799a || c2947qArr == null || c2947qArr.length < 3) {
            return;
        }
        C2947q c2947q = c2947qArr[0];
        c2947qArr[0] = c2947qArr[2];
        c2947qArr[2] = c2947q;
    }
}
