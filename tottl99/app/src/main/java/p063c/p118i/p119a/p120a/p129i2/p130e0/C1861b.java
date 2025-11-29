package p063c.p118i.p119a.p120a.p129i2.p130e0;

import com.just.agentweb.WebIndicator;
import java.io.EOFException;
import java.util.Arrays;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p063c.p118i.p119a.p120a.C1834h1;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1849b0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1899j;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1910k;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1944l;
import p063c.p118i.p119a.p120a.p129i2.AbstractC2020o;
import p063c.p118i.p119a.p120a.p129i2.AbstractC2042y;
import p063c.p118i.p119a.p120a.p129i2.C1862f;
import p063c.p118i.p119a.p120a.p129i2.C2041x;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: c.i.a.a.i2.e0.b */
/* loaded from: classes.dex */
public final class C1861b implements AbstractC1899j {

    /* renamed from: c */
    private static final int[] f8030c;

    /* renamed from: f */
    private static final int f8033f;

    /* renamed from: g */
    private final byte[] f8034g;

    /* renamed from: h */
    private final int f8035h;

    /* renamed from: i */
    private boolean f8036i;

    /* renamed from: j */
    private long f8037j;

    /* renamed from: k */
    private int f8038k;

    /* renamed from: l */
    private int f8039l;

    /* renamed from: m */
    private boolean f8040m;

    /* renamed from: n */
    private long f8041n;

    /* renamed from: o */
    private int f8042o;

    /* renamed from: p */
    private int f8043p;

    /* renamed from: q */
    private long f8044q;

    /* renamed from: r */
    private AbstractC1944l f8045r;

    /* renamed from: s */
    private AbstractC1849b0 f8046s;

    /* renamed from: t */
    private AbstractC2042y f8047t;

    /* renamed from: u */
    private boolean f8048u;

    /* renamed from: a */
    public static final AbstractC2020o f8028a = C1860a.f8027b;

    /* renamed from: b */
    private static final int[] f8029b = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};

    /* renamed from: d */
    private static final byte[] f8031d = C2458p0.m11965j0("#!AMR\n");

    /* renamed from: e */
    private static final byte[] f8032e = C2458p0.m11965j0("#!AMR-WB\n");

    static {
        int[] iArr = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
        f8030c = iArr;
        f8033f = iArr[8];
    }

    public C1861b() {
        this(0);
    }

    public C1861b(int i) {
        this.f8035h = i;
        this.f8034g = new byte[1];
        this.f8042o = -1;
    }

    @EnsuresNonNull({"extractorOutput", "trackOutput"})
    /* renamed from: a */
    private void m8912a() {
        C2427f.m11769h(this.f8046s);
        C2458p0.m11962i(this.f8045r);
    }

    /* renamed from: d */
    private static int m8913d(int i, long j) {
        return (int) (((i * 8) * 1000000) / j);
    }

    /* renamed from: f */
    private AbstractC2042y m8914f(long j) {
        return new C1862f(j, this.f8041n, m8913d(this.f8042o, 20000L), this.f8042o);
    }

    /* renamed from: h */
    private int m8915h(int i) {
        if (m8917j(i)) {
            return this.f8036i ? f8030c[i] : f8029b[i];
        }
        String str = this.f8036i ? "WB" : "NB";
        StringBuilder sb = new StringBuilder(str.length() + 35);
        sb.append("Illegal AMR ");
        sb.append(str);
        sb.append(" frame type ");
        sb.append(i);
        throw new C1834h1(sb.toString());
    }

    /* renamed from: i */
    private boolean m8916i(int i) {
        return !this.f8036i && (i < 12 || i > 14);
    }

    /* renamed from: j */
    private boolean m8917j(int i) {
        return i >= 0 && i <= 15 && (m8918k(i) || m8916i(i));
    }

    /* renamed from: k */
    private boolean m8918k(int i) {
        return this.f8036i && (i < 10 || i > 13);
    }

    /* renamed from: l */
    public static /* synthetic */ AbstractC1899j[] m8919l() {
        return new AbstractC1899j[]{new C1861b()};
    }

    @RequiresNonNull({"trackOutput"})
    /* renamed from: m */
    private void m8920m() {
        if (!this.f8048u) {
            this.f8048u = true;
            boolean z = this.f8036i;
            this.f8046s.mo7626e(new C2503v0.C2505b().mo9076e0(z ? "audio/amr-wb" : "audio/3gpp").mo9068W(f8033f).mo9053H(1).mo9077f0(z ? 16000 : WebIndicator.MAX_UNIFORM_SPEED_DURATION).mo9050E());
        }
    }

    @RequiresNonNull({"extractorOutput"})
    /* renamed from: n */
    private void m8921n(long j, int i) {
        AbstractC2042y c2044b;
        int i2;
        if (this.f8040m) {
            return;
        }
        if ((this.f8035h & 1) == 0 || j == -1 || !((i2 = this.f8042o) == -1 || i2 == this.f8038k)) {
            c2044b = new AbstractC2042y.C2044b(-9223372036854775807L);
        } else if (this.f8043p < 20 && i != -1) {
            return;
        } else {
            c2044b = m8914f(j);
        }
        this.f8047t = c2044b;
        this.f8045r.mo7664i(c2044b);
        this.f8040m = true;
    }

    /* renamed from: o */
    private static boolean m8922o(AbstractC1910k abstractC1910k, byte[] bArr) {
        abstractC1910k.mo7650k();
        byte[] bArr2 = new byte[bArr.length];
        abstractC1910k.mo7653o(bArr2, 0, bArr.length);
        return Arrays.equals(bArr2, bArr);
    }

    /* renamed from: p */
    private int m8923p(AbstractC1910k abstractC1910k) {
        abstractC1910k.mo7650k();
        abstractC1910k.mo7653o(this.f8034g, 0, 1);
        byte b = this.f8034g[0];
        if ((b & 131) <= 0) {
            return m8915h((b >> 3) & 15);
        }
        StringBuilder sb = new StringBuilder(42);
        sb.append("Invalid padding bits for frame header ");
        sb.append((int) b);
        throw new C1834h1(sb.toString());
    }

    /* renamed from: q */
    private boolean m8924q(AbstractC1910k abstractC1910k) {
        int length;
        byte[] bArr = f8031d;
        if (m8922o(abstractC1910k, bArr)) {
            this.f8036i = false;
            length = bArr.length;
        } else {
            byte[] bArr2 = f8032e;
            if (!m8922o(abstractC1910k, bArr2)) {
                return false;
            }
            this.f8036i = true;
            length = bArr2.length;
        }
        abstractC1910k.mo7651l(length);
        return true;
    }

    @RequiresNonNull({"trackOutput"})
    /* renamed from: r */
    private int m8925r(AbstractC1910k abstractC1910k) {
        if (this.f8039l == 0) {
            try {
                int m8923p = m8923p(abstractC1910k);
                this.f8038k = m8923p;
                this.f8039l = m8923p;
                if (this.f8042o == -1) {
                    this.f8041n = abstractC1910k.getPosition();
                    this.f8042o = this.f8038k;
                }
                if (this.f8042o == this.f8038k) {
                    this.f8043p++;
                }
            } catch (EOFException unused) {
                return -1;
            }
        }
        int mo7623b = this.f8046s.mo7623b(abstractC1910k, this.f8039l, true);
        if (mo7623b == -1) {
            return -1;
        }
        int i = this.f8039l - mo7623b;
        this.f8039l = i;
        if (i > 0) {
            return 0;
        }
        this.f8046s.mo7625d(this.f8044q + this.f8037j, 1, this.f8038k, 0, null);
        this.f8037j += 20000;
        return 0;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1899j
    /* renamed from: b */
    public void mo7636b(AbstractC1944l abstractC1944l) {
        this.f8045r = abstractC1944l;
        this.f8046s = abstractC1944l.mo7663f(0, 1);
        abstractC1944l.mo7665o();
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1899j
    /* renamed from: c */
    public void mo7637c(long j, long j2) {
        this.f8037j = 0L;
        this.f8038k = 0;
        this.f8039l = 0;
        if (j != 0) {
            AbstractC2042y abstractC2042y = this.f8047t;
            if (abstractC2042y instanceof C1862f) {
                this.f8044q = ((C1862f) abstractC2042y).mo7641c(j);
                return;
            }
        }
        this.f8044q = 0L;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1899j
    /* renamed from: e */
    public boolean mo7638e(AbstractC1910k abstractC1910k) {
        return m8924q(abstractC1910k);
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1899j
    /* renamed from: g */
    public int mo7639g(AbstractC1910k abstractC1910k, C2041x c2041x) {
        m8912a();
        if (abstractC1910k.getPosition() != 0 || m8924q(abstractC1910k)) {
            m8920m();
            int m8925r = m8925r(abstractC1910k);
            m8921n(abstractC1910k.mo7642b(), m8925r);
            return m8925r;
        }
        throw new C1834h1("Could not find AMR header.");
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1899j
    public void release() {
    }
}
