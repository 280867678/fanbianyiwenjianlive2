package e.j.a.a.x0.p;

import e.j.a.a.w0.e;

/* compiled from: Projection.java */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    public final a f10968a;

    /* renamed from: b  reason: collision with root package name */
    public final a f10969b;

    /* renamed from: c  reason: collision with root package name */
    public final int f10970c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f10971d;

    /* compiled from: Projection.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final b[] f10972a;

        public a(b... bVarArr) {
            this.f10972a = bVarArr;
        }

        public int a() {
            return this.f10972a.length;
        }

        public b a(int i2) {
            return this.f10972a[i2];
        }
    }

    /* compiled from: Projection.java */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final int f10973a;

        /* renamed from: b  reason: collision with root package name */
        public final int f10974b;

        /* renamed from: c  reason: collision with root package name */
        public final float[] f10975c;

        /* renamed from: d  reason: collision with root package name */
        public final float[] f10976d;

        public b(int i2, float[] fArr, float[] fArr2, int i3) {
            this.f10973a = i2;
            e.a(((long) fArr.length) * 2 == ((long) fArr2.length) * 3);
            this.f10975c = fArr;
            this.f10976d = fArr2;
            this.f10974b = i3;
        }

        public int a() {
            return this.f10975c.length / 3;
        }
    }

    public d(a aVar, int i2) {
        this(aVar, aVar, i2);
    }

    public static d a(int i2) {
        return a(50.0f, 36, 72, 180.0f, 360.0f, i2);
    }

    public d(a aVar, a aVar2, int i2) {
        this.f10968a = aVar;
        this.f10969b = aVar2;
        this.f10970c = i2;
        this.f10971d = aVar == aVar2;
    }

    public static d a(float f2, int i2, int i3, float f3, float f4, int i4) {
        int i5;
        float f5 = f2;
        int i6 = i2;
        int i7 = i3;
        e.a(f5 > 0.0f);
        e.a(i6 >= 1);
        e.a(i7 >= 1);
        e.a(f3 > 0.0f && f3 <= 180.0f);
        e.a(f4 > 0.0f && f4 <= 360.0f);
        float radians = (float) Math.toRadians(f3);
        float radians2 = (float) Math.toRadians(f4);
        float f6 = radians / i6;
        float f7 = radians2 / i7;
        int i8 = i7 + 1;
        int i9 = ((i8 * 2) + 2) * i6;
        float[] fArr = new float[i9 * 3];
        float[] fArr2 = new float[i9 * 2];
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (i10 < i6) {
            float f8 = radians / 2.0f;
            float f9 = (i10 * f6) - f8;
            int i13 = i10 + 1;
            float f10 = (i13 * f6) - f8;
            int i14 = 0;
            while (i14 < i8) {
                int i15 = i12;
                int i16 = 2;
                int i17 = i11;
                int i18 = 0;
                while (i18 < i16) {
                    if (i18 == 0) {
                        f10 = f9;
                    }
                    float f11 = i14 * f7;
                    int i19 = i17 + 1;
                    double d2 = f5;
                    double d3 = (f11 + 3.1415927f) - (radians2 / 2.0f);
                    double sin = Math.sin(d3);
                    Double.isNaN(d2);
                    double d4 = f10;
                    fArr[i17] = -((float) (sin * d2 * Math.cos(d4)));
                    int i20 = i19 + 1;
                    double sin2 = Math.sin(d4);
                    Double.isNaN(d2);
                    fArr[i19] = (float) (d2 * sin2);
                    i17 = i20 + 1;
                    double cos = Math.cos(d3);
                    Double.isNaN(d2);
                    fArr[i20] = (float) (d2 * cos * Math.cos(d4));
                    int i21 = i15 + 1;
                    fArr2[i15] = f11 / radians2;
                    i15 = i21 + 1;
                    fArr2[i21] = ((i10 + i18) * f6) / radians;
                    if (i14 == 0 && i18 == 0) {
                        i7 = i3;
                        i5 = i18;
                        i14 = i14;
                    } else {
                        i7 = i3;
                        i14 = i14;
                        i5 = i18;
                        if (!(i14 == i7 && i5 == 1)) {
                            i18 = i5 + 1;
                            f9 = f9;
                            i10 = i10;
                            f7 = f7;
                            i13 = i13;
                            i8 = i8;
                            radians = radians;
                            i16 = 2;
                            f5 = f2;
                        }
                    }
                    System.arraycopy(fArr, i17 - 3, fArr, i17, 3);
                    i17 += 3;
                    System.arraycopy(fArr2, i15 - 2, fArr2, i15, 2);
                    i15 += 2;
                    i18 = i5 + 1;
                    f9 = f9;
                    i10 = i10;
                    f7 = f7;
                    i13 = i13;
                    i8 = i8;
                    radians = radians;
                    i16 = 2;
                    f5 = f2;
                }
                i14++;
                i11 = i17;
                i12 = i15;
                f7 = f7;
                i13 = i13;
                f5 = f2;
            }
            f5 = f2;
            i6 = i2;
            i11 = i11;
            i12 = i12;
            i10 = i13;
        }
        return new d(new a(new b(0, fArr, fArr2, 1)), i4);
    }
}
