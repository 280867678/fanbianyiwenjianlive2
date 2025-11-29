package p063c.p118i.p119a.p120a.p129i2.p137l0;

import java.io.EOFException;
import p063c.p118i.p119a.p120a.C1834h1;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1910k;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;
import p063c.p118i.p119a.p120a.p165p2.C2427f;

/* renamed from: c.i.a.a.i2.l0.f */
/* loaded from: classes.dex */
final class C1954f {

    /* renamed from: a */
    public int f8537a;

    /* renamed from: b */
    public int f8538b;

    /* renamed from: c */
    public long f8539c;

    /* renamed from: d */
    public long f8540d;

    /* renamed from: e */
    public long f8541e;

    /* renamed from: f */
    public long f8542f;

    /* renamed from: g */
    public int f8543g;

    /* renamed from: h */
    public int f8544h;

    /* renamed from: i */
    public int f8545i;

    /* renamed from: j */
    public final int[] f8546j = new int[255];

    /* renamed from: k */
    private final C2419b0 f8547k = new C2419b0(255);

    /* renamed from: a */
    private static boolean m9433a(AbstractC1910k abstractC1910k, byte[] bArr, int i, int i2, boolean z) {
        try {
            return abstractC1910k.mo7644e(bArr, i, i2, z);
        } catch (EOFException e) {
            if (!z) {
                throw e;
            }
            return false;
        }
    }

    /* renamed from: b */
    public boolean mo7754b(AbstractC1910k abstractC1910k, boolean z) {
        mo7755c();
        this.f8547k.mo8861L(27);
        if (!m9433a(abstractC1910k, this.f8547k.mo8870d(), 0, 27, z) || this.f8547k.mo8855F() != 1332176723) {
            return false;
        }
        int mo8853D = this.f8547k.mo8853D();
        this.f8537a = mo8853D;
        if (mo8853D != 0) {
            if (!z) {
                throw new C1834h1("unsupported bit stream revision");
            }
            return false;
        }
        this.f8538b = this.f8547k.mo8853D();
        this.f8539c = this.f8547k.mo8884r();
        this.f8540d = this.f8547k.mo8886t();
        this.f8541e = this.f8547k.mo8886t();
        this.f8542f = this.f8547k.mo8886t();
        int mo8853D2 = this.f8547k.mo8853D();
        this.f8543g = mo8853D2;
        this.f8544h = mo8853D2 + 27;
        this.f8547k.mo8861L(mo8853D2);
        abstractC1910k.mo7653o(this.f8547k.mo8870d(), 0, this.f8543g);
        for (int i = 0; i < this.f8543g; i++) {
            this.f8546j[i] = this.f8547k.mo8853D();
            this.f8545i += this.f8546j[i];
        }
        return true;
    }

    /* renamed from: c */
    public void mo7755c() {
        this.f8537a = 0;
        this.f8538b = 0;
        this.f8539c = 0L;
        this.f8540d = 0L;
        this.f8541e = 0L;
        this.f8542f = 0L;
        this.f8543g = 0;
        this.f8544h = 0;
        this.f8545i = 0;
    }

    /* renamed from: d */
    public boolean mo7756d(AbstractC1910k abstractC1910k) {
        return mo7757e(abstractC1910k, -1L);
    }

    /* renamed from: e */
    public boolean mo7757e(AbstractC1910k abstractC1910k, long j) {
        int i;
        C2427f.m11762a(abstractC1910k.getPosition() == abstractC1910k.mo7645f());
        this.f8547k.mo8861L(4);
        while (true) {
            i = (j > (-1L) ? 1 : (j == (-1L) ? 0 : -1));
            if ((i == 0 || abstractC1910k.getPosition() + 4 < j) && m9433a(abstractC1910k, this.f8547k.mo8870d(), 0, 4, true)) {
                this.f8547k.mo8865P(0);
                if (this.f8547k.mo8855F() == 1332176723) {
                    abstractC1910k.mo7650k();
                    return true;
                }
                abstractC1910k.mo7651l(1);
            }
        }
        do {
            if (i != 0 && abstractC1910k.getPosition() >= j) {
                break;
            }
        } while (abstractC1910k.mo7648h(1) != -1);
        return false;
    }
}
