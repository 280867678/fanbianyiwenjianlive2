package com.p440wj.rebound;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: com.wj.rebound.i */
/* loaded from: classes5.dex */
public class C16639i {

    /* renamed from: a */
    private static int f52303a = 0;

    /* renamed from: b */
    private static final double f52304b = 0.064d;

    /* renamed from: c */
    private static final double f52305c = 0.001d;

    /* renamed from: d */
    private C16643k f52306d;

    /* renamed from: e */
    private boolean f52307e;

    /* renamed from: f */
    private final String f52308f;

    /* renamed from: j */
    private double f52312j;

    /* renamed from: k */
    private double f52313k;

    /* renamed from: q */
    private final C16630c f52319q;

    /* renamed from: g */
    private final C16641a f52309g = new C16641a();

    /* renamed from: h */
    private final C16641a f52310h = new C16641a();

    /* renamed from: i */
    private final C16641a f52311i = new C16641a();

    /* renamed from: l */
    private boolean f52314l = true;

    /* renamed from: m */
    private double f52315m = 0.005d;

    /* renamed from: n */
    private double f52316n = 0.005d;

    /* renamed from: o */
    private double f52317o = 0.0d;

    /* renamed from: p */
    private final CopyOnWriteArraySet<AbstractC16645m> f52318p = new CopyOnWriteArraySet<>();

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.wj.rebound.i$a */
    /* loaded from: classes5.dex */
    public static class C16641a {

        /* renamed from: a */
        double f52320a;

        /* renamed from: b */
        double f52321b;

        private C16641a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C16639i(C16630c cVar) {
        if (cVar != null) {
            this.f52319q = cVar;
            StringBuilder sb = new StringBuilder();
            sb.append("spring:");
            int i = f52303a;
            f52303a = i + 1;
            sb.append(i);
            this.f52308f = sb.toString();
            m22112a(C16643k.f52334c);
            return;
        }
        throw new IllegalArgumentException("Spring cannot be created outside of a BaseSpringSystem");
    }

    /* renamed from: a */
    public void m22116a() {
        this.f52318p.clear();
        this.f52319q.m22148b(this);
    }

    /* renamed from: b */
    public String m22109b() {
        return this.f52308f;
    }

    /* renamed from: a */
    public C16639i m22112a(C16643k kVar) {
        if (kVar != null) {
            this.f52306d = kVar;
            return this;
        }
        throw new IllegalArgumentException("springConfig is required");
    }

    /* renamed from: c */
    public C16643k m22106c() {
        return this.f52306d;
    }

    /* renamed from: a */
    public C16639i m22115a(double d) {
        return m22114a(d, true);
    }

    /* renamed from: a */
    public C16639i m22114a(double d, boolean z) {
        this.f52312j = d;
        this.f52309g.f52320a = d;
        this.f52319q.m22146b(m22109b());
        Iterator<AbstractC16645m> it2 = this.f52318p.iterator();
        while (it2.hasNext()) {
            it2.next().onSpringUpdate(this);
        }
        if (z) {
            m22087p();
        }
        return this;
    }

    /* renamed from: d */
    public double m22104d() {
        return this.f52312j;
    }

    /* renamed from: e */
    public double m22102e() {
        return this.f52309g.f52320a;
    }

    /* renamed from: f */
    public double m22100f() {
        return m22113a(this.f52309g);
    }

    /* renamed from: a */
    private double m22113a(C16641a aVar) {
        return Math.abs(this.f52313k - aVar.f52320a);
    }

    /* renamed from: b */
    public C16639i m22108b(double d) {
        if (this.f52313k == d && m22088o()) {
            return this;
        }
        this.f52312j = m22102e();
        this.f52313k = d;
        this.f52319q.m22146b(m22109b());
        Iterator<AbstractC16645m> it2 = this.f52318p.iterator();
        while (it2.hasNext()) {
            it2.next().onSpringEndStateChange(this);
        }
        return this;
    }

    /* renamed from: g */
    public double m22098g() {
        return this.f52313k;
    }

    /* renamed from: c */
    public C16639i m22105c(double d) {
        if (d == this.f52309g.f52321b) {
            return this;
        }
        this.f52309g.f52321b = d;
        this.f52319q.m22146b(m22109b());
        return this;
    }

    /* renamed from: h */
    public double m22096h() {
        return this.f52309g.f52321b;
    }

    /* renamed from: d */
    public C16639i m22103d(double d) {
        this.f52315m = d;
        return this;
    }

    /* renamed from: i */
    public double m22094i() {
        return this.f52315m;
    }

    /* renamed from: e */
    public C16639i m22101e(double d) {
        this.f52316n = d;
        return this;
    }

    /* renamed from: j */
    public double m22093j() {
        return this.f52316n;
    }

    /* renamed from: a */
    public C16639i m22110a(boolean z) {
        this.f52307e = z;
        return this;
    }

    /* renamed from: k */
    public boolean m22092k() {
        return this.f52307e;
    }

    /* renamed from: l */
    public boolean m22091l() {
        return this.f52306d.f52336b > 0.0d && ((this.f52312j < this.f52313k && m22102e() > this.f52313k) || (this.f52312j > this.f52313k && m22102e() < this.f52313k));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public void m22099f(double d) {
        double d2;
        boolean z;
        boolean o = m22088o();
        if (!o || !this.f52314l) {
            double d3 = f52304b;
            if (d <= f52304b) {
                d3 = d;
            }
            this.f52317o += d3;
            double d4 = this.f52306d.f52336b;
            double d5 = this.f52306d.f52335a;
            double d6 = this.f52309g.f52320a;
            double d7 = this.f52309g.f52321b;
            double d8 = this.f52311i.f52320a;
            double d9 = this.f52311i.f52321b;
            while (true) {
                d2 = this.f52317o;
                if (d2 < f52305c) {
                    break;
                }
                this.f52317o = d2 - f52305c;
                if (this.f52317o < f52305c) {
                    C16641a aVar = this.f52310h;
                    aVar.f52320a = d6;
                    aVar.f52321b = d7;
                }
                double d10 = this.f52313k;
                double d11 = ((d10 - d8) * d4) - (d5 * d7);
                double d12 = d7 + (d11 * f52305c * 0.5d);
                double d13 = ((d10 - (((d7 * f52305c) * 0.5d) + d6)) * d4) - (d5 * d12);
                double d14 = d7 + (d13 * f52305c * 0.5d);
                double d15 = ((d10 - (d6 + ((d12 * f52305c) * 0.5d))) * d4) - (d5 * d14);
                double d16 = d6 + (d14 * f52305c);
                double d17 = d7 + (d15 * f52305c);
                d6 += (d7 + ((d12 + d14) * 2.0d) + d17) * 0.16666666666666666d * f52305c;
                d7 += (d11 + ((d13 + d15) * 2.0d) + (((d10 - d16) * d4) - (d5 * d17))) * 0.16666666666666666d * f52305c;
                d8 = d16;
                d9 = d17;
            }
            C16641a aVar2 = this.f52311i;
            aVar2.f52320a = d8;
            aVar2.f52321b = d9;
            C16641a aVar3 = this.f52309g;
            aVar3.f52320a = d6;
            aVar3.f52321b = d7;
            if (d2 > 0.0d) {
                m22095h(d2 / f52305c);
            }
            if (m22088o() || (this.f52307e && m22091l())) {
                if (d4 > 0.0d) {
                    double d18 = this.f52313k;
                    this.f52312j = d18;
                    this.f52309g.f52320a = d18;
                } else {
                    this.f52313k = this.f52309g.f52320a;
                    this.f52312j = this.f52313k;
                }
                m22105c(0.0d);
                o = true;
            }
            boolean z2 = false;
            if (this.f52314l) {
                this.f52314l = false;
                z = true;
            } else {
                z = false;
            }
            if (o) {
                this.f52314l = true;
                z2 = true;
            }
            Iterator<AbstractC16645m> it2 = this.f52318p.iterator();
            while (it2.hasNext()) {
                AbstractC16645m next = it2.next();
                if (z) {
                    next.onSpringActivate(this);
                }
                next.onSpringUpdate(this);
                if (z2) {
                    next.onSpringAtRest(this);
                }
            }
        }
    }

    /* renamed from: m */
    public boolean m22090m() {
        return !m22088o() || !m22089n();
    }

    /* renamed from: n */
    public boolean m22089n() {
        return this.f52314l;
    }

    /* renamed from: o */
    public boolean m22088o() {
        return Math.abs(this.f52309g.f52321b) <= this.f52315m && (m22113a(this.f52309g) <= this.f52316n || this.f52306d.f52336b == 0.0d);
    }

    /* renamed from: p */
    public C16639i m22087p() {
        this.f52313k = this.f52309g.f52320a;
        this.f52311i.f52320a = this.f52309g.f52320a;
        this.f52309g.f52321b = 0.0d;
        return this;
    }

    /* renamed from: h */
    private void m22095h(double d) {
        C16641a aVar = this.f52309g;
        double d2 = 1.0d - d;
        aVar.f52320a = (aVar.f52320a * d) + (this.f52310h.f52320a * d2);
        C16641a aVar2 = this.f52309g;
        aVar2.f52321b = (aVar2.f52321b * d) + (this.f52310h.f52321b * d2);
    }

    /* renamed from: a */
    public C16639i m22111a(AbstractC16645m mVar) {
        if (mVar != null) {
            this.f52318p.add(mVar);
            return this;
        }
        throw new IllegalArgumentException("newListener is required");
    }

    /* renamed from: b */
    public C16639i m22107b(AbstractC16645m mVar) {
        if (mVar != null) {
            this.f52318p.remove(mVar);
            return this;
        }
        throw new IllegalArgumentException("listenerToRemove is required");
    }

    /* renamed from: q */
    public C16639i m22086q() {
        this.f52318p.clear();
        return this;
    }

    /* renamed from: g */
    public boolean m22097g(double d) {
        return Math.abs(m22102e() - d) <= m22093j();
    }
}
