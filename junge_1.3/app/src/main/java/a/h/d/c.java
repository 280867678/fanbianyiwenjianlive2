package a.h.d;

import a.h.b.g;
import android.graphics.Path;
import android.util.Log;

/* loaded from: classes.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    public char f795a;

    /* renamed from: b  reason: collision with root package name */
    public float[] f796b;

    public c(char c2, float[] fArr) {
        this.f795a = c2;
        this.f796b = fArr;
    }

    public c(c cVar) {
        this.f795a = cVar.f795a;
        float[] fArr = cVar.f796b;
        this.f796b = g.j(fArr, 0, fArr.length);
    }

    public static void a(Path path, float f2, float f3, float f4, float f5, float f6, float f7, float f8, boolean z, boolean z2) {
        double d2;
        double d3;
        double radians = Math.toRadians(f8);
        double cos = Math.cos(radians);
        double sin = Math.sin(radians);
        double d4 = f2;
        Double.isNaN(d4);
        double d5 = f3;
        Double.isNaN(d5);
        double d6 = (d5 * sin) + (d4 * cos);
        double d7 = d4;
        double d8 = f6;
        Double.isNaN(d8);
        double d9 = d6 / d8;
        double d10 = -f2;
        Double.isNaN(d10);
        Double.isNaN(d5);
        double d11 = (d5 * cos) + (d10 * sin);
        double d12 = f7;
        Double.isNaN(d12);
        double d13 = d11 / d12;
        double d14 = d5;
        double d15 = f4;
        Double.isNaN(d15);
        double d16 = f5;
        Double.isNaN(d16);
        Double.isNaN(d8);
        double d17 = ((d16 * sin) + (d15 * cos)) / d8;
        double d18 = -f4;
        Double.isNaN(d18);
        Double.isNaN(d16);
        Double.isNaN(d12);
        double d19 = ((d16 * cos) + (d18 * sin)) / d12;
        double d20 = d9 - d17;
        double d21 = d13 - d19;
        double d22 = (d9 + d17) / 2.0d;
        double d23 = (d13 + d19) / 2.0d;
        double d24 = (d21 * d21) + (d20 * d20);
        if (d24 == 0.0d) {
            Log.w("PathParser", " Points are coincident");
            return;
        }
        double d25 = (1.0d / d24) - 0.25d;
        if (d25 < 0.0d) {
            Log.w("PathParser", "Points are too far apart " + d24);
            float sqrt = (float) (Math.sqrt(d24) / 1.99999d);
            a(path, f2, f3, f4, f5, f6 * sqrt, f7 * sqrt, f8, z, z2);
            return;
        }
        double sqrt2 = Math.sqrt(d25);
        double d26 = d20 * sqrt2;
        double d27 = sqrt2 * d21;
        if (z == z2) {
            d3 = d22 - d27;
            d2 = d23 + d26;
        } else {
            d3 = d22 + d27;
            d2 = d23 - d26;
        }
        double atan2 = Math.atan2(d13 - d2, d9 - d3);
        double atan22 = Math.atan2(d19 - d2, d17 - d3) - atan2;
        int i = 0;
        if (z2 != (atan22 >= 0.0d)) {
            atan22 = atan22 > 0.0d ? atan22 - 6.283185307179586d : atan22 + 6.283185307179586d;
        }
        Double.isNaN(d8);
        double d28 = d3 * d8;
        Double.isNaN(d12);
        double d29 = d2 * d12;
        double d30 = (d28 * cos) - (d29 * sin);
        double d31 = (d29 * cos) + (d28 * sin);
        int ceil = (int) Math.ceil(Math.abs((atan22 * 4.0d) / 3.141592653589793d));
        double cos2 = Math.cos(radians);
        double sin2 = Math.sin(radians);
        double cos3 = Math.cos(atan2);
        double sin3 = Math.sin(atan2);
        Double.isNaN(d8);
        double d32 = -d8;
        double d33 = d32 * cos2;
        Double.isNaN(d12);
        double d34 = d12 * sin2;
        double d35 = (d33 * sin3) - (d34 * cos3);
        double d36 = d32 * sin2;
        Double.isNaN(d12);
        double d37 = d12 * cos2;
        double d38 = (cos3 * d37) + (sin3 * d36);
        double d39 = ceil;
        Double.isNaN(d39);
        Double.isNaN(d39);
        double d40 = atan22 / d39;
        double d41 = atan2;
        while (i < ceil) {
            double d42 = d41 + d40;
            double sin4 = Math.sin(d42);
            double cos4 = Math.cos(d42);
            Double.isNaN(d8);
            double d43 = (((d8 * cos2) * cos4) + d30) - (d34 * sin4);
            Double.isNaN(d8);
            double d44 = (d37 * sin4) + (d8 * sin2 * cos4) + d31;
            double d45 = (d33 * sin4) - (d34 * cos4);
            double d46 = (cos4 * d37) + (sin4 * d36);
            double d47 = d42 - d41;
            double tan = Math.tan(d47 / 2.0d);
            double sqrt3 = ((Math.sqrt(((tan * 3.0d) * tan) + 4.0d) - 1.0d) * Math.sin(d47)) / 3.0d;
            path.rLineTo(0.0f, 0.0f);
            path.cubicTo((float) ((d35 * sqrt3) + d7), (float) ((d38 * sqrt3) + d14), (float) (d43 - (sqrt3 * d45)), (float) (d44 - (sqrt3 * d46)), (float) d43, (float) d44);
            i++;
            d37 = d37;
            d36 = d36;
            ceil = ceil;
            cos2 = cos2;
            d41 = d42;
            d8 = d8;
            d38 = d46;
            d35 = d45;
            d7 = d43;
            d14 = d44;
            d40 = d40;
            d30 = d30;
        }
    }

    public static void b(c[] cVarArr, Path path) {
        int i;
        int i2;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11;
        float f12;
        float f13;
        c[] cVarArr2 = cVarArr;
        float[] fArr = new float[6];
        char c2 = 'm';
        char c3 = 0;
        char c4 = 'm';
        int i3 = 0;
        while (i3 < cVarArr2.length) {
            char c5 = cVarArr2[i3].f795a;
            float[] fArr2 = cVarArr2[i3].f796b;
            float f14 = fArr[c3];
            float f15 = fArr[1];
            float f16 = fArr[2];
            float f17 = fArr[3];
            float f18 = fArr[4];
            float f19 = fArr[5];
            switch (c5) {
                case 'A':
                case 'a':
                    i = 7;
                    break;
                case 'C':
                case 'c':
                    i = 6;
                    break;
                case 'H':
                case 'V':
                case 'h':
                case 'v':
                    i = 1;
                    break;
                case 'Q':
                case 'S':
                case 'q':
                case 's':
                    i = 4;
                    break;
                case 'Z':
                case 'z':
                    path.close();
                    path.moveTo(f18, f19);
                    f14 = f18;
                    f16 = f14;
                    f15 = f19;
                    f17 = f15;
                default:
                    i = 2;
                    break;
            }
            float f20 = f18;
            float f21 = f19;
            int i4 = 0;
            while (i4 < fArr2.length) {
                if (c5 != 'A') {
                    if (c5 != 'C') {
                        if (c5 == 'H') {
                            i2 = i4;
                            fArr2 = fArr2;
                            c4 = c5;
                            i3 = i3;
                            int i5 = i2 + 0;
                            path.lineTo(fArr2[i5], f15);
                            f14 = fArr2[i5];
                        } else if (c5 == 'Q') {
                            i2 = i4;
                            fArr2 = fArr2;
                            c4 = c5;
                            i3 = i3;
                            int i6 = i2 + 0;
                            int i7 = i2 + 1;
                            int i8 = i2 + 2;
                            int i9 = i2 + 3;
                            path.quadTo(fArr2[i6], fArr2[i7], fArr2[i8], fArr2[i9]);
                            f16 = fArr2[i6];
                            f17 = fArr2[i7];
                            f14 = fArr2[i8];
                            f15 = fArr2[i9];
                        } else if (c5 == 'V') {
                            i2 = i4;
                            fArr2 = fArr2;
                            c4 = c5;
                            i3 = i3;
                            int i10 = i2 + 0;
                            path.lineTo(f14, fArr2[i10]);
                            f15 = fArr2[i10];
                        } else if (c5 != 'a') {
                            if (c5 != 'c') {
                                if (c5 == 'h') {
                                    i2 = i4;
                                    int i11 = i2 + 0;
                                    path.rLineTo(fArr2[i11], 0.0f);
                                    f14 += fArr2[i11];
                                } else if (c5 != 'q') {
                                    if (c5 == 'v') {
                                        i2 = i4;
                                        f4 = f15;
                                        int i12 = i2 + 0;
                                        path.rLineTo(0.0f, fArr2[i12]);
                                        f5 = fArr2[i12];
                                    } else if (c5 == 'L') {
                                        i2 = i4;
                                        int i13 = i2 + 0;
                                        int i14 = i2 + 1;
                                        path.lineTo(fArr2[i13], fArr2[i14]);
                                        f14 = fArr2[i13];
                                        f15 = fArr2[i14];
                                    } else if (c5 == 'M') {
                                        i2 = i4;
                                        int i15 = i2 + 0;
                                        float f22 = fArr2[i15];
                                        int i16 = i2 + 1;
                                        float f23 = fArr2[i16];
                                        if (i2 > 0) {
                                            path.lineTo(fArr2[i15], fArr2[i16]);
                                            f14 = f22;
                                            f15 = f23;
                                        } else {
                                            path.moveTo(fArr2[i15], fArr2[i16]);
                                            f20 = f22;
                                            f21 = f23;
                                            f14 = f20;
                                            f15 = f21;
                                        }
                                    } else if (c5 == 'S') {
                                        i2 = i4;
                                        if (c4 == 'c' || c4 == 's' || c4 == 'C' || c4 == 'S') {
                                            f7 = (f14 * 2.0f) - f16;
                                            f6 = (f15 * 2.0f) - f17;
                                        } else {
                                            f7 = f14;
                                            f6 = f15;
                                        }
                                        int i17 = i2 + 0;
                                        int i18 = i2 + 1;
                                        int i19 = i2 + 2;
                                        int i20 = i2 + 3;
                                        path.cubicTo(f7, f6, fArr2[i17], fArr2[i18], fArr2[i19], fArr2[i20]);
                                        f16 = fArr2[i17];
                                        f17 = fArr2[i18];
                                        f14 = fArr2[i19];
                                        f15 = fArr2[i20];
                                    } else if (c5 == 'T') {
                                        i2 = i4;
                                        if (c4 == 'q' || c4 == 't' || c4 == 'Q' || c4 == 'T') {
                                            f8 = (f14 * 2.0f) - f16;
                                            f9 = (f15 * 2.0f) - f17;
                                        } else {
                                            f8 = f14;
                                            f9 = f15;
                                        }
                                        int i21 = i2 + 0;
                                        int i22 = i2 + 1;
                                        path.quadTo(f8, f9, fArr2[i21], fArr2[i22]);
                                        f14 = fArr2[i21];
                                        f15 = fArr2[i22];
                                        f17 = f9;
                                        f16 = f8;
                                        fArr2 = fArr2;
                                        c4 = c5;
                                        i3 = i3;
                                    } else if (c5 == 'l') {
                                        i2 = i4;
                                        f4 = f15;
                                        int i23 = i2 + 0;
                                        int i24 = i2 + 1;
                                        path.rLineTo(fArr2[i23], fArr2[i24]);
                                        f14 += fArr2[i23];
                                        f5 = fArr2[i24];
                                    } else if (c5 == c2) {
                                        i2 = i4;
                                        int i25 = i2 + 0;
                                        f14 += fArr2[i25];
                                        int i26 = i2 + 1;
                                        f15 += fArr2[i26];
                                        if (i2 > 0) {
                                            path.rLineTo(fArr2[i25], fArr2[i26]);
                                        } else {
                                            path.rMoveTo(fArr2[i25], fArr2[i26]);
                                            f21 = f15;
                                            f20 = f14;
                                            f14 = f20;
                                            f15 = f21;
                                        }
                                    } else if (c5 != 's') {
                                        if (c5 == 't') {
                                            if (c4 == 'q' || c4 == 't' || c4 == 'Q' || c4 == 'T') {
                                                f12 = f14 - f16;
                                                f13 = f15 - f17;
                                            } else {
                                                f13 = 0.0f;
                                                f12 = 0.0f;
                                            }
                                            int i27 = i4 + 0;
                                            int i28 = i4 + 1;
                                            path.rQuadTo(f12, f13, fArr2[i27], fArr2[i28]);
                                            f16 = f12 + f14;
                                            f17 = f13 + f15;
                                            f14 += fArr2[i27];
                                            f15 += fArr2[i28];
                                        }
                                        i2 = i4;
                                    } else {
                                        if (c4 == 'c' || c4 == 's' || c4 == 'C' || c4 == 'S') {
                                            f11 = f14 - f16;
                                            f10 = f15 - f17;
                                        } else {
                                            f11 = 0.0f;
                                            f10 = 0.0f;
                                        }
                                        int i29 = i4 + 0;
                                        int i30 = i4 + 1;
                                        int i31 = i4 + 2;
                                        int i32 = i4 + 3;
                                        i2 = i4;
                                        f2 = f15;
                                        path.rCubicTo(f11, f10, fArr2[i29], fArr2[i30], fArr2[i31], fArr2[i32]);
                                        f16 = fArr2[i29] + f14;
                                        f17 = fArr2[i30] + f2;
                                        f14 += fArr2[i31];
                                        f3 = fArr2[i32];
                                    }
                                    f15 = f4 + f5;
                                } else {
                                    i2 = i4;
                                    f2 = f15;
                                    int i33 = i2 + 0;
                                    int i34 = i2 + 1;
                                    int i35 = i2 + 2;
                                    int i36 = i2 + 3;
                                    path.rQuadTo(fArr2[i33], fArr2[i34], fArr2[i35], fArr2[i36]);
                                    f16 = fArr2[i33] + f14;
                                    f17 = fArr2[i34] + f2;
                                    f14 += fArr2[i35];
                                    f3 = fArr2[i36];
                                }
                                fArr2 = fArr2;
                                c4 = c5;
                                i3 = i3;
                            } else {
                                i2 = i4;
                                f2 = f15;
                                int i37 = i2 + 2;
                                int i38 = i2 + 3;
                                int i39 = i2 + 4;
                                int i40 = i2 + 5;
                                path.rCubicTo(fArr2[i2 + 0], fArr2[i2 + 1], fArr2[i37], fArr2[i38], fArr2[i39], fArr2[i40]);
                                f16 = fArr2[i37] + f14;
                                f17 = fArr2[i38] + f2;
                                f14 += fArr2[i39];
                                f3 = fArr2[i40];
                            }
                            f15 = f2 + f3;
                            fArr2 = fArr2;
                            c4 = c5;
                            i3 = i3;
                        } else {
                            i2 = i4;
                            int i41 = i2 + 5;
                            int i42 = i2 + 6;
                            fArr2 = fArr2;
                            c4 = c5;
                            i3 = i3;
                            a(path, f14, f15, fArr2[i41] + f14, fArr2[i42] + f15, fArr2[i2 + 0], fArr2[i2 + 1], fArr2[i2 + 2], fArr2[i2 + 3] != 0.0f, fArr2[i2 + 4] != 0.0f);
                            f14 += fArr2[i41];
                            f15 += fArr2[i42];
                        }
                        i4 = i2 + i;
                        c5 = c4;
                        c2 = 'm';
                    } else {
                        i2 = i4;
                        fArr2 = fArr2;
                        c4 = c5;
                        i3 = i3;
                        int i43 = i2 + 2;
                        int i44 = i2 + 3;
                        int i45 = i2 + 4;
                        int i46 = i2 + 5;
                        path.cubicTo(fArr2[i2 + 0], fArr2[i2 + 1], fArr2[i43], fArr2[i44], fArr2[i45], fArr2[i46]);
                        f14 = fArr2[i45];
                        f15 = fArr2[i46];
                        f16 = fArr2[i43];
                        f17 = fArr2[i44];
                    }
                    i4 = i2 + i;
                    c5 = c4;
                    c2 = 'm';
                } else {
                    i2 = i4;
                    fArr2 = fArr2;
                    c4 = c5;
                    i3 = i3;
                    int i47 = i2 + 5;
                    int i48 = i2 + 6;
                    a(path, f14, f15, fArr2[i47], fArr2[i48], fArr2[i2 + 0], fArr2[i2 + 1], fArr2[i2 + 2], fArr2[i2 + 3] != 0.0f, fArr2[i2 + 4] != 0.0f);
                    f14 = fArr2[i47];
                    f15 = fArr2[i48];
                }
                f17 = f15;
                f16 = f14;
                i4 = i2 + i;
                c5 = c4;
                c2 = 'm';
            }
            fArr[0] = f14;
            fArr[1] = f15;
            fArr[2] = f16;
            fArr[3] = f17;
            fArr[4] = f20;
            fArr[5] = f21;
            c4 = cVarArr[i3].f795a;
            i3++;
            c2 = 'm';
            c3 = 0;
            cVarArr2 = cVarArr;
        }
    }
}
