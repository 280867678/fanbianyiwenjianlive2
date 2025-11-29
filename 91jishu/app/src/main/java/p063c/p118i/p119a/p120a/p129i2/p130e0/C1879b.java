package p063c.p118i.p119a.p120a.p129i2.p130e0;

import com.just.agentweb.WebIndicator;
import java.io.EOFException;
import java.util.Arrays;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p063c.p118i.p119a.p120a.C1852h1;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1867b0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1917j;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1928k;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1962l;
import p063c.p118i.p119a.p120a.p129i2.AbstractC2038o;
import p063c.p118i.p119a.p120a.p129i2.AbstractC2060y;
import p063c.p118i.p119a.p120a.p129i2.C1880f;
import p063c.p118i.p119a.p120a.p129i2.C2059x;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: c.i.a.a.i2.e0.b */
/* loaded from: classes.dex */
public final class C1879b implements AbstractC1917j {

    /* renamed from: c */
    private static final int[] f8036c;

    /* renamed from: f */
    private static final int f8039f;

    /* renamed from: g */
    private final byte[] f8040g;

    /* renamed from: h */
    private final int f8041h;

    /* renamed from: i */
    private boolean f8042i;

    /* renamed from: j */
    private long f8043j;

    /* renamed from: k */
    private int f8044k;

    /* renamed from: l */
    private int f8045l;

    /* renamed from: m */
    private boolean f8046m;

    /* renamed from: n */
    private long f8047n;

    /* renamed from: o */
    private int f8048o;

    /* renamed from: p */
    private int f8049p;

    /* renamed from: q */
    private long f8050q;

    /* renamed from: r */
    private AbstractC1962l f8051r;

    /* renamed from: s */
    private AbstractC1867b0 f8052s;

    /* renamed from: t */
    private AbstractC2060y f8053t;

    /* renamed from: u */
    private boolean f8054u;

    /* renamed from: a */
    public static final AbstractC2038o f8034a = C1878a.f8033b;

    /* renamed from: b */
    private static final int[] f8035b = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};

    /* renamed from: d */
    private static final byte[] f8037d = C2476p0.m17384j0("#!AMR\n");

    /* renamed from: e */
    private static final byte[] f8038e = C2476p0.m17384j0("#!AMR-WB\n");

    static {
        int[] iArr = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
        f8036c = iArr;
        f8039f = iArr[8];
    }

    public C1879b() {
        this(0);
    }

    public C1879b(int i) {
        this.f8041h = i;
        this.f8040g = new byte[1];
        this.f8048o = -1;
    }

    @EnsuresNonNull({"extractorOutput", "trackOutput"})
    /* renamed from: a */
    private void m19524a() {
        C2445f.m17557h(this.f8052s);
        C2476p0.m17387i(this.f8051r);
    }

    /* renamed from: d */
    private static int m19523d(int i, long j) {
        return (int) (((i * 8) * 1000000) / j);
    }

    /* renamed from: f */
    private AbstractC2060y m19522f(long j) {
        return new C1880f(j, this.f8047n, m19523d(this.f8048o, 20000L), this.f8048o);
    }

    /* renamed from: h */
    private int m19521h(int i) {
        if (m19519j(i)) {
            return this.f8042i ? f8036c[i] : f8035b[i];
        }
        String str = this.f8042i ? "WB" : "NB";
        StringBuilder sb = new StringBuilder(str.length() + 35);
        sb.append("Illegal AMR ");
        sb.append(str);
        sb.append(" frame type ");
        sb.append(i);
        throw new C1852h1(sb.toString());
    }

    /* renamed from: i */
    private boolean m19520i(int i) {
        return !this.f8042i && (i < 12 || i > 14);
    }

    /* renamed from: j */
    private boolean m19519j(int i) {
        return i >= 0 && i <= 15 && (m19518k(i) || m19520i(i));
    }

    /* renamed from: k */
    private boolean m19518k(int i) {
        return this.f8042i && (i < 10 || i > 13);
    }

    /* renamed from: l */
    public static /* synthetic */ AbstractC1917j[] m19517l() {
        return new AbstractC1917j[]{new C1879b()};
    }

    @RequiresNonNull({"trackOutput"})
    /* renamed from: m */
    private void m19516m() {
        if (!this.f8054u) {
            this.f8054u = true;
            boolean z = this.f8042i;
            this.f8052s.mo11880e(new C2521v0.C2523b().m17007e0(z ? "audio/amr-wb" : "audio/3gpp").m17020W(f8039f).m17035H(1).m17005f0(z ? 16000 : WebIndicator.MAX_UNIFORM_SPEED_DURATION).m17038E());
        }
    }

    @RequiresNonNull({"extractorOutput"})
    /* renamed from: n */
    private void m19515n(long j, int i) {
        AbstractC2060y c2062b;
        int i2;
        if (this.f8046m) {
            return;
        }
        if ((this.f8041h & 1) == 0 || j == -1 || !((i2 = this.f8048o) == -1 || i2 == this.f8044k)) {
            c2062b = new AbstractC2060y.C2062b(-9223372036854775807L);
        } else if (this.f8049p < 20 && i != -1) {
            return;
        } else {
            c2062b = m19522f(j);
        }
        this.f8053t = c2062b;
        this.f8051r.mo11902i(c2062b);
        this.f8046m = true;
    }

    /* renamed from: o */
    private static boolean m19514o(AbstractC1928k abstractC1928k, byte[] bArr) {
        abstractC1928k.mo18892k();
        byte[] bArr2 = new byte[bArr.length];
        abstractC1928k.mo18889o(bArr2, 0, bArr.length);
        return Arrays.equals(bArr2, bArr);
    }

    /* renamed from: p */
    private int m19513p(AbstractC1928k abstractC1928k) {
        abstractC1928k.mo18892k();
        abstractC1928k.mo18889o(this.f8040g, 0, 1);
        byte b = this.f8040g[0];
        if ((b & 131) <= 0) {
            return m19521h((b >> 3) & 15);
        }
        StringBuilder sb = new StringBuilder(42);
        sb.append("Invalid padding bits for frame header ");
        sb.append((int) b);
        throw new C1852h1(sb.toString());
    }

    /* renamed from: q */
    private boolean m19512q(AbstractC1928k abstractC1928k) {
        int length;
        byte[] bArr = f8037d;
        if (m19514o(abstractC1928k, bArr)) {
            this.f8042i = false;
            length = bArr.length;
        } else {
            byte[] bArr2 = f8038e;
            if (!m19514o(abstractC1928k, bArr2)) {
                return false;
            }
            this.f8042i = true;
            length = bArr2.length;
        }
        abstractC1928k.mo18891l(length);
        return true;
    }

    @RequiresNonNull({"trackOutput"})
    /* renamed from: r */
    private int m19511r(AbstractC1928k abstractC1928k) {
        if (this.f8045l == 0) {
            try {
                int m19513p = m19513p(abstractC1928k);
                this.f8044k = m19513p;
                this.f8045l = m19513p;
                if (this.f8048o == -1) {
                    this.f8047n = abstractC1928k.getPosition();
                    this.f8048o = this.f8044k;
                }
                if (this.f8048o == this.f8044k) {
                    this.f8049p++;
                }
            } catch (EOFException unused) {
                return -1;
            }
        }
        int mo11882b = this.f8052s.mo11882b(abstractC1928k, this.f8045l, true);
        if (mo11882b == -1) {
            return -1;
        }
        int i = this.f8045l - mo11882b;
        this.f8045l = i;
        if (i > 0) {
            return 0;
        }
        this.f8052s.mo11875d(this.f8050q + this.f8043j, 1, this.f8044k, 0, null);
        this.f8043j += 20000;
        return 0;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1917j
    /* renamed from: b */
    public void mo11861b(AbstractC1962l abstractC1962l) {
        this.f8051r = abstractC1962l;
        this.f8052s = abstractC1962l.mo11906f(0, 1);
        abstractC1962l.mo11894o();
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1917j
    /* renamed from: c */
    public void mo11860c(long j, long j2) {
        this.f8043j = 0L;
        this.f8044k = 0;
        this.f8045l = 0;
        if (j != 0) {
            AbstractC2060y abstractC2060y = this.f8053t;
            if (abstractC2060y instanceof C1880f) {
                this.f8050q = ((C1880f) abstractC2060y).m19509c(j);
                return;
            }
        }
        this.f8050q = 0L;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1917j
    /* renamed from: e */
    public boolean mo11858e(AbstractC1928k abstractC1928k) {
        return m19512q(abstractC1928k);
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1917j
    /* renamed from: g */
    public int mo11857g(AbstractC1928k abstractC1928k, C2059x c2059x) {
        m19524a();
        if (abstractC1928k.getPosition() != 0 || m19512q(abstractC1928k)) {
            m19516m();
            int m19511r = m19511r(abstractC1928k);
            m19515n(abstractC1928k.mo18899b(), m19511r);
            return m19511r;
        }
        throw new C1852h1("Could not find AMR header.");
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1917j
    public void release() {
    }
}
