package p063c.p118i.p119a.p120a.p154n2.p157p;

import android.graphics.Bitmap;
import com.p381uc.crashsdk.export.LogType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.zip.Inflater;
import p063c.p118i.p119a.p120a.p154n2.AbstractC2299d;
import p063c.p118i.p119a.p120a.p154n2.AbstractC2301f;
import p063c.p118i.p119a.p120a.p154n2.C2296c;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: c.i.a.a.n2.p.a */
/* loaded from: classes.dex */
public final class C2335a extends AbstractC2299d {

    /* renamed from: o */
    private final C2419b0 f10015o = new C2419b0();

    /* renamed from: p */
    private final C2419b0 f10016p = new C2419b0();

    /* renamed from: q */
    private final C2336a f10017q = new C2336a();

    /* renamed from: r */
    private Inflater f10018r;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.a.a.n2.p.a$a */
    /* loaded from: classes.dex */
    public static final class C2336a {

        /* renamed from: a */
        private final C2419b0 f10019a = new C2419b0();

        /* renamed from: b */
        private final int[] f10020b = new int[LogType.UNEXP];

        /* renamed from: c */
        private boolean f10021c;

        /* renamed from: d */
        private int f10022d;

        /* renamed from: e */
        private int f10023e;

        /* renamed from: f */
        private int f10024f;

        /* renamed from: g */
        private int f10025g;

        /* renamed from: h */
        private int f10026h;

        /* renamed from: i */
        private int f10027i;

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: e */
        public void m11273e(C2419b0 c2419b0, int i) {
            int mo8856G;
            if (i < 4) {
                return;
            }
            c2419b0.mo8866Q(3);
            int i2 = i - 4;
            if ((c2419b0.mo8853D() & 128) != 0) {
                if (i2 < 7 || (mo8856G = c2419b0.mo8856G()) < 4) {
                    return;
                }
                this.f10026h = c2419b0.mo8859J();
                this.f10027i = c2419b0.mo8859J();
                this.f10019a.mo8861L(mo8856G - 4);
                i2 -= 7;
            }
            int mo8871e = this.f10019a.mo8871e();
            int mo8872f = this.f10019a.mo8872f();
            if (mo8871e >= mo8872f || i2 <= 0) {
                return;
            }
            int min = Math.min(i2, mo8872f - mo8871e);
            c2419b0.mo8876j(this.f10019a.mo8870d(), mo8871e, min);
            this.f10019a.mo8865P(mo8871e + min);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: f */
        public void m11274f(C2419b0 c2419b0, int i) {
            if (i < 19) {
                return;
            }
            this.f10022d = c2419b0.mo8859J();
            this.f10023e = c2419b0.mo8859J();
            c2419b0.mo8866Q(11);
            this.f10024f = c2419b0.mo8859J();
            this.f10025g = c2419b0.mo8859J();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: g */
        public void m11275g(C2419b0 c2419b0, int i) {
            if (i % 5 != 2) {
                return;
            }
            c2419b0.mo8866Q(2);
            Arrays.fill(this.f10020b, 0);
            int i2 = i / 5;
            int i3 = 0;
            while (i3 < i2) {
                int mo8853D = c2419b0.mo8853D();
                int mo8853D2 = c2419b0.mo8853D();
                int mo8853D3 = c2419b0.mo8853D();
                int mo8853D4 = c2419b0.mo8853D();
                int mo8853D5 = c2419b0.mo8853D();
                double d = mo8853D2;
                double d2 = mo8853D3 - 128;
                int i4 = i3;
                double d3 = mo8853D4 - 128;
                this.f10020b[mo8853D] = C2458p0.m11978q((int) (d + (d3 * 1.772d)), 0, 255) | (C2458p0.m11978q((int) ((d - (0.34414d * d3)) - (d2 * 0.71414d)), 0, 255) << 8) | (mo8853D5 << 24) | (C2458p0.m11978q((int) ((1.402d * d2) + d), 0, 255) << 16);
                i3 = i4 + 1;
            }
            this.f10021c = true;
        }

        /* renamed from: d */
        public C2296c mo8642d() {
            int i;
            if (this.f10022d == 0 || this.f10023e == 0 || this.f10026h == 0 || this.f10027i == 0 || this.f10019a.mo8872f() == 0 || this.f10019a.mo8871e() != this.f10019a.mo8872f() || !this.f10021c) {
                return null;
            }
            this.f10019a.mo8865P(0);
            int i2 = this.f10026h * this.f10027i;
            int[] iArr = new int[i2];
            int i3 = 0;
            while (i3 < i2) {
                int mo8853D = this.f10019a.mo8853D();
                if (mo8853D != 0) {
                    i = i3 + 1;
                    iArr[i3] = this.f10020b[mo8853D];
                } else {
                    int mo8853D2 = this.f10019a.mo8853D();
                    if (mo8853D2 != 0) {
                        i = ((mo8853D2 & 64) == 0 ? mo8853D2 & 63 : ((mo8853D2 & 63) << 8) | this.f10019a.mo8853D()) + i3;
                        Arrays.fill(iArr, i3, i, (mo8853D2 & 128) == 0 ? 0 : this.f10020b[this.f10019a.mo8853D()]);
                    }
                }
                i3 = i;
            }
            return new C2296c.C2298b().mo8575f(Bitmap.createBitmap(iArr, this.f10026h, this.f10027i, Bitmap.Config.ARGB_8888)).mo8579j(this.f10024f / this.f10022d).mo8580k(0).mo8577h(this.f10025g / this.f10023e, 0).mo8578i(0).mo8581l(this.f10026h / this.f10022d).mo8576g(this.f10027i / this.f10023e).mo8570a();
        }

        /* renamed from: h */
        public void mo8643h() {
            this.f10022d = 0;
            this.f10023e = 0;
            this.f10024f = 0;
            this.f10025g = 0;
            this.f10026h = 0;
            this.f10027i = 0;
            this.f10019a.mo8861L(0);
            this.f10021c = false;
        }
    }

    public C2335a() {
        super("PgsDecoder");
    }

    /* renamed from: B */
    private void m11267B(C2419b0 c2419b0) {
        if (c2419b0.mo8867a() <= 0 || c2419b0.mo8874h() != 120) {
            return;
        }
        if (this.f10018r == null) {
            this.f10018r = new Inflater();
        }
        if (!C2458p0.m11973n0(c2419b0, this.f10016p, this.f10018r)) {
            return;
        }
        c2419b0.mo8863N(this.f10016p.mo8870d(), this.f10016p.mo8872f());
    }

    /* renamed from: C */
    private static C2296c m11268C(C2419b0 c2419b0, C2336a c2336a) {
        int mo8872f = c2419b0.mo8872f();
        int mo8853D = c2419b0.mo8853D();
        int mo8859J = c2419b0.mo8859J();
        int mo8871e = c2419b0.mo8871e() + mo8859J;
        C2296c c2296c = null;
        if (mo8871e > mo8872f) {
            c2419b0.mo8865P(mo8872f);
            return null;
        }
        if (mo8853D != 128) {
            switch (mo8853D) {
                case 20:
                    c2336a.m11275g(c2419b0, mo8859J);
                    break;
                case 21:
                    c2336a.m11273e(c2419b0, mo8859J);
                    break;
                case 22:
                    c2336a.m11274f(c2419b0, mo8859J);
                    break;
            }
        } else {
            c2296c = c2336a.mo8642d();
            c2336a.mo8643h();
        }
        c2419b0.mo8865P(mo8871e);
        return c2296c;
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.AbstractC2299d
    /* renamed from: y */
    protected AbstractC2301f mo8591y(byte[] bArr, int i, boolean z) {
        this.f10015o.mo8863N(bArr, i);
        m11267B(this.f10015o);
        this.f10017q.mo8643h();
        ArrayList arrayList = new ArrayList();
        while (this.f10015o.mo8867a() >= 3) {
            C2296c m11268C = m11268C(this.f10015o, this.f10017q);
            if (m11268C != null) {
                arrayList.add(m11268C);
            }
        }
        return new C2337b(Collections.unmodifiableList(arrayList));
    }
}
