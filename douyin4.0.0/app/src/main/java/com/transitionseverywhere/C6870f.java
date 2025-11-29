package com.transitionseverywhere;

import android.annotation.TargetApi;
import android.graphics.Path;
import android.util.Log;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: PathParser.java */
@TargetApi(14)
/* renamed from: com.transitionseverywhere.f */
/* loaded from: classes2.dex */
public class C6870f {

    /* renamed from: a */
    static final String f34698a = "f";

    /* renamed from: a */
    public static Path m4572a(String str) {
        Path path = new Path();
        C6873b[] b = m4566b(str);
        if (b == null) {
            return null;
        }
        C6873b.m4557a(b, path);
        return path;
    }

    /* renamed from: b */
    public static C6873b[] m4566b(String str) {
        if (str == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int i = 1;
        int i2 = 0;
        while (i < str.length()) {
            int a = m4571a(str, i);
            String trim = str.substring(i2, a).trim();
            if (trim.length() > 0) {
                m4569a(arrayList, trim.charAt(0), m4564c(trim));
            }
            i = a + 1;
            i2 = a;
        }
        if (i - i2 == 1 && i2 < str.length()) {
            m4569a(arrayList, str.charAt(i2), new float[0]);
        }
        return (C6873b[]) arrayList.toArray(new C6873b[arrayList.size()]);
    }

    /* renamed from: a */
    public static C6873b[] m4568a(C6873b[] bVarArr) {
        if (bVarArr == null) {
            return null;
        }
        C6873b[] bVarArr2 = new C6873b[bVarArr.length];
        for (int i = 0; i < bVarArr.length; i++) {
            bVarArr2[i] = new C6873b(bVarArr[i]);
        }
        return bVarArr2;
    }

    /* renamed from: a */
    public static boolean m4567a(C6873b[] bVarArr, C6873b[] bVarArr2) {
        if (bVarArr == null || bVarArr2 == null || bVarArr.length != bVarArr2.length) {
            return false;
        }
        for (int i = 0; i < bVarArr.length; i++) {
            if (!(bVarArr[i].f34701a == bVarArr2[i].f34701a && bVarArr[i].f34702b.length == bVarArr2[i].f34702b.length)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: b */
    public static void m4565b(C6873b[] bVarArr, C6873b[] bVarArr2) {
        for (int i = 0; i < bVarArr2.length; i++) {
            bVarArr[i].f34701a = bVarArr2[i].f34701a;
            for (int i2 = 0; i2 < bVarArr2[i].f34702b.length; i2++) {
                bVarArr[i].f34702b[i2] = bVarArr2[i].f34702b[i2];
            }
        }
    }

    /* renamed from: a */
    private static int m4571a(String str, int i) {
        while (i < str.length()) {
            char charAt = str.charAt(i);
            if ((charAt - 'A') * (charAt - 'Z') <= 0 || (charAt - 'a') * (charAt - 'z') <= 0) {
                return i;
            }
            i++;
        }
        return i;
    }

    /* renamed from: a */
    private static void m4569a(ArrayList<C6873b> arrayList, char c, float[] fArr) {
        arrayList.add(new C6873b(c, fArr));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: PathParser.java */
    /* renamed from: com.transitionseverywhere.f$a */
    /* loaded from: classes2.dex */
    public static class C6872a {

        /* renamed from: a */
        int f34699a;

        /* renamed from: b */
        boolean f34700b;

        private C6872a() {
        }
    }

    /* renamed from: c */
    private static float[] m4564c(String str) {
        int i = 0;
        int i2 = 1;
        if ((str.charAt(0) == 'z') || (str.charAt(0) == 'Z')) {
            return new float[0];
        }
        try {
            float[] fArr = new float[str.length()];
            C6872a aVar = new C6872a();
            int length = str.length();
            while (i2 < length) {
                m4570a(str, i2, aVar);
                int i3 = aVar.f34699a;
                if (i2 < i3) {
                    i++;
                    fArr[i] = Float.parseFloat(str.substring(i2, i3));
                }
                i2 = aVar.f34700b ? i3 : i3 + 1;
            }
            return Arrays.copyOf(fArr, i);
        } catch (NumberFormatException e) {
            String str2 = f34698a;
            Log.e(str2, "error in parsing \"" + str + "\"");
            throw e;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0022 A[LOOP:0: B:3:0x0005->B:12:0x0022, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0025 A[SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void m4570a(java.lang.String r5, int r6, com.transitionseverywhere.C6870f.C6872a r7) {
        /*
            r0 = 0
            r7.f34700b = r0
            r0 = r6
            r1 = 0
        L_0x0005:
            int r2 = r5.length()
            if (r0 >= r2) goto L_0x0025
            char r2 = r5.charAt(r0)
            r3 = 32
            r4 = 1
            if (r2 == r3) goto L_0x001e
            switch(r2) {
                case 44: goto L_0x001e;
                case 45: goto L_0x0018;
                default: goto L_0x0017;
            }
        L_0x0017:
            goto L_0x001f
        L_0x0018:
            if (r0 == r6) goto L_0x001f
            r7.f34700b = r4
            r1 = 1
            goto L_0x001f
        L_0x001e:
            r1 = 1
        L_0x001f:
            if (r1 == 0) goto L_0x0022
            goto L_0x0025
        L_0x0022:
            int r0 = r0 + 1
            goto L_0x0005
        L_0x0025:
            r7.f34699a = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transitionseverywhere.C6870f.m4570a(java.lang.String, int, com.transitionseverywhere.f$a):void");
    }

    /* compiled from: PathParser.java */
    /* renamed from: com.transitionseverywhere.f$b */
    /* loaded from: classes2.dex */
    public static class C6873b {

        /* renamed from: a */
        private char f34701a;

        /* renamed from: b */
        private float[] f34702b;

        private C6873b(char c, float[] fArr) {
            this.f34701a = c;
            this.f34702b = fArr;
        }

        private C6873b(C6873b bVar) {
            this.f34701a = bVar.f34701a;
            float[] fArr = bVar.f34702b;
            this.f34702b = Arrays.copyOf(fArr, fArr.length);
        }

        /* renamed from: a */
        public static void m4557a(C6873b[] bVarArr, Path path) {
            float[] fArr = new float[4];
            char c = 'm';
            for (int i = 0; i < bVarArr.length; i++) {
                m4561a(path, fArr, c, bVarArr[i].f34701a, bVarArr[i].f34702b);
                c = bVarArr[i].f34701a;
            }
        }

        /* renamed from: a */
        public void m4558a(C6873b bVar, C6873b bVar2, float f) {
            int i = 0;
            while (true) {
                float[] fArr = bVar.f34702b;
                if (i < fArr.length) {
                    this.f34702b[i] = (fArr[i] * (1.0f - f)) + (bVar2.f34702b[i] * f);
                    i++;
                } else {
                    return;
                }
            }
        }

        /* renamed from: a */
        private static void m4561a(Path path, float[] fArr, char c, char c2, float[] fArr2) {
            int i;
            int i2;
            float f;
            float f2;
            float f3;
            float f4;
            float f5;
            Path path2 = path;
            float f6 = fArr[0];
            float f7 = fArr[1];
            float f8 = fArr[2];
            float f9 = fArr[3];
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
                default:
                    i = 2;
                    break;
            }
            float f10 = f6;
            float f11 = f7;
            int i3 = 0;
            char c3 = c;
            while (i3 < fArr2.length) {
                float f12 = 0.0f;
                switch (c2) {
                    case 'A':
                        i2 = i3;
                        int i4 = i2 + 5;
                        int i5 = i2 + 6;
                        m4562a(path, f10, f11, fArr2[i4], fArr2[i5], fArr2[i2 + 0], fArr2[i2 + 1], fArr2[i2 + 2], fArr2[i2 + 3] != 0.0f, fArr2[i2 + 4] != 0.0f);
                        f10 = fArr2[i4];
                        f11 = fArr2[i5];
                        f9 = f11;
                        f8 = f10;
                        continue;
                        i3 = i2 + i;
                        c3 = c2;
                    case 'C':
                        i2 = i3;
                        int i6 = i2 + 2;
                        int i7 = i2 + 3;
                        int i8 = i2 + 4;
                        int i9 = i2 + 5;
                        path.cubicTo(fArr2[i2 + 0], fArr2[i2 + 1], fArr2[i6], fArr2[i7], fArr2[i8], fArr2[i9]);
                        f10 = fArr2[i8];
                        float f13 = fArr2[i9];
                        float f14 = fArr2[i6];
                        float f15 = fArr2[i7];
                        f11 = f13;
                        f9 = f15;
                        f8 = f14;
                        continue;
                        i3 = i2 + i;
                        c3 = c2;
                    case 'H':
                        i2 = i3;
                        int i10 = i2 + 0;
                        path2.lineTo(fArr2[i10], f11);
                        f10 = fArr2[i10];
                        continue;
                        i3 = i2 + i;
                        c3 = c2;
                    case 'L':
                        i2 = i3;
                        int i11 = i2 + 0;
                        int i12 = i2 + 1;
                        path2.lineTo(fArr2[i11], fArr2[i12]);
                        f10 = fArr2[i11];
                        f11 = fArr2[i12];
                        continue;
                        i3 = i2 + i;
                        c3 = c2;
                    case 'M':
                        i2 = i3;
                        int i13 = i2 + 0;
                        int i14 = i2 + 1;
                        path2.moveTo(fArr2[i13], fArr2[i14]);
                        f10 = fArr2[i13];
                        f11 = fArr2[i14];
                        continue;
                        i3 = i2 + i;
                        c3 = c2;
                    case 'Q':
                        i2 = i3;
                        int i15 = i2 + 0;
                        int i16 = i2 + 1;
                        int i17 = i2 + 2;
                        int i18 = i2 + 3;
                        path2.quadTo(fArr2[i15], fArr2[i16], fArr2[i17], fArr2[i18]);
                        float f16 = fArr2[i15];
                        float f17 = fArr2[i16];
                        f10 = fArr2[i17];
                        f11 = fArr2[i18];
                        f8 = f16;
                        f9 = f17;
                        continue;
                        i3 = i2 + i;
                        c3 = c2;
                    case 'S':
                        i2 = i3;
                        if (c3 == 'c' || c3 == 's' || c3 == 'C' || c3 == 'S') {
                            f2 = (f10 * 2.0f) - f8;
                            f = (f11 * 2.0f) - f9;
                        } else {
                            f2 = f10;
                            f = f11;
                        }
                        int i19 = i2 + 0;
                        int i20 = i2 + 1;
                        int i21 = i2 + 2;
                        int i22 = i2 + 3;
                        path.cubicTo(f2, f, fArr2[i19], fArr2[i20], fArr2[i21], fArr2[i22]);
                        float f18 = fArr2[i19];
                        float f19 = fArr2[i20];
                        f10 = fArr2[i21];
                        f11 = fArr2[i22];
                        f8 = f18;
                        f9 = f19;
                        continue;
                        i3 = i2 + i;
                        c3 = c2;
                    case 'T':
                        float f20 = f11;
                        float f21 = f10;
                        i2 = i3;
                        if (c3 == 'q' || c3 == 't' || c3 == 'Q' || c3 == 'T') {
                            f21 = (f21 * 2.0f) - f8;
                            f20 = (f20 * 2.0f) - f9;
                        }
                        int i23 = i2 + 0;
                        int i24 = i2 + 1;
                        path2.quadTo(f21, f20, fArr2[i23], fArr2[i24]);
                        f10 = fArr2[i23];
                        f8 = f21;
                        f9 = f20;
                        f11 = fArr2[i24];
                        continue;
                        i3 = i2 + i;
                        c3 = c2;
                    case 'V':
                        i2 = i3;
                        int i25 = i2 + 0;
                        path2 = path;
                        path2.lineTo(f10, fArr2[i25]);
                        f10 = f10;
                        f11 = fArr2[i25];
                        continue;
                        i3 = i2 + i;
                        c3 = c2;
                    case 'Z':
                    case 'z':
                        f11 = f11;
                        i2 = i3;
                        path.close();
                        f10 = f10;
                        path2 = path;
                        break;
                    case 'a':
                        int i26 = i3 + 5;
                        int i27 = i3 + 6;
                        i2 = i3;
                        m4562a(path, f10, f11, fArr2[i26] + f10, fArr2[i27] + f11, fArr2[i3 + 0], fArr2[i3 + 1], fArr2[i3 + 2], fArr2[i3 + 3] != 0.0f, fArr2[i3 + 4] != 0.0f);
                        f10 += fArr2[i26];
                        f11 += fArr2[i27];
                        f9 = f11;
                        f8 = f10;
                        path2 = path;
                        continue;
                        i3 = i2 + i;
                        c3 = c2;
                    case 'c':
                        int i28 = i3 + 2;
                        int i29 = i3 + 3;
                        int i30 = i3 + 4;
                        int i31 = i3 + 5;
                        path.rCubicTo(fArr2[i3 + 0], fArr2[i3 + 1], fArr2[i28], fArr2[i29], fArr2[i30], fArr2[i31]);
                        f8 = fArr2[i28] + f10;
                        f9 = fArr2[i29] + f11;
                        f10 += fArr2[i30];
                        f11 += fArr2[i31];
                        i2 = i3;
                        continue;
                        i3 = i2 + i;
                        c3 = c2;
                    case 'h':
                        int i32 = i3 + 0;
                        path2.rLineTo(fArr2[i32], 0.0f);
                        f10 += fArr2[i32];
                        i2 = i3;
                        continue;
                        i3 = i2 + i;
                        c3 = c2;
                    case 'l':
                        int i33 = i3 + 0;
                        int i34 = i3 + 1;
                        path2.rLineTo(fArr2[i33], fArr2[i34]);
                        f10 += fArr2[i33];
                        f11 += fArr2[i34];
                        i2 = i3;
                        continue;
                        i3 = i2 + i;
                        c3 = c2;
                    case 'm':
                        int i35 = i3 + 0;
                        int i36 = i3 + 1;
                        path2.rMoveTo(fArr2[i35], fArr2[i36]);
                        f10 += fArr2[i35];
                        f11 += fArr2[i36];
                        i2 = i3;
                        continue;
                        i3 = i2 + i;
                        c3 = c2;
                    case 'q':
                        int i37 = i3 + 0;
                        int i38 = i3 + 1;
                        int i39 = i3 + 2;
                        int i40 = i3 + 3;
                        path2.rQuadTo(fArr2[i37], fArr2[i38], fArr2[i39], fArr2[i40]);
                        f8 = fArr2[i37] + f10;
                        f9 = fArr2[i38] + f11;
                        f10 += fArr2[i39];
                        f11 += fArr2[i40];
                        i2 = i3;
                        continue;
                        i3 = i2 + i;
                        c3 = c2;
                    case 's':
                        if (c3 == 'c' || c3 == 's' || c3 == 'C' || c3 == 'S') {
                            f4 = f10 - f8;
                            f3 = f11 - f9;
                        } else {
                            f4 = 0.0f;
                            f3 = 0.0f;
                        }
                        int i41 = i3 + 0;
                        int i42 = i3 + 1;
                        int i43 = i3 + 2;
                        int i44 = i3 + 3;
                        path.rCubicTo(f4, f3, fArr2[i41], fArr2[i42], fArr2[i43], fArr2[i44]);
                        f8 = fArr2[i41] + f10;
                        f9 = fArr2[i42] + f11;
                        f10 += fArr2[i43];
                        f11 += fArr2[i44];
                        i2 = i3;
                        continue;
                        i3 = i2 + i;
                        c3 = c2;
                    case 't':
                        if (c3 == 'q' || c3 == 't' || c3 == 'Q' || c3 == 'T') {
                            f12 = f10 - f8;
                            f5 = f11 - f9;
                        } else {
                            f5 = 0.0f;
                        }
                        int i45 = i3 + 0;
                        int i46 = i3 + 1;
                        path2.rQuadTo(f12, f5, fArr2[i45], fArr2[i46]);
                        f8 = f12 + f10;
                        f9 = f5 + f11;
                        f10 += fArr2[i45];
                        f11 += fArr2[i46];
                        i2 = i3;
                        continue;
                        i3 = i2 + i;
                        c3 = c2;
                    case 'v':
                        int i47 = i3 + 0;
                        path2.rLineTo(0.0f, fArr2[i47]);
                        f11 += fArr2[i47];
                        i2 = i3;
                        continue;
                        i3 = i2 + i;
                        c3 = c2;
                    default:
                        f11 = f11;
                        f10 = f10;
                        i2 = i3;
                        break;
                }
                i3 = i2 + i;
                c3 = c2;
            }
            fArr[0] = f10;
            fArr[1] = f11;
            fArr[2] = f8;
            fArr[3] = f9;
        }

        /* renamed from: a */
        private static void m4562a(Path path, float f, float f2, float f3, float f4, float f5, float f6, float f7, boolean z, boolean z2) {
            double d;
            double d2;
            double radians = Math.toRadians(f7);
            double cos = Math.cos(radians);
            double sin = Math.sin(radians);
            double d3 = f;
            double d4 = d3 * cos;
            double d5 = f2;
            double d6 = f5;
            double d7 = (d4 + (d5 * sin)) / d6;
            double d8 = f6;
            double d9 = (((-f) * sin) + (d5 * cos)) / d8;
            double d10 = f4;
            double d11 = ((f3 * cos) + (d10 * sin)) / d6;
            double d12 = (((-f3) * sin) + (d10 * cos)) / d8;
            double d13 = d7 - d11;
            double d14 = d9 - d12;
            double d15 = (d7 + d11) / 2.0d;
            double d16 = (d9 + d12) / 2.0d;
            double d17 = (d13 * d13) + (d14 * d14);
            if (d17 == 0.0d) {
                Log.w(C6870f.f34698a, " Points are coincident");
                return;
            }
            double d18 = (1.0d / d17) - 0.25d;
            if (d18 < 0.0d) {
                Log.w(C6870f.f34698a, "Points are too far apart " + d17);
                float sqrt = (float) (Math.sqrt(d17) / 1.99999d);
                m4562a(path, f, f2, f3, f4, f5 * sqrt, f6 * sqrt, f7, z, z2);
                return;
            }
            double sqrt2 = Math.sqrt(d18);
            double d19 = d13 * sqrt2;
            double d20 = sqrt2 * d14;
            if (z == z2) {
                d2 = d15 - d20;
                d = d16 + d19;
            } else {
                d2 = d15 + d20;
                d = d16 - d19;
            }
            double atan2 = Math.atan2(d9 - d, d7 - d2);
            double atan22 = Math.atan2(d12 - d, d11 - d2) - atan2;
            int i = (atan22 > 0.0d ? 1 : (atan22 == 0.0d ? 0 : -1));
            if (z2 != (i >= 0)) {
                atan22 = i > 0 ? atan22 - 6.283185307179586d : atan22 + 6.283185307179586d;
            }
            double d21 = d2 * d6;
            double d22 = d * d8;
            m4563a(path, (d21 * cos) - (d22 * sin), (d21 * sin) + (d22 * cos), d6, d8, d3, d5, radians, atan2, atan22);
        }

        /* renamed from: a */
        private static void m4563a(Path path, double d, double d2, double d3, double d4, double d5, double d6, double d7, double d8, double d9) {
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
            double d18 = d9 / abs;
            double d19 = d5;
            double d20 = d6;
            int i = 0;
            double d21 = d8;
            while (i < abs) {
                double d22 = d21 + d18;
                double sin3 = Math.sin(d22);
                double cos3 = Math.cos(d22);
                double d23 = (d + ((d10 * cos) * cos3)) - (d13 * sin3);
                double d24 = d2 + (d10 * sin * cos3) + (d16 * sin3);
                double d25 = (d12 * sin3) - (d13 * cos3);
                double d26 = (sin3 * d15) + (cos3 * d16);
                double d27 = d22 - d21;
                double tan = Math.tan(d27 / 2.0d);
                double sin4 = (Math.sin(d27) * (Math.sqrt(((tan * 3.0d) * tan) + 4.0d) - 1.0d)) / 3.0d;
                path.cubicTo((float) (d19 + (d14 * sin4)), (float) (d20 + (d17 * sin4)), (float) (d23 - (sin4 * d25)), (float) (d24 - (sin4 * d26)), (float) d23, (float) d24);
                i++;
                d18 = d18;
                abs = abs;
                sin = sin;
                d20 = d24;
                d15 = d15;
                d21 = d22;
                d17 = d26;
                d14 = d25;
                cos = cos;
                d10 = d3;
                d19 = d23;
            }
        }
    }
}
