package p063c.p118i.p119a.p120a.p129i2.p134i0;

import java.util.ArrayDeque;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p063c.p118i.p119a.p120a.C1852h1;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1928k;
import p063c.p118i.p119a.p120a.p165p2.C2445f;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.a.a.i2.i0.b */
/* loaded from: classes.dex */
public final class C1905b implements AbstractC1909d {

    /* renamed from: a */
    private final byte[] f8159a = new byte[8];

    /* renamed from: b */
    private final ArrayDeque<C1907b> f8160b = new ArrayDeque<>();

    /* renamed from: c */
    private final C1916g f8161c = new C1916g();

    /* renamed from: d */
    private AbstractC1908c f8162d;

    /* renamed from: e */
    private int f8163e;

    /* renamed from: f */
    private int f8164f;

    /* renamed from: g */
    private long f8165g;

    /* renamed from: c.i.a.a.i2.i0.b$b */
    /* loaded from: classes.dex */
    private static final class C1907b {

        /* renamed from: a */
        private final int f8166a;

        /* renamed from: b */
        private final long f8167b;

        private C1907b(int i, long j) {
            this.f8166a = i;
            this.f8167b = j;
        }
    }

    @RequiresNonNull({"processor"})
    /* renamed from: c */
    private long m19448c(AbstractC1928k abstractC1928k) {
        abstractC1928k.mo18892k();
        while (true) {
            abstractC1928k.mo18889o(this.f8159a, 0, 4);
            int m19378c = C1916g.m19378c(this.f8159a[0]);
            if (m19378c != -1 && m19378c <= 4) {
                int m19380a = (int) C1916g.m19380a(this.f8159a, m19378c, false);
                if (this.f8162d.mo19405c(m19380a)) {
                    abstractC1928k.mo18891l(m19378c);
                    return m19380a;
                }
            }
            abstractC1928k.mo18891l(1);
        }
    }

    /* renamed from: d */
    private double m19447d(AbstractC1928k abstractC1928k, int i) {
        long m19446e = m19446e(abstractC1928k, i);
        return i == 4 ? Float.intBitsToFloat((int) m19446e) : Double.longBitsToDouble(m19446e);
    }

    /* renamed from: e */
    private long m19446e(AbstractC1928k abstractC1928k, int i) {
        abstractC1928k.readFully(this.f8159a, 0, i);
        long j = 0;
        for (int i2 = 0; i2 < i; i2++) {
            j = (j << 8) | (this.f8159a[i2] & 255);
        }
        return j;
    }

    /* renamed from: f */
    private static String m19445f(AbstractC1928k abstractC1928k, int i) {
        if (i == 0) {
            return "";
        }
        byte[] bArr = new byte[i];
        abstractC1928k.readFully(bArr, 0, i);
        while (i > 0 && bArr[i - 1] == 0) {
            i--;
        }
        return new String(bArr, 0, i);
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p134i0.AbstractC1909d
    /* renamed from: a */
    public boolean mo19442a(AbstractC1928k abstractC1928k) {
        C2445f.m17557h(this.f8162d);
        while (true) {
            C1907b peek = this.f8160b.peek();
            if (peek != null && abstractC1928k.getPosition() >= peek.f8167b) {
                this.f8162d.mo19407a(this.f8160b.pop().f8166a);
                return true;
            }
            if (this.f8163e == 0) {
                long m19377d = this.f8161c.m19377d(abstractC1928k, true, false, 4);
                if (m19377d == -2) {
                    m19377d = m19448c(abstractC1928k);
                }
                if (m19377d == -1) {
                    return false;
                }
                this.f8164f = (int) m19377d;
                this.f8163e = 1;
            }
            if (this.f8163e == 1) {
                this.f8165g = this.f8161c.m19377d(abstractC1928k, false, true, 8);
                this.f8163e = 2;
            }
            int mo19406b = this.f8162d.mo19406b(this.f8164f);
            if (mo19406b != 0) {
                if (mo19406b == 1) {
                    long position = abstractC1928k.getPosition();
                    this.f8160b.push(new C1907b(this.f8164f, this.f8165g + position));
                    this.f8162d.mo19401g(this.f8164f, position, this.f8165g);
                    this.f8163e = 0;
                    return true;
                } else if (mo19406b == 2) {
                    long j = this.f8165g;
                    if (j <= 8) {
                        this.f8162d.mo19400h(this.f8164f, m19446e(abstractC1928k, (int) j));
                        this.f8163e = 0;
                        return true;
                    }
                    long j2 = this.f8165g;
                    StringBuilder sb = new StringBuilder(42);
                    sb.append("Invalid integer size: ");
                    sb.append(j2);
                    throw new C1852h1(sb.toString());
                } else if (mo19406b == 3) {
                    long j3 = this.f8165g;
                    if (j3 <= 2147483647L) {
                        this.f8162d.mo19403e(this.f8164f, m19445f(abstractC1928k, (int) j3));
                        this.f8163e = 0;
                        return true;
                    }
                    long j4 = this.f8165g;
                    StringBuilder sb2 = new StringBuilder(41);
                    sb2.append("String element size: ");
                    sb2.append(j4);
                    throw new C1852h1(sb2.toString());
                } else if (mo19406b == 4) {
                    this.f8162d.mo19404d(this.f8164f, (int) this.f8165g, abstractC1928k);
                    this.f8163e = 0;
                    return true;
                } else if (mo19406b != 5) {
                    StringBuilder sb3 = new StringBuilder(32);
                    sb3.append("Invalid element type ");
                    sb3.append(mo19406b);
                    throw new C1852h1(sb3.toString());
                } else {
                    long j5 = this.f8165g;
                    if (j5 == 4 || j5 == 8) {
                        this.f8162d.mo19402f(this.f8164f, m19447d(abstractC1928k, (int) j5));
                        this.f8163e = 0;
                        return true;
                    }
                    long j6 = this.f8165g;
                    StringBuilder sb4 = new StringBuilder(40);
                    sb4.append("Invalid float size: ");
                    sb4.append(j6);
                    throw new C1852h1(sb4.toString());
                }
            }
            abstractC1928k.mo18891l((int) this.f8165g);
            this.f8163e = 0;
        }
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p134i0.AbstractC1909d
    /* renamed from: b */
    public void mo19441b(AbstractC1908c abstractC1908c) {
        this.f8162d = abstractC1908c;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p134i0.AbstractC1909d
    public void reset() {
        this.f8163e = 0;
        this.f8160b.clear();
        this.f8161c.m19376e();
    }
}
