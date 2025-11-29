package p451h.p452k0.p459i;

import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;

/* renamed from: h.k0.i.m */
/* loaded from: classes2.dex */
public final class C7814m {

    /* renamed from: a */
    public static final C7815a f30806a = new C7815a(null);

    /* renamed from: b */
    private int f30807b;

    /* renamed from: c */
    private final int[] f30808c = new int[10];

    /* renamed from: h.k0.i.m$a */
    /* loaded from: classes2.dex */
    public static final class C7815a {
        private C7815a() {
        }

        public /* synthetic */ C7815a(C7598g c7598g) {
            this();
        }
    }

    /* renamed from: a */
    public final int m1069a(int i) {
        return this.f30808c[i];
    }

    /* renamed from: b */
    public final int m1068b() {
        if ((this.f30807b & 2) != 0) {
            return this.f30808c[1];
        }
        return -1;
    }

    /* renamed from: c */
    public final int m1067c() {
        if ((this.f30807b & 128) != 0) {
            return this.f30808c[7];
        }
        return 65535;
    }

    /* renamed from: d */
    public final int m1066d() {
        return (this.f30807b & 16) != 0 ? this.f30808c[4] : SubsamplingScaleImageView.TILE_SIZE_AUTO;
    }

    /* renamed from: e */
    public final int m1065e(int i) {
        return (this.f30807b & 32) != 0 ? this.f30808c[5] : i;
    }

    /* renamed from: f */
    public final boolean m1064f(int i) {
        return ((1 << i) & this.f30807b) != 0;
    }

    /* renamed from: g */
    public final void m1063g(C7814m c7814m) {
        C7603l.m1980e(c7814m, "other");
        for (int i = 0; i < 10; i++) {
            if (c7814m.m1064f(i)) {
                m1062h(i, c7814m.m1069a(i));
            }
        }
    }

    /* renamed from: h */
    public final C7814m m1062h(int i, int i2) {
        if (i >= 0) {
            int[] iArr = this.f30808c;
            if (i < iArr.length) {
                this.f30807b = (1 << i) | this.f30807b;
                iArr[i] = i2;
            }
        }
        return this;
    }

    /* renamed from: i */
    public final int m1061i() {
        return Integer.bitCount(this.f30807b);
    }
}
