package e.j0.j;

import d.j.b.d;

/* loaded from: classes.dex */
public final class t {

    /* renamed from: a  reason: collision with root package name */
    public int f3312a;

    /* renamed from: b  reason: collision with root package name */
    public final int[] f3313b = new int[10];

    public final int a() {
        if ((this.f3312a & 128) != 0) {
            return this.f3313b[7];
        }
        return 65535;
    }

    public final void b(t tVar) {
        d.d(tVar, "other");
        for (int i = 0; i < 10; i++) {
            boolean z = true;
            if (((1 << i) & tVar.f3312a) == 0) {
                z = false;
            }
            if (z) {
                c(i, tVar.f3313b[i]);
            }
        }
    }

    public final t c(int i, int i2) {
        if (i >= 0) {
            int[] iArr = this.f3313b;
            if (i < iArr.length) {
                this.f3312a = (1 << i) | this.f3312a;
                iArr[i] = i2;
            }
        }
        return this;
    }
}
