package a.b.v.d;

import a.b.a.g0;
import a.b.a.k;
import a.b.a.l0;
import a.b.a.q;
import a.b.a.w0;
import a.b.a.x;
import android.graphics.Color;
import com.pgl.sys.ces.out.ISdkLite;
import com.yalantis.ucrop.view.CropImageView;
import java.util.Objects;

/* compiled from: ColorUtils.java */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private static final double f332a = 95.047d;

    /* renamed from: b  reason: collision with root package name */
    private static final double f333b = 100.0d;

    /* renamed from: c  reason: collision with root package name */
    private static final double f334c = 108.883d;

    /* renamed from: d  reason: collision with root package name */
    private static final double f335d = 0.008856d;

    /* renamed from: e  reason: collision with root package name */
    private static final double f336e = 903.3d;

    /* renamed from: f  reason: collision with root package name */
    private static final int f337f = 10;

    /* renamed from: g  reason: collision with root package name */
    private static final int f338g = 1;

    /* renamed from: h  reason: collision with root package name */
    private static final ThreadLocal<double[]> f339h = new ThreadLocal<>();

    private b() {
    }

    private static int a(int i2, int i3, int i4) {
        return i2 < i3 ? i3 : i2 > i4 ? i4 : i2;
    }

    @l0(26)
    @g0
    public static Color a(@g0 Color color, @g0 Color color2) {
        if (Objects.equals(color.getModel(), color2.getModel())) {
            if (!Objects.equals(color2.getColorSpace(), color.getColorSpace())) {
                color = color.convert(color2.getColorSpace());
            }
            float[] components = color.getComponents();
            float[] components2 = color2.getComponents();
            float alpha = color.alpha();
            float alpha2 = color2.alpha() * (1.0f - alpha);
            int componentCount = color2.getComponentCount() - 1;
            components2[componentCount] = alpha + alpha2;
            if (components2[componentCount] > CropImageView.DEFAULT_ASPECT_RATIO) {
                alpha /= components2[componentCount];
                alpha2 /= components2[componentCount];
            }
            for (int i2 = 0; i2 < componentCount; i2++) {
                components2[i2] = (components[i2] * alpha) + (components2[i2] * alpha2);
            }
            return Color.valueOf(components2, color2.getColorSpace());
        }
        throw new IllegalArgumentException("Color models must match (" + color.getModel() + " vs. " + color2.getModel() + ")");
    }

    private static float b(float f2, float f3, float f4) {
        return f2 < f3 ? f3 : f2 > f4 ? f4 : f2;
    }

    private static int b(int i2, int i3) {
        return 255 - (((255 - i3) * (255 - i2)) / ISdkLite.REGION_UNSET);
    }

    public static int c(@k int i2, @k int i3) {
        int alpha = Color.alpha(i3);
        int alpha2 = Color.alpha(i2);
        int b2 = b(alpha2, alpha);
        return Color.argb(b2, a(Color.red(i2), alpha2, Color.red(i3), alpha, b2), a(Color.green(i2), alpha2, Color.green(i3), alpha, b2), a(Color.blue(i2), alpha2, Color.blue(i3), alpha, b2));
    }

    @k
    public static int d(@k int i2, @x(from = 0, to = 255) int i3) {
        if (i3 >= 0 && i3 <= 255) {
            return (i2 & 16777215) | (i3 << 24);
        }
        throw new IllegalArgumentException("alpha must be between 0 and 255.");
    }

    public static int b(@k int i2, @k int i3, float f2) {
        int alpha = Color.alpha(i3);
        int i4 = ISdkLite.REGION_UNSET;
        if (alpha == 255) {
            double d2 = f2;
            if (a(d(i2, ISdkLite.REGION_UNSET), i3) < d2) {
                return -1;
            }
            int i5 = 0;
            for (int i6 = 0; i6 <= 10 && i4 - i5 > 1; i6++) {
                int i7 = (i5 + i4) / 2;
                if (a(d(i2, i7), i3) < d2) {
                    i5 = i7;
                } else {
                    i4 = i7;
                }
            }
            return i4;
        }
        throw new IllegalArgumentException("background can not be translucent: #" + Integer.toHexString(i3));
    }

    public static void b(@k int i2, @g0 double[] dArr) {
        b(Color.red(i2), Color.green(i2), Color.blue(i2), dArr);
    }

    public static void b(@x(from = 0, to = 255) int i2, @x(from = 0, to = 255) int i3, @x(from = 0, to = 255) int i4, @g0 double[] dArr) {
        if (dArr.length == 3) {
            double d2 = i2;
            Double.isNaN(d2);
            double d3 = d2 / 255.0d;
            double pow = d3 < 0.04045d ? d3 / 12.92d : Math.pow((d3 + 0.055d) / 1.055d, 2.4d);
            double d4 = i3;
            Double.isNaN(d4);
            double d5 = d4 / 255.0d;
            double pow2 = d5 < 0.04045d ? d5 / 12.92d : Math.pow((d5 + 0.055d) / 1.055d, 2.4d);
            double d6 = i4;
            Double.isNaN(d6);
            double d7 = d6 / 255.0d;
            double pow3 = d7 < 0.04045d ? d7 / 12.92d : Math.pow((d7 + 0.055d) / 1.055d, 2.4d);
            dArr[0] = ((0.4124d * pow) + (0.3576d * pow2) + (0.1805d * pow3)) * f333b;
            dArr[1] = ((0.2126d * pow) + (0.7152d * pow2) + (0.0722d * pow3)) * f333b;
            dArr[2] = ((pow * 0.0193d) + (pow2 * 0.1192d) + (pow3 * 0.9505d)) * f333b;
            return;
        }
        throw new IllegalArgumentException("outXyz must have a length of 3.");
    }

    private static int a(int i2, int i3, int i4, int i5, int i6) {
        if (i6 == 0) {
            return 0;
        }
        return (((i2 * ISdkLite.REGION_UNSET) * i3) + ((i4 * i5) * (255 - i3))) / (i6 * ISdkLite.REGION_UNSET);
    }

    @q(from = 0.0d, to = 1.0d)
    public static double a(@k int i2) {
        double[] a2 = a();
        b(i2, a2);
        return a2[1] / f333b;
    }

    public static double a(@k int i2, @k int i3) {
        if (Color.alpha(i3) == 255) {
            if (Color.alpha(i2) < 255) {
                i2 = c(i2, i3);
            }
            double a2 = a(i2) + 0.05d;
            double a3 = a(i3) + 0.05d;
            return Math.max(a2, a3) / Math.min(a2, a3);
        }
        throw new IllegalArgumentException("background can not be translucent: #" + Integer.toHexString(i3));
    }

    public static void b(@q(from = 0.0d, to = 95.047d) double d2, @q(from = 0.0d, to = 100.0d) double d3, @q(from = 0.0d, to = 108.883d) double d4, @g0 double[] dArr) {
        if (dArr.length == 3) {
            double a2 = a(d2 / f332a);
            double a3 = a(d3 / f333b);
            double a4 = a(d4 / f334c);
            dArr[0] = Math.max(0.0d, (116.0d * a3) - 16.0d);
            dArr[1] = (a2 - a3) * 500.0d;
            dArr[2] = (a3 - a4) * 200.0d;
            return;
        }
        throw new IllegalArgumentException("outLab must have a length of 3.");
    }

    public static void a(@x(from = 0, to = 255) int i2, @x(from = 0, to = 255) int i3, @x(from = 0, to = 255) int i4, @g0 float[] fArr) {
        float f2;
        float f3;
        float f4 = i2 / 255.0f;
        float f5 = i3 / 255.0f;
        float f6 = i4 / 255.0f;
        float max = Math.max(f4, Math.max(f5, f6));
        float min = Math.min(f4, Math.min(f5, f6));
        float f7 = max - min;
        float f8 = (max + min) / 2.0f;
        if (max == min) {
            f3 = CropImageView.DEFAULT_ASPECT_RATIO;
            f2 = CropImageView.DEFAULT_ASPECT_RATIO;
        } else {
            f3 = max == f4 ? ((f5 - f6) / f7) % 6.0f : max == f5 ? ((f6 - f4) / f7) + 2.0f : ((f4 - f5) / f7) + 4.0f;
            f2 = f7 / (1.0f - Math.abs((2.0f * f8) - 1.0f));
        }
        float f9 = (f3 * 60.0f) % 360.0f;
        if (f9 < CropImageView.DEFAULT_ASPECT_RATIO) {
            f9 += 360.0f;
        }
        fArr[0] = b(f9, (float) CropImageView.DEFAULT_ASPECT_RATIO, 360.0f);
        fArr[1] = b(f2, (float) CropImageView.DEFAULT_ASPECT_RATIO, 1.0f);
        fArr[2] = b(f8, (float) CropImageView.DEFAULT_ASPECT_RATIO, 1.0f);
    }

    @k
    public static int b(@q(from = 0.0d, to = 95.047d) double d2, @q(from = 0.0d, to = 100.0d) double d3, @q(from = 0.0d, to = 108.883d) double d4) {
        double d5 = (((3.2406d * d2) + ((-1.5372d) * d3)) + ((-0.4986d) * d4)) / f333b;
        double d6 = ((((-0.9689d) * d2) + (1.8758d * d3)) + (0.0415d * d4)) / f333b;
        double d7 = (((0.0557d * d2) + ((-0.204d) * d3)) + (1.057d * d4)) / f333b;
        return Color.rgb(a((int) Math.round((d5 > 0.0031308d ? (Math.pow(d5, 0.4166666666666667d) * 1.055d) - 0.055d : d5 * 12.92d) * 255.0d), 0, (int) ISdkLite.REGION_UNSET), a((int) Math.round((d6 > 0.0031308d ? (Math.pow(d6, 0.4166666666666667d) * 1.055d) - 0.055d : d6 * 12.92d) * 255.0d), 0, (int) ISdkLite.REGION_UNSET), a((int) Math.round((d7 > 0.0031308d ? (Math.pow(d7, 0.4166666666666667d) * 1.055d) - 0.055d : d7 * 12.92d) * 255.0d), 0, (int) ISdkLite.REGION_UNSET));
    }

    public static void a(@k int i2, @g0 float[] fArr) {
        a(Color.red(i2), Color.green(i2), Color.blue(i2), fArr);
    }

    @k
    public static int a(@g0 float[] fArr) {
        int i2;
        int i3;
        int i4;
        float f2 = fArr[0];
        float f3 = fArr[1];
        float f4 = fArr[2];
        float abs = (1.0f - Math.abs((f4 * 2.0f) - 1.0f)) * f3;
        float f5 = f4 - (0.5f * abs);
        float abs2 = (1.0f - Math.abs(((f2 / 60.0f) % 2.0f) - 1.0f)) * abs;
        switch (((int) f2) / 60) {
            case 0:
                i4 = Math.round((abs + f5) * 255.0f);
                i3 = Math.round((abs2 + f5) * 255.0f);
                i2 = Math.round(f5 * 255.0f);
                break;
            case 1:
                i4 = Math.round((abs2 + f5) * 255.0f);
                i3 = Math.round((abs + f5) * 255.0f);
                i2 = Math.round(f5 * 255.0f);
                break;
            case 2:
                i4 = Math.round(f5 * 255.0f);
                i3 = Math.round((abs + f5) * 255.0f);
                i2 = Math.round((abs2 + f5) * 255.0f);
                break;
            case 3:
                i4 = Math.round(f5 * 255.0f);
                i3 = Math.round((abs2 + f5) * 255.0f);
                i2 = Math.round((abs + f5) * 255.0f);
                break;
            case 4:
                i4 = Math.round((abs2 + f5) * 255.0f);
                i3 = Math.round(f5 * 255.0f);
                i2 = Math.round((abs + f5) * 255.0f);
                break;
            case 5:
            case 6:
                i4 = Math.round((abs + f5) * 255.0f);
                i3 = Math.round(f5 * 255.0f);
                i2 = Math.round((abs2 + f5) * 255.0f);
                break;
            default:
                i2 = 0;
                i4 = 0;
                i3 = 0;
                break;
        }
        return Color.rgb(a(i4, 0, (int) ISdkLite.REGION_UNSET), a(i3, 0, (int) ISdkLite.REGION_UNSET), a(i2, 0, (int) ISdkLite.REGION_UNSET));
    }

    public static void a(@k int i2, @g0 double[] dArr) {
        a(Color.red(i2), Color.green(i2), Color.blue(i2), dArr);
    }

    public static void a(@x(from = 0, to = 255) int i2, @x(from = 0, to = 255) int i3, @x(from = 0, to = 255) int i4, @g0 double[] dArr) {
        b(i2, i3, i4, dArr);
        b(dArr[0], dArr[1], dArr[2], dArr);
    }

    public static void a(@q(from = 0.0d, to = 100.0d) double d2, @q(from = -128.0d, to = 127.0d) double d3, @q(from = -128.0d, to = 127.0d) double d4, @g0 double[] dArr) {
        double d5 = (d2 + 16.0d) / 116.0d;
        double d6 = (d3 / 500.0d) + d5;
        double d7 = d5 - (d4 / 200.0d);
        double pow = Math.pow(d6, 3.0d);
        if (pow <= f335d) {
            pow = ((d6 * 116.0d) - 16.0d) / f336e;
        }
        double pow2 = d2 > 7.9996247999999985d ? Math.pow(d5, 3.0d) : d2 / f336e;
        double pow3 = Math.pow(d7, 3.0d);
        if (pow3 <= f335d) {
            pow3 = ((d7 * 116.0d) - 16.0d) / f336e;
        }
        dArr[0] = pow * f332a;
        dArr[1] = pow2 * f333b;
        dArr[2] = pow3 * f334c;
    }

    @k
    public static int a(@q(from = 0.0d, to = 100.0d) double d2, @q(from = -128.0d, to = 127.0d) double d3, @q(from = -128.0d, to = 127.0d) double d4) {
        double[] a2 = a();
        a(d2, d3, d4, a2);
        return b(a2[0], a2[1], a2[2]);
    }

    public static double a(@g0 double[] dArr, @g0 double[] dArr2) {
        return Math.sqrt(Math.pow(dArr[0] - dArr2[0], 2.0d) + Math.pow(dArr[1] - dArr2[1], 2.0d) + Math.pow(dArr[2] - dArr2[2], 2.0d));
    }

    private static double a(double d2) {
        return d2 > f335d ? Math.pow(d2, 0.3333333333333333d) : ((d2 * f336e) + 16.0d) / 116.0d;
    }

    @k
    public static int a(@k int i2, @k int i3, @q(from = 0.0d, to = 1.0d) float f2) {
        float f3 = 1.0f - f2;
        return Color.argb((int) ((Color.alpha(i2) * f3) + (Color.alpha(i3) * f2)), (int) ((Color.red(i2) * f3) + (Color.red(i3) * f2)), (int) ((Color.green(i2) * f3) + (Color.green(i3) * f2)), (int) ((Color.blue(i2) * f3) + (Color.blue(i3) * f2)));
    }

    public static void a(@g0 float[] fArr, @g0 float[] fArr2, @q(from = 0.0d, to = 1.0d) float f2, @g0 float[] fArr3) {
        if (fArr3.length == 3) {
            float f3 = 1.0f - f2;
            fArr3[0] = a(fArr[0], fArr2[0], f2);
            fArr3[1] = (fArr[1] * f3) + (fArr2[1] * f2);
            fArr3[2] = (fArr[2] * f3) + (fArr2[2] * f2);
            return;
        }
        throw new IllegalArgumentException("result must have a length of 3.");
    }

    public static void a(@g0 double[] dArr, @g0 double[] dArr2, @q(from = 0.0d, to = 1.0d) double d2, @g0 double[] dArr3) {
        if (dArr3.length == 3) {
            double d3 = 1.0d - d2;
            dArr3[0] = (dArr[0] * d3) + (dArr2[0] * d2);
            dArr3[1] = (dArr[1] * d3) + (dArr2[1] * d2);
            dArr3[2] = (dArr[2] * d3) + (dArr2[2] * d2);
            return;
        }
        throw new IllegalArgumentException("outResult must have a length of 3.");
    }

    @w0
    static float a(float f2, float f3, float f4) {
        if (Math.abs(f3 - f2) > 180.0f) {
            if (f3 > f2) {
                f2 += 360.0f;
            } else {
                f3 += 360.0f;
            }
        }
        return (f2 + ((f3 - f2) * f4)) % 360.0f;
    }

    private static double[] a() {
        double[] dArr = f339h.get();
        if (dArr != null) {
            return dArr;
        }
        double[] dArr2 = new double[3];
        f339h.set(dArr2);
        return dArr2;
    }
}
