package p063c.p118i.p119a.p120a.p129i2.p132g0;

import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1899j;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1910k;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1944l;
import p063c.p118i.p119a.p120a.p129i2.AbstractC2020o;
import p063c.p118i.p119a.p120a.p129i2.AbstractC2042y;
import p063c.p118i.p119a.p120a.p129i2.C2040w;
import p063c.p118i.p119a.p120a.p129i2.C2041x;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;
import p063c.p118i.p119a.p120a.p165p2.C2427f;

/* renamed from: c.i.a.a.i2.g0.c */
/* loaded from: classes.dex */
public final class C1872c implements AbstractC1899j {

    /* renamed from: a */
    public static final AbstractC2020o f8087a = C1870a.f8082b;

    /* renamed from: g */
    private AbstractC1944l f8093g;

    /* renamed from: i */
    private boolean f8095i;

    /* renamed from: j */
    private long f8096j;

    /* renamed from: k */
    private int f8097k;

    /* renamed from: l */
    private int f8098l;

    /* renamed from: m */
    private int f8099m;

    /* renamed from: n */
    private long f8100n;

    /* renamed from: o */
    private boolean f8101o;

    /* renamed from: p */
    private C1871b f8102p;

    /* renamed from: q */
    private C1876f f8103q;

    /* renamed from: b */
    private final C2419b0 f8088b = new C2419b0(4);

    /* renamed from: c */
    private final C2419b0 f8089c = new C2419b0(9);

    /* renamed from: d */
    private final C2419b0 f8090d = new C2419b0(11);

    /* renamed from: e */
    private final C2419b0 f8091e = new C2419b0();

    /* renamed from: f */
    private final C1873d f8092f = new C1873d();

    /* renamed from: h */
    private int f8094h = 1;

    @RequiresNonNull({"extractorOutput"})
    /* renamed from: a */
    private void m8978a() {
        if (!this.f8101o) {
            this.f8093g.mo7664i(new AbstractC2042y.C2044b(-9223372036854775807L));
            this.f8101o = true;
        }
    }

    /* renamed from: d */
    private long m8979d() {
        if (this.f8095i) {
            return this.f8096j + this.f8100n;
        }
        if (this.f8092f.mo7658d() != -9223372036854775807L) {
            return this.f8100n;
        }
        return 0L;
    }

    /* renamed from: f */
    public static /* synthetic */ AbstractC1899j[] m8980f() {
        return new AbstractC1899j[]{new C1872c()};
    }

    /* renamed from: h */
    private C2419b0 m8981h(AbstractC1910k abstractC1910k) {
        if (this.f8099m > this.f8091e.mo8868b()) {
            C2419b0 c2419b0 = this.f8091e;
            c2419b0.mo8863N(new byte[Math.max(c2419b0.mo8868b() * 2, this.f8099m)], 0);
        } else {
            this.f8091e.mo8865P(0);
        }
        this.f8091e.mo8864O(this.f8099m);
        abstractC1910k.readFully(this.f8091e.mo8870d(), 0, this.f8099m);
        return this.f8091e;
    }

    @RequiresNonNull({"extractorOutput"})
    /* renamed from: i */
    private boolean m8982i(AbstractC1910k abstractC1910k) {
        boolean z = false;
        if (!abstractC1910k.mo7643c(this.f8089c.mo8870d(), 0, 9, true)) {
            return false;
        }
        this.f8089c.mo8865P(0);
        this.f8089c.mo8866Q(4);
        int mo8853D = this.f8089c.mo8853D();
        boolean z2 = (mo8853D & 4) != 0;
        if ((mo8853D & 1) != 0) {
            z = true;
        }
        if (z2 && this.f8102p == null) {
            this.f8102p = new C1871b(this.f8093g.mo7663f(8, 1));
        }
        if (z && this.f8103q == null) {
            this.f8103q = new C1876f(this.f8093g.mo7663f(9, 2));
        }
        this.f8093g.mo7665o();
        this.f8097k = (this.f8089c.mo8880n() - 9) + 4;
        this.f8094h = 2;
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0071 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0083  */
    @RequiresNonNull({"extractorOutput"})
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean m8983j(AbstractC1910k abstractC1910k) {
        boolean z;
        AbstractC1874e abstractC1874e;
        long m8979d = m8979d();
        int i = this.f8098l;
        boolean z2 = false;
        if (i == 8 && this.f8102p != null) {
            m8978a();
            abstractC1874e = this.f8102p;
        } else if (i != 9 || this.f8103q == null) {
            if (i != 18 || this.f8101o) {
                abstractC1910k.mo7651l(this.f8099m);
                z = false;
                if (!this.f8095i && z2) {
                    this.f8095i = true;
                    this.f8096j = this.f8092f.mo7658d() != -9223372036854775807L ? -this.f8100n : 0L;
                }
                this.f8097k = 4;
                this.f8094h = 2;
                return z;
            }
            z2 = this.f8092f.mo7661a(m8981h(abstractC1910k), m8979d);
            long mo7658d = this.f8092f.mo7658d();
            if (mo7658d != -9223372036854775807L) {
                this.f8093g.mo7664i(new C2040w(this.f8092f.mo7659e(), this.f8092f.mo7660f(), mo7658d));
                this.f8101o = true;
            }
            z = true;
            if (!this.f8095i) {
                this.f8095i = true;
                this.f8096j = this.f8092f.mo7658d() != -9223372036854775807L ? -this.f8100n : 0L;
            }
            this.f8097k = 4;
            this.f8094h = 2;
            return z;
        } else {
            m8978a();
            abstractC1874e = this.f8103q;
        }
        z2 = abstractC1874e.mo7661a(m8981h(abstractC1910k), m8979d);
        z = true;
        if (!this.f8095i) {
        }
        this.f8097k = 4;
        this.f8094h = 2;
        return z;
    }

    /* renamed from: k */
    private boolean m8984k(AbstractC1910k abstractC1910k) {
        if (!abstractC1910k.mo7643c(this.f8090d.mo8870d(), 0, 11, true)) {
            return false;
        }
        this.f8090d.mo8865P(0);
        this.f8098l = this.f8090d.mo8853D();
        this.f8099m = this.f8090d.mo8856G();
        this.f8100n = this.f8090d.mo8856G();
        this.f8100n = ((this.f8090d.mo8853D() << 24) | this.f8100n) * 1000;
        this.f8090d.mo8866Q(3);
        this.f8094h = 4;
        return true;
    }

    /* renamed from: l */
    private void m8985l(AbstractC1910k abstractC1910k) {
        abstractC1910k.mo7651l(this.f8097k);
        this.f8097k = 0;
        this.f8094h = 3;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1899j
    /* renamed from: b */
    public void mo7636b(AbstractC1944l abstractC1944l) {
        this.f8093g = abstractC1944l;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1899j
    /* renamed from: c */
    public void mo7637c(long j, long j2) {
        if (j == 0) {
            this.f8094h = 1;
            this.f8095i = false;
        } else {
            this.f8094h = 3;
        }
        this.f8097k = 0;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1899j
    /* renamed from: e */
    public boolean mo7638e(AbstractC1910k abstractC1910k) {
        abstractC1910k.mo7653o(this.f8088b.mo8870d(), 0, 3);
        this.f8088b.mo8865P(0);
        if (this.f8088b.mo8856G() != 4607062) {
            return false;
        }
        abstractC1910k.mo7653o(this.f8088b.mo8870d(), 0, 2);
        this.f8088b.mo8865P(0);
        if ((this.f8088b.mo8859J() & 250) != 0) {
            return false;
        }
        abstractC1910k.mo7653o(this.f8088b.mo8870d(), 0, 4);
        this.f8088b.mo8865P(0);
        int mo8880n = this.f8088b.mo8880n();
        abstractC1910k.mo7650k();
        abstractC1910k.mo7646g(mo8880n);
        abstractC1910k.mo7653o(this.f8088b.mo8870d(), 0, 4);
        this.f8088b.mo8865P(0);
        return this.f8088b.mo8880n() == 0;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1899j
    /* renamed from: g */
    public int mo7639g(AbstractC1910k abstractC1910k, C2041x c2041x) {
        C2427f.m11769h(this.f8093g);
        while (true) {
            int i = this.f8094h;
            if (i != 1) {
                if (i == 2) {
                    m8985l(abstractC1910k);
                } else if (i != 3) {
                    if (i != 4) {
                        throw new IllegalStateException();
                    }
                    if (m8983j(abstractC1910k)) {
                        return 0;
                    }
                } else if (!m8984k(abstractC1910k)) {
                    return -1;
                }
            } else if (!m8982i(abstractC1910k)) {
                return -1;
            }
        }
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1899j
    public void release() {
    }
}
