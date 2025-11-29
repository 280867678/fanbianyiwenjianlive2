package androidx.constraintlayout.motion.widget;

import android.annotation.TargetApi;
import android.os.Build;
import android.util.Log;
import android.view.View;
import androidx.constraintlayout.widget.C0391a;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import p006b.p021e.p022a.p023a.AbstractC0925b;
import p006b.p021e.p022a.p023a.C0931f;

/* renamed from: androidx.constraintlayout.motion.widget.g */
/* loaded from: classes.dex */
public abstract class AbstractC0313g {

    /* renamed from: a */
    private AbstractC0925b f1570a;

    /* renamed from: b */
    private C0317d f1571b;

    /* renamed from: c */
    protected C0391a f1572c;

    /* renamed from: d */
    private String f1573d;

    /* renamed from: e */
    private int f1574e = 0;

    /* renamed from: f */
    public int f1575f = 0;

    /* renamed from: g */
    ArrayList<C0329p> f1576g = new ArrayList<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.constraintlayout.motion.widget.g$a */
    /* loaded from: classes.dex */
    public class C0314a implements Comparator<C0329p> {
        C0314a() {
            AbstractC0313g.this = r1;
        }

        @Override // java.util.Comparator
        /* renamed from: a */
        public int compare(C0329p c0329p, C0329p c0329p2) {
            return Integer.compare(c0329p.f1593a, c0329p2.f1593a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.constraintlayout.motion.widget.g$b */
    /* loaded from: classes.dex */
    public static class C0315b extends AbstractC0313g {
        C0315b() {
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractC0313g
        /* renamed from: f */
        public void mo2177f(View view, float f) {
            view.setAlpha(mo2173a(f));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.constraintlayout.motion.widget.g$c */
    /* loaded from: classes.dex */
    public static class C0316c extends AbstractC0313g {

        /* renamed from: h */
        float[] f1578h = new float[1];

        C0316c() {
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractC0313g
        /* renamed from: f */
        public void mo2177f(View view, float f) {
            this.f1578h[0] = mo2173a(f);
            this.f1572c.mo2444i(view, this.f1578h);
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.g$d */
    /* loaded from: classes.dex */
    public static class C0317d {

        /* renamed from: a */
        private final int f1579a;

        /* renamed from: c */
        float[] f1581c;

        /* renamed from: d */
        double[] f1582d;

        /* renamed from: e */
        float[] f1583e;

        /* renamed from: f */
        float[] f1584f;

        /* renamed from: g */
        float[] f1585g;

        /* renamed from: h */
        int f1586h;

        /* renamed from: i */
        AbstractC0925b f1587i;

        /* renamed from: j */
        double[] f1588j;

        /* renamed from: k */
        double[] f1589k;

        /* renamed from: l */
        float f1590l;

        /* renamed from: b */
        C0931f f1580b = new C0931f();

        /* renamed from: m */
        public HashMap<String, C0391a> f1591m = new HashMap<>();

        C0317d(int i, int i2, int i3) {
            this.f1586h = i;
            this.f1579a = i2;
            this.f1580b.mo5437g(i);
            this.f1581c = new float[i3];
            this.f1582d = new double[i3];
            this.f1583e = new float[i3];
            this.f1584f = new float[i3];
            this.f1585g = new float[i3];
        }

        /* renamed from: a */
        public double mo2184a(float f) {
            AbstractC0925b abstractC0925b = this.f1587i;
            if (abstractC0925b != null) {
                double d = f;
                abstractC0925b.mo5416g(d, this.f1589k);
                this.f1587i.mo5413d(d, this.f1588j);
            } else {
                double[] dArr = this.f1589k;
                dArr[0] = 0.0d;
                dArr[1] = 0.0d;
            }
            double d2 = f;
            double mo5435e = this.f1580b.mo5435e(d2);
            double mo5434d = this.f1580b.mo5434d(d2);
            double[] dArr2 = this.f1589k;
            return dArr2[0] + (mo5435e * dArr2[1]) + (mo5434d * this.f1588j[1]);
        }

        /* renamed from: b */
        public double mo2185b(float f) {
            AbstractC0925b abstractC0925b = this.f1587i;
            if (abstractC0925b != null) {
                abstractC0925b.mo5413d(f, this.f1588j);
            } else {
                double[] dArr = this.f1588j;
                dArr[0] = this.f1584f[0];
                dArr[1] = this.f1581c[0];
            }
            return this.f1588j[0] + (this.f1580b.mo5435e(f) * this.f1588j[1]);
        }

        /* renamed from: c */
        public void mo2186c(int i, int i2, float f, float f2, float f3) {
            this.f1582d[i] = i2 / 100.0d;
            this.f1583e[i] = f;
            this.f1584f[i] = f2;
            this.f1581c[i] = f3;
        }

        /* renamed from: d */
        public void mo2187d(float f) {
            this.f1590l = f;
            double[][] dArr = (double[][]) Array.newInstance(double.class, this.f1582d.length, 2);
            float[] fArr = this.f1581c;
            this.f1588j = new double[fArr.length + 1];
            this.f1589k = new double[fArr.length + 1];
            if (this.f1582d[0] > 0.0d) {
                this.f1580b.mo5431a(0.0d, this.f1583e[0]);
            }
            double[] dArr2 = this.f1582d;
            int length = dArr2.length - 1;
            if (dArr2[length] < 1.0d) {
                this.f1580b.mo5431a(1.0d, this.f1583e[length]);
            }
            for (int i = 0; i < dArr.length; i++) {
                dArr[i][0] = this.f1584f[i];
                int i2 = 0;
                while (true) {
                    float[] fArr2 = this.f1581c;
                    if (i2 < fArr2.length) {
                        dArr[i2][1] = fArr2[i2];
                        i2++;
                    }
                }
                this.f1580b.mo5431a(this.f1582d[i], this.f1583e[i]);
            }
            this.f1580b.mo5436f();
            double[] dArr3 = this.f1582d;
            this.f1587i = dArr3.length > 1 ? AbstractC0925b.m5178a(0, dArr3, dArr) : null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.constraintlayout.motion.widget.g$e */
    /* loaded from: classes.dex */
    public static class C0318e extends AbstractC0313g {
        C0318e() {
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractC0313g
        /* renamed from: f */
        public void mo2177f(View view, float f) {
            if (Build.VERSION.SDK_INT >= 21) {
                view.setElevation(mo2173a(f));
            }
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.g$f */
    /* loaded from: classes.dex */
    public static class C0319f extends AbstractC0313g {
        C0319f() {
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractC0313g
        /* renamed from: f */
        public void mo2177f(View view, float f) {
        }

        /* renamed from: j */
        public void mo2188j(View view, float f, double d, double d2) {
            view.setRotation(mo2173a(f) + ((float) Math.toDegrees(Math.atan2(d2, d))));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.constraintlayout.motion.widget.g$g */
    /* loaded from: classes.dex */
    public static class C0320g extends AbstractC0313g {

        /* renamed from: h */
        boolean f1592h = false;

        C0320g() {
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractC0313g
        /* renamed from: f */
        public void mo2177f(View view, float f) {
            if (view instanceof MotionLayout) {
                ((MotionLayout) view).setProgress(mo2173a(f));
            } else if (this.f1592h) {
            } else {
                Method method = null;
                try {
                    method = view.getClass().getMethod("setProgress", Float.TYPE);
                } catch (NoSuchMethodException unused) {
                    this.f1592h = true;
                }
                if (method == null) {
                    return;
                }
                try {
                    method.invoke(view, Float.valueOf(mo2173a(f)));
                } catch (IllegalAccessException | InvocationTargetException e) {
                    Log.e("KeyCycleOscillator", "unable to setProgress", e);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.constraintlayout.motion.widget.g$h */
    /* loaded from: classes.dex */
    public static class C0321h extends AbstractC0313g {
        C0321h() {
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractC0313g
        /* renamed from: f */
        public void mo2177f(View view, float f) {
            view.setRotation(mo2173a(f));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.constraintlayout.motion.widget.g$i */
    /* loaded from: classes.dex */
    public static class C0322i extends AbstractC0313g {
        C0322i() {
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractC0313g
        /* renamed from: f */
        public void mo2177f(View view, float f) {
            view.setRotationX(mo2173a(f));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.constraintlayout.motion.widget.g$j */
    /* loaded from: classes.dex */
    public static class C0323j extends AbstractC0313g {
        C0323j() {
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractC0313g
        /* renamed from: f */
        public void mo2177f(View view, float f) {
            view.setRotationY(mo2173a(f));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.constraintlayout.motion.widget.g$k */
    /* loaded from: classes.dex */
    public static class C0324k extends AbstractC0313g {
        C0324k() {
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractC0313g
        /* renamed from: f */
        public void mo2177f(View view, float f) {
            view.setScaleX(mo2173a(f));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.constraintlayout.motion.widget.g$l */
    /* loaded from: classes.dex */
    public static class C0325l extends AbstractC0313g {
        C0325l() {
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractC0313g
        /* renamed from: f */
        public void mo2177f(View view, float f) {
            view.setScaleY(mo2173a(f));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.constraintlayout.motion.widget.g$m */
    /* loaded from: classes.dex */
    public static class C0326m extends AbstractC0313g {
        C0326m() {
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractC0313g
        /* renamed from: f */
        public void mo2177f(View view, float f) {
            view.setTranslationX(mo2173a(f));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.constraintlayout.motion.widget.g$n */
    /* loaded from: classes.dex */
    public static class C0327n extends AbstractC0313g {
        C0327n() {
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractC0313g
        /* renamed from: f */
        public void mo2177f(View view, float f) {
            view.setTranslationY(mo2173a(f));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.constraintlayout.motion.widget.g$o */
    /* loaded from: classes.dex */
    public static class C0328o extends AbstractC0313g {
        C0328o() {
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractC0313g
        /* renamed from: f */
        public void mo2177f(View view, float f) {
            if (Build.VERSION.SDK_INT >= 21) {
                view.setTranslationZ(mo2173a(f));
            }
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.g$p */
    /* loaded from: classes.dex */
    public static class C0329p {

        /* renamed from: a */
        int f1593a;

        /* renamed from: b */
        float f1594b;

        /* renamed from: c */
        float f1595c;

        /* renamed from: d */
        float f1596d;

        public C0329p(int i, float f, float f2, float f3) {
            this.f1593a = i;
            this.f1594b = f3;
            this.f1595c = f2;
            this.f1596d = f;
        }
    }

    /* renamed from: c */
    public static AbstractC0313g m1819c(String str) {
        if (str.startsWith("CUSTOM")) {
            return new C0316c();
        }
        char c = 65535;
        switch (str.hashCode()) {
            case -1249320806:
                if (str.equals("rotationX")) {
                    c = 0;
                    break;
                }
                break;
            case -1249320805:
                if (str.equals("rotationY")) {
                    c = 1;
                    break;
                }
                break;
            case -1225497657:
                if (str.equals("translationX")) {
                    c = 2;
                    break;
                }
                break;
            case -1225497656:
                if (str.equals("translationY")) {
                    c = 3;
                    break;
                }
                break;
            case -1225497655:
                if (str.equals("translationZ")) {
                    c = 4;
                    break;
                }
                break;
            case -1001078227:
                if (str.equals("progress")) {
                    c = 5;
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
                    c = '\b';
                    break;
                }
                break;
            case -40300674:
                if (str.equals("rotation")) {
                    c = '\t';
                    break;
                }
                break;
            case -4379043:
                if (str.equals("elevation")) {
                    c = '\n';
                    break;
                }
                break;
            case 37232917:
                if (str.equals("transitionPathRotate")) {
                    c = 11;
                    break;
                }
                break;
            case 92909918:
                if (str.equals("alpha")) {
                    c = '\f';
                    break;
                }
                break;
            case 156108012:
                if (str.equals("waveOffset")) {
                    c = '\r';
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return new C0322i();
            case 1:
                return new C0323j();
            case 2:
                return new C0326m();
            case 3:
                return new C0327n();
            case 4:
                return new C0328o();
            case 5:
                return new C0320g();
            case 6:
                return new C0324k();
            case 7:
                return new C0325l();
            case '\b':
                return new C0315b();
            case '\t':
                return new C0321h();
            case '\n':
                return new C0318e();
            case 11:
                return new C0319f();
            case '\f':
                return new C0315b();
            case '\r':
                return new C0315b();
            default:
                return null;
        }
    }

    /* renamed from: a */
    public float mo2173a(float f) {
        return (float) this.f1571b.mo2185b(f);
    }

    /* renamed from: b */
    public float mo2174b(float f) {
        return (float) this.f1571b.mo2184a(f);
    }

    /* renamed from: d */
    public void mo2175d(int i, int i2, int i3, float f, float f2, float f3) {
        this.f1576g.add(new C0329p(i, f, f2, f3));
        if (i3 != -1) {
            this.f1575f = i3;
        }
        this.f1574e = i2;
    }

    /* renamed from: e */
    public void mo2176e(int i, int i2, int i3, float f, float f2, float f3, C0391a c0391a) {
        this.f1576g.add(new C0329p(i, f, f2, f3));
        if (i3 != -1) {
            this.f1575f = i3;
        }
        this.f1574e = i2;
        this.f1572c = c0391a;
    }

    /* renamed from: f */
    public abstract void mo2177f(View view, float f);

    /* renamed from: g */
    public void mo2178g(String str) {
        this.f1573d = str;
    }

    @TargetApi(19)
    /* renamed from: h */
    public void mo2179h(float f) {
        int size = this.f1576g.size();
        if (size == 0) {
            return;
        }
        Collections.sort(this.f1576g, new C0314a());
        double[] dArr = new double[size];
        double[][] dArr2 = (double[][]) Array.newInstance(double.class, size, 2);
        this.f1571b = new C0317d(this.f1574e, this.f1575f, size);
        Iterator<C0329p> it = this.f1576g.iterator();
        int i = 0;
        while (it.hasNext()) {
            C0329p next = it.next();
            float f2 = next.f1596d;
            dArr[i] = f2 * 0.01d;
            double[] dArr3 = dArr2[i];
            float f3 = next.f1594b;
            dArr3[0] = f3;
            double[] dArr4 = dArr2[i];
            float f4 = next.f1595c;
            dArr4[1] = f4;
            this.f1571b.mo2186c(i, next.f1593a, f2, f4, f3);
            i++;
        }
        this.f1571b.mo2187d(f);
        this.f1570a = AbstractC0925b.m5178a(0, dArr, dArr2);
    }

    /* renamed from: i */
    public boolean mo2180i() {
        return this.f1575f == 1;
    }

    public String toString() {
        String str = this.f1573d;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        Iterator<C0329p> it = this.f1576g.iterator();
        while (it.hasNext()) {
            C0329p next = it.next();
            str = str + "[" + next.f1593a + " , " + decimalFormat.format(next.f1594b) + "] ";
        }
        return str;
    }
}
