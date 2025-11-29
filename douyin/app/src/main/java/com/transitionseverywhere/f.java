package com.transitionseverywhere;

import android.annotation.TargetApi;
import android.graphics.Path;
import android.util.Log;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: PathParser.java */
@TargetApi(14)
/* loaded from: classes2.dex */
public class f {

    /* renamed from: a  reason: collision with root package name */
    static final String f9661a = "f";

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: PathParser.java */
    /* loaded from: classes2.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        int f9662a;

        /* renamed from: b  reason: collision with root package name */
        boolean f9663b;

        private b() {
        }
    }

    /* compiled from: PathParser.java */
    /* loaded from: classes2.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        private char f9664a;

        /* renamed from: b  reason: collision with root package name */
        private float[] f9665b;

        private c(char c2, float[] fArr) {
            this.f9664a = c2;
            this.f9665b = fArr;
        }

        public static void a(c[] cVarArr, Path path) {
            float[] fArr = new float[4];
            char c2 = 'm';
            for (int i = 0; i < cVarArr.length; i++) {
                a(path, fArr, c2, cVarArr[i].f9664a, cVarArr[i].f9665b);
                c2 = cVarArr[i].f9664a;
            }
        }

        private c(c cVar) {
            this.f9664a = cVar.f9664a;
            float[] fArr = cVar.f9665b;
            this.f9665b = Arrays.copyOf(fArr, fArr.length);
        }

        public void a(c cVar, c cVar2, float f) {
            int i = 0;
            while (true) {
                float[] fArr = cVar.f9665b;
                if (i < fArr.length) {
                    this.f9665b[i] = (fArr[i] * (1.0f - f)) + (cVar2.f9665b[i] * f);
                    i++;
                } else {
                    return;
                }
            }
        }

        private static void a(Path path, float[] fArr, char c2, char c3, float[] fArr2) {
            int i;
            int i2;
            float f;
            float f2;
            float f3;
            float f4;
            float f5;
            float f6;
            float f7;
            Path path2 = path;
            float f8 = fArr[0];
            float f9 = fArr[1];
            float f10 = fArr[2];
            float f11 = fArr[3];
            switch (c3) {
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
            float f12 = f8;
            float f13 = f9;
            int i3 = 0;
            char c4 = c2;
            while (i3 < fArr2.length) {
                float f14 = 0.0f;
                switch (c3) {
                    case 'A':
                        i2 = i3;
                        int i4 = i2 + 5;
                        int i5 = i2 + 6;
                        a(path, f12, f13, fArr2[i4], fArr2[i5], fArr2[i2 + 0], fArr2[i2 + 1], fArr2[i2 + 2], fArr2[i2 + 3] != 0.0f, fArr2[i2 + 4] != 0.0f);
                        f12 = fArr2[i4];
                        f13 = fArr2[i5];
                        f11 = f13;
                        f10 = f12;
                        break;
                    case 'C':
                        i2 = i3;
                        int i6 = i2 + 2;
                        int i7 = i2 + 3;
                        int i8 = i2 + 4;
                        int i9 = i2 + 5;
                        path.cubicTo(fArr2[i2 + 0], fArr2[i2 + 1], fArr2[i6], fArr2[i7], fArr2[i8], fArr2[i9]);
                        f12 = fArr2[i8];
                        float f15 = fArr2[i9];
                        float f16 = fArr2[i6];
                        float f17 = fArr2[i7];
                        f13 = f15;
                        f11 = f17;
                        f10 = f16;
                        break;
                    case 'H':
                        i2 = i3;
                        int i10 = i2 + 0;
                        path2.lineTo(fArr2[i10], f13);
                        f12 = fArr2[i10];
                        break;
                    case 'L':
                        i2 = i3;
                        int i11 = i2 + 0;
                        int i12 = i2 + 1;
                        path2.lineTo(fArr2[i11], fArr2[i12]);
                        f12 = fArr2[i11];
                        f13 = fArr2[i12];
                        break;
                    case 'M':
                        i2 = i3;
                        int i13 = i2 + 0;
                        int i14 = i2 + 1;
                        path2.moveTo(fArr2[i13], fArr2[i14]);
                        f12 = fArr2[i13];
                        f13 = fArr2[i14];
                        break;
                    case 'Q':
                        i2 = i3;
                        int i15 = i2 + 0;
                        int i16 = i2 + 1;
                        int i17 = i2 + 2;
                        int i18 = i2 + 3;
                        path2.quadTo(fArr2[i15], fArr2[i16], fArr2[i17], fArr2[i18]);
                        f10 = fArr2[i15];
                        f11 = fArr2[i16];
                        f12 = fArr2[i17];
                        f13 = fArr2[i18];
                        break;
                    case 'S':
                        i2 = i3;
                        if (c4 == 'c' || c4 == 's' || c4 == 'C' || c4 == 'S') {
                            f2 = (f12 * 2.0f) - f10;
                            f = (f13 * 2.0f) - f11;
                        } else {
                            f2 = f12;
                            f = f13;
                        }
                        int i19 = i2 + 0;
                        int i20 = i2 + 1;
                        int i21 = i2 + 2;
                        int i22 = i2 + 3;
                        path.cubicTo(f2, f, fArr2[i19], fArr2[i20], fArr2[i21], fArr2[i22]);
                        f10 = fArr2[i19];
                        f11 = fArr2[i20];
                        f12 = fArr2[i21];
                        f13 = fArr2[i22];
                        break;
                    case 'T':
                        float f18 = f13;
                        float f19 = f12;
                        i2 = i3;
                        if (c4 == 'q' || c4 == 't' || c4 == 'Q' || c4 == 'T') {
                            f19 = (f19 * 2.0f) - f10;
                            f18 = (f18 * 2.0f) - f11;
                        }
                        int i23 = i2 + 0;
                        int i24 = i2 + 1;
                        path2.quadTo(f19, f18, fArr2[i23], fArr2[i24]);
                        f12 = fArr2[i23];
                        f13 = fArr2[i24];
                        f10 = f19;
                        f11 = f18;
                        break;
                    case 'V':
                        i2 = i3;
                        int i25 = i2 + 0;
                        path2 = path;
                        path2.lineTo(f12, fArr2[i25]);
                        f13 = fArr2[i25];
                        f12 = f12;
                        break;
                    case 'Z':
                    case 'z':
                        f13 = f13;
                        i2 = i3;
                        path.close();
                        f12 = f12;
                        path2 = path;
                        break;
                    case 'a':
                        int i26 = i3 + 5;
                        int i27 = i3 + 6;
                        i2 = i3;
                        a(path, f12, f13, fArr2[i26] + f12, fArr2[i27] + f13, fArr2[i3 + 0], fArr2[i3 + 1], fArr2[i3 + 2], fArr2[i3 + 3] != 0.0f, fArr2[i3 + 4] != 0.0f);
                        f12 += fArr2[i26];
                        f13 += fArr2[i27];
                        path2 = path;
                        f11 = f13;
                        f10 = f12;
                        break;
                    case 'c':
                        int i28 = i3 + 2;
                        int i29 = i3 + 3;
                        int i30 = i3 + 4;
                        int i31 = i3 + 5;
                        path.rCubicTo(fArr2[i3 + 0], fArr2[i3 + 1], fArr2[i28], fArr2[i29], fArr2[i30], fArr2[i31]);
                        f10 = fArr2[i28] + f12;
                        f11 = fArr2[i29] + f13;
                        f12 += fArr2[i30];
                        f3 = fArr2[i31];
                        f13 += f3;
                        i2 = i3;
                        break;
                    case 'h':
                        int i32 = i3 + 0;
                        path2.rLineTo(fArr2[i32], 0.0f);
                        f12 += fArr2[i32];
                        i2 = i3;
                        break;
                    case 'l':
                        int i33 = i3 + 0;
                        int i34 = i3 + 1;
                        path2.rLineTo(fArr2[i33], fArr2[i34]);
                        f12 += fArr2[i33];
                        f4 = fArr2[i34];
                        f13 += f4;
                        i2 = i3;
                        break;
                    case 'm':
                        int i35 = i3 + 0;
                        int i36 = i3 + 1;
                        path2.rMoveTo(fArr2[i35], fArr2[i36]);
                        f12 += fArr2[i35];
                        f4 = fArr2[i36];
                        f13 += f4;
                        i2 = i3;
                        break;
                    case 'q':
                        int i37 = i3 + 0;
                        int i38 = i3 + 1;
                        int i39 = i3 + 2;
                        int i40 = i3 + 3;
                        path2.rQuadTo(fArr2[i37], fArr2[i38], fArr2[i39], fArr2[i40]);
                        f10 = fArr2[i37] + f12;
                        f11 = fArr2[i38] + f13;
                        f12 += fArr2[i39];
                        f3 = fArr2[i40];
                        f13 += f3;
                        i2 = i3;
                        break;
                    case 's':
                        if (c4 == 'c' || c4 == 's' || c4 == 'C' || c4 == 'S') {
                            f6 = f12 - f10;
                            f5 = f13 - f11;
                        } else {
                            f6 = 0.0f;
                            f5 = 0.0f;
                        }
                        int i41 = i3 + 0;
                        int i42 = i3 + 1;
                        int i43 = i3 + 2;
                        int i44 = i3 + 3;
                        path.rCubicTo(f6, f5, fArr2[i41], fArr2[i42], fArr2[i43], fArr2[i44]);
                        f10 = fArr2[i41] + f12;
                        f11 = fArr2[i42] + f13;
                        f12 += fArr2[i43];
                        f3 = fArr2[i44];
                        f13 += f3;
                        i2 = i3;
                        break;
                    case 't':
                        if (c4 == 'q' || c4 == 't' || c4 == 'Q' || c4 == 'T') {
                            f14 = f12 - f10;
                            f7 = f13 - f11;
                        } else {
                            f7 = 0.0f;
                        }
                        int i45 = i3 + 0;
                        int i46 = i3 + 1;
                        path2.rQuadTo(f14, f7, fArr2[i45], fArr2[i46]);
                        f10 = f14 + f12;
                        f11 = f7 + f13;
                        f12 += fArr2[i45];
                        f13 += fArr2[i46];
                        i2 = i3;
                        break;
                    case 'v':
                        int i47 = i3 + 0;
                        path2.rLineTo(0.0f, fArr2[i47]);
                        f4 = fArr2[i47];
                        f13 += f4;
                        i2 = i3;
                        break;
                    default:
                        f13 = f13;
                        f12 = f12;
                        i2 = i3;
                        break;
                }
                i3 = i2 + i;
                c4 = c3;
            }
            fArr[0] = f12;
            fArr[1] = f13;
            fArr[2] = f10;
            fArr[3] = f11;
        }

        private static void a(Path path, float f, float f2, float f3, float f4, float f5, float f6, float f7, boolean z, boolean z2) {
            double d2;
            double d3;
            double radians = Math.toRadians(f7);
            double cos = Math.cos(radians);
            double sin = Math.sin(radians);
            double d4 = f;
            double d5 = d4 * cos;
            double d6 = f2;
            double d7 = f5;
            double d8 = (d5 + (d6 * sin)) / d7;
            double d9 = f6;
            double d10 = (((-f) * sin) + (d6 * cos)) / d9;
            double d11 = f4;
            double d12 = ((f3 * cos) + (d11 * sin)) / d7;
            double d13 = (((-f3) * sin) + (d11 * cos)) / d9;
            double d14 = d8 - d12;
            double d15 = d10 - d13;
            double d16 = (d8 + d12) / 2.0d;
            double d17 = (d10 + d13) / 2.0d;
            double d18 = (d14 * d14) + (d15 * d15);
            if (d18 == 0.0d) {
                Log.w(f.f9661a, " Points are coincident");
                return;
            }
            double d19 = (1.0d / d18) - 0.25d;
            if (d19 < 0.0d) {
                Log.w(f.f9661a, "Points are too far apart " + d18);
                float sqrt = (float) (Math.sqrt(d18) / 1.99999d);
                a(path, f, f2, f3, f4, f5 * sqrt, f6 * sqrt, f7, z, z2);
                return;
            }
            double sqrt2 = Math.sqrt(d19);
            double d20 = d14 * sqrt2;
            double d21 = sqrt2 * d15;
            if (z == z2) {
                d3 = d16 - d21;
                d2 = d17 + d20;
            } else {
                d3 = d16 + d21;
                d2 = d17 - d20;
            }
            double atan2 = Math.atan2(d10 - d2, d8 - d3);
            double atan22 = Math.atan2(d13 - d2, d12 - d3) - atan2;
            int i = (atan22 > 0.0d ? 1 : (atan22 == 0.0d ? 0 : -1));
            if (z2 != (i >= 0)) {
                atan22 = i > 0 ? atan22 - 6.283185307179586d : atan22 + 6.283185307179586d;
            }
            double d22 = d3 * d7;
            double d23 = d2 * d9;
            a(path, (d22 * cos) - (d23 * sin), (d22 * sin) + (d23 * cos), d7, d9, d4, d6, radians, atan2, atan22);
        }

        private static void a(Path path, double d2, double d3, double d4, double d5, double d6, double d7, double d8, double d9, double d10) {
            double d11 = d4;
            int abs = Math.abs((int) Math.ceil((d10 * 4.0d) / 3.141592653589793d));
            double cos = Math.cos(d8);
            double sin = Math.sin(d8);
            double cos2 = Math.cos(d9);
            double sin2 = Math.sin(d9);
            double d12 = -d11;
            double d13 = d12 * cos;
            double d14 = d5 * sin;
            double d15 = (d13 * sin2) - (d14 * cos2);
            double d16 = d12 * sin;
            double d17 = d5 * cos;
            double d18 = (sin2 * d16) + (cos2 * d17);
            double d19 = d10 / abs;
            double d20 = d6;
            double d21 = d7;
            int i = 0;
            double d22 = d9;
            while (i < abs) {
                double d23 = d22 + d19;
                double sin3 = Math.sin(d23);
                double cos3 = Math.cos(d23);
                double d24 = (d2 + ((d11 * cos) * cos3)) - (d14 * sin3);
                double d25 = d3 + (d11 * sin * cos3) + (d17 * sin3);
                double d26 = (d13 * sin3) - (d14 * cos3);
                double d27 = (sin3 * d16) + (cos3 * d17);
                double d28 = d23 - d22;
                double tan = Math.tan(d28 / 2.0d);
                double sin4 = (Math.sin(d28) * (Math.sqrt(((tan * 3.0d) * tan) + 4.0d) - 1.0d)) / 3.0d;
                path.cubicTo((float) (d20 + (d15 * sin4)), (float) (d21 + (d18 * sin4)), (float) (d24 - (sin4 * d26)), (float) (d25 - (sin4 * d27)), (float) d24, (float) d25);
                i++;
                d19 = d19;
                abs = abs;
                sin = sin;
                d21 = d25;
                d16 = d16;
                d22 = d23;
                d18 = d27;
                d15 = d26;
                cos = cos;
                d11 = d4;
                d20 = d24;
            }
        }
    }

    public static c[] a(String str) {
        if (str == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int i = 1;
        int i2 = 0;
        while (i < str.length()) {
            int a2 = a(str, i);
            String trim = str.substring(i2, a2).trim();
            if (trim.length() > 0) {
                a(arrayList, trim.charAt(0), c(trim));
            }
            i = a2 + 1;
            i2 = a2;
        }
        if (i - i2 == 1 && i2 < str.length()) {
            a(arrayList, str.charAt(i2), new float[0]);
        }
        return (c[]) arrayList.toArray(new c[arrayList.size()]);
    }

    public static Path b(String str) {
        Path path = new Path();
        c[] a2 = a(str);
        if (a2 == null) {
            return null;
        }
        c.a(a2, path);
        return path;
    }

    private static float[] c(String str) {
        int i = 0;
        int i2 = 1;
        if ((str.charAt(0) == 'z') || (str.charAt(0) == 'Z')) {
            return new float[0];
        }
        try {
            float[] fArr = new float[str.length()];
            b bVar = new b();
            int length = str.length();
            while (i2 < length) {
                a(str, i2, bVar);
                int i3 = bVar.f9662a;
                if (i2 < i3) {
                    i++;
                    fArr[i] = Float.parseFloat(str.substring(i2, i3));
                }
                i2 = bVar.f9663b ? i3 : i3 + 1;
            }
            return Arrays.copyOf(fArr, i);
        } catch (NumberFormatException e) {
            String str2 = f9661a;
            Log.e(str2, "error in parsing \"" + str + "\"");
            throw e;
        }
    }

    public static void b(c[] cVarArr, c[] cVarArr2) {
        for (int i = 0; i < cVarArr2.length; i++) {
            cVarArr[i].f9664a = cVarArr2[i].f9664a;
            for (int i2 = 0; i2 < cVarArr2[i].f9665b.length; i2++) {
                cVarArr[i].f9665b[i2] = cVarArr2[i].f9665b[i2];
            }
        }
    }

    public static c[] a(c[] cVarArr) {
        if (cVarArr == null) {
            return null;
        }
        c[] cVarArr2 = new c[cVarArr.length];
        for (int i = 0; i < cVarArr.length; i++) {
            cVarArr2[i] = new c(cVarArr[i]);
        }
        return cVarArr2;
    }

    public static boolean a(c[] cVarArr, c[] cVarArr2) {
        if (cVarArr == null || cVarArr2 == null || cVarArr.length != cVarArr2.length) {
            return false;
        }
        for (int i = 0; i < cVarArr.length; i++) {
            if (!(cVarArr[i].f9664a == cVarArr2[i].f9664a && cVarArr[i].f9665b.length == cVarArr2[i].f9665b.length)) {
                return false;
            }
        }
        return true;
    }

    private static int a(String str, int i) {
        while (i < str.length()) {
            char charAt = str.charAt(i);
            if ((charAt - 'A') * (charAt - 'Z') <= 0 || (charAt - 'a') * (charAt - 'z') <= 0) {
                break;
            }
            i++;
        }
        return i;
    }

    private static void a(ArrayList<c> arrayList, char c2, float[] fArr) {
        arrayList.add(new c(c2, fArr));
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0025 A[LOOP:0: B:3:0x0005->B:15:0x0025, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0028 A[EDGE_INSN: B:18:0x0028->B:16:0x0028 ?: BREAK  , SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(java.lang.String r5, int r6, com.transitionseverywhere.f.b r7) {
        /*
            r0 = 0
            r7.f9663b = r0
            r0 = r6
            r1 = 0
        L_0x0005:
            int r2 = r5.length()
            if (r0 >= r2) goto L_0x0028
            char r2 = r5.charAt(r0)
            r3 = 32
            r4 = 1
            if (r2 == r3) goto L_0x0021
            r3 = 44
            if (r2 == r3) goto L_0x0021
            r3 = 45
            if (r2 == r3) goto L_0x001d
            goto L_0x0022
        L_0x001d:
            if (r0 == r6) goto L_0x0022
            r7.f9663b = r4
        L_0x0021:
            r1 = 1
        L_0x0022:
            if (r1 == 0) goto L_0x0025
            goto L_0x0028
        L_0x0025:
            int r0 = r0 + 1
            goto L_0x0005
        L_0x0028:
            r7.f9662a = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transitionseverywhere.f.a(java.lang.String, int, com.transitionseverywhere.f$b):void");
    }
}
