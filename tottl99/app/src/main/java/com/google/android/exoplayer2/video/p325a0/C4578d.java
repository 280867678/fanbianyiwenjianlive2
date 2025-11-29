package com.google.android.exoplayer2.video.p325a0;

import p063c.p118i.p119a.p120a.p165p2.C2427f;

/* renamed from: com.google.android.exoplayer2.video.a0.d */
/* loaded from: classes.dex */
public final class C4578d {

    /* renamed from: a */
    public final C4579a f17646a;

    /* renamed from: b */
    public final C4579a f17647b;

    /* renamed from: c */
    public final int f17648c;

    /* renamed from: d */
    public final boolean f17649d;

    /* renamed from: com.google.android.exoplayer2.video.a0.d$a */
    /* loaded from: classes.dex */
    public static final class C4579a {

        /* renamed from: a */
        private final C4580b[] f17650a;

        public C4579a(C4580b... c4580bArr) {
            this.f17650a = c4580bArr;
        }

        /* renamed from: a */
        public C4580b mo15895a(int i) {
            return this.f17650a[i];
        }

        /* renamed from: b */
        public int mo15896b() {
            return this.f17650a.length;
        }
    }

    /* renamed from: com.google.android.exoplayer2.video.a0.d$b */
    /* loaded from: classes.dex */
    public static final class C4580b {

        /* renamed from: a */
        public final int f17651a;

        /* renamed from: b */
        public final int f17652b;

        /* renamed from: c */
        public final float[] f17653c;

        /* renamed from: d */
        public final float[] f17654d;

        public C4580b(int i, float[] fArr, float[] fArr2, int i2) {
            this.f17651a = i;
            C2427f.m11762a(((long) fArr.length) * 2 == ((long) fArr2.length) * 3);
            this.f17653c = fArr;
            this.f17654d = fArr2;
            this.f17652b = i2;
        }

        /* renamed from: a */
        public int mo15897a() {
            return this.f17653c.length / 3;
        }
    }

    public C4578d(C4579a c4579a, int i) {
        this(c4579a, c4579a, i);
    }

    public C4578d(C4579a c4579a, C4579a c4579a2, int i) {
        this.f17646a = c4579a;
        this.f17647b = c4579a2;
        this.f17648c = i;
        this.f17649d = c4579a == c4579a2;
    }

    /* renamed from: a */
    public static C4578d m19851a(float f, int i, int i2, float f2, float f3, int i3) {
        int i4;
        float f4;
        int i5;
        int i6;
        int i7;
        float[] fArr;
        int i8 = i;
        int i9 = i2;
        C2427f.m11762a(f > 0.0f);
        C2427f.m11762a(i8 >= 1);
        C2427f.m11762a(i9 >= 1);
        C2427f.m11762a(f2 > 0.0f && f2 <= 180.0f);
        C2427f.m11762a(f3 > 0.0f && f3 <= 360.0f);
        float radians = (float) Math.toRadians(f2);
        float radians2 = (float) Math.toRadians(f3);
        float f5 = radians / i8;
        float f6 = radians2 / i9;
        int i10 = i9 + 1;
        int i11 = ((i10 * 2) + 2) * i8;
        float[] fArr2 = new float[i11 * 3];
        float[] fArr3 = new float[i11 * 2];
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        while (i12 < i8) {
            float f7 = radians / 2.0f;
            float f8 = (i12 * f5) - f7;
            int i15 = i12 + 1;
            float f9 = (i15 * f5) - f7;
            int i16 = 0;
            while (i16 < i10) {
                float f10 = f8;
                int i17 = i15;
                int i18 = 0;
                while (i18 < 2) {
                    if (i18 == 0) {
                        f4 = f10;
                        i4 = i10;
                    } else {
                        i4 = i10;
                        f4 = f9;
                    }
                    float f11 = i16 * f6;
                    float f12 = f6;
                    int i19 = i13 + 1;
                    int i20 = i16;
                    double d = f;
                    float f13 = f5;
                    int i21 = i18;
                    double d2 = (f11 + 3.1415927f) - (radians2 / 2.0f);
                    double d3 = f4;
                    float[] fArr4 = fArr3;
                    float f14 = f9;
                    fArr2[i13] = -((float) (Math.sin(d2) * d * Math.cos(d3)));
                    int i22 = i19 + 1;
                    int i23 = i12;
                    fArr2[i19] = (float) (d * Math.sin(d3));
                    int i24 = i22 + 1;
                    fArr2[i22] = (float) (d * Math.cos(d2) * Math.cos(d3));
                    int i25 = i14 + 1;
                    fArr4[i14] = f11 / radians2;
                    int i26 = i25 + 1;
                    fArr4[i25] = ((i23 + i21) * f13) / radians;
                    if (i20 == 0 && i21 == 0) {
                        i5 = i2;
                        i6 = i20;
                        i7 = i21;
                    } else {
                        i5 = i2;
                        i6 = i20;
                        i7 = i21;
                        if (i6 != i5 || i7 != 1) {
                            fArr = fArr4;
                            i14 = i26;
                            i13 = i24;
                            i18 = i7 + 1;
                            i9 = i5;
                            i16 = i6;
                            fArr3 = fArr;
                            i12 = i23;
                            i10 = i4;
                            f6 = f12;
                            f5 = f13;
                            f9 = f14;
                        }
                    }
                    System.arraycopy(fArr2, i24 - 3, fArr2, i24, 3);
                    i24 += 3;
                    fArr = fArr4;
                    System.arraycopy(fArr, i26 - 2, fArr, i26, 2);
                    i26 += 2;
                    i14 = i26;
                    i13 = i24;
                    i18 = i7 + 1;
                    i9 = i5;
                    i16 = i6;
                    fArr3 = fArr;
                    i12 = i23;
                    i10 = i4;
                    f6 = f12;
                    f5 = f13;
                    f9 = f14;
                }
                float f15 = f5;
                int i27 = i16;
                int i28 = i9;
                int i29 = i27 + 1;
                f8 = f10;
                i15 = i17;
                i10 = i10;
                f6 = f6;
                f5 = f15;
                f9 = f9;
                i9 = i28;
                i16 = i29;
            }
            i8 = i;
            i12 = i15;
        }
        return new C4578d(new C4579a(new C4580b(0, fArr2, fArr3, 1)), i3);
    }

    /* renamed from: b */
    public static C4578d m19852b(int i) {
        return m19851a(50.0f, 36, 72, 180.0f, 360.0f, i);
    }
}
