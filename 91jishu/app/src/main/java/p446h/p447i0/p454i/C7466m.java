package p446h.p447i0.p454i;

import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;

/* renamed from: h.i0.i.m */
/* loaded from: classes2.dex */
public final class C7466m {

    /* renamed from: a */
    public static final C7467a f30043a = new C7467a(null);

    /* renamed from: b */
    private int f30044b;

    /* renamed from: c */
    private final int[] f30045c = new int[10];

    /* renamed from: h.i0.i.m$a */
    /* loaded from: classes2.dex */
    public static final class C7467a {
        private C7467a() {
        }

        public /* synthetic */ C7467a(C7256g c7256g) {
            this();
        }
    }

    /* renamed from: a */
    public final int m969a(int i) {
        return this.f30045c[i];
    }

    /* renamed from: b */
    public final int m968b() {
        if ((this.f30044b & 2) != 0) {
            return this.f30045c[1];
        }
        return -1;
    }

    /* renamed from: c */
    public final int m967c() {
        if ((this.f30044b & 128) != 0) {
            return this.f30045c[7];
        }
        return 65535;
    }

    /* renamed from: d */
    public final int m966d() {
        return (this.f30044b & 16) != 0 ? this.f30045c[4] : SubsamplingScaleImageView.TILE_SIZE_AUTO;
    }

    /* renamed from: e */
    public final int m965e(int i) {
        return (this.f30044b & 32) != 0 ? this.f30045c[5] : i;
    }

    /* renamed from: f */
    public final boolean m964f(int i) {
        return ((1 << i) & this.f30044b) != 0;
    }

    /* renamed from: g */
    public final void m963g(C7466m c7466m) {
        C7261l.m1863e(c7466m, "other");
        for (int i = 0; i < 10; i++) {
            if (c7466m.m964f(i)) {
                m962h(i, c7466m.m969a(i));
            }
        }
    }

    /* renamed from: h */
    public final C7466m m962h(int i, int i2) {
        if (i >= 0) {
            int[] iArr = this.f30045c;
            if (i < iArr.length) {
                this.f30044b = (1 << i) | this.f30044b;
                iArr[i] = i2;
            }
        }
        return this;
    }

    /* renamed from: i */
    public final int m961i() {
        return Integer.bitCount(this.f30044b);
    }
}
