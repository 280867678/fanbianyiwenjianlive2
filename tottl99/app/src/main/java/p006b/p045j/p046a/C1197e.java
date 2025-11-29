package p006b.p045j.p046a;

import p006b.p045j.p046a.AbstractC1176b;

/* renamed from: b.j.a.e */
/* loaded from: classes.dex */
public final class C1197e {

    /* renamed from: a */
    double f5904a;

    /* renamed from: b */
    double f5905b;

    /* renamed from: c */
    private boolean f5906c;

    /* renamed from: d */
    private double f5907d;

    /* renamed from: e */
    private double f5908e;

    /* renamed from: f */
    private double f5909f;

    /* renamed from: g */
    private double f5910g;

    /* renamed from: h */
    private double f5911h;

    /* renamed from: i */
    private double f5912i;

    /* renamed from: j */
    private final AbstractC1176b.C1191o f5913j;

    public C1197e() {
        this.f5904a = Math.sqrt(1500.0d);
        this.f5905b = 0.5d;
        this.f5906c = false;
        this.f5912i = Double.MAX_VALUE;
        this.f5913j = new AbstractC1176b.C1191o();
    }

    public C1197e(float f) {
        this.f5904a = Math.sqrt(1500.0d);
        this.f5905b = 0.5d;
        this.f5906c = false;
        this.f5912i = Double.MAX_VALUE;
        this.f5913j = new AbstractC1176b.C1191o();
        this.f5912i = f;
    }

    /* renamed from: b */
    private void m6629b() {
        if (this.f5906c) {
            return;
        }
        if (this.f5912i == Double.MAX_VALUE) {
            throw new IllegalStateException("Error: Final position of the spring must be set before the animation starts");
        }
        double d = this.f5905b;
        if (d > 1.0d) {
            double d2 = this.f5904a;
            this.f5909f = ((-d) * d2) + (d2 * Math.sqrt((d * d) - 1.0d));
            double d3 = this.f5905b;
            double d4 = this.f5904a;
            this.f5910g = ((-d3) * d4) - (d4 * Math.sqrt((d3 * d3) - 1.0d));
        } else if (d >= 0.0d && d < 1.0d) {
            this.f5911h = this.f5904a * Math.sqrt(1.0d - (d * d));
        }
        this.f5906c = true;
    }

    /* renamed from: a */
    public float mo6249a() {
        return (float) this.f5912i;
    }

    /* renamed from: c */
    public boolean mo6250c(float f, float f2) {
        return ((double) Math.abs(f2)) < this.f5908e && ((double) Math.abs(f - mo6249a())) < this.f5907d;
    }

    /* renamed from: d */
    public C1197e mo6251d(float f) {
        if (f >= 0.0f) {
            this.f5905b = f;
            this.f5906c = false;
            return this;
        }
        throw new IllegalArgumentException("Damping ratio must be non-negative");
    }

    /* renamed from: e */
    public C1197e mo6252e(float f) {
        this.f5912i = f;
        return this;
    }

    /* renamed from: f */
    public C1197e mo6253f(float f) {
        if (f > 0.0f) {
            this.f5904a = Math.sqrt(f);
            this.f5906c = false;
            return this;
        }
        throw new IllegalArgumentException("Spring stiffness constant must be positive.");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public void mo6254g(double d) {
        double abs = Math.abs(d);
        this.f5907d = abs;
        this.f5908e = abs * 62.5d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public AbstractC1176b.C1191o mo6255h(double d, double d2, long j) {
        double cos;
        double d3;
        m6629b();
        double d4 = j / 1000.0d;
        double d5 = d - this.f5912i;
        double d6 = this.f5905b;
        if (d6 > 1.0d) {
            double d7 = this.f5910g;
            double d8 = this.f5909f;
            double d9 = d5 - (((d7 * d5) - d2) / (d7 - d8));
            double d10 = ((d5 * d7) - d2) / (d7 - d8);
            d3 = (Math.pow(2.718281828459045d, d7 * d4) * d9) + (Math.pow(2.718281828459045d, this.f5909f * d4) * d10);
            double d11 = this.f5910g;
            double pow = d9 * d11 * Math.pow(2.718281828459045d, d11 * d4);
            double d12 = this.f5909f;
            cos = pow + (d10 * d12 * Math.pow(2.718281828459045d, d12 * d4));
        } else if (d6 == 1.0d) {
            double d13 = this.f5904a;
            double d14 = d2 + (d13 * d5);
            double d15 = d5 + (d14 * d4);
            d3 = Math.pow(2.718281828459045d, (-d13) * d4) * d15;
            double pow2 = d15 * Math.pow(2.718281828459045d, (-this.f5904a) * d4);
            double d16 = this.f5904a;
            cos = (d14 * Math.pow(2.718281828459045d, (-d16) * d4)) + (pow2 * (-d16));
        } else {
            double d17 = 1.0d / this.f5911h;
            double d18 = this.f5904a;
            double d19 = d17 * ((d6 * d18 * d5) + d2);
            double pow3 = Math.pow(2.718281828459045d, (-d6) * d18 * d4) * ((Math.cos(this.f5911h * d4) * d5) + (Math.sin(this.f5911h * d4) * d19));
            double d20 = this.f5904a;
            double d21 = this.f5905b;
            double d22 = (-d20) * pow3 * d21;
            double pow4 = Math.pow(2.718281828459045d, (-d21) * d20 * d4);
            double d23 = this.f5911h;
            double sin = (-d23) * d5 * Math.sin(d23 * d4);
            double d24 = this.f5911h;
            cos = d22 + (pow4 * (sin + (d19 * d24 * Math.cos(d24 * d4))));
            d3 = pow3;
        }
        AbstractC1176b.C1191o c1191o = this.f5913j;
        c1191o.f5898a = (float) (d3 + this.f5912i);
        c1191o.f5899b = (float) cos;
        return c1191o;
    }
}
