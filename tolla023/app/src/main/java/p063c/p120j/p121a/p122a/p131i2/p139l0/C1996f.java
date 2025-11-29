package p063c.p120j.p121a.p122a.p131i2.p139l0;

import java.io.EOFException;
import p063c.p120j.p121a.p122a.C1876h1;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1952k;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;
import p063c.p120j.p121a.p122a.p167p2.C2469f;

/* renamed from: c.j.a.a.i2.l0.f */
/* loaded from: classes.dex */
final class C1996f {

    /* renamed from: a */
    public int f8571a;

    /* renamed from: b */
    public int f8572b;

    /* renamed from: c */
    public long f8573c;

    /* renamed from: d */
    public long f8574d;

    /* renamed from: e */
    public long f8575e;

    /* renamed from: f */
    public long f8576f;

    /* renamed from: g */
    public int f8577g;

    /* renamed from: h */
    public int f8578h;

    /* renamed from: i */
    public int f8579i;

    /* renamed from: j */
    public final int[] f8580j = new int[255];

    /* renamed from: k */
    private final C2461b0 f8581k = new C2461b0(255);

    /* renamed from: a */
    private static boolean m20175a(AbstractC1952k abstractC1952k, byte[] bArr, int i, int i2, boolean z) {
        try {
            return abstractC1952k.mo19904e(bArr, i, i2, z);
        } catch (EOFException e) {
            if (!z) {
                throw e;
            }
            return false;
        }
    }

    /* renamed from: b */
    public boolean m20174b(AbstractC1952k abstractC1952k, boolean z) {
        m20173c();
        this.f8581k.m18620L(27);
        if (!m20175a(abstractC1952k, this.f8581k.m18611d(), 0, 27, z) || this.f8581k.m18626F() != 1332176723) {
            return false;
        }
        int m18628D = this.f8581k.m18628D();
        this.f8571a = m18628D;
        if (m18628D != 0) {
            if (!z) {
                throw new C1876h1("unsupported bit stream revision");
            }
            return false;
        }
        this.f8572b = this.f8581k.m18628D();
        this.f8573c = this.f8581k.m18597r();
        this.f8574d = this.f8581k.m18595t();
        this.f8575e = this.f8581k.m18595t();
        this.f8576f = this.f8581k.m18595t();
        int m18628D2 = this.f8581k.m18628D();
        this.f8577g = m18628D2;
        this.f8578h = m18628D2 + 27;
        this.f8581k.m18620L(m18628D2);
        abstractC1952k.mo19896o(this.f8581k.m18611d(), 0, this.f8577g);
        for (int i = 0; i < this.f8577g; i++) {
            this.f8580j[i] = this.f8581k.m18628D();
            this.f8579i += this.f8580j[i];
        }
        return true;
    }

    /* renamed from: c */
    public void m20173c() {
        this.f8571a = 0;
        this.f8572b = 0;
        this.f8573c = 0L;
        this.f8574d = 0L;
        this.f8575e = 0L;
        this.f8576f = 0L;
        this.f8577g = 0;
        this.f8578h = 0;
        this.f8579i = 0;
    }

    /* renamed from: d */
    public boolean m20172d(AbstractC1952k abstractC1952k) {
        return m20171e(abstractC1952k, -1L);
    }

    /* renamed from: e */
    public boolean m20171e(AbstractC1952k abstractC1952k, long j) {
        int i;
        C2469f.m18571a(abstractC1952k.getPosition() == abstractC1952k.mo19903f());
        this.f8581k.m18620L(4);
        while (true) {
            i = (j > (-1L) ? 1 : (j == (-1L) ? 0 : -1));
            if ((i == 0 || abstractC1952k.getPosition() + 4 < j) && m20175a(abstractC1952k, this.f8581k.m18611d(), 0, 4, true)) {
                this.f8581k.m18616P(0);
                if (this.f8581k.m18626F() == 1332176723) {
                    abstractC1952k.mo19899k();
                    return true;
                }
                abstractC1952k.mo19898l(1);
            }
        }
        do {
            if (i != 0 && abstractC1952k.getPosition() >= j) {
                break;
            }
        } while (abstractC1952k.mo19901h(1) != -1);
        return false;
    }
}
