package tencent.p705w;

import android.annotation.TargetApi;
import android.util.Log;
import android.view.View;
import androidx.constraintlayout.motion.widget.MotionLayout;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import tencent.p020a0.ConstraintAttribute;
import tencent.p583s1.outline;
import tencent.p674v.CurveFit;
import tencent.p674v.Oscillator;

/* renamed from: tencent.w.f */
/* loaded from: classes.dex */
public abstract class KeyCycleOscillator {

    /* renamed from: a */
    public C5985d f22879a;

    /* renamed from: b */
    public ConstraintAttribute f22880b;

    /* renamed from: c */
    public String f22881c;

    /* renamed from: d */
    public int f22882d = 0;

    /* renamed from: e */
    public int f22883e = 0;

    /* renamed from: f */
    public ArrayList<C5997p> f22884f = new ArrayList<>();

    /* compiled from: KeyCycleOscillator.java */
    /* renamed from: tencent.w.f$a */
    /* loaded from: classes.dex */
    public class C5982a implements Comparator<C5997p> {
        public C5982a(KeyCycleOscillator fVar) {
        }

        @Override // java.util.Comparator
        public int compare(C5997p pVar, C5997p pVar2) {
            return Integer.compare(pVar.f22895a, pVar2.f22895a);
        }
    }

    /* compiled from: KeyCycleOscillator.java */
    /* renamed from: tencent.w.f$b */
    /* loaded from: classes.dex */
    public static class C5983b extends KeyCycleOscillator {
        @Override // tencent.p705w.KeyCycleOscillator
        /* renamed from: c */
        public void mo2029c(View view, float f) {
            view.setAlpha(m2032a(f));
        }
    }

    /* compiled from: KeyCycleOscillator.java */
    /* renamed from: tencent.w.f$c */
    /* loaded from: classes.dex */
    public static class C5984c extends KeyCycleOscillator {

        /* renamed from: g */
        public float[] f22885g = new float[1];

        @Override // tencent.p705w.KeyCycleOscillator
        /* renamed from: c */
        public void mo2029c(View view, float f) {
            this.f22885g[0] = m2032a(f);
            this.f22880b.m9953g(view, this.f22885g);
        }
    }

    /* compiled from: KeyCycleOscillator.java */
    /* renamed from: tencent.w.f$d */
    /* loaded from: classes.dex */
    public static class C5985d {

        /* renamed from: a */
        public Oscillator f22886a = new Oscillator();

        /* renamed from: b */
        public float[] f22887b;

        /* renamed from: c */
        public double[] f22888c;

        /* renamed from: d */
        public float[] f22889d;

        /* renamed from: e */
        public float[] f22890e;

        /* renamed from: f */
        public CurveFit f22891f;

        /* renamed from: g */
        public double[] f22892g;

        /* renamed from: h */
        public double[] f22893h;

        public C5985d(int i, int i2, int i3) {
            new HashMap();
            this.f22886a.f21622d = i;
            this.f22887b = new float[i3];
            this.f22888c = new double[i3];
            this.f22889d = new float[i3];
            this.f22890e = new float[i3];
            float[] fArr = new float[i3];
        }
    }

    /* compiled from: KeyCycleOscillator.java */
    /* renamed from: tencent.w.f$e */
    /* loaded from: classes.dex */
    public static class C5986e extends KeyCycleOscillator {
        @Override // tencent.p705w.KeyCycleOscillator
        /* renamed from: c */
        public void mo2029c(View view, float f) {
            view.setElevation(m2032a(f));
        }
    }

    /* compiled from: KeyCycleOscillator.java */
    /* renamed from: tencent.w.f$f */
    /* loaded from: classes.dex */
    public static class C5987f extends KeyCycleOscillator {
        @Override // tencent.p705w.KeyCycleOscillator
        /* renamed from: c */
        public void mo2029c(View view, float f) {
        }
    }

    /* compiled from: KeyCycleOscillator.java */
    /* renamed from: tencent.w.f$g */
    /* loaded from: classes.dex */
    public static class C5988g extends KeyCycleOscillator {

        /* renamed from: g */
        public boolean f22894g = false;

        @Override // tencent.p705w.KeyCycleOscillator
        /* renamed from: c */
        public void mo2029c(View view, float f) {
            if (view instanceof MotionLayout) {
                ((MotionLayout) view).setProgress(m2032a(f));
            } else if (!this.f22894g) {
                Method method = null;
                try {
                    method = view.getClass().getMethod("setProgress", Float.TYPE);
                } catch (NoSuchMethodException unused) {
                    this.f22894g = true;
                }
                if (method != null) {
                    try {
                        method.invoke(view, Float.valueOf(m2032a(f)));
                    } catch (IllegalAccessException e) {
                        Log.e("KeyCycleOscillator", "unable to setProgress", e);
                    } catch (InvocationTargetException e2) {
                        Log.e("KeyCycleOscillator", "unable to setProgress", e2);
                    }
                }
            }
        }
    }

    /* compiled from: KeyCycleOscillator.java */
    /* renamed from: tencent.w.f$h */
    /* loaded from: classes.dex */
    public static class C5989h extends KeyCycleOscillator {
        @Override // tencent.p705w.KeyCycleOscillator
        /* renamed from: c */
        public void mo2029c(View view, float f) {
            view.setRotation(m2032a(f));
        }
    }

    /* compiled from: KeyCycleOscillator.java */
    /* renamed from: tencent.w.f$i */
    /* loaded from: classes.dex */
    public static class C5990i extends KeyCycleOscillator {
        @Override // tencent.p705w.KeyCycleOscillator
        /* renamed from: c */
        public void mo2029c(View view, float f) {
            view.setRotationX(m2032a(f));
        }
    }

    /* compiled from: KeyCycleOscillator.java */
    /* renamed from: tencent.w.f$j */
    /* loaded from: classes.dex */
    public static class C5991j extends KeyCycleOscillator {
        @Override // tencent.p705w.KeyCycleOscillator
        /* renamed from: c */
        public void mo2029c(View view, float f) {
            view.setRotationY(m2032a(f));
        }
    }

    /* compiled from: KeyCycleOscillator.java */
    /* renamed from: tencent.w.f$k */
    /* loaded from: classes.dex */
    public static class C5992k extends KeyCycleOscillator {
        @Override // tencent.p705w.KeyCycleOscillator
        /* renamed from: c */
        public void mo2029c(View view, float f) {
            view.setScaleX(m2032a(f));
        }
    }

    /* compiled from: KeyCycleOscillator.java */
    /* renamed from: tencent.w.f$l */
    /* loaded from: classes.dex */
    public static class C5993l extends KeyCycleOscillator {
        @Override // tencent.p705w.KeyCycleOscillator
        /* renamed from: c */
        public void mo2029c(View view, float f) {
            view.setScaleY(m2032a(f));
        }
    }

    /* compiled from: KeyCycleOscillator.java */
    /* renamed from: tencent.w.f$m */
    /* loaded from: classes.dex */
    public static class C5994m extends KeyCycleOscillator {
        @Override // tencent.p705w.KeyCycleOscillator
        /* renamed from: c */
        public void mo2029c(View view, float f) {
            view.setTranslationX(m2032a(f));
        }
    }

    /* compiled from: KeyCycleOscillator.java */
    /* renamed from: tencent.w.f$n */
    /* loaded from: classes.dex */
    public static class C5995n extends KeyCycleOscillator {
        @Override // tencent.p705w.KeyCycleOscillator
        /* renamed from: c */
        public void mo2029c(View view, float f) {
            view.setTranslationY(m2032a(f));
        }
    }

    /* compiled from: KeyCycleOscillator.java */
    /* renamed from: tencent.w.f$o */
    /* loaded from: classes.dex */
    public static class C5996o extends KeyCycleOscillator {
        @Override // tencent.p705w.KeyCycleOscillator
        /* renamed from: c */
        public void mo2029c(View view, float f) {
            view.setTranslationZ(m2032a(f));
        }
    }

    /* compiled from: KeyCycleOscillator.java */
    /* renamed from: tencent.w.f$p */
    /* loaded from: classes.dex */
    public static class C5997p {

        /* renamed from: a */
        public int f22895a;

        /* renamed from: b */
        public float f22896b;

        /* renamed from: c */
        public float f22897c;

        /* renamed from: d */
        public float f22898d;

        public C5997p(int i, float f, float f2, float f3) {
            this.f22895a = i;
            this.f22896b = f3;
            this.f22897c = f2;
            this.f22898d = f;
        }
    }

    /* renamed from: a */
    public float m2032a(float f) {
        C5985d dVar = this.f22879a;
        CurveFit bVar = dVar.f22891f;
        if (bVar != null) {
            bVar.mo2970c(f, dVar.f22892g);
        } else {
            double[] dArr = dVar.f22892g;
            dArr[0] = dVar.f22890e[0];
            dArr[1] = dVar.f22887b[0];
        }
        return (float) ((dVar.f22886a.m2960d(f) * dVar.f22892g[1]) + dVar.f22892g[0]);
    }

    /* renamed from: b */
    public float m2031b(float f) {
        double d;
        double d2;
        double d3;
        C5985d dVar = this.f22879a;
        CurveFit bVar = dVar.f22891f;
        double d4 = 0.0d;
        if (bVar != null) {
            double d5 = f;
            bVar.mo2967f(d5, dVar.f22893h);
            dVar.f22891f.mo2970c(d5, dVar.f22892g);
        } else {
            double[] dArr = dVar.f22893h;
            dArr[0] = 0.0d;
            dArr[1] = 0.0d;
        }
        double d6 = f;
        double d7 = dVar.f22886a.m2960d(d6);
        Oscillator fVar = dVar.f22886a;
        double d8 = 2.0d;
        switch (fVar.f21622d) {
            case 1:
                double[] dArr2 = dVar.f22893h;
                return (float) ((d4 * dVar.f22892g[1]) + (d7 * dArr2[1]) + dArr2[0]);
            case 2:
                d2 = fVar.m2962b(d6) * 4.0d;
                d = Math.signum((((fVar.m2961c(d6) * 4.0d) + 3.0d) % 4.0d) - 2.0d);
                d4 = d2 * d;
                double[] dArr22 = dVar.f22893h;
                return (float) ((d4 * dVar.f22892g[1]) + (d7 * dArr22[1]) + dArr22[0]);
            case 3:
                d3 = fVar.m2962b(d6);
                d4 = d3 * d8;
                double[] dArr222 = dVar.f22893h;
                return (float) ((d4 * dVar.f22892g[1]) + (d7 * dArr222[1]) + dArr222[0]);
            case 4:
                d3 = -fVar.m2962b(d6);
                d4 = d3 * d8;
                double[] dArr2222 = dVar.f22893h;
                return (float) ((d4 * dVar.f22892g[1]) + (d7 * dArr2222[1]) + dArr2222[0]);
            case 5:
                d8 = fVar.m2962b(d6) * (-6.283185307179586d);
                d3 = Math.sin(fVar.m2961c(d6) * 6.283185307179586d);
                d4 = d3 * d8;
                double[] dArr22222 = dVar.f22893h;
                return (float) ((d4 * dVar.f22892g[1]) + (d7 * dArr22222[1]) + dArr22222[0]);
            case 6:
                d2 = fVar.m2962b(d6) * 4.0d;
                d = (((fVar.m2961c(d6) * 4.0d) + 2.0d) % 4.0d) - 2.0d;
                d4 = d2 * d;
                double[] dArr222222 = dVar.f22893h;
                return (float) ((d4 * dVar.f22892g[1]) + (d7 * dArr222222[1]) + dArr222222[0]);
            default:
                d2 = fVar.m2962b(d6) * 6.283185307179586d;
                d = Math.cos(fVar.m2961c(d6) * 6.283185307179586d);
                d4 = d2 * d;
                double[] dArr2222222 = dVar.f22893h;
                return (float) ((d4 * dVar.f22892g[1]) + (d7 * dArr2222222[1]) + dArr2222222[0]);
        }
    }

    /* renamed from: c */
    public abstract void mo2029c(View view, float f);

    @TargetApi(19)
    /* renamed from: d */
    public void m2030d(float f) {
        float[] fArr;
        float[] fArr2;
        float[] fArr3;
        int i;
        int i2;
        float[] fArr4;
        int size = this.f22884f.size();
        if (size != 0) {
            Collections.sort(this.f22884f, new C5982a(this));
            double[] dArr = new double[size];
            char c = 1;
            char c2 = 0;
            double[][] dArr2 = (double[][]) Array.newInstance(double.class, size, 2);
            this.f22879a = new C5985d(this.f22882d, this.f22883e, size);
            Iterator<C5997p> it = this.f22884f.iterator();
            int i3 = 0;
            while (it.hasNext()) {
                C5997p next = it.next();
                float f2 = next.f22898d;
                dArr[i3] = f2 * 0.01d;
                double[] dArr3 = dArr2[i3];
                float f3 = next.f22896b;
                dArr3[c2] = f3;
                double[] dArr4 = dArr2[i3];
                float f4 = next.f22897c;
                dArr4[c] = f4;
                C5985d dVar = this.f22879a;
                dVar.f22888c[i3] = next.f22895a / 100.0d;
                dVar.f22889d[i3] = f2;
                dVar.f22890e[i3] = f4;
                dVar.f22887b[i3] = f3;
                i3++;
                c = 1;
                c2 = 0;
            }
            C5985d dVar2 = this.f22879a;
            double[][] dArr5 = (double[][]) Array.newInstance(double.class, dVar2.f22888c.length, 2);
            float[] fArr5 = dVar2.f22887b;
            dVar2.f22892g = new double[fArr5.length + 1];
            dVar2.f22893h = new double[fArr5.length + 1];
            if (dVar2.f22888c[0] > 0.0d) {
                dVar2.f22886a.m2963a(0.0d, dVar2.f22889d[0]);
            }
            double[] dArr6 = dVar2.f22888c;
            int length = dArr6.length - 1;
            if (dArr6[length] < 1.0d) {
                dVar2.f22886a.m2963a(1.0d, dVar2.f22889d[length]);
            }
            for (int i4 = 0; i4 < dArr5.length; i4++) {
                dArr5[i4][0] = dVar2.f22890e[i4];
                int i5 = 0;
                while (true) {
                    if (i5 < dVar2.f22887b.length) {
                        dArr5[i5][1] = fArr4[i5];
                        i5++;
                    }
                }
                dVar2.f22886a.m2963a(dVar2.f22888c[i4], dVar2.f22889d[i4]);
            }
            Oscillator fVar = dVar2.f22886a;
            double d = 0.0d;
            int i6 = 0;
            while (true) {
                if (i6 >= fVar.f21619a.length) {
                    break;
                }
                d += fArr[i6];
                i6++;
            }
            double d2 = 0.0d;
            int i7 = 1;
            while (true) {
                if (i7 >= fVar.f21619a.length) {
                    break;
                }
                double[] dArr7 = fVar.f21620b;
                d2 = ((dArr7[i7] - dArr7[i7 - 1]) * ((fArr2[i2] + fArr2[i7]) / 2.0f)) + d2;
                i7++;
            }
            int i8 = 0;
            while (true) {
                float[] fArr6 = fVar.f21619a;
                if (i8 >= fArr6.length) {
                    break;
                }
                fArr6[i8] = (float) (fArr6[i8] * (d / d2));
                i8++;
            }
            fVar.f21621c[0] = 0.0d;
            int i9 = 1;
            while (true) {
                if (i9 >= fVar.f21619a.length) {
                    break;
                }
                int i10 = i9 - 1;
                double[] dArr8 = fVar.f21620b;
                double d3 = dArr8[i9] - dArr8[i10];
                double[] dArr9 = fVar.f21621c;
                dArr9[i9] = (d3 * ((fArr3[i10] + fArr3[i9]) / 2.0f)) + dArr9[i10];
                i9++;
            }
            double[] dArr10 = dVar2.f22888c;
            if (dArr10.length > 1) {
                i = 0;
                dVar2.f22891f = CurveFit.m2977a(0, dArr10, dArr5);
            } else {
                i = 0;
                dVar2.f22891f = null;
            }
            CurveFit.m2977a(i, dArr, dArr2);
        }
    }

    public String toString() {
        String str = this.f22881c;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        Iterator<C5997p> it = this.f22884f.iterator();
        while (it.hasNext()) {
            C5997p next = it.next();
            StringBuilder V = outline.m3644V(str, "[");
            V.append(next.f22895a);
            V.append(" , ");
            V.append(decimalFormat.format(next.f22896b));
            V.append("] ");
            str = V.toString();
        }
        return str;
    }
}
