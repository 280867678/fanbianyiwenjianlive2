package a.b.v.d;

import a.b.a.o0;
import android.graphics.Path;
import android.util.Log;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;

/* compiled from: PathParser.java */
@o0({o0.a.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    private static final String f343a = "PathParser";

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: PathParser.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        int f344a;

        /* renamed from: b  reason: collision with root package name */
        boolean f345b;

        a() {
        }
    }

    private d() {
    }

    static float[] a(float[] fArr, int i2, int i3) {
        if (i2 <= i3) {
            int length = fArr.length;
            if (i2 < 0 || i2 > length) {
                throw new ArrayIndexOutOfBoundsException();
            }
            int i4 = i3 - i2;
            int min = Math.min(i4, length - i2);
            float[] fArr2 = new float[i4];
            System.arraycopy(fArr, i2, fArr2, 0, min);
            return fArr2;
        }
        throw new IllegalArgumentException();
    }

    public static Path b(String str) {
        Path path = new Path();
        b[] a2 = a(str);
        if (a2 == null) {
            return null;
        }
        try {
            b.a(a2, path);
            return path;
        } catch (RuntimeException e2) {
            throw new RuntimeException("Error in parsing " + str, e2);
        }
    }

    private static float[] c(String str) {
        if (str.charAt(0) == 'z' || str.charAt(0) == 'Z') {
            return new float[0];
        }
        try {
            float[] fArr = new float[str.length()];
            a aVar = new a();
            int length = str.length();
            int i2 = 1;
            int i3 = 0;
            while (i2 < length) {
                a(str, i2, aVar);
                int i4 = aVar.f344a;
                if (i2 < i4) {
                    i3++;
                    fArr[i3] = Float.parseFloat(str.substring(i2, i4));
                }
                i2 = aVar.f345b ? i4 : i4 + 1;
            }
            return a(fArr, 0, i3);
        } catch (NumberFormatException e2) {
            throw new RuntimeException("error in parsing \"" + str + "\"", e2);
        }
    }

    /* compiled from: PathParser.java */
    /* loaded from: classes.dex */
    public static class b {
        @o0({o0.a.LIBRARY_GROUP})

        /* renamed from: a  reason: collision with root package name */
        public char f346a;
        @o0({o0.a.LIBRARY_GROUP})

        /* renamed from: b  reason: collision with root package name */
        public float[] f347b;

        b(char c2, float[] fArr) {
            this.f346a = c2;
            this.f347b = fArr;
        }

        public static void a(b[] bVarArr, Path path) {
            float[] fArr = new float[6];
            char c2 = 'm';
            for (int i2 = 0; i2 < bVarArr.length; i2++) {
                a(path, fArr, c2, bVarArr[i2].f346a, bVarArr[i2].f347b);
                c2 = bVarArr[i2].f346a;
            }
        }

        b(b bVar) {
            this.f346a = bVar.f346a;
            float[] fArr = bVar.f347b;
            this.f347b = d.a(fArr, 0, fArr.length);
        }

        public void a(b bVar, b bVar2, float f2) {
            int i2 = 0;
            while (true) {
                float[] fArr = bVar.f347b;
                if (i2 < fArr.length) {
                    this.f347b[i2] = (fArr[i2] * (1.0f - f2)) + (bVar2.f347b[i2] * f2);
                    i2++;
                } else {
                    return;
                }
            }
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        private static void a(Path path, float[] fArr, char c2, char c3, float[] fArr2) {
            int i2;
            int i3;
            float f2;
            float f3;
            float f4;
            float f5;
            float f6;
            float f7;
            char c4 = c3;
            float f8 = fArr[0];
            float f9 = fArr[1];
            float f10 = fArr[2];
            float f11 = fArr[3];
            float f12 = fArr[4];
            float f13 = fArr[5];
            switch (c4) {
                case 'A':
                case 'a':
                    i2 = 7;
                    break;
                case 'C':
                case 'c':
                    i2 = 6;
                    break;
                case 'H':
                case 'V':
                case 'h':
                case 'v':
                    i2 = 1;
                    break;
                case 'L':
                case 'M':
                case 'T':
                case 'l':
                case 'm':
                case 't':
                default:
                    i2 = 2;
                    break;
                case 'Q':
                case 'S':
                case 'q':
                case 's':
                    i2 = 4;
                    break;
                case 'Z':
                case 'z':
                    path.close();
                    path.moveTo(f12, f13);
                    f8 = f12;
                    f10 = f8;
                    f9 = f13;
                    f11 = f9;
                    i2 = 2;
                    break;
            }
            float f14 = f12;
            float f15 = f13;
            int i4 = 0;
            char c5 = c2;
            while (i4 < fArr2.length) {
                if (c4 != 'A') {
                    if (c4 == 'C') {
                        i3 = i4;
                        int i5 = i3 + 2;
                        int i6 = i3 + 3;
                        int i7 = i3 + 4;
                        int i8 = i3 + 5;
                        path.cubicTo(fArr2[i3 + 0], fArr2[i3 + 1], fArr2[i5], fArr2[i6], fArr2[i7], fArr2[i8]);
                        f8 = fArr2[i7];
                        float f16 = fArr2[i8];
                        float f17 = fArr2[i5];
                        float f18 = fArr2[i6];
                        f9 = f16;
                        f11 = f18;
                        f10 = f17;
                    } else if (c4 == 'H') {
                        i3 = i4;
                        int i9 = i3 + 0;
                        path.lineTo(fArr2[i9], f9);
                        f8 = fArr2[i9];
                    } else if (c4 == 'Q') {
                        i3 = i4;
                        int i10 = i3 + 0;
                        int i11 = i3 + 1;
                        int i12 = i3 + 2;
                        int i13 = i3 + 3;
                        path.quadTo(fArr2[i10], fArr2[i11], fArr2[i12], fArr2[i13]);
                        float f19 = fArr2[i10];
                        float f20 = fArr2[i11];
                        f8 = fArr2[i12];
                        f9 = fArr2[i13];
                        f10 = f19;
                        f11 = f20;
                    } else if (c4 == 'V') {
                        i3 = i4;
                        int i14 = i3 + 0;
                        path.lineTo(f8, fArr2[i14]);
                        f9 = fArr2[i14];
                    } else if (c4 != 'a') {
                        if (c4 != 'c') {
                            if (c4 == 'h') {
                                int i15 = i4 + 0;
                                path.rLineTo(fArr2[i15], CropImageView.DEFAULT_ASPECT_RATIO);
                                f8 += fArr2[i15];
                            } else if (c4 != 'q') {
                                if (c4 == 'v') {
                                    int i16 = i4 + 0;
                                    path.rLineTo(CropImageView.DEFAULT_ASPECT_RATIO, fArr2[i16]);
                                    f3 = fArr2[i16];
                                } else if (c4 == 'L') {
                                    int i17 = i4 + 0;
                                    int i18 = i4 + 1;
                                    path.lineTo(fArr2[i17], fArr2[i18]);
                                    f8 = fArr2[i17];
                                    f9 = fArr2[i18];
                                } else if (c4 == 'M') {
                                    int i19 = i4 + 0;
                                    f8 = fArr2[i19];
                                    int i20 = i4 + 1;
                                    f9 = fArr2[i20];
                                    if (i4 > 0) {
                                        path.lineTo(fArr2[i19], fArr2[i20]);
                                    } else {
                                        path.moveTo(fArr2[i19], fArr2[i20]);
                                        f15 = f9;
                                        f14 = f8;
                                    }
                                } else if (c4 == 'S') {
                                    if (c5 == 'c' || c5 == 's' || c5 == 'C' || c5 == 'S') {
                                        f8 = (f8 * 2.0f) - f10;
                                        f9 = (f9 * 2.0f) - f11;
                                    }
                                    int i21 = i4 + 0;
                                    int i22 = i4 + 1;
                                    int i23 = i4 + 2;
                                    int i24 = i4 + 3;
                                    path.cubicTo(f8, f9, fArr2[i21], fArr2[i22], fArr2[i23], fArr2[i24]);
                                    f10 = fArr2[i21];
                                    f11 = fArr2[i22];
                                    f8 = fArr2[i23];
                                    f9 = fArr2[i24];
                                } else if (c4 == 'T') {
                                    if (c5 == 'q' || c5 == 't' || c5 == 'Q' || c5 == 'T') {
                                        f8 = (f8 * 2.0f) - f10;
                                        f9 = (f9 * 2.0f) - f11;
                                    }
                                    int i25 = i4 + 0;
                                    int i26 = i4 + 1;
                                    path.quadTo(f8, f9, fArr2[i25], fArr2[i26]);
                                    float f21 = fArr2[i25];
                                    float f22 = fArr2[i26];
                                    f11 = f9;
                                    f10 = f8;
                                    i3 = i4;
                                    f8 = f21;
                                    f9 = f22;
                                } else if (c4 == 'l') {
                                    int i27 = i4 + 0;
                                    int i28 = i4 + 1;
                                    path.rLineTo(fArr2[i27], fArr2[i28]);
                                    f8 += fArr2[i27];
                                    f3 = fArr2[i28];
                                } else if (c4 == 'm') {
                                    int i29 = i4 + 0;
                                    f8 += fArr2[i29];
                                    int i30 = i4 + 1;
                                    f9 += fArr2[i30];
                                    if (i4 > 0) {
                                        path.rLineTo(fArr2[i29], fArr2[i30]);
                                    } else {
                                        path.rMoveTo(fArr2[i29], fArr2[i30]);
                                        f15 = f9;
                                        f14 = f8;
                                    }
                                } else if (c4 == 's') {
                                    if (c5 == 'c' || c5 == 's' || c5 == 'C' || c5 == 'S') {
                                        f5 = f8 - f10;
                                        f4 = f9 - f11;
                                    } else {
                                        f5 = CropImageView.DEFAULT_ASPECT_RATIO;
                                        f4 = CropImageView.DEFAULT_ASPECT_RATIO;
                                    }
                                    int i31 = i4 + 0;
                                    int i32 = i4 + 1;
                                    int i33 = i4 + 2;
                                    int i34 = i4 + 3;
                                    path.rCubicTo(f5, f4, fArr2[i31], fArr2[i32], fArr2[i33], fArr2[i34]);
                                    f10 = fArr2[i31] + f8;
                                    f11 = fArr2[i32] + f9;
                                    f8 += fArr2[i33];
                                    f2 = fArr2[i34];
                                } else if (c4 == 't') {
                                    if (c5 == 'q' || c5 == 't' || c5 == 'Q' || c5 == 'T') {
                                        f6 = f8 - f10;
                                        f7 = f9 - f11;
                                    } else {
                                        f7 = CropImageView.DEFAULT_ASPECT_RATIO;
                                        f6 = CropImageView.DEFAULT_ASPECT_RATIO;
                                    }
                                    int i35 = i4 + 0;
                                    int i36 = i4 + 1;
                                    path.rQuadTo(f6, f7, fArr2[i35], fArr2[i36]);
                                    f10 = f6 + f8;
                                    f11 = f7 + f9;
                                    f8 += fArr2[i35];
                                    f9 += fArr2[i36];
                                }
                                f9 += f3;
                            } else {
                                int i37 = i4 + 0;
                                int i38 = i4 + 1;
                                int i39 = i4 + 2;
                                int i40 = i4 + 3;
                                path.rQuadTo(fArr2[i37], fArr2[i38], fArr2[i39], fArr2[i40]);
                                f10 = fArr2[i37] + f8;
                                f11 = fArr2[i38] + f9;
                                f8 += fArr2[i39];
                                f2 = fArr2[i40];
                            }
                            i3 = i4;
                        } else {
                            int i41 = i4 + 2;
                            int i42 = i4 + 3;
                            int i43 = i4 + 4;
                            int i44 = i4 + 5;
                            path.rCubicTo(fArr2[i4 + 0], fArr2[i4 + 1], fArr2[i41], fArr2[i42], fArr2[i43], fArr2[i44]);
                            f10 = fArr2[i41] + f8;
                            f11 = fArr2[i42] + f9;
                            f8 += fArr2[i43];
                            f2 = fArr2[i44];
                        }
                        f9 += f2;
                        i3 = i4;
                    } else {
                        int i45 = i4 + 5;
                        int i46 = i4 + 6;
                        i3 = i4;
                        a(path, f8, f9, fArr2[i45] + f8, fArr2[i46] + f9, fArr2[i4 + 0], fArr2[i4 + 1], fArr2[i4 + 2], fArr2[i4 + 3] != CropImageView.DEFAULT_ASPECT_RATIO, fArr2[i4 + 4] != CropImageView.DEFAULT_ASPECT_RATIO);
                        f8 += fArr2[i45];
                        f9 += fArr2[i46];
                    }
                    i4 = i3 + i2;
                    c5 = c3;
                    c4 = c5;
                } else {
                    i3 = i4;
                    int i47 = i3 + 5;
                    int i48 = i3 + 6;
                    a(path, f8, f9, fArr2[i47], fArr2[i48], fArr2[i3 + 0], fArr2[i3 + 1], fArr2[i3 + 2], fArr2[i3 + 3] != CropImageView.DEFAULT_ASPECT_RATIO, fArr2[i3 + 4] != CropImageView.DEFAULT_ASPECT_RATIO);
                    f8 = fArr2[i47];
                    f9 = fArr2[i48];
                }
                f11 = f9;
                f10 = f8;
                i4 = i3 + i2;
                c5 = c3;
                c4 = c5;
            }
            fArr[0] = f8;
            fArr[1] = f9;
            fArr[2] = f10;
            fArr[3] = f11;
            fArr[4] = f14;
            fArr[5] = f15;
        }

        private static void a(Path path, float f2, float f3, float f4, float f5, float f6, float f7, float f8, boolean z, boolean z2) {
            double d2;
            double d3;
            double radians = Math.toRadians(f8);
            double cos = Math.cos(radians);
            double sin = Math.sin(radians);
            double d4 = f2;
            Double.isNaN(d4);
            double d5 = d4 * cos;
            double d6 = f3;
            Double.isNaN(d6);
            double d7 = f6;
            Double.isNaN(d7);
            double d8 = (d5 + (d6 * sin)) / d7;
            double d9 = -f2;
            Double.isNaN(d9);
            Double.isNaN(d6);
            double d10 = f7;
            Double.isNaN(d10);
            double d11 = ((d9 * sin) + (d6 * cos)) / d10;
            double d12 = f4;
            Double.isNaN(d12);
            double d13 = f5;
            Double.isNaN(d13);
            Double.isNaN(d7);
            double d14 = ((d12 * cos) + (d13 * sin)) / d7;
            double d15 = -f4;
            Double.isNaN(d15);
            Double.isNaN(d13);
            Double.isNaN(d10);
            double d16 = ((d15 * sin) + (d13 * cos)) / d10;
            double d17 = d8 - d14;
            double d18 = d11 - d16;
            double d19 = (d8 + d14) / 2.0d;
            double d20 = (d11 + d16) / 2.0d;
            double d21 = (d17 * d17) + (d18 * d18);
            if (d21 == 0.0d) {
                Log.w(d.f343a, " Points are coincident");
                return;
            }
            double d22 = (1.0d / d21) - 0.25d;
            if (d22 < 0.0d) {
                Log.w(d.f343a, "Points are too far apart " + d21);
                float sqrt = (float) (Math.sqrt(d21) / 1.99999d);
                a(path, f2, f3, f4, f5, f6 * sqrt, f7 * sqrt, f8, z, z2);
                return;
            }
            double sqrt2 = Math.sqrt(d22);
            double d23 = d17 * sqrt2;
            double d24 = sqrt2 * d18;
            if (z == z2) {
                d3 = d19 - d24;
                d2 = d20 + d23;
            } else {
                d3 = d19 + d24;
                d2 = d20 - d23;
            }
            double atan2 = Math.atan2(d11 - d2, d8 - d3);
            double atan22 = Math.atan2(d16 - d2, d14 - d3) - atan2;
            if (z2 != (atan22 >= 0.0d)) {
                atan22 = atan22 > 0.0d ? atan22 - 6.283185307179586d : atan22 + 6.283185307179586d;
            }
            Double.isNaN(d7);
            double d25 = d3 * d7;
            Double.isNaN(d10);
            double d26 = d2 * d10;
            a(path, (d25 * cos) - (d26 * sin), (d25 * sin) + (d26 * cos), d7, d10, d4, d6, radians, atan2, atan22);
        }

        private static void a(Path path, double d2, double d3, double d4, double d5, double d6, double d7, double d8, double d9, double d10) {
            double d11 = d4;
            int ceil = (int) Math.ceil(Math.abs((d10 * 4.0d) / 3.141592653589793d));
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
            double d19 = ceil;
            Double.isNaN(d19);
            double d20 = d10 / d19;
            double d21 = d6;
            double d22 = d7;
            int i2 = 0;
            double d23 = d9;
            while (i2 < ceil) {
                double d24 = d23 + d20;
                double sin3 = Math.sin(d24);
                double cos3 = Math.cos(d24);
                double d25 = (d2 + ((d11 * cos) * cos3)) - (d14 * sin3);
                double d26 = d3 + (d11 * sin * cos3) + (d17 * sin3);
                double d27 = (d13 * sin3) - (d14 * cos3);
                double d28 = (sin3 * d16) + (cos3 * d17);
                double d29 = d24 - d23;
                double tan = Math.tan(d29 / 2.0d);
                double sin4 = (Math.sin(d29) * (Math.sqrt(((tan * 3.0d) * tan) + 4.0d) - 1.0d)) / 3.0d;
                path.rLineTo(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO);
                path.cubicTo((float) (d21 + (d15 * sin4)), (float) (d22 + (d18 * sin4)), (float) (d25 - (sin4 * d27)), (float) (d26 - (sin4 * d28)), (float) d25, (float) d26);
                i2++;
                d20 = d20;
                ceil = ceil;
                sin = sin;
                d22 = d26;
                d16 = d16;
                d23 = d24;
                d18 = d28;
                d15 = d27;
                cos = cos;
                d11 = d4;
                d21 = d25;
            }
        }
    }

    public static void b(b[] bVarArr, b[] bVarArr2) {
        for (int i2 = 0; i2 < bVarArr2.length; i2++) {
            bVarArr[i2].f346a = bVarArr2[i2].f346a;
            for (int i3 = 0; i3 < bVarArr2[i2].f347b.length; i3++) {
                bVarArr[i2].f347b[i3] = bVarArr2[i2].f347b[i3];
            }
        }
    }

    public static b[] a(String str) {
        if (str == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int i2 = 1;
        int i3 = 0;
        while (i2 < str.length()) {
            int a2 = a(str, i2);
            String trim = str.substring(i3, a2).trim();
            if (trim.length() > 0) {
                a(arrayList, trim.charAt(0), c(trim));
            }
            i2 = a2 + 1;
            i3 = a2;
        }
        if (i2 - i3 == 1 && i3 < str.length()) {
            a(arrayList, str.charAt(i3), new float[0]);
        }
        return (b[]) arrayList.toArray(new b[arrayList.size()]);
    }

    public static b[] a(b[] bVarArr) {
        if (bVarArr == null) {
            return null;
        }
        b[] bVarArr2 = new b[bVarArr.length];
        for (int i2 = 0; i2 < bVarArr.length; i2++) {
            bVarArr2[i2] = new b(bVarArr[i2]);
        }
        return bVarArr2;
    }

    public static boolean a(b[] bVarArr, b[] bVarArr2) {
        if (bVarArr == null || bVarArr2 == null || bVarArr.length != bVarArr2.length) {
            return false;
        }
        for (int i2 = 0; i2 < bVarArr.length; i2++) {
            if (!(bVarArr[i2].f346a == bVarArr2[i2].f346a && bVarArr[i2].f347b.length == bVarArr2[i2].f347b.length)) {
                return false;
            }
        }
        return true;
    }

    private static int a(String str, int i2) {
        while (i2 < str.length()) {
            char charAt = str.charAt(i2);
            if (((charAt - 'A') * (charAt - 'Z') <= 0 || (charAt - 'a') * (charAt - 'z') <= 0) && charAt != 'e' && charAt != 'E') {
                return i2;
            }
            i2++;
        }
        return i2;
    }

    private static void a(ArrayList<b> arrayList, char c2, float[] fArr) {
        arrayList.add(new b(c2, fArr));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:22:0x003a A[LOOP:0: B:3:0x0007->B:22:0x003a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x003d A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(java.lang.String r8, int r9, a.b.v.d.d.a r10) {
        /*
            r0 = 0
            r10.f345b = r0
            r1 = r9
            r2 = 0
            r3 = 0
            r4 = 0
        L_0x0007:
            int r5 = r8.length()
            if (r1 >= r5) goto L_0x003d
            char r5 = r8.charAt(r1)
            r6 = 32
            r7 = 1
            if (r5 == r6) goto L_0x0035
            r6 = 69
            if (r5 == r6) goto L_0x0033
            r6 = 101(0x65, float:1.42E-43)
            if (r5 == r6) goto L_0x0033
            switch(r5) {
                case 44: goto L_0x0035;
                case 45: goto L_0x002a;
                case 46: goto L_0x0022;
                default: goto L_0x0021;
            }
        L_0x0021:
            goto L_0x0031
        L_0x0022:
            if (r3 != 0) goto L_0x0027
            r2 = 0
            r3 = 1
            goto L_0x0037
        L_0x0027:
            r10.f345b = r7
            goto L_0x0035
        L_0x002a:
            if (r1 == r9) goto L_0x0031
            if (r2 != 0) goto L_0x0031
            r10.f345b = r7
            goto L_0x0035
        L_0x0031:
            r2 = 0
            goto L_0x0037
        L_0x0033:
            r2 = 1
            goto L_0x0037
        L_0x0035:
            r2 = 0
            r4 = 1
        L_0x0037:
            if (r4 == 0) goto L_0x003a
            goto L_0x003d
        L_0x003a:
            int r1 = r1 + 1
            goto L_0x0007
        L_0x003d:
            r10.f344a = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: a.b.v.d.d.a(java.lang.String, int, a.b.v.d.d$a):void");
    }
}
