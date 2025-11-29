package androidx.constraintlayout.motion.widget;

import android.annotation.TargetApi;
import android.os.Build;
import android.util.Log;
import android.view.View;
import androidx.constraintlayout.motion.utils.CurveFit;
import androidx.constraintlayout.motion.utils.Oscillator;
import androidx.constraintlayout.widget.ConstraintAttribute;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes.dex */
public abstract class KeyCycleOscillator {

    /* renamed from: a */
    public CurveFit f1709a;

    /* renamed from: b */
    public CycleOscillator f1710b;

    /* renamed from: c */
    public ConstraintAttribute f1711c;

    /* renamed from: d */
    public String f1712d;

    /* renamed from: e */
    public int f1713e = 0;

    /* renamed from: f */
    public int f1714f = 0;

    /* renamed from: g */
    public ArrayList<WavePoint> f1715g = new ArrayList<>();

    /* loaded from: classes.dex */
    static class AlphaSet extends KeyCycleOscillator {
        @Override // androidx.constraintlayout.motion.widget.KeyCycleOscillator
        /* renamed from: a */
        public void mo41269a(View view, float f) {
            view.setAlpha(m41282a(f));
        }
    }

    /* loaded from: classes.dex */
    static class CustomSet extends KeyCycleOscillator {

        /* renamed from: h */
        public float[] f1716h = new float[1];

        @Override // androidx.constraintlayout.motion.widget.KeyCycleOscillator
        /* renamed from: a */
        public void mo41269a(View view, float f) {
            this.f1716h[0] = m41282a(f);
            this.f1711c.m40550a(view, this.f1716h);
        }
    }

    /* loaded from: classes.dex */
    static class ElevationSet extends KeyCycleOscillator {
        @Override // androidx.constraintlayout.motion.widget.KeyCycleOscillator
        /* renamed from: a */
        public void mo41269a(View view, float f) {
            if (Build.VERSION.SDK_INT >= 21) {
                view.setElevation(m41282a(f));
            }
        }
    }

    /* loaded from: classes.dex */
    private static class IntDoubleSort {
    }

    /* loaded from: classes.dex */
    private static class IntFloatFloatSort {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class PathRotateSet extends KeyCycleOscillator {
        @Override // androidx.constraintlayout.motion.widget.KeyCycleOscillator
        /* renamed from: a */
        public void mo41269a(View view, float f) {
        }

        /* renamed from: a */
        public void m41270a(View view, float f, double d, double d2) {
            view.setRotation(m41282a(f) + ((float) Math.toDegrees(Math.atan2(d2, d))));
        }
    }

    /* loaded from: classes.dex */
    static class ProgressSet extends KeyCycleOscillator {

        /* renamed from: h */
        public boolean f1730h = false;

        @Override // androidx.constraintlayout.motion.widget.KeyCycleOscillator
        /* renamed from: a */
        public void mo41269a(View view, float f) {
            if (view instanceof MotionLayout) {
                ((MotionLayout) view).setProgress(m41282a(f));
            } else if (!this.f1730h) {
                Method method = null;
                try {
                    method = view.getClass().getMethod("setProgress", Float.TYPE);
                } catch (NoSuchMethodException unused) {
                    this.f1730h = true;
                }
                if (method != null) {
                    try {
                        method.invoke(view, Float.valueOf(m41282a(f)));
                    } catch (IllegalAccessException e) {
                        Log.e("KeyCycleOscillator", "unable to setProgress", e);
                    } catch (InvocationTargetException e2) {
                        Log.e("KeyCycleOscillator", "unable to setProgress", e2);
                    }
                }
            }
        }
    }

    /* loaded from: classes.dex */
    static class RotationSet extends KeyCycleOscillator {
        @Override // androidx.constraintlayout.motion.widget.KeyCycleOscillator
        /* renamed from: a */
        public void mo41269a(View view, float f) {
            view.setRotation(m41282a(f));
        }
    }

    /* loaded from: classes.dex */
    static class RotationXset extends KeyCycleOscillator {
        @Override // androidx.constraintlayout.motion.widget.KeyCycleOscillator
        /* renamed from: a */
        public void mo41269a(View view, float f) {
            view.setRotationX(m41282a(f));
        }
    }

    /* loaded from: classes.dex */
    static class RotationYset extends KeyCycleOscillator {
        @Override // androidx.constraintlayout.motion.widget.KeyCycleOscillator
        /* renamed from: a */
        public void mo41269a(View view, float f) {
            view.setRotationY(m41282a(f));
        }
    }

    /* loaded from: classes.dex */
    static class ScaleXset extends KeyCycleOscillator {
        @Override // androidx.constraintlayout.motion.widget.KeyCycleOscillator
        /* renamed from: a */
        public void mo41269a(View view, float f) {
            view.setScaleX(m41282a(f));
        }
    }

    /* loaded from: classes.dex */
    static class ScaleYset extends KeyCycleOscillator {
        @Override // androidx.constraintlayout.motion.widget.KeyCycleOscillator
        /* renamed from: a */
        public void mo41269a(View view, float f) {
            view.setScaleY(m41282a(f));
        }
    }

    /* loaded from: classes.dex */
    static class TranslationXset extends KeyCycleOscillator {
        @Override // androidx.constraintlayout.motion.widget.KeyCycleOscillator
        /* renamed from: a */
        public void mo41269a(View view, float f) {
            view.setTranslationX(m41282a(f));
        }
    }

    /* loaded from: classes.dex */
    static class TranslationYset extends KeyCycleOscillator {
        @Override // androidx.constraintlayout.motion.widget.KeyCycleOscillator
        /* renamed from: a */
        public void mo41269a(View view, float f) {
            view.setTranslationY(m41282a(f));
        }
    }

    /* loaded from: classes.dex */
    static class TranslationZset extends KeyCycleOscillator {
        @Override // androidx.constraintlayout.motion.widget.KeyCycleOscillator
        /* renamed from: a */
        public void mo41269a(View view, float f) {
            if (Build.VERSION.SDK_INT >= 21) {
                view.setTranslationZ(m41282a(f));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class WavePoint {

        /* renamed from: a */
        public int f1731a;

        /* renamed from: b */
        public float f1732b;

        /* renamed from: c */
        public float f1733c;

        /* renamed from: d */
        public float f1734d;

        public WavePoint(int i, float f, float f2, float f3) {
            this.f1731a = i;
            this.f1732b = f3;
            this.f1733c = f2;
            this.f1734d = f;
        }
    }

    /* renamed from: a */
    public abstract void mo41269a(View view, float f);

    /* renamed from: a */
    public boolean m41283a() {
        return this.f1714f == 1;
    }

    /* renamed from: b */
    public void m41277b(String str) {
        this.f1712d = str;
    }

    @TargetApi(19)
    /* renamed from: c */
    public void m41276c(float f) {
        int size = this.f1715g.size();
        if (size != 0) {
            Collections.sort(this.f1715g, new Comparator<WavePoint>() { // from class: androidx.constraintlayout.motion.widget.KeyCycleOscillator.1
                /* renamed from: a */
                public int compare(WavePoint wavePoint, WavePoint wavePoint2) {
                    return Integer.compare(wavePoint.f1731a, wavePoint2.f1731a);
                }
            });
            double[] dArr = new double[size];
            double[][] dArr2 = (double[][]) Array.newInstance(double.class, size, 2);
            this.f1710b = new CycleOscillator(this.f1713e, this.f1714f, size);
            Iterator<WavePoint> it = this.f1715g.iterator();
            int i = 0;
            while (it.hasNext()) {
                WavePoint next = it.next();
                float f2 = next.f1734d;
                dArr[i] = f2 * 0.01d;
                double[] dArr3 = dArr2[i];
                float f3 = next.f1732b;
                dArr3[0] = f3;
                double[] dArr4 = dArr2[i];
                float f4 = next.f1733c;
                dArr4[1] = f4;
                this.f1710b.m41273a(i, next.f1731a, f2, f4, f3);
                i++;
            }
            this.f1710b.m41271c(f);
            this.f1709a = CurveFit.m41396a(0, dArr, dArr2);
        }
    }

    public String toString() {
        String str = this.f1712d;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        Iterator<WavePoint> it = this.f1715g.iterator();
        while (it.hasNext()) {
            WavePoint next = it.next();
            str = str + "[" + next.f1731a + " , " + decimalFormat.format(next.f1732b) + "] ";
        }
        return str;
    }

    /* renamed from: a */
    public float m41282a(float f) {
        return (float) this.f1710b.m41272b(f);
    }

    /* renamed from: b */
    public float m41278b(float f) {
        return (float) this.f1710b.m41274a(f);
    }

    /* renamed from: a */
    public static KeyCycleOscillator m41279a(String str) {
        if (str.startsWith("CUSTOM")) {
            return new CustomSet();
        }
        char c = 65535;
        switch (str.hashCode()) {
            case -1249320806:
                if (str.equals("rotationX")) {
                    c = 3;
                    break;
                }
                break;
            case -1249320805:
                if (str.equals("rotationY")) {
                    c = 4;
                    break;
                }
                break;
            case -1225497657:
                if (str.equals("translationX")) {
                    c = '\n';
                    break;
                }
                break;
            case -1225497656:
                if (str.equals("translationY")) {
                    c = 11;
                    break;
                }
                break;
            case -1225497655:
                if (str.equals("translationZ")) {
                    c = '\f';
                    break;
                }
                break;
            case -1001078227:
                if (str.equals("progress")) {
                    c = '\r';
                    break;
                }
                break;
            case -908189618:
                if (str.equals("scaleX")) {
                    c = 6;
                    break;
                }
                break;
            case -908189617:
                if (str.equals("scaleY")) {
                    c = 7;
                    break;
                }
                break;
            case -797520672:
                if (str.equals("waveVariesBy")) {
                    c = '\t';
                    break;
                }
                break;
            case -40300674:
                if (str.equals("rotation")) {
                    c = 2;
                    break;
                }
                break;
            case -4379043:
                if (str.equals("elevation")) {
                    c = 1;
                    break;
                }
                break;
            case 37232917:
                if (str.equals("transitionPathRotate")) {
                    c = 5;
                    break;
                }
                break;
            case 92909918:
                if (str.equals("alpha")) {
                    c = 0;
                    break;
                }
                break;
            case 156108012:
                if (str.equals("waveOffset")) {
                    c = '\b';
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return new AlphaSet();
            case 1:
                return new ElevationSet();
            case 2:
                return new RotationSet();
            case 3:
                return new RotationXset();
            case 4:
                return new RotationYset();
            case 5:
                return new PathRotateSet();
            case 6:
                return new ScaleXset();
            case 7:
                return new ScaleYset();
            case '\b':
                return new AlphaSet();
            case '\t':
                return new AlphaSet();
            case '\n':
                return new TranslationXset();
            case 11:
                return new TranslationYset();
            case '\f':
                return new TranslationZset();
            case '\r':
                return new ProgressSet();
            default:
                return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class CycleOscillator {

        /* renamed from: a */
        public final int f1717a;

        /* renamed from: c */
        public float[] f1719c;

        /* renamed from: d */
        public double[] f1720d;

        /* renamed from: e */
        public float[] f1721e;

        /* renamed from: f */
        public float[] f1722f;

        /* renamed from: g */
        public float[] f1723g;

        /* renamed from: h */
        public int f1724h;

        /* renamed from: i */
        public CurveFit f1725i;

        /* renamed from: j */
        public double[] f1726j;

        /* renamed from: k */
        public double[] f1727k;

        /* renamed from: l */
        public float f1728l;

        /* renamed from: b */
        public Oscillator f1718b = new Oscillator();

        /* renamed from: m */
        public HashMap<String, ConstraintAttribute> f1729m = new HashMap<>();

        public CycleOscillator(int i, int i2, int i3) {
            this.f1724h = i;
            this.f1717a = i2;
            this.f1718b.m41378a(i);
            this.f1719c = new float[i3];
            this.f1720d = new double[i3];
            this.f1721e = new float[i3];
            this.f1722f = new float[i3];
            this.f1723g = new float[i3];
        }

        /* renamed from: a */
        public double m41274a(float f) {
            CurveFit curveFit = this.f1725i;
            if (curveFit != null) {
                double d = f;
                curveFit.mo41382b(d, this.f1727k);
                this.f1725i.mo41386a(d, this.f1726j);
            } else {
                double[] dArr = this.f1727k;
                dArr[0] = 0.0d;
                dArr[1] = 0.0d;
            }
            double d2 = f;
            double d3 = this.f1718b.m41375d(d2);
            double c = this.f1718b.m41376c(d2);
            double[] dArr2 = this.f1727k;
            return dArr2[0] + (d3 * dArr2[1]) + (c * this.f1726j[1]);
        }

        /* renamed from: b */
        public double m41272b(float f) {
            CurveFit curveFit = this.f1725i;
            if (curveFit != null) {
                curveFit.mo41386a(f, this.f1726j);
            } else {
                double[] dArr = this.f1726j;
                dArr[0] = this.f1722f[0];
                dArr[1] = this.f1719c[0];
            }
            return this.f1726j[0] + (this.f1718b.m41375d(f) * this.f1726j[1]);
        }

        /* renamed from: c */
        public void m41271c(float f) {
            this.f1728l = f;
            double[][] dArr = (double[][]) Array.newInstance(double.class, this.f1720d.length, 2);
            float[] fArr = this.f1719c;
            this.f1726j = new double[fArr.length + 1];
            this.f1727k = new double[fArr.length + 1];
            if (this.f1720d[0] > 0.0d) {
                this.f1718b.m41379a(0.0d, this.f1721e[0]);
            }
            double[] dArr2 = this.f1720d;
            int length = dArr2.length - 1;
            if (dArr2[length] < 1.0d) {
                this.f1718b.m41379a(1.0d, this.f1721e[length]);
            }
            for (int i = 0; i < dArr.length; i++) {
                dArr[i][0] = this.f1722f[i];
                int i2 = 0;
                while (true) {
                    float[] fArr2 = this.f1719c;
                    if (i2 < fArr2.length) {
                        dArr[i2][1] = fArr2[i2];
                        i2++;
                    }
                }
                this.f1718b.m41379a(this.f1720d[i], this.f1721e[i]);
            }
            this.f1718b.m41381a();
            double[] dArr3 = this.f1720d;
            if (dArr3.length > 1) {
                this.f1725i = CurveFit.m41396a(0, dArr3, dArr);
            } else {
                this.f1725i = null;
            }
        }

        /* renamed from: a */
        public void m41273a(int i, int i2, float f, float f2, float f3) {
            this.f1720d[i] = i2 / 100.0d;
            this.f1721e[i] = f;
            this.f1722f[i] = f2;
            this.f1719c[i] = f3;
        }
    }

    /* renamed from: a */
    public void m41280a(int i, int i2, int i3, float f, float f2, float f3, ConstraintAttribute constraintAttribute) {
        this.f1715g.add(new WavePoint(i, f, f2, f3));
        if (i3 != -1) {
            this.f1714f = i3;
        }
        this.f1713e = i2;
        this.f1711c = constraintAttribute;
    }

    /* renamed from: a */
    public void m41281a(int i, int i2, int i3, float f, float f2, float f3) {
        this.f1715g.add(new WavePoint(i, f, f2, f3));
        if (i3 != -1) {
            this.f1714f = i3;
        }
        this.f1713e = i2;
    }
}
