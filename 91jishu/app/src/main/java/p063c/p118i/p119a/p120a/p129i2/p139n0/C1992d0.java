package p063c.p118i.p119a.p120a.p129i2.p139n0;

import com.umeng.analytics.pro.C6580o;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1962l;
import p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC2005i0;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;
import p063c.p118i.p119a.p120a.p165p2.C2467m0;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: c.i.a.a.i2.n0.d0 */
/* loaded from: classes.dex */
public final class C1992d0 implements AbstractC2005i0 {

    /* renamed from: a */
    private final AbstractC1990c0 f8621a;

    /* renamed from: b */
    private final C2437b0 f8622b = new C2437b0(32);

    /* renamed from: c */
    private int f8623c;

    /* renamed from: d */
    private int f8624d;

    /* renamed from: e */
    private boolean f8625e;

    /* renamed from: f */
    private boolean f8626f;

    public C1992d0(AbstractC1990c0 abstractC1990c0) {
        this.f8621a = abstractC1990c0;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC2005i0
    /* renamed from: a */
    public void mo18962a(C2467m0 c2467m0, AbstractC1962l abstractC1962l, AbstractC2005i0.C2009d c2009d) {
        this.f8621a.mo18965a(c2467m0, abstractC1962l, c2009d);
        this.f8626f = true;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC2005i0
    /* renamed from: b */
    public void mo18961b(C2437b0 c2437b0, int i) {
        boolean z = (i & 1) != 0;
        int m17603e = z ? c2437b0.m17603e() + c2437b0.m17621D() : -1;
        if (this.f8626f) {
            if (!z) {
                return;
            }
            this.f8626f = false;
            c2437b0.m17609P(m17603e);
            this.f8624d = 0;
        }
        while (c2437b0.m17607a() > 0) {
            int i2 = this.f8624d;
            if (i2 < 3) {
                if (i2 == 0) {
                    int m17621D = c2437b0.m17621D();
                    c2437b0.m17609P(c2437b0.m17603e() - 1);
                    if (m17621D == 255) {
                        this.f8626f = true;
                        return;
                    }
                }
                int min = Math.min(c2437b0.m17607a(), 3 - this.f8624d);
                c2437b0.m17598j(this.f8622b.m17604d(), this.f8624d, min);
                int i3 = this.f8624d + min;
                this.f8624d = i3;
                if (i3 == 3) {
                    this.f8622b.m17609P(0);
                    this.f8622b.m17610O(3);
                    this.f8622b.m17608Q(1);
                    int m17621D2 = this.f8622b.m17621D();
                    int m17621D3 = this.f8622b.m17621D();
                    this.f8625e = (m17621D2 & 128) != 0;
                    this.f8623c = (((m17621D2 & 15) << 8) | m17621D3) + 3;
                    int m17606b = this.f8622b.m17606b();
                    int i4 = this.f8623c;
                    if (m17606b < i4) {
                        this.f8622b.m17605c(Math.min((int) C6580o.C6582a.f26754b, Math.max(i4, this.f8622b.m17606b() * 2)));
                    }
                }
            } else {
                int min2 = Math.min(c2437b0.m17607a(), this.f8623c - this.f8624d);
                c2437b0.m17598j(this.f8622b.m17604d(), this.f8624d, min2);
                int i5 = this.f8624d + min2;
                this.f8624d = i5;
                int i6 = this.f8623c;
                if (i5 != i6) {
                    continue;
                } else {
                    if (!this.f8625e) {
                        this.f8622b.m17610O(i6);
                    } else if (C2476p0.m17365t(this.f8622b.m17604d(), 0, this.f8623c, -1) != 0) {
                        this.f8626f = true;
                        return;
                    } else {
                        this.f8622b.m17610O(this.f8623c - 4);
                    }
                    this.f8622b.m17609P(0);
                    this.f8621a.mo18964b(this.f8622b);
                    this.f8624d = 0;
                }
            }
        }
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC2005i0
    /* renamed from: c */
    public void mo18960c() {
        this.f8626f = true;
    }
}
