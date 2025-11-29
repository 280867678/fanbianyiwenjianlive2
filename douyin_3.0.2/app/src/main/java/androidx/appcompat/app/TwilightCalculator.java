package androidx.appcompat.app;

/* renamed from: androidx.appcompat.app.j */
/* loaded from: classes.dex */
class TwilightCalculator {

    /* renamed from: a */
    public static final int f372a = 0;

    /* renamed from: b */
    public static final int f373b = 1;

    /* renamed from: f */
    private static TwilightCalculator f374f = null;

    /* renamed from: g */
    private static final float f375g = 0.017453292f;

    /* renamed from: h */
    private static final float f376h = 9.0E-4f;

    /* renamed from: i */
    private static final float f377i = -0.10471976f;

    /* renamed from: j */
    private static final float f378j = 0.0334196f;

    /* renamed from: k */
    private static final float f379k = 3.49066E-4f;

    /* renamed from: l */
    private static final float f380l = 5.236E-6f;

    /* renamed from: m */
    private static final float f381m = 0.4092797f;

    /* renamed from: n */
    private static final long f382n = 946728000000L;

    /* renamed from: c */
    public long f383c;

    /* renamed from: d */
    public long f384d;

    /* renamed from: e */
    public int f385e;

    TwilightCalculator() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static TwilightCalculator m38642a() {
        if (f374f == null) {
            f374f = new TwilightCalculator();
        }
        return f374f;
    }

    /* renamed from: a */
    public void m38641a(long j, double d, double d2) {
        float f;
        float f2;
        double d3;
        double d4 = (0.01720197f * (((float) (j - f382n)) / 8.64E7f)) + 6.24006f;
        double sin = (Math.sin(d4) * 0.03341960161924362d) + d4 + (Math.sin(2.0f * f2) * 3.4906598739326E-4d) + (Math.sin(f2 * 3.0f) * 5.236000106378924E-6d) + 1.796593063d + 3.141592653589793d;
        double round = ((float) Math.round((f - f376h) - d3)) + f376h + ((-d2) / 360.0d) + (Math.sin(d4) * 0.0053d) + (Math.sin(2.0d * sin) * (-0.0069d));
        double asin = Math.asin(Math.sin(sin) * Math.sin(0.4092797040939331d));
        double d5 = 0.01745329238474369d * d;
        double sin2 = (Math.sin(-0.10471975803375244d) - (Math.sin(d5) * Math.sin(asin))) / (Math.cos(d5) * Math.cos(asin));
        if (sin2 >= 1.0d) {
            this.f385e = 1;
            this.f383c = -1L;
            this.f384d = -1L;
        } else if (sin2 <= -1.0d) {
            this.f385e = 0;
            this.f383c = -1L;
            this.f384d = -1L;
        } else {
            double acos = (float) (Math.acos(sin2) / 6.283185307179586d);
            this.f383c = Math.round((round + acos) * 8.64E7d) + f382n;
            this.f384d = Math.round((round - acos) * 8.64E7d) + f382n;
            if (this.f384d >= j || this.f383c <= j) {
                this.f385e = 1;
            } else {
                this.f385e = 0;
            }
        }
    }
}
