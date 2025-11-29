package p063c.p118i.p119a.p120a.p129i2.p137l0;

import java.io.EOFException;
import p063c.p118i.p119a.p120a.C1852h1;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1928k;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;
import p063c.p118i.p119a.p120a.p165p2.C2445f;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.a.a.i2.l0.f */
/* loaded from: classes.dex */
public final class C1972f {

    /* renamed from: a */
    public int f8543a;

    /* renamed from: b */
    public int f8544b;

    /* renamed from: c */
    public long f8545c;

    /* renamed from: d */
    public long f8546d;

    /* renamed from: e */
    public long f8547e;

    /* renamed from: f */
    public long f8548f;

    /* renamed from: g */
    public int f8549g;

    /* renamed from: h */
    public int f8550h;

    /* renamed from: i */
    public int f8551i;

    /* renamed from: j */
    public final int[] f8552j = new int[255];

    /* renamed from: k */
    private final C2437b0 f8553k = new C2437b0(255);

    /* renamed from: a */
    private static boolean m19168a(AbstractC1928k abstractC1928k, byte[] bArr, int i, int i2, boolean z) {
        try {
            return abstractC1928k.mo18897e(bArr, i, i2, z);
        } catch (EOFException e) {
            if (!z) {
                throw e;
            }
            return false;
        }
    }

    /* renamed from: b */
    public boolean m19167b(AbstractC1928k abstractC1928k, boolean z) {
        m19166c();
        this.f8553k.m17613L(27);
        if (!m19168a(abstractC1928k, this.f8553k.m17604d(), 0, 27, z) || this.f8553k.m17619F() != 1332176723) {
            return false;
        }
        int m17621D = this.f8553k.m17621D();
        this.f8543a = m17621D;
        if (m17621D != 0) {
            if (!z) {
                throw new C1852h1("unsupported bit stream revision");
            }
            return false;
        }
        this.f8544b = this.f8553k.m17621D();
        this.f8545c = this.f8553k.m17590r();
        this.f8546d = this.f8553k.m17588t();
        this.f8547e = this.f8553k.m17588t();
        this.f8548f = this.f8553k.m17588t();
        int m17621D2 = this.f8553k.m17621D();
        this.f8549g = m17621D2;
        this.f8550h = m17621D2 + 27;
        this.f8553k.m17613L(m17621D2);
        abstractC1928k.mo18889o(this.f8553k.m17604d(), 0, this.f8549g);
        for (int i = 0; i < this.f8549g; i++) {
            this.f8552j[i] = this.f8553k.m17621D();
            this.f8551i += this.f8552j[i];
        }
        return true;
    }

    /* renamed from: c */
    public void m19166c() {
        this.f8543a = 0;
        this.f8544b = 0;
        this.f8545c = 0L;
        this.f8546d = 0L;
        this.f8547e = 0L;
        this.f8548f = 0L;
        this.f8549g = 0;
        this.f8550h = 0;
        this.f8551i = 0;
    }

    /* renamed from: d */
    public boolean m19165d(AbstractC1928k abstractC1928k) {
        return m19164e(abstractC1928k, -1L);
    }

    /* renamed from: e */
    public boolean m19164e(AbstractC1928k abstractC1928k, long j) {
        int i;
        C2445f.m17564a(abstractC1928k.getPosition() == abstractC1928k.mo18896f());
        this.f8553k.m17613L(4);
        while (true) {
            i = (j > (-1L) ? 1 : (j == (-1L) ? 0 : -1));
            if ((i == 0 || abstractC1928k.getPosition() + 4 < j) && m19168a(abstractC1928k, this.f8553k.m17604d(), 0, 4, true)) {
                this.f8553k.m17609P(0);
                if (this.f8553k.m17619F() == 1332176723) {
                    abstractC1928k.mo18892k();
                    return true;
                }
                abstractC1928k.mo18891l(1);
            }
        }
        do {
            if (i != 0 && abstractC1928k.getPosition() >= j) {
                break;
            }
        } while (abstractC1928k.mo18894h(1) != -1);
        return false;
    }
}
