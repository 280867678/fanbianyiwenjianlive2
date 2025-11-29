package androidx.constraintlayout.motion.widget;

import android.annotation.TargetApi;
import android.os.Build;
import android.util.Log;
import android.view.View;
import androidx.constraintlayout.widget.C0402a;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import p006b.p021e.p022a.p023a.AbstractC0943b;
import p006b.p021e.p022a.p023a.C0949f;

/* renamed from: androidx.constraintlayout.motion.widget.g */
/* loaded from: classes.dex */
public abstract class AbstractC0324g {

    /* renamed from: a */
    private AbstractC0943b f1570a;

    /* renamed from: b */
    private C0328d f1571b;

    /* renamed from: c */
    protected C0402a f1572c;

    /* renamed from: d */
    private String f1573d;

    /* renamed from: e */
    private int f1574e = 0;

    /* renamed from: f */
    public int f1575f = 0;

    /* renamed from: g */
    ArrayList<C0340p> f1576g = new ArrayList<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.constraintlayout.motion.widget.g$a */
    /* loaded from: classes.dex */
    public class C0325a implements Comparator<C0340p> {
        C0325a() {
            AbstractC0324g.this = r1;
        }

        @Override // java.util.Comparator
        /* renamed from: a */
        public int compare(C0340p c0340p, C0340p c0340p2) {
            return Integer.compare(c0340p.f1593a, c0340p2.f1593a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.constraintlayout.motion.widget.g$b */
    /* loaded from: classes.dex */
    public static class C0326b extends AbstractC0324g {
        C0326b() {
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractC0324g
        /* renamed from: f */
        public void mo25190f(View view, float f) {
            view.setAlpha(m25204a(f));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.constraintlayout.motion.widget.g$c */
    /* loaded from: classes.dex */
    public static class C0327c extends AbstractC0324g {

        /* renamed from: h */
        float[] f1578h = new float[1];

        C0327c() {
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractC0324g
        /* renamed from: f */
        public void mo25190f(View view, float f) {
            this.f1578h[0] = m25204a(f);
            this.f1572c.m24890i(view, this.f1578h);
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.g$d */
    /* loaded from: classes.dex */
    public static class C0328d {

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
        AbstractC0943b f1587i;

        /* renamed from: j */
        double[] f1588j;

        /* renamed from: k */
        double[] f1589k;

        /* renamed from: l */
        float f1590l;

        /* renamed from: b */
        C0949f f1580b = new C0949f();

        /* renamed from: m */
        public HashMap<String, C0402a> f1591m = new HashMap<>();

        C0328d(int i, int i2, int i3) {
            this.f1586h = i;
            this.f1579a = i2;
            this.f1580b.m22481g(i);
            this.f1581c = new float[i3];
            this.f1582d = new double[i3];
            this.f1583e = new float[i3];
            this.f1584f = new float[i3];
            this.f1585g = new float[i3];
        }

        /* renamed from: a */
        public double m25195a(float f) {
            AbstractC0943b abstractC0943b = this.f1587i;
            if (abstractC0943b != null) {
                double d = f;
                abstractC0943b.mo22491g(d, this.f1589k);
                this.f1587i.mo22494d(d, this.f1588j);
            } else {
                double[] dArr = this.f1589k;
                dArr[0] = 0.0d;
                dArr[1] = 0.0d;
            }
            double d2 = f;
            double m22483e = this.f1580b.m22483e(d2);
            double m22484d = this.f1580b.m22484d(d2);
            double[] dArr2 = this.f1589k;
            return dArr2[0] + (m22483e * dArr2[1]) + (m22484d * this.f1588j[1]);
        }

        /* renamed from: b */
        public double m25194b(float f) {
            AbstractC0943b abstractC0943b = this.f1587i;
            if (abstractC0943b != null) {
                abstractC0943b.mo22494d(f, this.f1588j);
            } else {
                double[] dArr = this.f1588j;
                dArr[0] = this.f1584f[0];
                dArr[1] = this.f1581c[0];
            }
            return this.f1588j[0] + (this.f1580b.m22483e(f) * this.f1588j[1]);
        }

        /* renamed from: c */
        public void m25193c(int i, int i2, float f, float f2, float f3) {
            this.f1582d[i] = i2 / 100.0d;
            this.f1583e[i] = f;
            this.f1584f[i] = f2;
            this.f1581c[i] = f3;
        }

        /* renamed from: d */
        public void m25192d(float f) {
            this.f1590l = f;
            double[][] dArr = (double[][]) Array.newInstance(double.class, this.f1582d.length, 2);
            float[] fArr = this.f1581c;
            this.f1588j = new double[fArr.length + 1];
            this.f1589k = new double[fArr.length + 1];
            if (this.f1582d[0] > 0.0d) {
                this.f1580b.m22487a(0.0d, this.f1583e[0]);
            }
            double[] dArr2 = this.f1582d;
            int length = dArr2.length - 1;
            if (dArr2[length] < 1.0d) {
                this.f1580b.m22487a(1.0d, this.f1583e[length]);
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
                this.f1580b.m22487a(this.f1582d[i], this.f1583e[i]);
            }
            this.f1580b.m22482f();
            double[] dArr3 = this.f1582d;
            this.f1587i = dArr3.length > 1 ? AbstractC0943b.m22502a(0, dArr3, dArr) : null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.constraintlayout.motion.widget.g$e */
    /* loaded from: classes.dex */
    public static class C0329e extends AbstractC0324g {
        C0329e() {
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractC0324g
        /* renamed from: f */
        public void mo25190f(View view, float f) {
            if (Build.VERSION.SDK_INT >= 21) {
                view.setElevation(m25204a(f));
            }
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.g$f */
    /* loaded from: classes.dex */
    public static class C0330f extends AbstractC0324g {
        C0330f() {
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractC0324g
        /* renamed from: f */
        public void mo25190f(View view, float f) {
        }

        /* renamed from: j */
        public void m25191j(View view, float f, double d, double d2) {
            view.setRotation(m25204a(f) + ((float) Math.toDegrees(Math.atan2(d2, d))));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.constraintlayout.motion.widget.g$g */
    /* loaded from: classes.dex */
    public static class C0331g extends AbstractC0324g {

        /* renamed from: h */
        boolean f1592h = false;

        C0331g() {
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractC0324g
        /* renamed from: f */
        public void mo25190f(View view, float f) {
            if (view instanceof MotionLayout) {
                ((MotionLayout) view).setProgress(m25204a(f));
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
                    method.invoke(view, Float.valueOf(m25204a(f)));
                } catch (IllegalAccessException | InvocationTargetException e) {
                    Log.e("KeyCycleOscillator", "unable to setProgress", e);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.constraintlayout.motion.widget.g$h */
    /* loaded from: classes.dex */
    public static class C0332h extends AbstractC0324g {
        C0332h() {
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractC0324g
        /* renamed from: f */
        public void mo25190f(View view, float f) {
            view.setRotation(m25204a(f));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.constraintlayout.motion.widget.g$i */
    /* loaded from: classes.dex */
    public static class C0333i extends AbstractC0324g {
        C0333i() {
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractC0324g
        /* renamed from: f */
        public void mo25190f(View view, float f) {
            view.setRotationX(m25204a(f));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.constraintlayout.motion.widget.g$j */
    /* loaded from: classes.dex */
    public static class C0334j extends AbstractC0324g {
        C0334j() {
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractC0324g
        /* renamed from: f */
        public void mo25190f(View view, float f) {
            view.setRotationY(m25204a(f));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.constraintlayout.motion.widget.g$k */
    /* loaded from: classes.dex */
    public static class C0335k extends AbstractC0324g {
        C0335k() {
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractC0324g
        /* renamed from: f */
        public void mo25190f(View view, float f) {
            view.setScaleX(m25204a(f));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.constraintlayout.motion.widget.g$l */
    /* loaded from: classes.dex */
    public static class C0336l extends AbstractC0324g {
        C0336l() {
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractC0324g
        /* renamed from: f */
        public void mo25190f(View view, float f) {
            view.setScaleY(m25204a(f));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.constraintlayout.motion.widget.g$m */
    /* loaded from: classes.dex */
    public static class C0337m extends AbstractC0324g {
        C0337m() {
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractC0324g
        /* renamed from: f */
        public void mo25190f(View view, float f) {
            view.setTranslationX(m25204a(f));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.constraintlayout.motion.widget.g$n */
    /* loaded from: classes.dex */
    public static class C0338n extends AbstractC0324g {
        C0338n() {
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractC0324g
        /* renamed from: f */
        public void mo25190f(View view, float f) {
            view.setTranslationY(m25204a(f));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.constraintlayout.motion.widget.g$o */
    /* loaded from: classes.dex */
    public static class C0339o extends AbstractC0324g {
        C0339o() {
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractC0324g
        /* renamed from: f */
        public void mo25190f(View view, float f) {
            if (Build.VERSION.SDK_INT >= 21) {
                view.setTranslationZ(m25204a(f));
            }
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.g$p */
    /* loaded from: classes.dex */
    public static class C0340p {

        /* renamed from: a */
        int f1593a;

        /* renamed from: b */
        float f1594b;

        /* renamed from: c */
        float f1595c;

        /* renamed from: d */
        float f1596d;

        public C0340p(int i, float f, float f2, float f3) {
            this.f1593a = i;
            this.f1594b = f3;
            this.f1595c = f2;
            this.f1596d = f;
        }
    }

    /* renamed from: c */
    public static AbstractC0324g m25202c(String str) {
        if (str.startsWith("CUSTOM")) {
            return new C0327c();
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
                return new C0333i();
            case 1:
                return new C0334j();
            case 2:
                return new C0337m();
            case 3:
                return new C0338n();
            case 4:
                return new C0339o();
            case 5:
                return new C0331g();
            case 6:
                return new C0335k();
            case 7:
                return new C0336l();
            case '\b':
                return new C0326b();
            case '\t':
                return new C0332h();
            case '\n':
                return new C0329e();
            case 11:
                return new C0330f();
            case '\f':
                return new C0326b();
            case '\r':
                return new C0326b();
            default:
                return null;
        }
    }

    /* renamed from: a */
    public float m25204a(float f) {
        return (float) this.f1571b.m25194b(f);
    }

    /* renamed from: b */
    public float m25203b(float f) {
        return (float) this.f1571b.m25195a(f);
    }

    /* renamed from: d */
    public void m25201d(int i, int i2, int i3, float f, float f2, float f3) {
        this.f1576g.add(new C0340p(i, f, f2, f3));
        if (i3 != -1) {
            this.f1575f = i3;
        }
        this.f1574e = i2;
    }

    /* renamed from: e */
    public void m25200e(int i, int i2, int i3, float f, float f2, float f3, C0402a c0402a) {
        this.f1576g.add(new C0340p(i, f, f2, f3));
        if (i3 != -1) {
            this.f1575f = i3;
        }
        this.f1574e = i2;
        this.f1572c = c0402a;
    }

    /* renamed from: f */
    public abstract void mo25190f(View view, float f);

    /* renamed from: g */
    public void m25199g(String str) {
        this.f1573d = str;
    }

    @TargetApi(19)
    /* renamed from: h */
    public void m25198h(float f) {
        int size = this.f1576g.size();
        if (size == 0) {
            return;
        }
        Collections.sort(this.f1576g, new C0325a());
        double[] dArr = new double[size];
        double[][] dArr2 = (double[][]) Array.newInstance(double.class, size, 2);
        this.f1571b = new C0328d(this.f1574e, this.f1575f, size);
        Iterator<C0340p> it = this.f1576g.iterator();
        int i = 0;
        while (it.hasNext()) {
            C0340p next = it.next();
            float f2 = next.f1596d;
            dArr[i] = f2 * 0.01d;
            double[] dArr3 = dArr2[i];
            float f3 = next.f1594b;
            dArr3[0] = f3;
            double[] dArr4 = dArr2[i];
            float f4 = next.f1595c;
            dArr4[1] = f4;
            this.f1571b.m25193c(i, next.f1593a, f2, f4, f3);
            i++;
        }
        this.f1571b.m25192d(f);
        this.f1570a = AbstractC0943b.m22502a(0, dArr, dArr2);
    }

    /* renamed from: i */
    public boolean m25197i() {
        return this.f1575f == 1;
    }

    public String toString() {
        String str = this.f1573d;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        Iterator<C0340p> it = this.f1576g.iterator();
        while (it.hasNext()) {
            C0340p next = it.next();
            str = str + "[" + next.f1593a + " , " + decimalFormat.format(next.f1594b) + "] ";
        }
        return str;
    }
}
