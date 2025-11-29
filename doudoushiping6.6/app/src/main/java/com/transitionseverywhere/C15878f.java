package com.transitionseverywhere;

import android.annotation.TargetApi;
import android.graphics.Path;
import android.util.Log;
import java.util.ArrayList;
import java.util.Arrays;

@TargetApi(14)
/* renamed from: com.transitionseverywhere.f */
/* loaded from: classes5.dex */
public class C15878f {

    /* renamed from: a */
    static final String f49369a = "f";

    /* renamed from: a */
    public static Path m24974a(String str) {
        Path path = new Path();
        C15881b[] b = m24968b(str);
        if (b == null) {
            return null;
        }
        C15881b.m24959a(b, path);
        return path;
    }

    /* renamed from: b */
    public static C15881b[] m24968b(String str) {
        if (str == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int i = 1;
        int i2 = 0;
        while (i < str.length()) {
            int a = m24973a(str, i);
            String trim = str.substring(i2, a).trim();
            if (trim.length() > 0) {
                m24971a(arrayList, trim.charAt(0), m24966c(trim));
            }
            i = a + 1;
            i2 = a;
        }
        if (i - i2 == 1 && i2 < str.length()) {
            m24971a(arrayList, str.charAt(i2), new float[0]);
        }
        return (C15881b[]) arrayList.toArray(new C15881b[arrayList.size()]);
    }

    /* renamed from: a */
    public static C15881b[] m24970a(C15881b[] bVarArr) {
        if (bVarArr == null) {
            return null;
        }
        C15881b[] bVarArr2 = new C15881b[bVarArr.length];
        for (int i = 0; i < bVarArr.length; i++) {
            bVarArr2[i] = new C15881b(bVarArr[i]);
        }
        return bVarArr2;
    }

    /* renamed from: a */
    public static boolean m24969a(C15881b[] bVarArr, C15881b[] bVarArr2) {
        if (bVarArr == null || bVarArr2 == null || bVarArr.length != bVarArr2.length) {
            return false;
        }
        for (int i = 0; i < bVarArr.length; i++) {
            if (!(bVarArr[i].f49372a == bVarArr2[i].f49372a && bVarArr[i].f49373b.length == bVarArr2[i].f49373b.length)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: b */
    public static void m24967b(C15881b[] bVarArr, C15881b[] bVarArr2) {
        for (int i = 0; i < bVarArr2.length; i++) {
            bVarArr[i].f49372a = bVarArr2[i].f49372a;
            for (int i2 = 0; i2 < bVarArr2[i].f49373b.length; i2++) {
                bVarArr[i].f49373b[i2] = bVarArr2[i].f49373b[i2];
            }
        }
    }

    /* renamed from: a */
    private static int m24973a(String str, int i) {
        while (i < str.length()) {
            char charAt = str.charAt(i);
            if ((charAt - 'A') * (charAt - 'Z') <= 0 || (charAt - 'a') * (charAt - 'z') <= 0) {
                break;
            }
            i++;
        }
        return i;
    }

    /* renamed from: a */
    private static void m24971a(ArrayList<C15881b> arrayList, char c, float[] fArr) {
        arrayList.add(new C15881b(c, fArr));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.transitionseverywhere.f$a */
    /* loaded from: classes5.dex */
    public static class C15880a {

        /* renamed from: a */
        int f49370a;

        /* renamed from: b */
        boolean f49371b;

        private C15880a() {
        }
    }

    /* renamed from: c */
    private static float[] m24966c(String str) {
        int i = 0;
        int i2 = 1;
        if ((str.charAt(0) == 'z') || (str.charAt(0) == 'Z')) {
            return new float[0];
        }
        try {
            float[] fArr = new float[str.length()];
            C15880a aVar = new C15880a();
            int length = str.length();
            while (i2 < length) {
                m24972a(str, i2, aVar);
                int i3 = aVar.f49370a;
                if (i2 < i3) {
                    i++;
                    fArr[i] = Float.parseFloat(str.substring(i2, i3));
                }
                i2 = aVar.f49371b ? i3 : i3 + 1;
            }
            return Arrays.copyOf(fArr, i);
        } catch (NumberFormatException e) {
            String str2 = f49369a;
            Log.e(str2, "error in parsing \"" + str + "\"");
            throw e;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0025 A[LOOP:0: B:3:0x0005->B:15:0x0025, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0028 A[EDGE_INSN: B:18:0x0028->B:16:0x0028 ?: BREAK  , SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void m24972a(java.lang.String r5, int r6, com.transitionseverywhere.C15878f.C15880a r7) {
        /*
            r0 = 0
            r7.f49371b = r0
            r0 = r6
            r1 = 0
        L5:
            int r2 = r5.length()
            if (r0 >= r2) goto L28
            char r2 = r5.charAt(r0)
            r3 = 32
            r4 = 1
            if (r2 == r3) goto L21
            r3 = 44
            if (r2 == r3) goto L21
            r3 = 45
            if (r2 == r3) goto L1d
            goto L22
        L1d:
            if (r0 == r6) goto L22
            r7.f49371b = r4
        L21:
            r1 = 1
        L22:
            if (r1 == 0) goto L25
            goto L28
        L25:
            int r0 = r0 + 1
            goto L5
        L28:
            r7.f49370a = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transitionseverywhere.C15878f.m24972a(java.lang.String, int, com.transitionseverywhere.f$a):void");
    }

    /* renamed from: com.transitionseverywhere.f$b */
    /* loaded from: classes5.dex */
    public static class C15881b {

        /* renamed from: a */
        private char f49372a;

        /* renamed from: b */
        private float[] f49373b;

        private C15881b(char c, float[] fArr) {
            this.f49372a = c;
            this.f49373b = fArr;
        }

        private C15881b(C15881b bVar) {
            this.f49372a = bVar.f49372a;
            float[] fArr = bVar.f49373b;
            this.f49373b = Arrays.copyOf(fArr, fArr.length);
        }

        /* renamed from: a */
        public static void m24959a(C15881b[] bVarArr, Path path) {
            float[] fArr = new float[4];
            char c = 'm';
            for (int i = 0; i < bVarArr.length; i++) {
                m24963a(path, fArr, c, bVarArr[i].f49372a, bVarArr[i].f49373b);
                c = bVarArr[i].f49372a;
            }
        }

        /* renamed from: a */
        public void m24960a(C15881b bVar, C15881b bVar2, float f) {
            int i = 0;
            while (true) {
                float[] fArr = bVar.f49373b;
                if (i < fArr.length) {
                    this.f49373b[i] = (fArr[i] * (1.0f - f)) + (bVar2.f49373b[i] * f);
                    i++;
                } else {
                    return;
                }
            }
        }

        /* renamed from: a */
        private static void m24963a(Path path, float[] fArr, char c, char c2, float[] fArr2) {
            int i;
            int i2;
            float f;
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
            float f14;
            Path path2 = path;
            float f15 = fArr[0];
            float f16 = fArr[1];
            float f17 = fArr[2];
            float f18 = fArr[3];
            switch (c2) {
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
                case 'L':
                case 'M':
                case 'T':
                case 'l':
                case 'm':
                case 't':
                default:
                    i = 2;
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
                    return;
            }
            float f19 = f15;
            float f20 = f16;
            int i3 = 0;
            char c3 = c;
            while (i3 < fArr2.length) {
                float f21 = 0.0f;
                switch (c2) {
                    case 'A':
                        i2 = i3;
                        int i4 = i2 + 5;
                        int i5 = i2 + 6;
                        m24964a(path, f19, f20, fArr2[i4], fArr2[i5], fArr2[i2 + 0], fArr2[i2 + 1], fArr2[i2 + 2], fArr2[i2 + 3] != 0.0f, fArr2[i2 + 4] != 0.0f);
                        f19 = fArr2[i4];
                        f20 = fArr2[i5];
                        f18 = f20;
                        f17 = f19;
                        break;
                    case 'C':
                        i2 = i3;
                        int i6 = i2 + 2;
                        int i7 = i2 + 3;
                        int i8 = i2 + 4;
                        int i9 = i2 + 5;
                        path.cubicTo(fArr2[i2 + 0], fArr2[i2 + 1], fArr2[i6], fArr2[i7], fArr2[i8], fArr2[i9]);
                        f19 = fArr2[i8];
                        float f22 = fArr2[i9];
                        float f23 = fArr2[i6];
                        float f24 = fArr2[i7];
                        f20 = f22;
                        f18 = f24;
                        f17 = f23;
                        break;
                    case 'H':
                        i2 = i3;
                        int i10 = i2 + 0;
                        path2.lineTo(fArr2[i10], f20);
                        f19 = fArr2[i10];
                        break;
                    case 'L':
                        i2 = i3;
                        int i11 = i2 + 0;
                        int i12 = i2 + 1;
                        path2.lineTo(fArr2[i11], fArr2[i12]);
                        f19 = fArr2[i11];
                        f20 = fArr2[i12];
                        break;
                    case 'M':
                        i2 = i3;
                        int i13 = i2 + 0;
                        int i14 = i2 + 1;
                        path2.moveTo(fArr2[i13], fArr2[i14]);
                        f19 = fArr2[i13];
                        f20 = fArr2[i14];
                        break;
                    case 'Q':
                        i2 = i3;
                        int i15 = i2 + 0;
                        int i16 = i2 + 1;
                        int i17 = i2 + 2;
                        int i18 = i2 + 3;
                        path2.quadTo(fArr2[i15], fArr2[i16], fArr2[i17], fArr2[i18]);
                        f4 = fArr2[i15];
                        f3 = fArr2[i16];
                        f19 = fArr2[i17];
                        f20 = fArr2[i18];
                        f17 = f4;
                        f18 = f3;
                        break;
                    case 'S':
                        float f25 = f20;
                        float f26 = f19;
                        i2 = i3;
                        if (c3 == 'c' || c3 == 's' || c3 == 'C' || c3 == 'S') {
                            f6 = (f26 * 2.0f) - f17;
                            f5 = (f25 * 2.0f) - f18;
                        } else {
                            f6 = f26;
                            f5 = f25;
                        }
                        int i19 = i2 + 0;
                        int i20 = i2 + 1;
                        int i21 = i2 + 2;
                        int i22 = i2 + 3;
                        path.cubicTo(f6, f5, fArr2[i19], fArr2[i20], fArr2[i21], fArr2[i22]);
                        f4 = fArr2[i19];
                        f3 = fArr2[i20];
                        f19 = fArr2[i21];
                        f20 = fArr2[i22];
                        f17 = f4;
                        f18 = f3;
                        break;
                    case 'T':
                        float f27 = f20;
                        float f28 = f19;
                        i2 = i3;
                        if (c3 == 'q' || c3 == 't' || c3 == 'Q' || c3 == 'T') {
                            f28 = (f28 * 2.0f) - f17;
                            f27 = (f27 * 2.0f) - f18;
                        }
                        int i23 = i2 + 0;
                        int i24 = i2 + 1;
                        path2.quadTo(f28, f27, fArr2[i23], fArr2[i24]);
                        f19 = fArr2[i23];
                        f7 = fArr2[i24];
                        f17 = f28;
                        f18 = f27;
                        f20 = f7;
                        break;
                    case 'V':
                        float f29 = f19;
                        i2 = i3;
                        int i25 = i2 + 0;
                        path2 = path;
                        path2.lineTo(f29, fArr2[i25]);
                        f7 = fArr2[i25];
                        f19 = f29;
                        f20 = f7;
                        break;
                    case 'Z':
                    case 'z':
                        f = f20;
                        f2 = f19;
                        i2 = i3;
                        path.close();
                        path2 = path;
                        f19 = f2;
                        f20 = f;
                        break;
                    case 'a':
                        int i26 = i3 + 5;
                        float f30 = fArr2[i26] + f19;
                        int i27 = i3 + 6;
                        float f31 = fArr2[i27] + f20;
                        float f32 = fArr2[i3 + 0];
                        float f33 = fArr2[i3 + 1];
                        float f34 = fArr2[i3 + 2];
                        float f35 = f19;
                        boolean z = fArr2[i3 + 3] != 0.0f;
                        i2 = i3;
                        m24964a(path, f19, f20, f30, f31, f32, f33, f34, z, fArr2[i3 + 4] != 0.0f);
                        f19 = f35 + fArr2[i26];
                        f20 += fArr2[i27];
                        path2 = path;
                        f18 = f20;
                        f17 = f19;
                        break;
                    case 'c':
                        int i28 = i3 + 2;
                        int i29 = i3 + 3;
                        int i30 = i3 + 4;
                        int i31 = i3 + 5;
                        path.rCubicTo(fArr2[i3 + 0], fArr2[i3 + 1], fArr2[i28], fArr2[i29], fArr2[i30], fArr2[i31]);
                        f10 = fArr2[i28] + f19;
                        f9 = fArr2[i29] + f20;
                        f19 += fArr2[i30];
                        f8 = fArr2[i31];
                        f20 += f8;
                        f17 = f10;
                        f18 = f9;
                        i2 = i3;
                        break;
                    case 'h':
                        int i32 = i3 + 0;
                        path2.rLineTo(fArr2[i32], 0.0f);
                        f19 += fArr2[i32];
                        i2 = i3;
                        break;
                    case 'l':
                        int i33 = i3 + 0;
                        int i34 = i3 + 1;
                        path2.rLineTo(fArr2[i33], fArr2[i34]);
                        f19 += fArr2[i33];
                        f11 = fArr2[i34];
                        f20 += f11;
                        i2 = i3;
                        break;
                    case 'm':
                        int i35 = i3 + 0;
                        int i36 = i3 + 1;
                        path2.rMoveTo(fArr2[i35], fArr2[i36]);
                        f19 += fArr2[i35];
                        f11 = fArr2[i36];
                        f20 += f11;
                        i2 = i3;
                        break;
                    case 'q':
                        int i37 = i3 + 0;
                        int i38 = i3 + 1;
                        int i39 = i3 + 2;
                        int i40 = i3 + 3;
                        path2.rQuadTo(fArr2[i37], fArr2[i38], fArr2[i39], fArr2[i40]);
                        f10 = fArr2[i37] + f19;
                        f9 = fArr2[i38] + f20;
                        f19 += fArr2[i39];
                        f8 = fArr2[i40];
                        f20 += f8;
                        f17 = f10;
                        f18 = f9;
                        i2 = i3;
                        break;
                    case 's':
                        if (c3 == 'c' || c3 == 's' || c3 == 'C' || c3 == 'S') {
                            f13 = f19 - f17;
                            f12 = f20 - f18;
                        } else {
                            f13 = 0.0f;
                            f12 = 0.0f;
                        }
                        int i41 = i3 + 0;
                        int i42 = i3 + 1;
                        int i43 = i3 + 2;
                        int i44 = i3 + 3;
                        path.rCubicTo(f13, f12, fArr2[i41], fArr2[i42], fArr2[i43], fArr2[i44]);
                        f10 = fArr2[i41] + f19;
                        f9 = fArr2[i42] + f20;
                        f19 += fArr2[i43];
                        f8 = fArr2[i44];
                        f20 += f8;
                        f17 = f10;
                        f18 = f9;
                        i2 = i3;
                        break;
                    case 't':
                        if (c3 == 'q' || c3 == 't' || c3 == 'Q' || c3 == 'T') {
                            f21 = f19 - f17;
                            f14 = f20 - f18;
                        } else {
                            f14 = 0.0f;
                        }
                        int i45 = i3 + 0;
                        int i46 = i3 + 1;
                        path2.rQuadTo(f21, f14, fArr2[i45], fArr2[i46]);
                        f17 = f21 + f19;
                        f18 = f14 + f20;
                        f19 += fArr2[i45];
                        f20 += fArr2[i46];
                        i2 = i3;
                        break;
                    case 'v':
                        int i47 = i3 + 0;
                        path2.rLineTo(0.0f, fArr2[i47]);
                        f11 = fArr2[i47];
                        f20 += f11;
                        i2 = i3;
                        break;
                    default:
                        f = f20;
                        f2 = f19;
                        i2 = i3;
                        f19 = f2;
                        f20 = f;
                        break;
                }
                i3 = i2 + i;
                c3 = c2;
            }
            fArr[0] = f19;
            fArr[1] = f20;
            fArr[2] = f17;
            fArr[3] = f18;
        }

        /* renamed from: a */
        private static void m24964a(Path path, float f, float f2, float f3, float f4, float f5, float f6, float f7, boolean z, boolean z2) {
            double d;
            double d2;
            double radians = Math.toRadians(f7);
            double cos = Math.cos(radians);
            double sin = Math.sin(radians);
            double d3 = f;
            Double.isNaN(d3);
            double d4 = d3 * cos;
            double d5 = f2;
            Double.isNaN(d5);
            double d6 = f5;
            Double.isNaN(d6);
            double d7 = (d4 + (d5 * sin)) / d6;
            double d8 = -f;
            Double.isNaN(d8);
            Double.isNaN(d5);
            double d9 = f6;
            Double.isNaN(d9);
            double d10 = ((d8 * sin) + (d5 * cos)) / d9;
            double d11 = f3;
            Double.isNaN(d11);
            double d12 = f4;
            Double.isNaN(d12);
            Double.isNaN(d6);
            double d13 = ((d11 * cos) + (d12 * sin)) / d6;
            double d14 = -f3;
            Double.isNaN(d14);
            Double.isNaN(d12);
            Double.isNaN(d9);
            double d15 = ((d14 * sin) + (d12 * cos)) / d9;
            double d16 = d7 - d13;
            double d17 = d10 - d15;
            double d18 = (d7 + d13) / 2.0d;
            double d19 = (d10 + d15) / 2.0d;
            double d20 = (d16 * d16) + (d17 * d17);
            if (d20 == 0.0d) {
                Log.w(C15878f.f49369a, " Points are coincident");
                return;
            }
            double d21 = (1.0d / d20) - 0.25d;
            if (d21 < 0.0d) {
                Log.w(C15878f.f49369a, "Points are too far apart " + d20);
                float sqrt = (float) (Math.sqrt(d20) / 1.99999d);
                m24964a(path, f, f2, f3, f4, f5 * sqrt, f6 * sqrt, f7, z, z2);
                return;
            }
            double sqrt2 = Math.sqrt(d21);
            double d22 = d16 * sqrt2;
            double d23 = sqrt2 * d17;
            if (z == z2) {
                d2 = d18 - d23;
                d = d19 + d22;
            } else {
                d2 = d18 + d23;
                d = d19 - d22;
            }
            double atan2 = Math.atan2(d10 - d, d7 - d2);
            double atan22 = Math.atan2(d15 - d, d13 - d2) - atan2;
            if (z2 != (atan22 >= 0.0d)) {
                atan22 = atan22 > 0.0d ? atan22 - 6.283185307179586d : atan22 + 6.283185307179586d;
            }
            Double.isNaN(d6);
            double d24 = d2 * d6;
            Double.isNaN(d9);
            double d25 = d * d9;
            m24965a(path, (d24 * cos) - (d25 * sin), (d24 * sin) + (d25 * cos), d6, d9, d3, d5, radians, atan2, atan22);
        }

        /* renamed from: a */
        private static void m24965a(Path path, double d, double d2, double d3, double d4, double d5, double d6, double d7, double d8, double d9) {
            double d10 = d3;
            int abs = Math.abs((int) Math.ceil((d9 * 4.0d) / 3.141592653589793d));
            double cos = Math.cos(d7);
            double sin = Math.sin(d7);
            double cos2 = Math.cos(d8);
            double sin2 = Math.sin(d8);
            double d11 = -d10;
            double d12 = d11 * cos;
            double d13 = d4 * sin;
            double d14 = (d12 * sin2) - (d13 * cos2);
            double d15 = d11 * sin;
            double d16 = d4 * cos;
            double d17 = (sin2 * d15) + (cos2 * d16);
            double d18 = abs;
            Double.isNaN(d18);
            double d19 = d9 / d18;
            double d20 = d5;
            double d21 = d6;
            int i = 0;
            double d22 = d8;
            while (i < abs) {
                double d23 = d22 + d19;
                double sin3 = Math.sin(d23);
                double cos3 = Math.cos(d23);
                double d24 = (d + ((d10 * cos) * cos3)) - (d13 * sin3);
                double d25 = d2 + (d10 * sin * cos3) + (d16 * sin3);
                double d26 = (d12 * sin3) - (d13 * cos3);
                double d27 = (sin3 * d15) + (cos3 * d16);
                double d28 = d23 - d22;
                double tan = Math.tan(d28 / 2.0d);
                double sin4 = (Math.sin(d28) * (Math.sqrt(((tan * 3.0d) * tan) + 4.0d) - 1.0d)) / 3.0d;
                abs = abs;
                cos = cos;
                sin = sin;
                d19 = d19;
                d15 = d15;
                path.cubicTo((float) (d20 + (d14 * sin4)), (float) (d21 + (d17 * sin4)), (float) (d24 - (sin4 * d26)), (float) (d25 - (sin4 * d27)), (float) d24, (float) d25);
                i++;
                d21 = d25;
                d22 = d23;
                d17 = d27;
                d14 = d26;
                d10 = d3;
                d20 = d24;
            }
        }
    }
}
