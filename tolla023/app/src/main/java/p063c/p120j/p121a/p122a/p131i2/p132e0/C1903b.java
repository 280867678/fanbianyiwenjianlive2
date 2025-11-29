package p063c.p120j.p121a.p122a.p131i2.p132e0;

import com.just.agentweb.WebIndicator;
import java.io.EOFException;
import java.util.Arrays;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p063c.p120j.p121a.p122a.C1876h1;
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1891b0;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1941j;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1952k;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1986l;
import p063c.p120j.p121a.p122a.p131i2.AbstractC2062o;
import p063c.p120j.p121a.p122a.p131i2.AbstractC2084y;
import p063c.p120j.p121a.p122a.p131i2.C1904f;
import p063c.p120j.p121a.p122a.p131i2.C2083x;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: c.j.a.a.i2.e0.b */
/* loaded from: classes.dex */
public final class C1903b implements AbstractC1941j {

    /* renamed from: c */
    private static final int[] f8064c;

    /* renamed from: f */
    private static final int f8067f;

    /* renamed from: g */
    private final byte[] f8068g;

    /* renamed from: h */
    private final int f8069h;

    /* renamed from: i */
    private boolean f8070i;

    /* renamed from: j */
    private long f8071j;

    /* renamed from: k */
    private int f8072k;

    /* renamed from: l */
    private int f8073l;

    /* renamed from: m */
    private boolean f8074m;

    /* renamed from: n */
    private long f8075n;

    /* renamed from: o */
    private int f8076o;

    /* renamed from: p */
    private int f8077p;

    /* renamed from: q */
    private long f8078q;

    /* renamed from: r */
    private AbstractC1986l f8079r;

    /* renamed from: s */
    private AbstractC1891b0 f8080s;

    /* renamed from: t */
    private AbstractC2084y f8081t;

    /* renamed from: u */
    private boolean f8082u;

    /* renamed from: a */
    public static final AbstractC2062o f8062a = C1902a.f8061b;

    /* renamed from: b */
    private static final int[] f8063b = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};

    /* renamed from: d */
    private static final byte[] f8065d = C2500p0.m18391j0("#!AMR\n");

    /* renamed from: e */
    private static final byte[] f8066e = C2500p0.m18391j0("#!AMR-WB\n");

    static {
        int[] iArr = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
        f8064c = iArr;
        f8067f = iArr[8];
    }

    public C1903b() {
        this(0);
    }

    public C1903b(int i) {
        this.f8069h = i;
        this.f8068g = new byte[1];
        this.f8076o = -1;
    }

    @EnsuresNonNull({"extractorOutput", "trackOutput"})
    /* renamed from: a */
    private void m20531a() {
        C2469f.m18564h(this.f8080s);
        C2500p0.m18394i(this.f8079r);
    }

    /* renamed from: d */
    private static int m20530d(int i, long j) {
        return (int) (((i * 8) * 1000000) / j);
    }

    /* renamed from: f */
    private AbstractC2084y m20529f(long j) {
        return new C1904f(j, this.f8075n, m20530d(this.f8076o, 20000L), this.f8076o);
    }

    /* renamed from: h */
    private int m20528h(int i) {
        if (m20526j(i)) {
            return this.f8070i ? f8064c[i] : f8063b[i];
        }
        String str = this.f8070i ? "WB" : "NB";
        StringBuilder sb = new StringBuilder(str.length() + 35);
        sb.append("Illegal AMR ");
        sb.append(str);
        sb.append(" frame type ");
        sb.append(i);
        throw new C1876h1(sb.toString());
    }

    /* renamed from: i */
    private boolean m20527i(int i) {
        return !this.f8070i && (i < 12 || i > 14);
    }

    /* renamed from: j */
    private boolean m20526j(int i) {
        return i >= 0 && i <= 15 && (m20525k(i) || m20527i(i));
    }

    /* renamed from: k */
    private boolean m20525k(int i) {
        return this.f8070i && (i < 10 || i > 13);
    }

    /* renamed from: l */
    public static /* synthetic */ AbstractC1941j[] m20524l() {
        return new AbstractC1941j[]{new C1903b()};
    }

    @RequiresNonNull({"trackOutput"})
    /* renamed from: m */
    private void m20523m() {
        if (!this.f8082u) {
            this.f8082u = true;
            boolean z = this.f8070i;
            this.f8080s.mo12790e(new C2545v0.C2547b().m18014e0(z ? "audio/amr-wb" : "audio/3gpp").m18027W(f8067f).m18042H(1).m18012f0(z ? 16000 : WebIndicator.MAX_UNIFORM_SPEED_DURATION).m18045E());
        }
    }

    @RequiresNonNull({"extractorOutput"})
    /* renamed from: n */
    private void m20522n(long j, int i) {
        AbstractC2084y c2086b;
        int i2;
        if (this.f8074m) {
            return;
        }
        if ((this.f8069h & 1) == 0 || j == -1 || !((i2 = this.f8076o) == -1 || i2 == this.f8072k)) {
            c2086b = new AbstractC2084y.C2086b(-9223372036854775807L);
        } else if (this.f8077p < 20 && i != -1) {
            return;
        } else {
            c2086b = m20529f(j);
        }
        this.f8081t = c2086b;
        this.f8079r.mo12812i(c2086b);
        this.f8074m = true;
    }

    /* renamed from: o */
    private static boolean m20521o(AbstractC1952k abstractC1952k, byte[] bArr) {
        abstractC1952k.mo19899k();
        byte[] bArr2 = new byte[bArr.length];
        abstractC1952k.mo19896o(bArr2, 0, bArr.length);
        return Arrays.equals(bArr2, bArr);
    }

    /* renamed from: p */
    private int m20520p(AbstractC1952k abstractC1952k) {
        abstractC1952k.mo19899k();
        abstractC1952k.mo19896o(this.f8068g, 0, 1);
        byte b = this.f8068g[0];
        if ((b & 131) <= 0) {
            return m20528h((b >> 3) & 15);
        }
        StringBuilder sb = new StringBuilder(42);
        sb.append("Invalid padding bits for frame header ");
        sb.append((int) b);
        throw new C1876h1(sb.toString());
    }

    /* renamed from: q */
    private boolean m20519q(AbstractC1952k abstractC1952k) {
        int length;
        byte[] bArr = f8065d;
        if (m20521o(abstractC1952k, bArr)) {
            this.f8070i = false;
            length = bArr.length;
        } else {
            byte[] bArr2 = f8066e;
            if (!m20521o(abstractC1952k, bArr2)) {
                return false;
            }
            this.f8070i = true;
            length = bArr2.length;
        }
        abstractC1952k.mo19898l(length);
        return true;
    }

    @RequiresNonNull({"trackOutput"})
    /* renamed from: r */
    private int m20518r(AbstractC1952k abstractC1952k) {
        if (this.f8073l == 0) {
            try {
                int m20520p = m20520p(abstractC1952k);
                this.f8072k = m20520p;
                this.f8073l = m20520p;
                if (this.f8076o == -1) {
                    this.f8075n = abstractC1952k.getPosition();
                    this.f8076o = this.f8072k;
                }
                if (this.f8076o == this.f8072k) {
                    this.f8077p++;
                }
            } catch (EOFException unused) {
                return -1;
            }
        }
        int mo12792b = this.f8080s.mo12792b(abstractC1952k, this.f8073l, true);
        if (mo12792b == -1) {
            return -1;
        }
        int i = this.f8073l - mo12792b;
        this.f8073l = i;
        if (i > 0) {
            return 0;
        }
        this.f8080s.mo12785d(this.f8078q + this.f8071j, 1, this.f8072k, 0, null);
        this.f8071j += 20000;
        return 0;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1941j
    /* renamed from: b */
    public void mo12771b(AbstractC1986l abstractC1986l) {
        this.f8079r = abstractC1986l;
        this.f8080s = abstractC1986l.mo12816f(0, 1);
        abstractC1986l.mo12804o();
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1941j
    /* renamed from: c */
    public void mo12770c(long j, long j2) {
        this.f8071j = 0L;
        this.f8072k = 0;
        this.f8073l = 0;
        if (j != 0) {
            AbstractC2084y abstractC2084y = this.f8081t;
            if (abstractC2084y instanceof C1904f) {
                this.f8078q = ((C1904f) abstractC2084y).m20516c(j);
                return;
            }
        }
        this.f8078q = 0L;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1941j
    /* renamed from: e */
    public boolean mo12768e(AbstractC1952k abstractC1952k) {
        return m20519q(abstractC1952k);
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1941j
    /* renamed from: g */
    public int mo12767g(AbstractC1952k abstractC1952k, C2083x c2083x) {
        m20531a();
        if (abstractC1952k.getPosition() != 0 || m20519q(abstractC1952k)) {
            m20523m();
            int m20518r = m20518r(abstractC1952k);
            m20522n(abstractC1952k.mo19906b(), m20518r);
            return m20518r;
        }
        throw new C1876h1("Could not find AMR header.");
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1941j
    public void release() {
    }
}
