package d.k.a.d.a.g;

/* compiled from: ExponentialGeometricAverage.java */
/* loaded from: classes.dex */
class b {

    /* renamed from: a  reason: collision with root package name */
    private final double f9865a;

    /* renamed from: b  reason: collision with root package name */
    private final int f9866b;

    /* renamed from: c  reason: collision with root package name */
    private double f9867c = -1.0d;

    /* renamed from: d  reason: collision with root package name */
    private int f9868d;

    public b(double d2) {
        this.f9865a = d2;
        this.f9866b = d2 == 0.0d ? Integer.MAX_VALUE : (int) Math.ceil(1.0d / d2);
    }

    public void a(double d2) {
        double d3 = 1.0d - this.f9865a;
        int i2 = this.f9868d;
        if (i2 > this.f9866b) {
            this.f9867c = Math.exp((d3 * Math.log(this.f9867c)) + (this.f9865a * Math.log(d2)));
        } else if (i2 > 0) {
            double d4 = i2;
            Double.isNaN(d4);
            double d5 = i2;
            Double.isNaN(d5);
            double d6 = (d3 * d4) / (d5 + 1.0d);
            this.f9867c = Math.exp((d6 * Math.log(this.f9867c)) + ((1.0d - d6) * Math.log(d2)));
        } else {
            this.f9867c = d2;
        }
        this.f9868d++;
    }

    public double a() {
        return this.f9867c;
    }
}
