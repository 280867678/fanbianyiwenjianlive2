package p448h.p449i0.p456i;

import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;

/* renamed from: h.i0.i.m */
/* loaded from: classes2.dex */
public final class C7439m {

    /* renamed from: a */
    public static final C7440a f27194a = new C7440a(null);

    /* renamed from: b */
    private int f27195b;

    /* renamed from: c */
    private final int[] f27196c = new int[10];

    /* renamed from: h.i0.i.m$a */
    /* loaded from: classes2.dex */
    public static final class C7440a {
        private C7440a() {
        }

        public /* synthetic */ C7440a(C7229g c7229g) {
            this();
        }
    }

    /* renamed from: a */
    public final int mo25710a(int i) {
        return this.f27196c[i];
    }

    /* renamed from: b */
    public final int mo25711b() {
        if ((this.f27195b & 2) != 0) {
            return this.f27196c[1];
        }
        return -1;
    }

    /* renamed from: c */
    public final int mo25712c() {
        if ((this.f27195b & 128) != 0) {
            return this.f27196c[7];
        }
        return 65535;
    }

    /* renamed from: d */
    public final int mo25713d() {
        return (this.f27195b & 16) != 0 ? this.f27196c[4] : SubsamplingScaleImageView.TILE_SIZE_AUTO;
    }

    /* renamed from: e */
    public final int mo25714e(int i) {
        return (this.f27195b & 32) != 0 ? this.f27196c[5] : i;
    }

    /* renamed from: f */
    public final boolean mo25715f(int i) {
        return ((1 << i) & this.f27195b) != 0;
    }

    /* renamed from: g */
    public final void mo25716g(C7439m c7439m) {
        C7234l.m30617e(c7439m, "other");
        for (int i = 0; i < 10; i++) {
            if (c7439m.mo25715f(i)) {
                mo25717h(i, c7439m.mo25710a(i));
            }
        }
    }

    /* renamed from: h */
    public final C7439m mo25717h(int i, int i2) {
        if (i >= 0) {
            int[] iArr = this.f27196c;
            if (i < iArr.length) {
                this.f27195b = (1 << i) | this.f27195b;
                iArr[i] = i2;
            }
        }
        return this;
    }

    /* renamed from: i */
    public final int mo25718i() {
        return Integer.bitCount(this.f27195b);
    }
}
