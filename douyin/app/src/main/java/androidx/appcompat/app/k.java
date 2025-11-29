package androidx.appcompat.app;

/* compiled from: TwilightCalculator.java */
/* loaded from: classes.dex */
class k {

    /* renamed from: d  reason: collision with root package name */
    private static k f102d = null;
    public static final int e = 0;
    public static final int f = 1;
    private static final float g = 0.017453292f;
    private static final float h = 9.0E-4f;
    private static final float i = -0.10471976f;
    private static final float j = 0.0334196f;
    private static final float k = 3.49066E-4f;
    private static final float l = 5.236E-6f;
    private static final float m = 0.4092797f;
    private static final long n = 946728000000L;

    /* renamed from: a  reason: collision with root package name */
    public long f103a;

    /* renamed from: b  reason: collision with root package name */
    public long f104b;

    /* renamed from: c  reason: collision with root package name */
    public int f105c;

    k() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static k a() {
        if (f102d == null) {
            f102d = new k();
        }
        return f102d;
    }

    public void a(long j2, double d2, double d3) {
        float f2;
        float f3;
        double d4;
        double d5 = (0.01720197f * (((float) (j2 - n)) / 8.64E7f)) + 6.24006f;
        double sin = (Math.sin(d5) * 0.03341960161924362d) + d5 + (Math.sin(2.0f * f3) * 3.4906598739326E-4d) + (Math.sin(f3 * 3.0f) * 5.236000106378924E-6d) + 1.796593063d + 3.141592653589793d;
        double round = ((float) Math.round((f2 - h) - d4)) + h + ((-d3) / 360.0d) + (Math.sin(d5) * 0.0053d) + (Math.sin(2.0d * sin) * (-0.0069d));
        double asin = Math.asin(Math.sin(sin) * Math.sin(0.4092797040939331d));
        double d6 = 0.01745329238474369d * d2;
        double sin2 = (Math.sin(-0.10471975803375244d) - (Math.sin(d6) * Math.sin(asin))) / (Math.cos(d6) * Math.cos(asin));
        if (sin2 >= 1.0d) {
            this.f105c = 1;
            this.f103a = -1L;
            this.f104b = -1L;
        } else if (sin2 <= -1.0d) {
            this.f105c = 0;
            this.f103a = -1L;
            this.f104b = -1L;
        } else {
            double acos = (float) (Math.acos(sin2) / 6.283185307179586d);
            this.f103a = Math.round((round + acos) * 8.64E7d) + n;
            this.f104b = Math.round((round - acos) * 8.64E7d) + n;
            if (this.f104b >= j2 || this.f103a <= j2) {
                this.f105c = 1;
            } else {
                this.f105c = 0;
            }
        }
    }
}
