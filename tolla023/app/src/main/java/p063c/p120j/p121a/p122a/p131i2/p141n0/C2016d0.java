package p063c.p120j.p121a.p122a.p131i2.p141n0;

import com.umeng.analytics.pro.C6922o;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1986l;
import p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2029i0;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;
import p063c.p120j.p121a.p122a.p167p2.C2491m0;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: c.j.a.a.i2.n0.d0 */
/* loaded from: classes.dex */
public final class C2016d0 implements AbstractC2029i0 {

    /* renamed from: a */
    private final AbstractC2014c0 f8649a;

    /* renamed from: b */
    private final C2461b0 f8650b = new C2461b0(32);

    /* renamed from: c */
    private int f8651c;

    /* renamed from: d */
    private int f8652d;

    /* renamed from: e */
    private boolean f8653e;

    /* renamed from: f */
    private boolean f8654f;

    public C2016d0(AbstractC2014c0 abstractC2014c0) {
        this.f8649a = abstractC2014c0;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2029i0
    /* renamed from: a */
    public void mo19969a(C2491m0 c2491m0, AbstractC1986l abstractC1986l, AbstractC2029i0.C2033d c2033d) {
        this.f8649a.mo19972a(c2491m0, abstractC1986l, c2033d);
        this.f8654f = true;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2029i0
    /* renamed from: b */
    public void mo19968b(C2461b0 c2461b0, int i) {
        boolean z = (i & 1) != 0;
        int m18610e = z ? c2461b0.m18610e() + c2461b0.m18628D() : -1;
        if (this.f8654f) {
            if (!z) {
                return;
            }
            this.f8654f = false;
            c2461b0.m18616P(m18610e);
            this.f8652d = 0;
        }
        while (c2461b0.m18614a() > 0) {
            int i2 = this.f8652d;
            if (i2 < 3) {
                if (i2 == 0) {
                    int m18628D = c2461b0.m18628D();
                    c2461b0.m18616P(c2461b0.m18610e() - 1);
                    if (m18628D == 255) {
                        this.f8654f = true;
                        return;
                    }
                }
                int min = Math.min(c2461b0.m18614a(), 3 - this.f8652d);
                c2461b0.m18605j(this.f8650b.m18611d(), this.f8652d, min);
                int i3 = this.f8652d + min;
                this.f8652d = i3;
                if (i3 == 3) {
                    this.f8650b.m18616P(0);
                    this.f8650b.m18617O(3);
                    this.f8650b.m18615Q(1);
                    int m18628D2 = this.f8650b.m18628D();
                    int m18628D3 = this.f8650b.m18628D();
                    this.f8653e = (m18628D2 & 128) != 0;
                    this.f8651c = (((m18628D2 & 15) << 8) | m18628D3) + 3;
                    int m18613b = this.f8650b.m18613b();
                    int i4 = this.f8651c;
                    if (m18613b < i4) {
                        this.f8650b.m18612c(Math.min((int) C6922o.C6924a.f27512b, Math.max(i4, this.f8650b.m18613b() * 2)));
                    }
                }
            } else {
                int min2 = Math.min(c2461b0.m18614a(), this.f8651c - this.f8652d);
                c2461b0.m18605j(this.f8650b.m18611d(), this.f8652d, min2);
                int i5 = this.f8652d + min2;
                this.f8652d = i5;
                int i6 = this.f8651c;
                if (i5 != i6) {
                    continue;
                } else {
                    if (!this.f8653e) {
                        this.f8650b.m18617O(i6);
                    } else if (C2500p0.m18372t(this.f8650b.m18611d(), 0, this.f8651c, -1) != 0) {
                        this.f8654f = true;
                        return;
                    } else {
                        this.f8650b.m18617O(this.f8651c - 4);
                    }
                    this.f8650b.m18616P(0);
                    this.f8649a.mo19971b(this.f8650b);
                    this.f8652d = 0;
                }
            }
        }
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2029i0
    /* renamed from: c */
    public void mo19967c() {
        this.f8654f = true;
    }
}
