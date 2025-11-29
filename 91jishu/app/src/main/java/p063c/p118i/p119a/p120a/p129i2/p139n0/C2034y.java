package p063c.p118i.p119a.p120a.p129i2.p139n0;

import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1962l;
import p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC2005i0;
import p063c.p118i.p119a.p120a.p165p2.C2435a0;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2467m0;
import p063c.p118i.p119a.p120a.p165p2.C2485u;

/* renamed from: c.i.a.a.i2.n0.y */
/* loaded from: classes.dex */
public final class C2034y implements AbstractC2005i0 {

    /* renamed from: a */
    private final AbstractC2017o f8942a;

    /* renamed from: b */
    private final C2435a0 f8943b = new C2435a0(new byte[10]);

    /* renamed from: c */
    private int f8944c = 0;

    /* renamed from: d */
    private int f8945d;

    /* renamed from: e */
    private C2467m0 f8946e;

    /* renamed from: f */
    private boolean f8947f;

    /* renamed from: g */
    private boolean f8948g;

    /* renamed from: h */
    private boolean f8949h;

    /* renamed from: i */
    private int f8950i;

    /* renamed from: j */
    private int f8951j;

    /* renamed from: k */
    private boolean f8952k;

    /* renamed from: l */
    private long f8953l;

    public C2034y(AbstractC2017o abstractC2017o) {
        this.f8942a = abstractC2017o;
    }

    /* renamed from: d */
    private boolean m18959d(C2437b0 c2437b0, byte[] bArr, int i) {
        int min = Math.min(c2437b0.m17607a(), i - this.f8945d);
        if (min <= 0) {
            return true;
        }
        if (bArr == null) {
            c2437b0.m17608Q(min);
        } else {
            c2437b0.m17598j(bArr, this.f8945d, min);
        }
        int i2 = this.f8945d + min;
        this.f8945d = i2;
        return i2 == i;
    }

    /* renamed from: e */
    private boolean m18958e() {
        this.f8943b.m17628p(0);
        int m17636h = this.f8943b.m17636h(24);
        if (m17636h != 1) {
            StringBuilder sb = new StringBuilder(41);
            sb.append("Unexpected start code prefix: ");
            sb.append(m17636h);
            C2485u.m17296h("PesReader", sb.toString());
            this.f8951j = -1;
            return false;
        }
        this.f8943b.m17626r(8);
        int m17636h2 = this.f8943b.m17636h(16);
        this.f8943b.m17626r(5);
        this.f8952k = this.f8943b.m17637g();
        this.f8943b.m17626r(2);
        this.f8947f = this.f8943b.m17637g();
        this.f8948g = this.f8943b.m17637g();
        this.f8943b.m17626r(6);
        int m17636h3 = this.f8943b.m17636h(8);
        this.f8950i = m17636h3;
        if (m17636h2 != 0) {
            int i = ((m17636h2 + 6) - 9) - m17636h3;
            this.f8951j = i;
            if (i < 0) {
                StringBuilder sb2 = new StringBuilder(47);
                sb2.append("Found negative packet payload size: ");
                sb2.append(i);
                C2485u.m17296h("PesReader", sb2.toString());
            }
            return true;
        }
        this.f8951j = -1;
        return true;
    }

    @RequiresNonNull({"timestampAdjuster"})
    /* renamed from: f */
    private void m18957f() {
        this.f8943b.m17628p(0);
        this.f8953l = -9223372036854775807L;
        if (this.f8947f) {
            this.f8943b.m17626r(4);
            this.f8943b.m17626r(1);
            this.f8943b.m17626r(1);
            long m17636h = (this.f8943b.m17636h(3) << 30) | (this.f8943b.m17636h(15) << 15) | this.f8943b.m17636h(15);
            this.f8943b.m17626r(1);
            if (!this.f8949h && this.f8948g) {
                this.f8943b.m17626r(4);
                this.f8943b.m17626r(1);
                this.f8943b.m17626r(1);
                this.f8943b.m17626r(1);
                this.f8946e.m17487b((this.f8943b.m17636h(3) << 30) | (this.f8943b.m17636h(15) << 15) | this.f8943b.m17636h(15));
                this.f8949h = true;
            }
            this.f8953l = this.f8946e.m17487b(m17636h);
        }
    }

    /* renamed from: g */
    private void m18956g(int i) {
        this.f8944c = i;
        this.f8945d = 0;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC2005i0
    /* renamed from: a */
    public void mo18962a(C2467m0 c2467m0, AbstractC1962l abstractC1962l, AbstractC2005i0.C2009d c2009d) {
        this.f8946e = c2467m0;
        this.f8942a.mo18974e(abstractC1962l, c2009d);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x007a -> B:12:0x007c). Please submit an issue!!! */
    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC2005i0
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo18961b(C2437b0 c2437b0, int i) {
        C2445f.m17557h(this.f8946e);
        if ((i & 1) != 0) {
            int i2 = this.f8944c;
            if (i2 != 0 && i2 != 1) {
                if (i2 == 2) {
                    C2485u.m17296h("PesReader", "Unexpected start indicator reading extended header");
                } else if (i2 != 3) {
                    throw new IllegalStateException();
                } else {
                    int i3 = this.f8951j;
                    if (i3 != -1) {
                        StringBuilder sb = new StringBuilder(59);
                        sb.append("Unexpected start indicator: expected ");
                        sb.append(i3);
                        sb.append(" more bytes");
                        C2485u.m17296h("PesReader", sb.toString());
                    }
                    this.f8942a.mo18975d();
                }
            }
            m18956g(1);
        }
        while (c2437b0.m17607a() > 0) {
            int i4 = this.f8944c;
            if (i4 != 0) {
                int i5 = 0;
                if (i4 != 1) {
                    if (i4 == 2) {
                        if (m18959d(c2437b0, this.f8943b.f10397a, Math.min(10, this.f8950i)) && m18959d(c2437b0, null, this.f8950i)) {
                            m18957f();
                            if (this.f8952k) {
                                i5 = 4;
                            }
                            i |= i5;
                            this.f8942a.mo18973f(this.f8953l, i);
                            m18956g(3);
                        }
                    } else if (i4 != 3) {
                        throw new IllegalStateException();
                    } else {
                        int m17607a = c2437b0.m17607a();
                        int i6 = this.f8951j;
                        if (i6 != -1) {
                            i5 = m17607a - i6;
                        }
                        if (i5 > 0) {
                            m17607a -= i5;
                            c2437b0.m17610O(c2437b0.m17603e() + m17607a);
                        }
                        this.f8942a.mo18977b(c2437b0);
                        int i7 = this.f8951j;
                        if (i7 != -1) {
                            int i8 = i7 - m17607a;
                            this.f8951j = i8;
                            if (i8 == 0) {
                                this.f8942a.mo18975d();
                                m18956g(1);
                                while (c2437b0.m17607a() > 0) {
                                }
                            }
                        } else {
                            continue;
                        }
                    }
                } else if (m18959d(c2437b0, this.f8943b.f10397a, 9)) {
                    if (m18958e()) {
                        i5 = 2;
                    }
                    m18956g(i5);
                }
            } else {
                c2437b0.m17608Q(c2437b0.m17607a());
            }
        }
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC2005i0
    /* renamed from: c */
    public final void mo18960c() {
        this.f8944c = 0;
        this.f8945d = 0;
        this.f8949h = false;
        this.f8942a.mo18976c();
    }
}
