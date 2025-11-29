package com.p440wj.rebound;

/* renamed from: com.wj.rebound.d */
/* loaded from: classes5.dex */
public class C16631d {

    /* renamed from: a */
    static final /* synthetic */ boolean f52283a = !C16631d.class.desiredAssertionStatus();

    /* renamed from: b */
    private final double f52284b;

    /* renamed from: c */
    private final double f52285c;

    /* renamed from: d */
    private final double f52286d;

    /* renamed from: e */
    private final double f52287e;

    /* renamed from: a */
    private double m22141a(double d, double d2, double d3) {
        return (d - d2) / (d3 - d2);
    }

    /* renamed from: b */
    private double m22138b(double d, double d2, double d3) {
        return d2 + (d * (d3 - d2));
    }

    /* renamed from: c */
    private double m22135c(double d, double d2, double d3) {
        return (d3 * d) + ((1.0d - d) * d2);
    }

    public C16631d(double d, double d2) {
        this.f52286d = d;
        this.f52287e = d2;
        double b = m22138b(m22141a(d2 / 1.7d, 0.0d, 20.0d), 0.0d, 0.8d);
        this.f52284b = m22138b(m22141a(d / 1.7d, 0.0d, 20.0d), 0.5d, 200.0d);
        this.f52285c = m22132d(b, m22133d(this.f52284b), 0.01d);
    }

    /* renamed from: a */
    public double m22143a() {
        return this.f52286d;
    }

    /* renamed from: b */
    public double m22140b() {
        return this.f52287e;
    }

    /* renamed from: c */
    public double m22137c() {
        return this.f52284b;
    }

    /* renamed from: d */
    public double m22134d() {
        return this.f52285c;
    }

    /* renamed from: d */
    private double m22132d(double d, double d2, double d3) {
        return m22135c((2.0d * d) - (d * d), d2, d3);
    }

    /* renamed from: a */
    private double m22142a(double d) {
        return ((Math.pow(d, 3.0d) * 7.0E-4d) - (Math.pow(d, 2.0d) * 0.031d)) + (d * 0.64d) + 1.28d;
    }

    /* renamed from: b */
    private double m22139b(double d) {
        return ((Math.pow(d, 3.0d) * 4.4E-5d) - (Math.pow(d, 2.0d) * 0.006d)) + (d * 0.36d) + 2.0d;
    }

    /* renamed from: c */
    private double m22136c(double d) {
        return ((Math.pow(d, 3.0d) * 4.5E-7d) - (Math.pow(d, 2.0d) * 3.32E-4d)) + (d * 0.1078d) + 5.84d;
    }

    /* renamed from: d */
    private double m22133d(double d) {
        if (d <= 18.0d) {
            return m22142a(d);
        }
        if (d > 18.0d && d <= 44.0d) {
            return m22139b(d);
        }
        if (d > 44.0d) {
            return m22136c(d);
        }
        if (f52283a) {
            return 0.0d;
        }
        throw new AssertionError();
    }
}
