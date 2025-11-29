package p063c.p120j.p121a.p122a.p156n2.p159p;

import android.graphics.Bitmap;
import com.p385uc.crashsdk.export.LogType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.zip.Inflater;
import p063c.p120j.p121a.p122a.p156n2.AbstractC2341d;
import p063c.p120j.p121a.p122a.p156n2.AbstractC2343f;
import p063c.p120j.p121a.p122a.p156n2.C2338c;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: c.j.a.a.n2.p.a */
/* loaded from: classes.dex */
public final class C2377a extends AbstractC2341d {

    /* renamed from: o */
    private final C2461b0 f10049o = new C2461b0();

    /* renamed from: p */
    private final C2461b0 f10050p = new C2461b0();

    /* renamed from: q */
    private final C2378a f10051q = new C2378a();

    /* renamed from: r */
    private Inflater f10052r;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.j.a.a.n2.p.a$a */
    /* loaded from: classes.dex */
    public static final class C2378a {

        /* renamed from: a */
        private final C2461b0 f10053a = new C2461b0();

        /* renamed from: b */
        private final int[] f10054b = new int[LogType.UNEXP];

        /* renamed from: c */
        private boolean f10055c;

        /* renamed from: d */
        private int f10056d;

        /* renamed from: e */
        private int f10057e;

        /* renamed from: f */
        private int f10058f;

        /* renamed from: g */
        private int f10059g;

        /* renamed from: h */
        private int f10060h;

        /* renamed from: i */
        private int f10061i;

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: e */
        public void m18986e(C2461b0 c2461b0, int i) {
            int m18625G;
            if (i < 4) {
                return;
            }
            c2461b0.m18615Q(3);
            int i2 = i - 4;
            if ((c2461b0.m18628D() & 128) != 0) {
                if (i2 < 7 || (m18625G = c2461b0.m18625G()) < 4) {
                    return;
                }
                this.f10060h = c2461b0.m18622J();
                this.f10061i = c2461b0.m18622J();
                this.f10053a.m18620L(m18625G - 4);
                i2 -= 7;
            }
            int m18610e = this.f10053a.m18610e();
            int m18609f = this.f10053a.m18609f();
            if (m18610e >= m18609f || i2 <= 0) {
                return;
            }
            int min = Math.min(i2, m18609f - m18610e);
            c2461b0.m18605j(this.f10053a.m18611d(), m18610e, min);
            this.f10053a.m18616P(m18610e + min);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: f */
        public void m18985f(C2461b0 c2461b0, int i) {
            if (i < 19) {
                return;
            }
            this.f10056d = c2461b0.m18622J();
            this.f10057e = c2461b0.m18622J();
            c2461b0.m18615Q(11);
            this.f10058f = c2461b0.m18622J();
            this.f10059g = c2461b0.m18622J();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: g */
        public void m18984g(C2461b0 c2461b0, int i) {
            if (i % 5 != 2) {
                return;
            }
            c2461b0.m18615Q(2);
            Arrays.fill(this.f10054b, 0);
            int i2 = i / 5;
            int i3 = 0;
            while (i3 < i2) {
                int m18628D = c2461b0.m18628D();
                int m18628D2 = c2461b0.m18628D();
                int m18628D3 = c2461b0.m18628D();
                int m18628D4 = c2461b0.m18628D();
                int m18628D5 = c2461b0.m18628D();
                double d = m18628D2;
                double d2 = m18628D3 - 128;
                int i4 = i3;
                double d3 = m18628D4 - 128;
                this.f10054b[m18628D] = C2500p0.m18378q((int) (d + (d3 * 1.772d)), 0, 255) | (C2500p0.m18378q((int) ((d - (0.34414d * d3)) - (d2 * 0.71414d)), 0, 255) << 8) | (m18628D5 << 24) | (C2500p0.m18378q((int) ((1.402d * d2) + d), 0, 255) << 16);
                i3 = i4 + 1;
            }
            this.f10055c = true;
        }

        /* renamed from: d */
        public C2338c m18987d() {
            int i;
            if (this.f10056d == 0 || this.f10057e == 0 || this.f10060h == 0 || this.f10061i == 0 || this.f10053a.m18609f() == 0 || this.f10053a.m18610e() != this.f10053a.m18609f() || !this.f10055c) {
                return null;
            }
            this.f10053a.m18616P(0);
            int i2 = this.f10060h * this.f10061i;
            int[] iArr = new int[i2];
            int i3 = 0;
            while (i3 < i2) {
                int m18628D = this.f10053a.m18628D();
                if (m18628D != 0) {
                    i = i3 + 1;
                    iArr[i3] = this.f10054b[m18628D];
                } else {
                    int m18628D2 = this.f10053a.m18628D();
                    if (m18628D2 != 0) {
                        i = ((m18628D2 & 64) == 0 ? m18628D2 & 63 : ((m18628D2 & 63) << 8) | this.f10053a.m18628D()) + i3;
                        Arrays.fill(iArr, i3, i, (m18628D2 & 128) == 0 ? 0 : this.f10054b[this.f10053a.m18628D()]);
                    }
                }
                i3 = i;
            }
            return new C2338c.C2340b().m19143f(Bitmap.createBitmap(iArr, this.f10060h, this.f10061i, Bitmap.Config.ARGB_8888)).m19139j(this.f10058f / this.f10056d).m19138k(0).m19141h(this.f10059g / this.f10057e, 0).m19140i(0).m19137l(this.f10060h / this.f10056d).m19142g(this.f10061i / this.f10057e).m19148a();
        }

        /* renamed from: h */
        public void m18983h() {
            this.f10056d = 0;
            this.f10057e = 0;
            this.f10058f = 0;
            this.f10059g = 0;
            this.f10060h = 0;
            this.f10061i = 0;
            this.f10053a.m18620L(0);
            this.f10055c = false;
        }
    }

    public C2377a() {
        super("PgsDecoder");
    }

    /* renamed from: B */
    private void m18992B(C2461b0 c2461b0) {
        if (c2461b0.m18614a() <= 0 || c2461b0.m18607h() != 120) {
            return;
        }
        if (this.f10052r == null) {
            this.f10052r = new Inflater();
        }
        if (!C2500p0.m18383n0(c2461b0, this.f10050p, this.f10052r)) {
            return;
        }
        c2461b0.m18618N(this.f10050p.m18611d(), this.f10050p.m18609f());
    }

    /* renamed from: C */
    private static C2338c m18991C(C2461b0 c2461b0, C2378a c2378a) {
        int m18609f = c2461b0.m18609f();
        int m18628D = c2461b0.m18628D();
        int m18622J = c2461b0.m18622J();
        int m18610e = c2461b0.m18610e() + m18622J;
        C2338c c2338c = null;
        if (m18610e > m18609f) {
            c2461b0.m18616P(m18609f);
            return null;
        }
        if (m18628D != 128) {
            switch (m18628D) {
                case 20:
                    c2378a.m18984g(c2461b0, m18622J);
                    break;
                case 21:
                    c2378a.m18986e(c2461b0, m18622J);
                    break;
                case 22:
                    c2378a.m18985f(c2461b0, m18622J);
                    break;
            }
        } else {
            c2338c = c2378a.m18987d();
            c2378a.m18983h();
        }
        c2461b0.m18616P(m18610e);
        return c2338c;
    }

    @Override // p063c.p120j.p121a.p122a.p156n2.AbstractC2341d
    /* renamed from: y */
    protected AbstractC2343f mo18802y(byte[] bArr, int i, boolean z) {
        this.f10049o.m18618N(bArr, i);
        m18992B(this.f10049o);
        this.f10051q.m18983h();
        ArrayList arrayList = new ArrayList();
        while (this.f10049o.m18614a() >= 3) {
            C2338c m18991C = m18991C(this.f10049o, this.f10051q);
            if (m18991C != null) {
                arrayList.add(m18991C);
            }
        }
        return new C2379b(Collections.unmodifiableList(arrayList));
    }
}
