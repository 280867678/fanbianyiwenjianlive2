package p063c.p120j.p121a.p122a.p131i2.p136i0;

import java.util.ArrayDeque;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p063c.p120j.p121a.p122a.C1876h1;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1952k;
import p063c.p120j.p121a.p122a.p167p2.C2469f;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.j.a.a.i2.i0.b */
/* loaded from: classes.dex */
public final class C1929b implements AbstractC1933d {

    /* renamed from: a */
    private final byte[] f8187a = new byte[8];

    /* renamed from: b */
    private final ArrayDeque<C1931b> f8188b = new ArrayDeque<>();

    /* renamed from: c */
    private final C1940g f8189c = new C1940g();

    /* renamed from: d */
    private AbstractC1932c f8190d;

    /* renamed from: e */
    private int f8191e;

    /* renamed from: f */
    private int f8192f;

    /* renamed from: g */
    private long f8193g;

    /* renamed from: c.j.a.a.i2.i0.b$b */
    /* loaded from: classes.dex */
    private static final class C1931b {

        /* renamed from: a */
        private final int f8194a;

        /* renamed from: b */
        private final long f8195b;

        private C1931b(int i, long j) {
            this.f8194a = i;
            this.f8195b = j;
        }
    }

    @RequiresNonNull({"processor"})
    /* renamed from: c */
    private long m20455c(AbstractC1952k abstractC1952k) {
        abstractC1952k.mo19899k();
        while (true) {
            abstractC1952k.mo19896o(this.f8187a, 0, 4);
            int m20385c = C1940g.m20385c(this.f8187a[0]);
            if (m20385c != -1 && m20385c <= 4) {
                int m20387a = (int) C1940g.m20387a(this.f8187a, m20385c, false);
                if (this.f8190d.mo20412c(m20387a)) {
                    abstractC1952k.mo19898l(m20385c);
                    return m20387a;
                }
            }
            abstractC1952k.mo19898l(1);
        }
    }

    /* renamed from: d */
    private double m20454d(AbstractC1952k abstractC1952k, int i) {
        long m20453e = m20453e(abstractC1952k, i);
        return i == 4 ? Float.intBitsToFloat((int) m20453e) : Double.longBitsToDouble(m20453e);
    }

    /* renamed from: e */
    private long m20453e(AbstractC1952k abstractC1952k, int i) {
        abstractC1952k.readFully(this.f8187a, 0, i);
        long j = 0;
        for (int i2 = 0; i2 < i; i2++) {
            j = (j << 8) | (this.f8187a[i2] & 255);
        }
        return j;
    }

    /* renamed from: f */
    private static String m20452f(AbstractC1952k abstractC1952k, int i) {
        if (i == 0) {
            return "";
        }
        byte[] bArr = new byte[i];
        abstractC1952k.readFully(bArr, 0, i);
        while (i > 0 && bArr[i - 1] == 0) {
            i--;
        }
        return new String(bArr, 0, i);
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.p136i0.AbstractC1933d
    /* renamed from: a */
    public boolean mo20449a(AbstractC1952k abstractC1952k) {
        C2469f.m18564h(this.f8190d);
        while (true) {
            C1931b peek = this.f8188b.peek();
            if (peek != null && abstractC1952k.getPosition() >= peek.f8195b) {
                this.f8190d.mo20414a(this.f8188b.pop().f8194a);
                return true;
            }
            if (this.f8191e == 0) {
                long m20384d = this.f8189c.m20384d(abstractC1952k, true, false, 4);
                if (m20384d == -2) {
                    m20384d = m20455c(abstractC1952k);
                }
                if (m20384d == -1) {
                    return false;
                }
                this.f8192f = (int) m20384d;
                this.f8191e = 1;
            }
            if (this.f8191e == 1) {
                this.f8193g = this.f8189c.m20384d(abstractC1952k, false, true, 8);
                this.f8191e = 2;
            }
            int mo20413b = this.f8190d.mo20413b(this.f8192f);
            if (mo20413b != 0) {
                if (mo20413b == 1) {
                    long position = abstractC1952k.getPosition();
                    this.f8188b.push(new C1931b(this.f8192f, this.f8193g + position));
                    this.f8190d.mo20408g(this.f8192f, position, this.f8193g);
                    this.f8191e = 0;
                    return true;
                } else if (mo20413b == 2) {
                    long j = this.f8193g;
                    if (j <= 8) {
                        this.f8190d.mo20407h(this.f8192f, m20453e(abstractC1952k, (int) j));
                        this.f8191e = 0;
                        return true;
                    }
                    long j2 = this.f8193g;
                    StringBuilder sb = new StringBuilder(42);
                    sb.append("Invalid integer size: ");
                    sb.append(j2);
                    throw new C1876h1(sb.toString());
                } else if (mo20413b == 3) {
                    long j3 = this.f8193g;
                    if (j3 <= 2147483647L) {
                        this.f8190d.mo20410e(this.f8192f, m20452f(abstractC1952k, (int) j3));
                        this.f8191e = 0;
                        return true;
                    }
                    long j4 = this.f8193g;
                    StringBuilder sb2 = new StringBuilder(41);
                    sb2.append("String element size: ");
                    sb2.append(j4);
                    throw new C1876h1(sb2.toString());
                } else if (mo20413b == 4) {
                    this.f8190d.mo20411d(this.f8192f, (int) this.f8193g, abstractC1952k);
                    this.f8191e = 0;
                    return true;
                } else if (mo20413b != 5) {
                    StringBuilder sb3 = new StringBuilder(32);
                    sb3.append("Invalid element type ");
                    sb3.append(mo20413b);
                    throw new C1876h1(sb3.toString());
                } else {
                    long j5 = this.f8193g;
                    if (j5 == 4 || j5 == 8) {
                        this.f8190d.mo20409f(this.f8192f, m20454d(abstractC1952k, (int) j5));
                        this.f8191e = 0;
                        return true;
                    }
                    long j6 = this.f8193g;
                    StringBuilder sb4 = new StringBuilder(40);
                    sb4.append("Invalid float size: ");
                    sb4.append(j6);
                    throw new C1876h1(sb4.toString());
                }
            }
            abstractC1952k.mo19898l((int) this.f8193g);
            this.f8191e = 0;
        }
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.p136i0.AbstractC1933d
    /* renamed from: b */
    public void mo20448b(AbstractC1932c abstractC1932c) {
        this.f8190d = abstractC1932c;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.p136i0.AbstractC1933d
    public void reset() {
        this.f8191e = 0;
        this.f8188b.clear();
        this.f8189c.m20383e();
    }
}
