package androidx.constraintlayout.motion.widget;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.constraintlayout.motion.utils.Easing;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.constraintlayout.widget.ConstraintSet;
import com.lody.virtual.remote.InstalledAppInfo;
import java.util.Arrays;
import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public class MotionPaths implements Comparable<MotionPaths> {

    /* renamed from: a */
    public static String[] f1963a = {"position", "x", "y", "width", "height", "pathRotate"};

    /* renamed from: b */
    public Easing f1964b;

    /* renamed from: c */
    public int f1965c;

    /* renamed from: d */
    public float f1966d;

    /* renamed from: e */
    public float f1967e;

    /* renamed from: f */
    public float f1968f;

    /* renamed from: g */
    public float f1969g;

    /* renamed from: h */
    public float f1970h;

    /* renamed from: i */
    public float f1971i;

    /* renamed from: j */
    public float f1972j;

    /* renamed from: k */
    public float f1973k;

    /* renamed from: l */
    public int f1974l;

    /* renamed from: m */
    public LinkedHashMap<String, ConstraintAttribute> f1975m;

    /* renamed from: n */
    public int f1976n;

    /* renamed from: o */
    public double[] f1977o;

    /* renamed from: p */
    public double[] f1978p;

    public MotionPaths() {
        this.f1965c = 0;
        this.f1972j = Float.NaN;
        this.f1973k = Float.NaN;
        this.f1974l = Key.f1665a;
        this.f1975m = new LinkedHashMap<>();
        this.f1976n = 0;
        this.f1977o = new double[18];
        this.f1978p = new double[18];
    }

    /* renamed from: a */
    public void m41083a(KeyPosition keyPosition, MotionPaths motionPaths, MotionPaths motionPaths2) {
        float f = keyPosition.f1666b / 100.0f;
        this.f1966d = f;
        this.f1965c = keyPosition.f1739j;
        float f2 = Float.isNaN(keyPosition.f1740k) ? f : keyPosition.f1740k;
        float f3 = Float.isNaN(keyPosition.f1741l) ? f : keyPosition.f1741l;
        float f4 = motionPaths2.f1970h;
        float f5 = motionPaths.f1970h;
        float f6 = motionPaths2.f1971i;
        float f7 = motionPaths.f1971i;
        this.f1967e = this.f1966d;
        float f8 = motionPaths.f1968f;
        float f9 = motionPaths.f1969g;
        float f10 = (motionPaths2.f1968f + (f4 / 2.0f)) - ((f5 / 2.0f) + f8);
        float f11 = (motionPaths2.f1969g + (f6 / 2.0f)) - (f9 + (f7 / 2.0f));
        float f12 = (f4 - f5) * f2;
        float f13 = f12 / 2.0f;
        this.f1968f = (int) ((f8 + (f10 * f)) - f13);
        float f14 = (f6 - f7) * f3;
        float f15 = f14 / 2.0f;
        this.f1969g = (int) ((f9 + (f11 * f)) - f15);
        this.f1970h = (int) (f5 + f12);
        this.f1971i = (int) (f7 + f14);
        float f16 = Float.isNaN(keyPosition.f1742m) ? f : keyPosition.f1742m;
        float f17 = 0.0f;
        float f18 = Float.isNaN(keyPosition.f1745p) ? 0.0f : keyPosition.f1745p;
        if (!Float.isNaN(keyPosition.f1743n)) {
            f = keyPosition.f1743n;
        }
        if (!Float.isNaN(keyPosition.f1744o)) {
            f17 = keyPosition.f1744o;
        }
        this.f1976n = 2;
        this.f1968f = (int) (((motionPaths.f1968f + (f16 * f10)) + (f17 * f11)) - f13);
        this.f1969g = (int) (((motionPaths.f1969g + (f10 * f18)) + (f11 * f)) - f15);
        this.f1964b = Easing.m41394a(keyPosition.f1737h);
        this.f1974l = keyPosition.f1738i;
    }

    /* renamed from: b */
    public void m41075b(KeyPosition keyPosition, MotionPaths motionPaths, MotionPaths motionPaths2) {
        float f;
        float f2;
        float f3 = keyPosition.f1666b / 100.0f;
        this.f1966d = f3;
        this.f1965c = keyPosition.f1739j;
        float f4 = Float.isNaN(keyPosition.f1740k) ? f3 : keyPosition.f1740k;
        float f5 = Float.isNaN(keyPosition.f1741l) ? f3 : keyPosition.f1741l;
        float f6 = motionPaths2.f1970h - motionPaths.f1970h;
        float f7 = motionPaths2.f1971i - motionPaths.f1971i;
        this.f1967e = this.f1966d;
        if (!Float.isNaN(keyPosition.f1742m)) {
            f3 = keyPosition.f1742m;
        }
        float f8 = motionPaths.f1968f;
        float f9 = motionPaths.f1970h;
        float f10 = motionPaths.f1969g;
        float f11 = motionPaths.f1971i;
        float f12 = (motionPaths2.f1968f + (motionPaths2.f1970h / 2.0f)) - ((f9 / 2.0f) + f8);
        float f13 = (motionPaths2.f1969g + (motionPaths2.f1971i / 2.0f)) - ((f11 / 2.0f) + f10);
        float f14 = f12 * f3;
        float f15 = (f6 * f4) / 2.0f;
        this.f1968f = (int) ((f8 + f14) - f15);
        float f16 = f3 * f13;
        float f17 = (f7 * f5) / 2.0f;
        this.f1969g = (int) ((f10 + f16) - f17);
        this.f1970h = (int) (f9 + f);
        this.f1971i = (int) (f11 + f2);
        float f18 = Float.isNaN(keyPosition.f1743n) ? 0.0f : keyPosition.f1743n;
        this.f1976n = 1;
        this.f1968f = (int) ((motionPaths.f1968f + f14) - f15);
        this.f1969g = (int) ((motionPaths.f1969g + f16) - f17);
        this.f1968f += (-f13) * f18;
        this.f1969g += f12 * f18;
        this.f1964b = Easing.m41394a(keyPosition.f1737h);
        this.f1974l = keyPosition.f1738i;
    }

    public MotionPaths(int i, int i2, KeyPosition keyPosition, MotionPaths motionPaths, MotionPaths motionPaths2) {
        this.f1965c = 0;
        this.f1972j = Float.NaN;
        this.f1973k = Float.NaN;
        this.f1974l = Key.f1665a;
        this.f1975m = new LinkedHashMap<>();
        this.f1976n = 0;
        this.f1977o = new double[18];
        this.f1978p = new double[18];
        int i3 = keyPosition.f1746q;
        if (i3 == 1) {
            m41075b(keyPosition, motionPaths, motionPaths2);
        } else if (i3 != 2) {
            m41083a(keyPosition, motionPaths, motionPaths2);
        } else {
            m41085a(i, i2, keyPosition, motionPaths, motionPaths2);
        }
    }

    /* renamed from: a */
    public void m41085a(int i, int i2, KeyPosition keyPosition, MotionPaths motionPaths, MotionPaths motionPaths2) {
        float f = keyPosition.f1666b / 100.0f;
        this.f1966d = f;
        this.f1965c = keyPosition.f1739j;
        float f2 = Float.isNaN(keyPosition.f1740k) ? f : keyPosition.f1740k;
        float f3 = Float.isNaN(keyPosition.f1741l) ? f : keyPosition.f1741l;
        float f4 = motionPaths2.f1970h;
        float f5 = motionPaths.f1970h;
        float f6 = motionPaths2.f1971i;
        float f7 = motionPaths.f1971i;
        this.f1967e = this.f1966d;
        float f8 = motionPaths.f1968f;
        float f9 = motionPaths.f1969g;
        float f10 = motionPaths2.f1968f + (f4 / 2.0f);
        float f11 = motionPaths2.f1969g + (f6 / 2.0f);
        float f12 = (f4 - f5) * f2;
        this.f1968f = (int) ((f8 + ((f10 - ((f5 / 2.0f) + f8)) * f)) - (f12 / 2.0f));
        float f13 = (f6 - f7) * f3;
        this.f1969g = (int) ((f9 + ((f11 - (f9 + (f7 / 2.0f))) * f)) - (f13 / 2.0f));
        this.f1970h = (int) (f5 + f12);
        this.f1971i = (int) (f7 + f13);
        this.f1976n = 3;
        if (!Float.isNaN(keyPosition.f1742m)) {
            this.f1968f = (int) (keyPosition.f1742m * ((int) (i - this.f1970h)));
        }
        if (!Float.isNaN(keyPosition.f1743n)) {
            this.f1969g = (int) (keyPosition.f1743n * ((int) (i2 - this.f1971i)));
        }
        this.f1964b = Easing.m41394a(keyPosition.f1737h);
        this.f1974l = keyPosition.f1738i;
    }

    /* renamed from: b */
    public void m41073b(int[] iArr, double[] dArr, float[] fArr, int i) {
        float f = this.f1968f;
        float f2 = this.f1969g;
        float f3 = this.f1970h;
        float f4 = this.f1971i;
        for (int i2 = 0; i2 < iArr.length; i2++) {
            float f5 = (float) dArr[i2];
            int i3 = iArr[i2];
            if (i3 != 0) {
                if (i3 == 1) {
                    f = f5;
                } else if (i3 == 2) {
                    f2 = f5;
                } else if (i3 == 3) {
                    f3 = f5;
                } else if (i3 == 4) {
                    f4 = f5;
                }
            }
        }
        float f6 = f3 + f;
        float f7 = f4 + f2;
        Float.isNaN(Float.NaN);
        Float.isNaN(Float.NaN);
        int i4 = i + 1;
        fArr[i] = f + 0.0f;
        int i5 = i4 + 1;
        fArr[i4] = f2 + 0.0f;
        int i6 = i5 + 1;
        fArr[i5] = f6 + 0.0f;
        int i7 = i6 + 1;
        fArr[i6] = f2 + 0.0f;
        int i8 = i7 + 1;
        fArr[i7] = f6 + 0.0f;
        int i9 = i8 + 1;
        fArr[i8] = f7 + 0.0f;
        fArr[i9] = f + 0.0f;
        fArr[i9 + 1] = f7 + 0.0f;
    }

    /* renamed from: b */
    public boolean m41074b(String str) {
        return this.f1975m.containsKey(str);
    }

    /* renamed from: a */
    public final boolean m41088a(float f, float f2) {
        return (Float.isNaN(f) || Float.isNaN(f2)) ? Float.isNaN(f) != Float.isNaN(f2) : Math.abs(f - f2) > 1.0E-6f;
    }

    /* renamed from: a */
    public void m41081a(MotionPaths motionPaths, boolean[] zArr, String[] strArr, boolean z) {
        zArr[0] = zArr[0] | m41088a(this.f1967e, motionPaths.f1967e);
        zArr[1] = zArr[1] | m41088a(this.f1968f, motionPaths.f1968f) | z;
        zArr[2] = z | m41088a(this.f1969g, motionPaths.f1969g) | zArr[2];
        zArr[3] = zArr[3] | m41088a(this.f1970h, motionPaths.f1970h);
        zArr[4] = m41088a(this.f1971i, motionPaths.f1971i) | zArr[4];
    }

    /* renamed from: a */
    public void m41076a(int[] iArr, double[] dArr, float[] fArr, int i) {
        float f = this.f1968f;
        float f2 = this.f1969g;
        float f3 = this.f1970h;
        float f4 = this.f1971i;
        for (int i2 = 0; i2 < iArr.length; i2++) {
            float f5 = (float) dArr[i2];
            int i3 = iArr[i2];
            if (i3 == 1) {
                f = f5;
            } else if (i3 == 2) {
                f2 = f5;
            } else if (i3 == 3) {
                f3 = f5;
            } else if (i3 == 4) {
                f4 = f5;
            }
        }
        fArr[i] = f + (f3 / 2.0f) + 0.0f;
        fArr[i + 1] = f2 + (f4 / 2.0f) + 0.0f;
    }

    /* renamed from: a */
    public void m41084a(View view, int[] iArr, double[] dArr, double[] dArr2, double[] dArr3) {
        float f = this.f1968f;
        float f2 = this.f1969g;
        float f3 = this.f1970h;
        float f4 = this.f1971i;
        if (iArr.length != 0 && this.f1977o.length <= iArr[iArr.length - 1]) {
            int i = iArr[iArr.length - 1] + 1;
            this.f1977o = new double[i];
            this.f1978p = new double[i];
        }
        Arrays.fill(this.f1977o, Double.NaN);
        for (int i2 = 0; i2 < iArr.length; i2++) {
            this.f1977o[iArr[i2]] = dArr[i2];
            this.f1978p[iArr[i2]] = dArr2[i2];
        }
        float f5 = Float.NaN;
        float f6 = f;
        float f7 = f2;
        float f8 = f3;
        float f9 = f4;
        int i3 = 0;
        float f10 = Float.NaN;
        float f11 = 0.0f;
        float f12 = 0.0f;
        float f13 = 0.0f;
        float f14 = 0.0f;
        while (true) {
            double[] dArr4 = this.f1977o;
            if (i3 >= dArr4.length) {
                break;
            }
            double d = 0.0d;
            if (!Double.isNaN(dArr4[i3]) || !(dArr3 == null || dArr3[i3] == 0.0d)) {
                if (dArr3 != null) {
                    d = dArr3[i3];
                }
                if (!Double.isNaN(this.f1977o[i3])) {
                    d = this.f1977o[i3] + d;
                }
                float f15 = (float) d;
                float f16 = (float) this.f1978p[i3];
                if (i3 != 0) {
                    if (i3 == 1) {
                        f11 = f16;
                        f6 = f15;
                    } else if (i3 == 2) {
                        f13 = f16;
                        f7 = f15;
                    } else if (i3 == 3) {
                        f12 = f16;
                        f8 = f15;
                    } else if (i3 == 4) {
                        f14 = f16;
                        f9 = f15;
                    } else if (i3 == 5) {
                        f10 = f15;
                    }
                }
            }
            i3++;
        }
        if (!Float.isNaN(f10)) {
            if (Float.isNaN(Float.NaN)) {
                f5 = 0.0f;
            }
            view.setRotation((float) (f5 + f10 + Math.toDegrees(Math.atan2(f13 + (f14 / 2.0f), f11 + (f12 / 2.0f)))));
        } else if (!Float.isNaN(Float.NaN)) {
            view.setRotation(Float.NaN);
        }
        float f17 = f6 + 0.5f;
        int i4 = (int) f17;
        float f18 = f7 + 0.5f;
        int i5 = (int) f18;
        int i6 = (int) (f17 + f8);
        int i7 = (int) (f18 + f9);
        int i8 = i6 - i4;
        int i9 = i7 - i5;
        if ((i8 == view.getMeasuredWidth() && i9 == view.getMeasuredHeight()) ? false : true) {
            view.measure(View.MeasureSpec.makeMeasureSpec(i8, InstalledAppInfo.FLAG_ENABLED_XPOSED_MODULE), View.MeasureSpec.makeMeasureSpec(i9, InstalledAppInfo.FLAG_ENABLED_XPOSED_MODULE));
        }
        view.layout(i4, i5, i6, i7);
    }

    /* renamed from: a */
    public void m41086a(float f, float f2, float[] fArr, int[] iArr, double[] dArr, double[] dArr2) {
        float f3 = 0.0f;
        float f4 = 0.0f;
        float f5 = 0.0f;
        float f6 = 0.0f;
        for (int i = 0; i < iArr.length; i++) {
            float f7 = (float) dArr[i];
            double d = dArr2[i];
            int i2 = iArr[i];
            if (i2 != 0) {
                if (i2 == 1) {
                    f3 = f7;
                } else if (i2 == 2) {
                    f5 = f7;
                } else if (i2 == 3) {
                    f4 = f7;
                } else if (i2 == 4) {
                    f6 = f7;
                }
            }
        }
        float f8 = f3 - ((0.0f * f4) / 2.0f);
        float f9 = f5 - ((0.0f * f6) / 2.0f);
        fArr[0] = (f8 * (1.0f - f)) + (((f4 * 1.0f) + f8) * f) + 0.0f;
        fArr[1] = (f9 * (1.0f - f2)) + (((f6 * 1.0f) + f9) * f2) + 0.0f;
    }

    /* renamed from: a */
    public void m41077a(double[] dArr, int[] iArr) {
        float[] fArr = {this.f1967e, this.f1968f, this.f1969g, this.f1970h, this.f1971i, this.f1972j};
        int i = 0;
        for (int i2 = 0; i2 < iArr.length; i2++) {
            if (iArr[i2] < fArr.length) {
                i++;
                dArr[i] = fArr[iArr[i2]];
            }
        }
    }

    /* renamed from: a */
    public int m41079a(String str) {
        return this.f1975m.get(str).m40545c();
    }

    /* renamed from: a */
    public int m41078a(String str, double[] dArr, int i) {
        ConstraintAttribute constraintAttribute = this.f1975m.get(str);
        if (constraintAttribute.m40545c() == 1) {
            dArr[i] = constraintAttribute.m40546b();
            return 1;
        }
        int c = constraintAttribute.m40545c();
        float[] fArr = new float[c];
        constraintAttribute.m40547a(fArr);
        for (int i2 = 0; i2 < c; i2++) {
            i++;
            dArr[i] = fArr[i2];
        }
        return c;
    }

    /* renamed from: a */
    public void m41087a(float f, float f2, float f3, float f4) {
        this.f1968f = f;
        this.f1969g = f2;
        this.f1970h = f3;
        this.f1971i = f4;
    }

    /* renamed from: a */
    public int compareTo(@NonNull MotionPaths motionPaths) {
        return Float.compare(this.f1967e, motionPaths.f1967e);
    }

    /* renamed from: a */
    public void m41080a(ConstraintSet.Constraint constraint) {
        this.f1964b = Easing.m41394a(constraint.f2782c.f2852d);
        ConstraintSet.Motion motion = constraint.f2782c;
        this.f1974l = motion.f2853e;
        this.f1972j = motion.f2856h;
        this.f1965c = motion.f2854f;
        this.f1973k = constraint.f2781b.f2861e;
        for (String str : constraint.f2785f.keySet()) {
            ConstraintAttribute constraintAttribute = constraint.f2785f.get(str);
            if (constraintAttribute.m40554a() != ConstraintAttribute.AttributeType.STRING_TYPE) {
                this.f1975m.put(str, constraintAttribute);
            }
        }
    }
}
