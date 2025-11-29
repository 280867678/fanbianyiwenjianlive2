package p063c.p118i.p119a.p120a.p129i2.p139n0;

import com.umeng.analytics.pro.C6553o;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1944l;
import p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1987i0;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;
import p063c.p118i.p119a.p120a.p165p2.C2449m0;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: c.i.a.a.i2.n0.d0 */
/* loaded from: classes.dex */
public final class C1974d0 implements AbstractC1987i0 {

    /* renamed from: a */
    private final AbstractC1972c0 f8615a;

    /* renamed from: b */
    private final C2419b0 f8616b = new C2419b0(32);

    /* renamed from: c */
    private int f8617c;

    /* renamed from: d */
    private int f8618d;

    /* renamed from: e */
    private boolean f8619e;

    /* renamed from: f */
    private boolean f8620f;

    public C1974d0(AbstractC1972c0 abstractC1972c0) {
        this.f8615a = abstractC1972c0;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1987i0
    /* renamed from: a */
    public void mo7773a(C2449m0 c2449m0, AbstractC1944l abstractC1944l, AbstractC1987i0.C1991d c1991d) {
        this.f8615a.mo7771a(c2449m0, abstractC1944l, c1991d);
        this.f8620f = true;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1987i0
    /* renamed from: b */
    public void mo7774b(C2419b0 c2419b0, int i) {
        boolean z = (i & 1) != 0;
        int mo8871e = z ? c2419b0.mo8871e() + c2419b0.mo8853D() : -1;
        if (this.f8620f) {
            if (!z) {
                return;
            }
            this.f8620f = false;
            c2419b0.mo8865P(mo8871e);
            this.f8618d = 0;
        }
        while (c2419b0.mo8867a() > 0) {
            int i2 = this.f8618d;
            if (i2 < 3) {
                if (i2 == 0) {
                    int mo8853D = c2419b0.mo8853D();
                    c2419b0.mo8865P(c2419b0.mo8871e() - 1);
                    if (mo8853D == 255) {
                        this.f8620f = true;
                        return;
                    }
                }
                int min = Math.min(c2419b0.mo8867a(), 3 - this.f8618d);
                c2419b0.mo8876j(this.f8616b.mo8870d(), this.f8618d, min);
                int i3 = this.f8618d + min;
                this.f8618d = i3;
                if (i3 == 3) {
                    this.f8616b.mo8865P(0);
                    this.f8616b.mo8864O(3);
                    this.f8616b.mo8866Q(1);
                    int mo8853D2 = this.f8616b.mo8853D();
                    int mo8853D3 = this.f8616b.mo8853D();
                    this.f8619e = (mo8853D2 & 128) != 0;
                    this.f8617c = (((mo8853D2 & 15) << 8) | mo8853D3) + 3;
                    int mo8868b = this.f8616b.mo8868b();
                    int i4 = this.f8617c;
                    if (mo8868b < i4) {
                        this.f8616b.mo8869c(Math.min((int) C6553o.C6555a.f24593b, Math.max(i4, this.f8616b.mo8868b() * 2)));
                    }
                }
            } else {
                int min2 = Math.min(c2419b0.mo8867a(), this.f8617c - this.f8618d);
                c2419b0.mo8876j(this.f8616b.mo8870d(), this.f8618d, min2);
                int i5 = this.f8618d + min2;
                this.f8618d = i5;
                int i6 = this.f8617c;
                if (i5 != i6) {
                    continue;
                } else {
                    if (!this.f8619e) {
                        this.f8616b.mo8864O(i6);
                    } else if (C2458p0.m11984t(this.f8616b.mo8870d(), 0, this.f8617c, -1) != 0) {
                        this.f8620f = true;
                        return;
                    } else {
                        this.f8616b.mo8864O(this.f8617c - 4);
                    }
                    this.f8616b.mo8865P(0);
                    this.f8615a.mo7772b(this.f8616b);
                    this.f8618d = 0;
                }
            }
        }
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1987i0
    /* renamed from: c */
    public void mo7775c() {
        this.f8620f = true;
    }
}
