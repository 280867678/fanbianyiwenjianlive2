package androidx.appcompat.app;

/* renamed from: androidx.appcompat.app.k */
/* loaded from: classes.dex */
class TwilightCalculator {

    /* renamed from: a */
    public static final int f373a = 0;

    /* renamed from: b */
    public static final int f374b = 1;

    /* renamed from: f */
    private static TwilightCalculator f375f = null;

    /* renamed from: g */
    private static final float f376g = 0.017453292f;

    /* renamed from: h */
    private static final float f377h = 9.0E-4f;

    /* renamed from: i */
    private static final float f378i = -0.10471976f;

    /* renamed from: j */
    private static final float f379j = 0.0334196f;

    /* renamed from: k */
    private static final float f380k = 3.49066E-4f;

    /* renamed from: l */
    private static final float f381l = 5.236E-6f;

    /* renamed from: m */
    private static final float f382m = 0.4092797f;

    /* renamed from: n */
    private static final long f383n = 946728000000L;

    /* renamed from: c */
    public long f384c;

    /* renamed from: d */
    public long f385d;

    /* renamed from: e */
    public int f386e;

    TwilightCalculator() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static TwilightCalculator m43566a() {
        if (f375f == null) {
            f375f = new TwilightCalculator();
        }
        return f375f;
    }

    /* renamed from: a */
    public void m43565a(long j, double d, double d2) {
        float f;
        float f2;
        double d3;
        double d4 = (0.01720197f * (((float) (j - f383n)) / 8.64E7f)) + 6.24006f;
        double sin = (Math.sin(d4) * 0.03341960161924362d) + d4 + (Math.sin(2.0f * f2) * 3.4906598739326E-4d) + (Math.sin(f2 * 3.0f) * 5.236000106378924E-6d) + 1.796593063d + 3.141592653589793d;
        double round = ((float) Math.round((f - f377h) - d3)) + f377h + ((-d2) / 360.0d) + (Math.sin(d4) * 0.0053d) + (Math.sin(2.0d * sin) * (-0.0069d));
        double asin = Math.asin(Math.sin(sin) * Math.sin(0.4092797040939331d));
        double d5 = 0.01745329238474369d * d;
        double sin2 = (Math.sin(-0.10471975803375244d) - (Math.sin(d5) * Math.sin(asin))) / (Math.cos(d5) * Math.cos(asin));
        if (sin2 >= 1.0d) {
            this.f386e = 1;
            this.f384c = -1L;
            this.f385d = -1L;
        } else if (sin2 <= -1.0d) {
            this.f386e = 0;
            this.f384c = -1L;
            this.f385d = -1L;
        } else {
            double acos = (float) (Math.acos(sin2) / 6.283185307179586d);
            this.f384c = Math.round((round + acos) * 8.64E7d) + f383n;
            this.f385d = Math.round((round - acos) * 8.64E7d) + f383n;
            if (this.f385d >= j || this.f384c <= j) {
                this.f386e = 1;
            } else {
                this.f386e = 0;
            }
        }
    }
}
