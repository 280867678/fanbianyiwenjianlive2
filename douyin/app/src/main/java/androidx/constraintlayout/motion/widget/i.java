package androidx.constraintlayout.motion.widget;

import android.annotation.TargetApi;
import android.os.Build;
import android.util.Log;
import android.view.View;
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

/* compiled from: KeyCycleOscillator.java */
/* loaded from: classes.dex */
public abstract class i {
    private static final String h = "KeyCycleOscillator";

    /* renamed from: a  reason: collision with root package name */
    private b.c.a.a.b f368a;

    /* renamed from: b  reason: collision with root package name */
    private d f369b;

    /* renamed from: c  reason: collision with root package name */
    protected ConstraintAttribute f370c;

    /* renamed from: d  reason: collision with root package name */
    private String f371d;
    private int e = 0;
    public int f = 0;
    ArrayList<r> g = new ArrayList<>();

    /* compiled from: KeyCycleOscillator.java */
    /* loaded from: classes.dex */
    class a implements Comparator<r> {
        a() {
        }

        /* renamed from: a */
        public int compare(r rVar, r rVar2) {
            return Integer.compare(rVar.f376a, rVar2.f376a);
        }
    }

    /* compiled from: KeyCycleOscillator.java */
    /* loaded from: classes.dex */
    static class b extends i {
        b() {
        }

        @Override // androidx.constraintlayout.motion.widget.i
        public void a(View view, float f) {
            view.setAlpha(a(f));
        }
    }

    /* compiled from: KeyCycleOscillator.java */
    /* loaded from: classes.dex */
    static class c extends i {
        float[] i = new float[1];

        c() {
        }

        @Override // androidx.constraintlayout.motion.widget.i
        public void a(View view, float f) {
            this.i[0] = a(f);
            this.f370c.a(view, this.i);
        }
    }

    /* compiled from: KeyCycleOscillator.java */
    /* loaded from: classes.dex */
    static class e extends i {
        e() {
        }

        @Override // androidx.constraintlayout.motion.widget.i
        public void a(View view, float f) {
            if (Build.VERSION.SDK_INT >= 21) {
                view.setElevation(a(f));
            }
        }
    }

    /* compiled from: KeyCycleOscillator.java */
    /* loaded from: classes.dex */
    private static class f {
        private f() {
        }

        private static int a(int[] iArr, float[] fArr, int i, int i2) {
            int i3 = iArr[i2];
            int i4 = i;
            while (i < i2) {
                if (iArr[i] <= i3) {
                    c(iArr, fArr, i4, i);
                    i4++;
                }
                i++;
            }
            c(iArr, fArr, i4, i2);
            return i4;
        }

        static void b(int[] iArr, float[] fArr, int i, int i2) {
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
                    int a2 = a(iArr, fArr, i5, i6);
                    int i7 = i3 + 1;
                    iArr2[i3] = a2 - 1;
                    int i8 = i7 + 1;
                    iArr2[i7] = i5;
                    int i9 = i8 + 1;
                    iArr2[i8] = i6;
                    i3 = i9 + 1;
                    iArr2[i9] = a2 + 1;
                }
            }
        }

        private static void c(int[] iArr, float[] fArr, int i, int i2) {
            int i3 = iArr[i];
            iArr[i] = iArr[i2];
            iArr[i2] = i3;
            float f = fArr[i];
            fArr[i] = fArr[i2];
            fArr[i2] = f;
        }
    }

    /* compiled from: KeyCycleOscillator.java */
    /* loaded from: classes.dex */
    private static class g {
        private g() {
        }

        private static int a(int[] iArr, float[] fArr, float[] fArr2, int i, int i2) {
            int i3 = iArr[i2];
            int i4 = i;
            while (i < i2) {
                if (iArr[i] <= i3) {
                    c(iArr, fArr, fArr2, i4, i);
                    i4++;
                }
                i++;
            }
            c(iArr, fArr, fArr2, i4, i2);
            return i4;
        }

        static void b(int[] iArr, float[] fArr, float[] fArr2, int i, int i2) {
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
                    int a2 = a(iArr, fArr, fArr2, i5, i6);
                    int i7 = i3 + 1;
                    iArr2[i3] = a2 - 1;
                    int i8 = i7 + 1;
                    iArr2[i7] = i5;
                    int i9 = i8 + 1;
                    iArr2[i8] = i6;
                    i3 = i9 + 1;
                    iArr2[i9] = a2 + 1;
                }
            }
        }

        private static void c(int[] iArr, float[] fArr, float[] fArr2, int i, int i2) {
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
    /* loaded from: classes.dex */
    public static class h extends i {
        h() {
        }

        @Override // androidx.constraintlayout.motion.widget.i
        public void a(View view, float f) {
        }

        public void a(View view, float f, double d2, double d3) {
            view.setRotation(a(f) + ((float) Math.toDegrees(Math.atan2(d3, d2))));
        }
    }

    /* compiled from: KeyCycleOscillator.java */
    /* renamed from: androidx.constraintlayout.motion.widget.i$i  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    static class C0008i extends i {
        boolean i = false;

        C0008i() {
        }

        @Override // androidx.constraintlayout.motion.widget.i
        public void a(View view, float f) {
            if (view instanceof MotionLayout) {
                ((MotionLayout) view).setProgress(a(f));
            } else if (!this.i) {
                Method method = null;
                try {
                    method = view.getClass().getMethod("setProgress", Float.TYPE);
                } catch (NoSuchMethodException unused) {
                    this.i = true;
                }
                if (method != null) {
                    try {
                        method.invoke(view, Float.valueOf(a(f)));
                    } catch (IllegalAccessException e) {
                        Log.e(i.h, "unable to setProgress", e);
                    } catch (InvocationTargetException e2) {
                        Log.e(i.h, "unable to setProgress", e2);
                    }
                }
            }
        }
    }

    /* compiled from: KeyCycleOscillator.java */
    /* loaded from: classes.dex */
    static class j extends i {
        j() {
        }

        @Override // androidx.constraintlayout.motion.widget.i
        public void a(View view, float f) {
            view.setRotation(a(f));
        }
    }

    /* compiled from: KeyCycleOscillator.java */
    /* loaded from: classes.dex */
    static class k extends i {
        k() {
        }

        @Override // androidx.constraintlayout.motion.widget.i
        public void a(View view, float f) {
            view.setRotationX(a(f));
        }
    }

    /* compiled from: KeyCycleOscillator.java */
    /* loaded from: classes.dex */
    static class l extends i {
        l() {
        }

        @Override // androidx.constraintlayout.motion.widget.i
        public void a(View view, float f) {
            view.setRotationY(a(f));
        }
    }

    /* compiled from: KeyCycleOscillator.java */
    /* loaded from: classes.dex */
    static class m extends i {
        m() {
        }

        @Override // androidx.constraintlayout.motion.widget.i
        public void a(View view, float f) {
            view.setScaleX(a(f));
        }
    }

    /* compiled from: KeyCycleOscillator.java */
    /* loaded from: classes.dex */
    static class n extends i {
        n() {
        }

        @Override // androidx.constraintlayout.motion.widget.i
        public void a(View view, float f) {
            view.setScaleY(a(f));
        }
    }

    /* compiled from: KeyCycleOscillator.java */
    /* loaded from: classes.dex */
    static class o extends i {
        o() {
        }

        @Override // androidx.constraintlayout.motion.widget.i
        public void a(View view, float f) {
            view.setTranslationX(a(f));
        }
    }

    /* compiled from: KeyCycleOscillator.java */
    /* loaded from: classes.dex */
    static class p extends i {
        p() {
        }

        @Override // androidx.constraintlayout.motion.widget.i
        public void a(View view, float f) {
            view.setTranslationY(a(f));
        }
    }

    /* compiled from: KeyCycleOscillator.java */
    /* loaded from: classes.dex */
    static class q extends i {
        q() {
        }

        @Override // androidx.constraintlayout.motion.widget.i
        public void a(View view, float f) {
            if (Build.VERSION.SDK_INT >= 21) {
                view.setTranslationZ(a(f));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: KeyCycleOscillator.java */
    /* loaded from: classes.dex */
    public static class r {

        /* renamed from: a  reason: collision with root package name */
        int f376a;

        /* renamed from: b  reason: collision with root package name */
        float f377b;

        /* renamed from: c  reason: collision with root package name */
        float f378c;

        /* renamed from: d  reason: collision with root package name */
        float f379d;

        public r(int i, float f, float f2, float f3) {
            this.f376a = i;
            this.f377b = f3;
            this.f378c = f2;
            this.f379d = f;
        }
    }

    public abstract void a(View view, float f2);

    public void a(String str) {
        this.f371d = str;
    }

    public boolean b() {
        return this.f == 1;
    }

    @TargetApi(19)
    public void c(float f2) {
        int size = this.g.size();
        if (size != 0) {
            Collections.sort(this.g, new a());
            double[] dArr = new double[size];
            double[][] dArr2 = (double[][]) Array.newInstance(double.class, size, 2);
            this.f369b = new d(this.e, this.f, size);
            Iterator<r> it = this.g.iterator();
            int i = 0;
            while (it.hasNext()) {
                r next = it.next();
                float f3 = next.f379d;
                dArr[i] = f3 * 0.01d;
                double[] dArr3 = dArr2[i];
                float f4 = next.f377b;
                dArr3[0] = f4;
                double[] dArr4 = dArr2[i];
                float f5 = next.f378c;
                dArr4[1] = f5;
                this.f369b.a(i, next.f376a, f3, f5, f4);
                i++;
            }
            this.f369b.c(f2);
            this.f368a = b.c.a.a.b.a(0, dArr, dArr2);
        }
    }

    public String toString() {
        String str = this.f371d;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        Iterator<r> it = this.g.iterator();
        while (it.hasNext()) {
            r next = it.next();
            str = str + "[" + next.f376a + " , " + decimalFormat.format(next.f377b) + "] ";
        }
        return str;
    }

    public float a(float f2) {
        return (float) this.f369b.b(f2);
    }

    public float b(float f2) {
        return (float) this.f369b.a(f2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static i b(String str) {
        if (str.startsWith("CUSTOM")) {
            return new c();
        }
        char c2 = 65535;
        switch (str.hashCode()) {
            case -1249320806:
                if (str.equals("rotationX")) {
                    c2 = 3;
                    break;
                }
                break;
            case -1249320805:
                if (str.equals("rotationY")) {
                    c2 = 4;
                    break;
                }
                break;
            case -1225497657:
                if (str.equals("translationX")) {
                    c2 = '\n';
                    break;
                }
                break;
            case -1225497656:
                if (str.equals("translationY")) {
                    c2 = 11;
                    break;
                }
                break;
            case -1225497655:
                if (str.equals("translationZ")) {
                    c2 = '\f';
                    break;
                }
                break;
            case -1001078227:
                if (str.equals(NotificationCompat.l0)) {
                    c2 = '\r';
                    break;
                }
                break;
            case -908189618:
                if (str.equals("scaleX")) {
                    c2 = 6;
                    break;
                }
                break;
            case -908189617:
                if (str.equals("scaleY")) {
                    c2 = 7;
                    break;
                }
                break;
            case -797520672:
                if (str.equals("waveVariesBy")) {
                    c2 = '\t';
                    break;
                }
                break;
            case -40300674:
                if (str.equals("rotation")) {
                    c2 = 2;
                    break;
                }
                break;
            case -4379043:
                if (str.equals("elevation")) {
                    c2 = 1;
                    break;
                }
                break;
            case 37232917:
                if (str.equals("transitionPathRotate")) {
                    c2 = 5;
                    break;
                }
                break;
            case 92909918:
                if (str.equals("alpha")) {
                    c2 = 0;
                    break;
                }
                break;
            case 156108012:
                if (str.equals("waveOffset")) {
                    c2 = '\b';
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
                return new b();
            case 1:
                return new e();
            case 2:
                return new j();
            case 3:
                return new k();
            case 4:
                return new l();
            case 5:
                return new h();
            case 6:
                return new m();
            case 7:
                return new n();
            case '\b':
                return new b();
            case '\t':
                return new b();
            case '\n':
                return new o();
            case 11:
                return new p();
            case '\f':
                return new q();
            case '\r':
                return new C0008i();
            default:
                return null;
        }
    }

    public b.c.a.a.b a() {
        return this.f368a;
    }

    public void a(int i, int i2, int i3, float f2, float f3, float f4, ConstraintAttribute constraintAttribute) {
        this.g.add(new r(i, f2, f3, f4));
        if (i3 != -1) {
            this.f = i3;
        }
        this.e = i2;
        this.f370c = constraintAttribute;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: KeyCycleOscillator.java */
    /* loaded from: classes.dex */
    public static class d {
        static final int n = -1;
        private static final String o = "CycleOscillator";

        /* renamed from: a  reason: collision with root package name */
        private final int f372a;

        /* renamed from: c  reason: collision with root package name */
        float[] f374c;

        /* renamed from: d  reason: collision with root package name */
        double[] f375d;
        float[] e;
        float[] f;
        float[] g;
        int h;
        b.c.a.a.b i;
        double[] j;
        double[] k;
        float l;

        /* renamed from: b  reason: collision with root package name */
        b.c.a.a.g f373b = new b.c.a.a.g();
        public HashMap<String, ConstraintAttribute> m = new HashMap<>();

        d(int i, int i2, int i3) {
            this.h = i;
            this.f372a = i2;
            this.f373b.a(i);
            this.f374c = new float[i3];
            this.f375d = new double[i3];
            this.e = new float[i3];
            this.f = new float[i3];
            this.g = new float[i3];
        }

        public double a(float f) {
            b.c.a.a.b bVar = this.i;
            if (bVar != null) {
                double d2 = f;
                bVar.b(d2, this.k);
                this.i.a(d2, this.j);
            } else {
                double[] dArr = this.k;
                dArr[0] = 0.0d;
                dArr[1] = 0.0d;
            }
            double d3 = f;
            double d4 = this.f373b.d(d3);
            double c2 = this.f373b.c(d3);
            double[] dArr2 = this.k;
            return dArr2[0] + (d4 * dArr2[1]) + (c2 * this.j[1]);
        }

        public double b(float f) {
            b.c.a.a.b bVar = this.i;
            if (bVar != null) {
                bVar.a(f, this.j);
            } else {
                double[] dArr = this.j;
                dArr[0] = this.f[0];
                dArr[1] = this.f374c[0];
            }
            return this.j[0] + (this.f373b.d(f) * this.j[1]);
        }

        public void c(float f) {
            this.l = f;
            double[][] dArr = (double[][]) Array.newInstance(double.class, this.f375d.length, 2);
            float[] fArr = this.f374c;
            this.j = new double[fArr.length + 1];
            this.k = new double[fArr.length + 1];
            if (this.f375d[0] > 0.0d) {
                this.f373b.a(0.0d, this.e[0]);
            }
            double[] dArr2 = this.f375d;
            int length = dArr2.length - 1;
            if (dArr2[length] < 1.0d) {
                this.f373b.a(1.0d, this.e[length]);
            }
            for (int i = 0; i < dArr.length; i++) {
                dArr[i][0] = this.f[i];
                int i2 = 0;
                while (true) {
                    float[] fArr2 = this.f374c;
                    if (i2 < fArr2.length) {
                        dArr[i2][1] = fArr2[i2];
                        i2++;
                    }
                }
                this.f373b.a(this.f375d[i], this.e[i]);
            }
            this.f373b.a();
            double[] dArr3 = this.f375d;
            if (dArr3.length > 1) {
                this.i = b.c.a.a.b.a(0, dArr3, dArr);
            } else {
                this.i = null;
            }
        }

        private ConstraintAttribute a(String str, ConstraintAttribute.AttributeType attributeType) {
            if (this.m.containsKey(str)) {
                ConstraintAttribute constraintAttribute = this.m.get(str);
                if (constraintAttribute.a() == attributeType) {
                    return constraintAttribute;
                }
                throw new IllegalArgumentException("ConstraintAttribute is already a " + constraintAttribute.a().name());
            }
            ConstraintAttribute constraintAttribute2 = new ConstraintAttribute(str, attributeType);
            this.m.put(str, constraintAttribute2);
            return constraintAttribute2;
        }

        public void a(int i, int i2, float f, float f2, float f3) {
            this.f375d[i] = i2 / 100.0d;
            this.e[i] = f;
            this.f[i] = f2;
            this.f374c[i] = f3;
        }
    }

    public void a(int i, int i2, int i3, float f2, float f3, float f4) {
        this.g.add(new r(i, f2, f3, f4));
        if (i3 != -1) {
            this.f = i3;
        }
        this.e = i2;
    }
}
