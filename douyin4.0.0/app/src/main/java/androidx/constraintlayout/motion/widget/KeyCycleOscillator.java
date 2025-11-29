package androidx.constraintlayout.motion.widget;

import android.annotation.TargetApi;
import android.os.Build;
import android.util.Log;
import android.view.View;
import androidx.constraintlayout.motion.p016a.CurveFit;
import androidx.constraintlayout.motion.p016a.Oscillator;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.core.app.NotificationCompat;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;

/* renamed from: androidx.constraintlayout.motion.widget.i */
/* loaded from: classes.dex */
public abstract class KeyCycleOscillator {

    /* renamed from: d */
    private static final String f2301d = "KeyCycleOscillator";

    /* renamed from: a */
    protected ConstraintAttribute f2302a;

    /* renamed from: e */
    private CurveFit f2305e;

    /* renamed from: f */
    private C0325c f2306f;

    /* renamed from: g */
    private String f2307g;

    /* renamed from: h */
    private int f2308h = 0;

    /* renamed from: b */
    public int f2303b = 0;

    /* renamed from: c */
    ArrayList<C0339q> f2304c = new ArrayList<>();

    /* renamed from: a */
    public abstract void mo41774a(View view, float f);

    /* renamed from: a */
    public boolean m41796a() {
        return this.f2303b == 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: KeyCycleOscillator.java */
    /* renamed from: androidx.constraintlayout.motion.widget.i$q */
    /* loaded from: classes.dex */
    public static class C0339q {

        /* renamed from: a */
        int f2327a;

        /* renamed from: b */
        float f2328b;

        /* renamed from: c */
        float f2329c;

        /* renamed from: d */
        float f2330d;

        public C0339q(int i, float f, float f2, float f3) {
            this.f2327a = i;
            this.f2328b = f3;
            this.f2329c = f2;
            this.f2330d = f;
        }
    }

    public String toString() {
        String str = this.f2307g;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        Iterator<C0339q> it = this.f2304c.iterator();
        while (it.hasNext()) {
            C0339q next = it.next();
            str = str + "[" + next.f2327a + " , " + decimalFormat.format(next.f2328b) + "] ";
        }
        return str;
    }

    /* renamed from: a */
    public void m41792a(String str) {
        this.f2307g = str;
    }

    /* renamed from: a */
    public float m41795a(float f) {
        return (float) this.f2306f.m41786a(f);
    }

    /* renamed from: b */
    public float m41790b(float f) {
        return (float) this.f2306f.m41783b(f);
    }

    /* renamed from: b */
    public CurveFit m41791b() {
        return this.f2305e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static KeyCycleOscillator m41789b(String str) {
        if (str.startsWith("CUSTOM")) {
            return new C0324b();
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
                if (str.equals(NotificationCompat.f4168al)) {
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
                return new C0323a();
            case 1:
                return new C0326d();
            case 2:
                return new C0331i();
            case 3:
                return new C0332j();
            case 4:
                return new C0333k();
            case 5:
                return new C0329g();
            case 6:
                return new C0334l();
            case 7:
                return new C0335m();
            case '\b':
                return new C0323a();
            case '\t':
                return new C0323a();
            case '\n':
                return new C0336n();
            case 11:
                return new C0337o();
            case '\f':
                return new C0338p();
            case '\r':
                return new C0330h();
            default:
                return null;
        }
    }

    /* renamed from: a */
    public void m41793a(int i, int i2, int i3, float f, float f2, float f3, ConstraintAttribute constraintAttribute) {
        this.f2304c.add(new C0339q(i, f, f2, f3));
        if (i3 != -1) {
            this.f2303b = i3;
        }
        this.f2308h = i2;
        this.f2302a = constraintAttribute;
    }

    /* renamed from: a */
    public void m41794a(int i, int i2, int i3, float f, float f2, float f3) {
        this.f2304c.add(new C0339q(i, f, f2, f3));
        if (i3 != -1) {
            this.f2303b = i3;
        }
        this.f2308h = i2;
    }

    @TargetApi(19)
    /* renamed from: c */
    public void m41788c(float f) {
        int size = this.f2304c.size();
        if (size != 0) {
            Collections.sort(this.f2304c, new Comparator<C0339q>() { // from class: androidx.constraintlayout.motion.widget.i.1
                /* renamed from: a */
                public int compare(C0339q qVar, C0339q qVar2) {
                    return Integer.compare(qVar.f2327a, qVar2.f2327a);
                }
            });
            double[] dArr = new double[size];
            double[][] dArr2 = (double[][]) Array.newInstance(double.class, size, 2);
            this.f2306f = new C0325c(this.f2308h, this.f2303b, size);
            Iterator<C0339q> it = this.f2304c.iterator();
            int i = 0;
            while (it.hasNext()) {
                C0339q next = it.next();
                dArr[i] = next.f2330d * 0.01d;
                dArr2[i][0] = next.f2328b;
                dArr2[i][1] = next.f2329c;
                this.f2306f.m41785a(i, next.f2327a, next.f2330d, next.f2329c, next.f2328b);
                i++;
            }
            this.f2306f.m41782c(f);
            this.f2305e = CurveFit.m42072a(0, dArr, dArr2);
        }
    }

    /* compiled from: KeyCycleOscillator.java */
    /* renamed from: androidx.constraintlayout.motion.widget.i$d */
    /* loaded from: classes.dex */
    static class C0326d extends KeyCycleOscillator {
        C0326d() {
        }

        @Override // androidx.constraintlayout.motion.widget.KeyCycleOscillator
        /* renamed from: a */
        public void mo41774a(View view, float f) {
            if (Build.VERSION.SDK_INT >= 21) {
                view.setElevation(m41795a(f));
            }
        }
    }

    /* compiled from: KeyCycleOscillator.java */
    /* renamed from: androidx.constraintlayout.motion.widget.i$a */
    /* loaded from: classes.dex */
    static class C0323a extends KeyCycleOscillator {
        C0323a() {
        }

        @Override // androidx.constraintlayout.motion.widget.KeyCycleOscillator
        /* renamed from: a */
        public void mo41774a(View view, float f) {
            view.setAlpha(m41795a(f));
        }
    }

    /* compiled from: KeyCycleOscillator.java */
    /* renamed from: androidx.constraintlayout.motion.widget.i$i */
    /* loaded from: classes.dex */
    static class C0331i extends KeyCycleOscillator {
        C0331i() {
        }

        @Override // androidx.constraintlayout.motion.widget.KeyCycleOscillator
        /* renamed from: a */
        public void mo41774a(View view, float f) {
            view.setRotation(m41795a(f));
        }
    }

    /* compiled from: KeyCycleOscillator.java */
    /* renamed from: androidx.constraintlayout.motion.widget.i$j */
    /* loaded from: classes.dex */
    static class C0332j extends KeyCycleOscillator {
        C0332j() {
        }

        @Override // androidx.constraintlayout.motion.widget.KeyCycleOscillator
        /* renamed from: a */
        public void mo41774a(View view, float f) {
            view.setRotationX(m41795a(f));
        }
    }

    /* compiled from: KeyCycleOscillator.java */
    /* renamed from: androidx.constraintlayout.motion.widget.i$k */
    /* loaded from: classes.dex */
    static class C0333k extends KeyCycleOscillator {
        C0333k() {
        }

        @Override // androidx.constraintlayout.motion.widget.KeyCycleOscillator
        /* renamed from: a */
        public void mo41774a(View view, float f) {
            view.setRotationY(m41795a(f));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: KeyCycleOscillator.java */
    /* renamed from: androidx.constraintlayout.motion.widget.i$g */
    /* loaded from: classes.dex */
    public static class C0329g extends KeyCycleOscillator {
        @Override // androidx.constraintlayout.motion.widget.KeyCycleOscillator
        /* renamed from: a */
        public void mo41774a(View view, float f) {
        }

        C0329g() {
        }

        /* renamed from: a */
        public void m41775a(View view, float f, double d, double d2) {
            view.setRotation(m41795a(f) + ((float) Math.toDegrees(Math.atan2(d2, d))));
        }
    }

    /* compiled from: KeyCycleOscillator.java */
    /* renamed from: androidx.constraintlayout.motion.widget.i$l */
    /* loaded from: classes.dex */
    static class C0334l extends KeyCycleOscillator {
        C0334l() {
        }

        @Override // androidx.constraintlayout.motion.widget.KeyCycleOscillator
        /* renamed from: a */
        public void mo41774a(View view, float f) {
            view.setScaleX(m41795a(f));
        }
    }

    /* compiled from: KeyCycleOscillator.java */
    /* renamed from: androidx.constraintlayout.motion.widget.i$m */
    /* loaded from: classes.dex */
    static class C0335m extends KeyCycleOscillator {
        C0335m() {
        }

        @Override // androidx.constraintlayout.motion.widget.KeyCycleOscillator
        /* renamed from: a */
        public void mo41774a(View view, float f) {
            view.setScaleY(m41795a(f));
        }
    }

    /* compiled from: KeyCycleOscillator.java */
    /* renamed from: androidx.constraintlayout.motion.widget.i$n */
    /* loaded from: classes.dex */
    static class C0336n extends KeyCycleOscillator {
        C0336n() {
        }

        @Override // androidx.constraintlayout.motion.widget.KeyCycleOscillator
        /* renamed from: a */
        public void mo41774a(View view, float f) {
            view.setTranslationX(m41795a(f));
        }
    }

    /* compiled from: KeyCycleOscillator.java */
    /* renamed from: androidx.constraintlayout.motion.widget.i$o */
    /* loaded from: classes.dex */
    static class C0337o extends KeyCycleOscillator {
        C0337o() {
        }

        @Override // androidx.constraintlayout.motion.widget.KeyCycleOscillator
        /* renamed from: a */
        public void mo41774a(View view, float f) {
            view.setTranslationY(m41795a(f));
        }
    }

    /* compiled from: KeyCycleOscillator.java */
    /* renamed from: androidx.constraintlayout.motion.widget.i$p */
    /* loaded from: classes.dex */
    static class C0338p extends KeyCycleOscillator {
        C0338p() {
        }

        @Override // androidx.constraintlayout.motion.widget.KeyCycleOscillator
        /* renamed from: a */
        public void mo41774a(View view, float f) {
            if (Build.VERSION.SDK_INT >= 21) {
                view.setTranslationZ(m41795a(f));
            }
        }
    }

    /* compiled from: KeyCycleOscillator.java */
    /* renamed from: androidx.constraintlayout.motion.widget.i$b */
    /* loaded from: classes.dex */
    static class C0324b extends KeyCycleOscillator {

        /* renamed from: d */
        float[] f2310d = new float[1];

        C0324b() {
        }

        @Override // androidx.constraintlayout.motion.widget.KeyCycleOscillator
        /* renamed from: a */
        public void mo41774a(View view, float f) {
            this.f2310d[0] = m41795a(f);
            this.f2302a.m40723a(view, this.f2310d);
        }
    }

    /* compiled from: KeyCycleOscillator.java */
    /* renamed from: androidx.constraintlayout.motion.widget.i$h */
    /* loaded from: classes.dex */
    static class C0330h extends KeyCycleOscillator {

        /* renamed from: d */
        boolean f2326d = false;

        C0330h() {
        }

        @Override // androidx.constraintlayout.motion.widget.KeyCycleOscillator
        /* renamed from: a */
        public void mo41774a(View view, float f) {
            if (view instanceof MotionLayout) {
                ((MotionLayout) view).setProgress(m41795a(f));
            } else if (!this.f2326d) {
                Method method = null;
                try {
                    method = view.getClass().getMethod("setProgress", Float.TYPE);
                } catch (NoSuchMethodException unused) {
                    this.f2326d = true;
                }
                if (method != null) {
                    try {
                        method.invoke(view, Float.valueOf(m41795a(f)));
                    } catch (IllegalAccessException e) {
                        Log.e(KeyCycleOscillator.f2301d, "unable to setProgress", e);
                    } catch (InvocationTargetException e2) {
                        Log.e(KeyCycleOscillator.f2301d, "unable to setProgress", e2);
                    }
                }
            }
        }
    }

    /* compiled from: KeyCycleOscillator.java */
    /* renamed from: androidx.constraintlayout.motion.widget.i$e */
    /* loaded from: classes.dex */
    private static class C0327e {
        private C0327e() {
        }

        /* renamed from: a */
        static void m41781a(int[] iArr, float[] fArr, int i, int i2) {
            int[] iArr2 = new int[iArr.length + 10];
            iArr2[0] = i2;
            iArr2[1] = i;
            int i3 = 2;
            while (i3 > 0) {
                int i4 = i3 - 1;
                int i5 = iArr2[i4];
                i3 = i4 - 1;
                int i6 = iArr2[i3];
                if (i5 < i6) {
                    int b = m41780b(iArr, fArr, i5, i6);
                    int i7 = i3 + 1;
                    iArr2[i3] = b - 1;
                    int i8 = i7 + 1;
                    iArr2[i7] = i5;
                    int i9 = i8 + 1;
                    iArr2[i8] = i6;
                    i3 = i9 + 1;
                    iArr2[i9] = b + 1;
                }
            }
        }

        /* renamed from: b */
        private static int m41780b(int[] iArr, float[] fArr, int i, int i2) {
            int i3 = iArr[i2];
            int i4 = i;
            while (i < i2) {
                if (iArr[i] <= i3) {
                    m41779c(iArr, fArr, i4, i);
                    i4++;
                }
                i++;
            }
            m41779c(iArr, fArr, i4, i2);
            return i4;
        }

        /* renamed from: c */
        private static void m41779c(int[] iArr, float[] fArr, int i, int i2) {
            int i3 = iArr[i];
            iArr[i] = iArr[i2];
            iArr[i2] = i3;
            float f = fArr[i];
            fArr[i] = fArr[i2];
            fArr[i2] = f;
        }
    }

    /* compiled from: KeyCycleOscillator.java */
    /* renamed from: androidx.constraintlayout.motion.widget.i$f */
    /* loaded from: classes.dex */
    private static class C0328f {
        private C0328f() {
        }

        /* renamed from: a */
        static void m41778a(int[] iArr, float[] fArr, float[] fArr2, int i, int i2) {
            int[] iArr2 = new int[iArr.length + 10];
            iArr2[0] = i2;
            iArr2[1] = i;
            int i3 = 2;
            while (i3 > 0) {
                int i4 = i3 - 1;
                int i5 = iArr2[i4];
                i3 = i4 - 1;
                int i6 = iArr2[i3];
                if (i5 < i6) {
                    int b = m41777b(iArr, fArr, fArr2, i5, i6);
                    int i7 = i3 + 1;
                    iArr2[i3] = b - 1;
                    int i8 = i7 + 1;
                    iArr2[i7] = i5;
                    int i9 = i8 + 1;
                    iArr2[i8] = i6;
                    i3 = i9 + 1;
                    iArr2[i9] = b + 1;
                }
            }
        }

        /* renamed from: b */
        private static int m41777b(int[] iArr, float[] fArr, float[] fArr2, int i, int i2) {
            int i3 = iArr[i2];
            int i4 = i;
            while (i < i2) {
                if (iArr[i] <= i3) {
                    m41776c(iArr, fArr, fArr2, i4, i);
                    i4++;
                }
                i++;
            }
            m41776c(iArr, fArr, fArr2, i4, i2);
            return i4;
        }

        /* renamed from: c */
        private static void m41776c(int[] iArr, float[] fArr, float[] fArr2, int i, int i2) {
            int i3 = iArr[i];
            iArr[i] = iArr[i2];
            iArr[i2] = i3;
            float f = fArr[i];
            fArr[i] = fArr[i2];
            fArr[i2] = f;
            float f2 = fArr2[i];
            fArr2[i] = fArr2[i2];
            fArr2[i2] = f2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: KeyCycleOscillator.java */
    /* renamed from: androidx.constraintlayout.motion.widget.i$c */
    /* loaded from: classes.dex */
    public static class C0325c {

        /* renamed from: a */
        static final int f2311a = -1;

        /* renamed from: n */
        private static final String f2312n = "CycleOscillator";

        /* renamed from: c */
        float[] f2314c;

        /* renamed from: d */
        double[] f2315d;

        /* renamed from: e */
        float[] f2316e;

        /* renamed from: f */
        float[] f2317f;

        /* renamed from: g */
        float[] f2318g;

        /* renamed from: h */
        int f2319h;

        /* renamed from: i */
        CurveFit f2320i;

        /* renamed from: j */
        double[] f2321j;

        /* renamed from: k */
        double[] f2322k;

        /* renamed from: l */
        float f2323l;

        /* renamed from: o */
        private final int f2325o;

        /* renamed from: b */
        Oscillator f2313b = new Oscillator();

        /* renamed from: m */
        public HashMap<String, ConstraintAttribute> f2324m = new HashMap<>();

        C0325c(int i, int i2, int i3) {
            this.f2319h = i;
            this.f2325o = i2;
            this.f2313b.m42041a(i);
            this.f2314c = new float[i3];
            this.f2315d = new double[i3];
            this.f2316e = new float[i3];
            this.f2317f = new float[i3];
            this.f2318g = new float[i3];
        }

        /* renamed from: a */
        public double m41786a(float f) {
            CurveFit bVar = this.f2320i;
            if (bVar != null) {
                bVar.mo42049a(f, this.f2321j);
            } else {
                double[] dArr = this.f2321j;
                dArr[0] = this.f2317f[0];
                dArr[1] = this.f2314c[0];
            }
            return this.f2321j[0] + (this.f2313b.m42040b(f) * this.f2321j[1]);
        }

        /* renamed from: b */
        public double m41783b(float f) {
            CurveFit bVar = this.f2320i;
            if (bVar != null) {
                double d = f;
                bVar.mo42045b(d, this.f2322k);
                this.f2320i.mo42049a(d, this.f2321j);
            } else {
                double[] dArr = this.f2322k;
                dArr[0] = 0.0d;
                dArr[1] = 0.0d;
            }
            double d2 = f;
            double b = this.f2313b.m42040b(d2);
            double d3 = this.f2313b.m42038d(d2);
            double[] dArr2 = this.f2322k;
            return dArr2[0] + (b * dArr2[1]) + (d3 * this.f2321j[1]);
        }

        /* renamed from: a */
        private ConstraintAttribute m41784a(String str, ConstraintAttribute.AttributeType attributeType) {
            if (this.f2324m.containsKey(str)) {
                ConstraintAttribute constraintAttribute = this.f2324m.get(str);
                if (constraintAttribute.m40728a() == attributeType) {
                    return constraintAttribute;
                }
                throw new IllegalArgumentException("ConstraintAttribute is already a " + constraintAttribute.m40728a().name());
            }
            ConstraintAttribute constraintAttribute2 = new ConstraintAttribute(str, attributeType);
            this.f2324m.put(str, constraintAttribute2);
            return constraintAttribute2;
        }

        /* renamed from: a */
        public void m41785a(int i, int i2, float f, float f2, float f3) {
            this.f2315d[i] = i2 / 100.0d;
            this.f2316e[i] = f;
            this.f2317f[i] = f2;
            this.f2314c[i] = f3;
        }

        /* renamed from: c */
        public void m41782c(float f) {
            this.f2323l = f;
            double[][] dArr = (double[][]) Array.newInstance(double.class, this.f2315d.length, 2);
            float[] fArr = this.f2314c;
            this.f2321j = new double[fArr.length + 1];
            this.f2322k = new double[fArr.length + 1];
            if (this.f2315d[0] > 0.0d) {
                this.f2313b.m42042a(0.0d, this.f2316e[0]);
            }
            double[] dArr2 = this.f2315d;
            int length = dArr2.length - 1;
            if (dArr2[length] < 1.0d) {
                this.f2313b.m42042a(1.0d, this.f2316e[length]);
            }
            for (int i = 0; i < dArr.length; i++) {
                dArr[i][0] = this.f2317f[i];
                int i2 = 0;
                while (true) {
                    float[] fArr2 = this.f2314c;
                    if (i2 < fArr2.length) {
                        dArr[i2][1] = fArr2[i2];
                        i2++;
                    }
                }
                this.f2313b.m42042a(this.f2315d[i], this.f2316e[i]);
            }
            this.f2313b.m42044a();
            double[] dArr3 = this.f2315d;
            if (dArr3.length > 1) {
                this.f2320i = CurveFit.m42072a(0, dArr3, dArr);
            } else {
                this.f2320i = null;
            }
        }
    }
}
