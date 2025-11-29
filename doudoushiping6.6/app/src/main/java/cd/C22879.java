package cd;

/* renamed from: cd.̗̗̙̗̖̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
class C22879 {
    public static final int DAY = 0;

    /* renamed from: ̗̙̖̖̖̖̙  reason: not valid java name and contains not printable characters */
    public static final int f69477 = 1;

    /* renamed from: ̗̙̖̖̖̙̙  reason: not valid java name and contains not printable characters */
    private static final float f69478 = -0.10471976f;

    /* renamed from: ̗̙̖̖̙̖̗  reason: not valid java name and contains not printable characters */
    private static C22879 f69479 = null;

    /* renamed from: ̗̙̖̙̙̖̖  reason: not valid java name and contains not printable characters */
    private static final float f69480 = 5.236E-6f;

    /* renamed from: ̗̙̖̙̙̙̙  reason: not valid java name and contains not printable characters */
    private static final long f69481 = 946728000000L;

    /* renamed from: ̗̙̙̖̖̗̙  reason: not valid java name and contains not printable characters */
    private static final float f69482 = 0.0334196f;

    /* renamed from: ̙̗̗̗̖̖  reason: not valid java name and contains not printable characters */
    private static final float f69483 = 3.49066E-4f;

    /* renamed from: ̙̗̗̗̖̗  reason: not valid java name and contains not printable characters */
    private static final float f69484 = 9.0E-4f;

    /* renamed from: ̙̗̗̗̖̙  reason: not valid java name and contains not printable characters */
    private static final float f69485 = 0.017453292f;

    /* renamed from: ̙̗̗̗̙̙  reason: not valid java name and contains not printable characters */
    private static final float f69486 = 0.4092797f;
    public int state;

    /* renamed from: ̙̗̗̗̗̗  reason: not valid java name and contains not printable characters */
    public long f69487;

    /* renamed from: ̙̗̗̗̗̙  reason: not valid java name and contains not printable characters */
    public long f69488;

    C22879() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: ̖̗̙̙̗  reason: not valid java name and contains not printable characters */
    public static C22879 m73343() {
        if (f69479 == null) {
            f69479 = new C22879();
        }
        return f69479;
    }

    /* renamed from: ̗ */
    public void m68840(long j, double d, double d2) {
        float f;
        float f2 = ((float) (j - f69481)) / 8.64E7f;
        double d3 = (0.01720197f * f2) + 6.24006f;
        Double.isNaN(d3);
        double sin = (Math.sin(d3) * 0.03341960161924362d) + d3 + (Math.sin(2.0f * f) * 3.4906598739326E-4d) + (Math.sin(f * 3.0f) * 5.236000106378924E-6d) + 1.796593063d + 3.141592653589793d;
        double d4 = (-d2) / 360.0d;
        double d5 = f2 - f69484;
        Double.isNaN(d5);
        double round = ((float) Math.round(d5 - d4)) + f69484;
        Double.isNaN(round);
        double sin2 = round + d4 + (Math.sin(d3) * 0.0053d) + (Math.sin(2.0d * sin) * (-0.0069d));
        double asin = Math.asin(Math.sin(sin) * Math.sin(0.4092797040939331d));
        double d6 = 0.01745329238474369d * d;
        double sin3 = (Math.sin(-0.10471975803375244d) - (Math.sin(d6) * Math.sin(asin))) / (Math.cos(d6) * Math.cos(asin));
        if (sin3 >= 1.0d) {
            this.state = 1;
            this.f69488 = -1L;
            this.f69487 = -1L;
        } else if (sin3 <= -1.0d) {
            this.state = 0;
            this.f69488 = -1L;
            this.f69487 = -1L;
        } else {
            double acos = (float) (Math.acos(sin3) / 6.283185307179586d);
            Double.isNaN(acos);
            this.f69488 = Math.round((sin2 + acos) * 8.64E7d) + f69481;
            Double.isNaN(acos);
            this.f69487 = Math.round((sin2 - acos) * 8.64E7d) + f69481;
            if (this.f69487 >= j || this.f69488 <= j) {
                this.state = 1;
            } else {
                this.state = 0;
            }
        }
    }
}
