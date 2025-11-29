package p063c.p118i.p119a.p120a.p129i2.p134i0;

import java.util.ArrayDeque;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p063c.p118i.p119a.p120a.C1834h1;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1910k;
import p063c.p118i.p119a.p120a.p165p2.C2427f;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.a.a.i2.i0.b */
/* loaded from: classes.dex */
public final class C1887b implements AbstractC1891d {

    /* renamed from: a */
    private final byte[] f8153a = new byte[8];

    /* renamed from: b */
    private final ArrayDeque<C1889b> f8154b = new ArrayDeque<>();

    /* renamed from: c */
    private final C1898g f8155c = new C1898g();

    /* renamed from: d */
    private AbstractC1890c f8156d;

    /* renamed from: e */
    private int f8157e;

    /* renamed from: f */
    private int f8158f;

    /* renamed from: g */
    private long f8159g;

    /* renamed from: c.i.a.a.i2.i0.b$b */
    /* loaded from: classes.dex */
    private static final class C1889b {

        /* renamed from: a */
        private final int f8160a;

        /* renamed from: b */
        private final long f8161b;

        private C1889b(int i, long j) {
            this.f8160a = i;
            this.f8161b = j;
        }
    }

    @RequiresNonNull({"processor"})
    /* renamed from: c */
    private long m9048c(AbstractC1910k abstractC1910k) {
        abstractC1910k.mo7650k();
        while (true) {
            abstractC1910k.mo7653o(this.f8153a, 0, 4);
            int m9131c = C1898g.m9131c(this.f8153a[0]);
            if (m9131c != -1 && m9131c <= 4) {
                int m9130a = (int) C1898g.m9130a(this.f8153a, m9131c, false);
                if (this.f8156d.mo7671c(m9130a)) {
                    abstractC1910k.mo7651l(m9131c);
                    return m9130a;
                }
            }
            abstractC1910k.mo7651l(1);
        }
    }

    /* renamed from: d */
    private double m9049d(AbstractC1910k abstractC1910k, int i) {
        long m9050e = m9050e(abstractC1910k, i);
        return i == 4 ? Float.intBitsToFloat((int) m9050e) : Double.longBitsToDouble(m9050e);
    }

    /* renamed from: e */
    private long m9050e(AbstractC1910k abstractC1910k, int i) {
        abstractC1910k.readFully(this.f8153a, 0, i);
        long j = 0;
        for (int i2 = 0; i2 < i; i2++) {
            j = (j << 8) | (this.f8153a[i2] & 255);
        }
        return j;
    }

    /* renamed from: f */
    private static String m9051f(AbstractC1910k abstractC1910k, int i) {
        if (i == 0) {
            return "";
        }
        byte[] bArr = new byte[i];
        abstractC1910k.readFully(bArr, 0, i);
        while (i > 0 && bArr[i - 1] == 0) {
            i--;
        }
        return new String(bArr, 0, i);
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p134i0.AbstractC1891d
    /* renamed from: a */
    public boolean mo7666a(AbstractC1910k abstractC1910k) {
        C2427f.m11769h(this.f8156d);
        while (true) {
            C1889b peek = this.f8154b.peek();
            if (peek != null && abstractC1910k.getPosition() >= peek.f8161b) {
                this.f8156d.mo7669a(this.f8154b.pop().f8160a);
                return true;
            }
            if (this.f8157e == 0) {
                long mo7696d = this.f8155c.mo7696d(abstractC1910k, true, false, 4);
                if (mo7696d == -2) {
                    mo7696d = m9048c(abstractC1910k);
                }
                if (mo7696d == -1) {
                    return false;
                }
                this.f8158f = (int) mo7696d;
                this.f8157e = 1;
            }
            if (this.f8157e == 1) {
                this.f8159g = this.f8155c.mo7696d(abstractC1910k, false, true, 8);
                this.f8157e = 2;
            }
            int mo7670b = this.f8156d.mo7670b(this.f8158f);
            if (mo7670b != 0) {
                if (mo7670b == 1) {
                    long position = abstractC1910k.getPosition();
                    this.f8154b.push(new C1889b(this.f8158f, this.f8159g + position));
                    this.f8156d.mo7675g(this.f8158f, position, this.f8159g);
                    this.f8157e = 0;
                    return true;
                } else if (mo7670b == 2) {
                    long j = this.f8159g;
                    if (j <= 8) {
                        this.f8156d.mo7676h(this.f8158f, m9050e(abstractC1910k, (int) j));
                        this.f8157e = 0;
                        return true;
                    }
                    long j2 = this.f8159g;
                    StringBuilder sb = new StringBuilder(42);
                    sb.append("Invalid integer size: ");
                    sb.append(j2);
                    throw new C1834h1(sb.toString());
                } else if (mo7670b == 3) {
                    long j3 = this.f8159g;
                    if (j3 <= 2147483647L) {
                        this.f8156d.mo7673e(this.f8158f, m9051f(abstractC1910k, (int) j3));
                        this.f8157e = 0;
                        return true;
                    }
                    long j4 = this.f8159g;
                    StringBuilder sb2 = new StringBuilder(41);
                    sb2.append("String element size: ");
                    sb2.append(j4);
                    throw new C1834h1(sb2.toString());
                } else if (mo7670b == 4) {
                    this.f8156d.mo7672d(this.f8158f, (int) this.f8159g, abstractC1910k);
                    this.f8157e = 0;
                    return true;
                } else if (mo7670b != 5) {
                    StringBuilder sb3 = new StringBuilder(32);
                    sb3.append("Invalid element type ");
                    sb3.append(mo7670b);
                    throw new C1834h1(sb3.toString());
                } else {
                    long j5 = this.f8159g;
                    if (j5 == 4 || j5 == 8) {
                        this.f8156d.mo7674f(this.f8158f, m9049d(abstractC1910k, (int) j5));
                        this.f8157e = 0;
                        return true;
                    }
                    long j6 = this.f8159g;
                    StringBuilder sb4 = new StringBuilder(40);
                    sb4.append("Invalid float size: ");
                    sb4.append(j6);
                    throw new C1834h1(sb4.toString());
                }
            }
            abstractC1910k.mo7651l((int) this.f8159g);
            this.f8157e = 0;
        }
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p134i0.AbstractC1891d
    /* renamed from: b */
    public void mo7667b(AbstractC1890c abstractC1890c) {
        this.f8156d = abstractC1890c;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p134i0.AbstractC1891d
    public void reset() {
        this.f8157e = 0;
        this.f8154b.clear();
        this.f8155c.mo7697e();
    }
}
