package p067e.p170j.p171a.p172a.p220x0.p221p;

import p067e.p170j.p171a.p172a.p219w0.Assertions;

/* renamed from: e.j.a.a.x0.p.d */
/* loaded from: classes.dex */
public final class Projection {

    /* renamed from: a */
    public final C4665a f16586a;

    /* renamed from: b */
    public final C4665a f16587b;

    /* renamed from: c */
    public final int f16588c;

    /* renamed from: d */
    public final boolean f16589d;

    /* compiled from: Projection.java */
    /* renamed from: e.j.a.a.x0.p.d$a */
    /* loaded from: classes.dex */
    public static final class C4665a {

        /* renamed from: a */
        public final C4666b[] f16590a;

        public C4665a(C4666b... bVarArr) {
            this.f16590a = bVarArr;
        }

        /* renamed from: a */
        public int m5964a() {
            return this.f16590a.length;
        }

        /* renamed from: a */
        public C4666b m5963a(int i) {
            return this.f16590a[i];
        }
    }

    /* compiled from: Projection.java */
    /* renamed from: e.j.a.a.x0.p.d$b */
    /* loaded from: classes.dex */
    public static final class C4666b {

        /* renamed from: a */
        public final int f16591a;

        /* renamed from: b */
        public final int f16592b;

        /* renamed from: c */
        public final float[] f16593c;

        /* renamed from: d */
        public final float[] f16594d;

        public C4666b(int i, float[] fArr, float[] fArr2, int i2) {
            this.f16591a = i;
            Assertions.m6343a(((long) fArr.length) * 2 == ((long) fArr2.length) * 3);
            this.f16593c = fArr;
            this.f16594d = fArr2;
            this.f16592b = i2;
        }

        /* renamed from: a */
        public int m5962a() {
            return this.f16593c.length / 3;
        }
    }

    public Projection(C4665a aVar, int i) {
        this(aVar, aVar, i);
    }

    /* renamed from: a */
    public static Projection m5965a(int i) {
        return m5966a(50.0f, 36, 72, 180.0f, 360.0f, i);
    }

    public Projection(C4665a aVar, C4665a aVar2, int i) {
        this.f16586a = aVar;
        this.f16587b = aVar2;
        this.f16588c = i;
        this.f16589d = aVar == aVar2;
    }

    /* renamed from: a */
    public static Projection m5966a(float f, int i, int i2, float f2, float f3, int i3) {
        int i4;
        float f4 = f;
        int i5 = i;
        int i6 = i2;
        Assertions.m6343a(f4 > 0.0f);
        Assertions.m6343a(i5 >= 1);
        Assertions.m6343a(i6 >= 1);
        Assertions.m6343a(f2 > 0.0f && f2 <= 180.0f);
        Assertions.m6343a(f3 > 0.0f && f3 <= 360.0f);
        float radians = (float) Math.toRadians(f2);
        float radians2 = (float) Math.toRadians(f3);
        float f5 = radians / i5;
        float f6 = radians2 / i6;
        int i7 = i6 + 1;
        int i8 = ((i7 * 2) + 2) * i5;
        float[] fArr = new float[i8 * 3];
        float[] fArr2 = new float[i8 * 2];
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        while (i9 < i5) {
            float f7 = radians / 2.0f;
            float f8 = (i9 * f5) - f7;
            int i12 = i9 + 1;
            float f9 = (i12 * f5) - f7;
            int i13 = 0;
            while (i13 < i7) {
                int i14 = i11;
                int i15 = 2;
                int i16 = i10;
                int i17 = 0;
                while (i17 < i15) {
                    if (i17 == 0) {
                        f9 = f8;
                    }
                    float f10 = i13 * f6;
                    int i18 = i16 + 1;
                    double d = f4;
                    double d2 = (f10 + 3.1415927f) - (radians2 / 2.0f);
                    double sin = Math.sin(d2);
                    Double.isNaN(d);
                    double d3 = f9;
                    fArr[i16] = -((float) (sin * d * Math.cos(d3)));
                    int i19 = i18 + 1;
                    double sin2 = Math.sin(d3);
                    Double.isNaN(d);
                    fArr[i18] = (float) (d * sin2);
                    i16 = i19 + 1;
                    double cos = Math.cos(d2);
                    Double.isNaN(d);
                    fArr[i19] = (float) (d * cos * Math.cos(d3));
                    int i20 = i14 + 1;
                    fArr2[i14] = f10 / radians2;
                    i14 = i20 + 1;
                    fArr2[i20] = ((i9 + i17) * f5) / radians;
                    if (i13 == 0 && i17 == 0) {
                        i6 = i2;
                        i4 = i17;
                        i13 = i13;
                    } else {
                        i6 = i2;
                        i13 = i13;
                        i4 = i17;
                        if (!(i13 == i6 && i4 == 1)) {
                            i17 = i4 + 1;
                            f8 = f8;
                            i9 = i9;
                            f6 = f6;
                            i12 = i12;
                            i7 = i7;
                            radians = radians;
                            i15 = 2;
                            f4 = f;
                        }
                    }
                    System.arraycopy(fArr, i16 - 3, fArr, i16, 3);
                    i16 += 3;
                    System.arraycopy(fArr2, i14 - 2, fArr2, i14, 2);
                    i14 += 2;
                    i17 = i4 + 1;
                    f8 = f8;
                    i9 = i9;
                    f6 = f6;
                    i12 = i12;
                    i7 = i7;
                    radians = radians;
                    i15 = 2;
                    f4 = f;
                }
                i13++;
                i10 = i16;
                i11 = i14;
                f6 = f6;
                i12 = i12;
                f4 = f;
            }
            f4 = f;
            i5 = i;
            i10 = i10;
            i11 = i11;
            i9 = i12;
        }
        return new Projection(new C4665a(new C4666b(0, fArr, fArr2, 1)), i3);
    }
}
