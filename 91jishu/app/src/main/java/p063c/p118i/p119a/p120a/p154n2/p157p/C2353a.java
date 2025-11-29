package p063c.p118i.p119a.p120a.p154n2.p157p;

import android.graphics.Bitmap;
import com.p380uc.crashsdk.export.LogType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.zip.Inflater;
import p063c.p118i.p119a.p120a.p154n2.AbstractC2317d;
import p063c.p118i.p119a.p120a.p154n2.AbstractC2319f;
import p063c.p118i.p119a.p120a.p154n2.C2314c;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: c.i.a.a.n2.p.a */
/* loaded from: classes.dex */
public final class C2353a extends AbstractC2317d {

    /* renamed from: o */
    private final C2437b0 f10021o = new C2437b0();

    /* renamed from: p */
    private final C2437b0 f10022p = new C2437b0();

    /* renamed from: q */
    private final C2354a f10023q = new C2354a();

    /* renamed from: r */
    private Inflater f10024r;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.a.a.n2.p.a$a */
    /* loaded from: classes.dex */
    public static final class C2354a {

        /* renamed from: a */
        private final C2437b0 f10025a = new C2437b0();

        /* renamed from: b */
        private final int[] f10026b = new int[LogType.UNEXP];

        /* renamed from: c */
        private boolean f10027c;

        /* renamed from: d */
        private int f10028d;

        /* renamed from: e */
        private int f10029e;

        /* renamed from: f */
        private int f10030f;

        /* renamed from: g */
        private int f10031g;

        /* renamed from: h */
        private int f10032h;

        /* renamed from: i */
        private int f10033i;

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: e */
        public void m17979e(C2437b0 c2437b0, int i) {
            int m17618G;
            if (i < 4) {
                return;
            }
            c2437b0.m17608Q(3);
            int i2 = i - 4;
            if ((c2437b0.m17621D() & 128) != 0) {
                if (i2 < 7 || (m17618G = c2437b0.m17618G()) < 4) {
                    return;
                }
                this.f10032h = c2437b0.m17615J();
                this.f10033i = c2437b0.m17615J();
                this.f10025a.m17613L(m17618G - 4);
                i2 -= 7;
            }
            int m17603e = this.f10025a.m17603e();
            int m17602f = this.f10025a.m17602f();
            if (m17603e >= m17602f || i2 <= 0) {
                return;
            }
            int min = Math.min(i2, m17602f - m17603e);
            c2437b0.m17598j(this.f10025a.m17604d(), m17603e, min);
            this.f10025a.m17609P(m17603e + min);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: f */
        public void m17978f(C2437b0 c2437b0, int i) {
            if (i < 19) {
                return;
            }
            this.f10028d = c2437b0.m17615J();
            this.f10029e = c2437b0.m17615J();
            c2437b0.m17608Q(11);
            this.f10030f = c2437b0.m17615J();
            this.f10031g = c2437b0.m17615J();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: g */
        public void m17977g(C2437b0 c2437b0, int i) {
            if (i % 5 != 2) {
                return;
            }
            c2437b0.m17608Q(2);
            Arrays.fill(this.f10026b, 0);
            int i2 = i / 5;
            int i3 = 0;
            while (i3 < i2) {
                int m17621D = c2437b0.m17621D();
                int m17621D2 = c2437b0.m17621D();
                int m17621D3 = c2437b0.m17621D();
                int m17621D4 = c2437b0.m17621D();
                int m17621D5 = c2437b0.m17621D();
                double d = m17621D2;
                double d2 = m17621D3 - 128;
                int i4 = i3;
                double d3 = m17621D4 - 128;
                this.f10026b[m17621D] = C2476p0.m17371q((int) (d + (d3 * 1.772d)), 0, 255) | (C2476p0.m17371q((int) ((d - (0.34414d * d3)) - (d2 * 0.71414d)), 0, 255) << 8) | (m17621D5 << 24) | (C2476p0.m17371q((int) ((1.402d * d2) + d), 0, 255) << 16);
                i3 = i4 + 1;
            }
            this.f10027c = true;
        }

        /* renamed from: d */
        public C2314c m17980d() {
            int i;
            if (this.f10028d == 0 || this.f10029e == 0 || this.f10032h == 0 || this.f10033i == 0 || this.f10025a.m17602f() == 0 || this.f10025a.m17603e() != this.f10025a.m17602f() || !this.f10027c) {
                return null;
            }
            this.f10025a.m17609P(0);
            int i2 = this.f10032h * this.f10033i;
            int[] iArr = new int[i2];
            int i3 = 0;
            while (i3 < i2) {
                int m17621D = this.f10025a.m17621D();
                if (m17621D != 0) {
                    i = i3 + 1;
                    iArr[i3] = this.f10026b[m17621D];
                } else {
                    int m17621D2 = this.f10025a.m17621D();
                    if (m17621D2 != 0) {
                        i = ((m17621D2 & 64) == 0 ? m17621D2 & 63 : ((m17621D2 & 63) << 8) | this.f10025a.m17621D()) + i3;
                        Arrays.fill(iArr, i3, i, (m17621D2 & 128) == 0 ? 0 : this.f10026b[this.f10025a.m17621D()]);
                    }
                }
                i3 = i;
            }
            return new C2314c.C2316b().m18136f(Bitmap.createBitmap(iArr, this.f10032h, this.f10033i, Bitmap.Config.ARGB_8888)).m18132j(this.f10030f / this.f10028d).m18131k(0).m18134h(this.f10031g / this.f10029e, 0).m18133i(0).m18130l(this.f10032h / this.f10028d).m18135g(this.f10033i / this.f10029e).m18141a();
        }

        /* renamed from: h */
        public void m17976h() {
            this.f10028d = 0;
            this.f10029e = 0;
            this.f10030f = 0;
            this.f10031g = 0;
            this.f10032h = 0;
            this.f10033i = 0;
            this.f10025a.m17613L(0);
            this.f10027c = false;
        }
    }

    public C2353a() {
        super("PgsDecoder");
    }

    /* renamed from: B */
    private void m17985B(C2437b0 c2437b0) {
        if (c2437b0.m17607a() <= 0 || c2437b0.m17600h() != 120) {
            return;
        }
        if (this.f10024r == null) {
            this.f10024r = new Inflater();
        }
        if (!C2476p0.m17376n0(c2437b0, this.f10022p, this.f10024r)) {
            return;
        }
        c2437b0.m17611N(this.f10022p.m17604d(), this.f10022p.m17602f());
    }

    /* renamed from: C */
    private static C2314c m17984C(C2437b0 c2437b0, C2354a c2354a) {
        int m17602f = c2437b0.m17602f();
        int m17621D = c2437b0.m17621D();
        int m17615J = c2437b0.m17615J();
        int m17603e = c2437b0.m17603e() + m17615J;
        C2314c c2314c = null;
        if (m17603e > m17602f) {
            c2437b0.m17609P(m17602f);
            return null;
        }
        if (m17621D != 128) {
            switch (m17621D) {
                case 20:
                    c2354a.m17977g(c2437b0, m17615J);
                    break;
                case 21:
                    c2354a.m17979e(c2437b0, m17615J);
                    break;
                case 22:
                    c2354a.m17978f(c2437b0, m17615J);
                    break;
            }
        } else {
            c2314c = c2354a.m17980d();
            c2354a.m17976h();
        }
        c2437b0.m17609P(m17603e);
        return c2314c;
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.AbstractC2317d
    /* renamed from: y */
    protected AbstractC2319f mo17795y(byte[] bArr, int i, boolean z) {
        this.f10021o.m17611N(bArr, i);
        m17985B(this.f10021o);
        this.f10023q.m17976h();
        ArrayList arrayList = new ArrayList();
        while (this.f10021o.m17607a() >= 3) {
            C2314c m17984C = m17984C(this.f10021o, this.f10023q);
            if (m17984C != null) {
                arrayList.add(m17984C);
            }
        }
        return new C2355b(Collections.unmodifiableList(arrayList));
    }
}
