package androidx.constraintlayout.motion.widget;

import android.os.Build;
import android.util.Log;
import android.view.View;
import androidx.constraintlayout.motion.widget.u;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.constraintlayout.widget.c;
import androidx.core.app.NotificationCompat;
import b.c.a.a.c;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: MotionConstrainedPoint.java */
/* loaded from: classes.dex */
public class o implements Comparable<o> {
    public static final String Q0 = "MotionPaths";
    public static final boolean R0 = false;
    static final int S0 = 1;
    static final int T0 = 2;
    static String[] U0 = {"position", "x", "y", "width", "height", "pathRotate"};
    private c D0;
    private float F0;
    private float G0;
    private float H0;
    private float I0;
    private float J0;
    int q0;
    private float o0 = 1.0f;
    int p0 = 0;
    private boolean r0 = false;
    private float s0 = 0.0f;
    private float t0 = 0.0f;
    private float u0 = 0.0f;
    public float v0 = 0.0f;
    private float w0 = 1.0f;
    private float x0 = 1.0f;
    private float y0 = Float.NaN;
    private float z0 = Float.NaN;
    private float A0 = 0.0f;
    private float B0 = 0.0f;
    private float C0 = 0.0f;
    private int E0 = 0;
    private float K0 = Float.NaN;
    private float L0 = Float.NaN;
    LinkedHashMap<String, ConstraintAttribute> M0 = new LinkedHashMap<>();
    int N0 = 0;
    double[] O0 = new double[18];
    double[] P0 = new double[18];

    private boolean a(float f, float f2) {
        return (Float.isNaN(f) || Float.isNaN(f2)) ? Float.isNaN(f) != Float.isNaN(f2) : Math.abs(f - f2) > 1.0E-6f;
    }

    boolean b(String str) {
        return this.M0.containsKey(str);
    }

    public void b(View view) {
        a(view.getX(), view.getY(), view.getWidth(), view.getHeight());
        a(view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(o oVar, HashSet<String> hashSet) {
        if (a(this.o0, oVar.o0)) {
            hashSet.add("alpha");
        }
        if (a(this.s0, oVar.s0)) {
            hashSet.add("elevation");
        }
        int i = this.q0;
        int i2 = oVar.q0;
        if (i != i2 && this.p0 == 0 && (i == 0 || i2 == 0)) {
            hashSet.add("alpha");
        }
        if (a(this.t0, oVar.t0)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.K0) || !Float.isNaN(oVar.K0)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.L0) || !Float.isNaN(oVar.L0)) {
            hashSet.add(NotificationCompat.l0);
        }
        if (a(this.u0, oVar.u0)) {
            hashSet.add("rotationX");
        }
        if (a(this.v0, oVar.v0)) {
            hashSet.add("rotationY");
        }
        if (a(this.y0, oVar.y0)) {
            hashSet.add("transformPivotX");
        }
        if (a(this.z0, oVar.z0)) {
            hashSet.add("transformPivotY");
        }
        if (a(this.w0, oVar.w0)) {
            hashSet.add("scaleX");
        }
        if (a(this.x0, oVar.x0)) {
            hashSet.add("scaleY");
        }
        if (a(this.A0, oVar.A0)) {
            hashSet.add("translationX");
        }
        if (a(this.B0, oVar.B0)) {
            hashSet.add("translationY");
        }
        if (a(this.C0, oVar.C0)) {
            hashSet.add("translationZ");
        }
    }

    void a(o oVar, boolean[] zArr, String[] strArr) {
        zArr[0] = zArr[0] | a(this.F0, oVar.F0);
        zArr[1] = zArr[1] | a(this.G0, oVar.G0);
        zArr[2] = zArr[2] | a(this.H0, oVar.H0);
        zArr[3] = zArr[3] | a(this.I0, oVar.I0);
        zArr[4] = a(this.J0, oVar.J0) | zArr[4];
    }

    void a(double[] dArr, int[] iArr) {
        float[] fArr = {this.F0, this.G0, this.H0, this.I0, this.J0, this.o0, this.s0, this.t0, this.u0, this.v0, this.w0, this.x0, this.y0, this.z0, this.A0, this.B0, this.C0, this.K0};
        int i = 0;
        for (int i2 = 0; i2 < iArr.length; i2++) {
            if (iArr[i2] < fArr.length) {
                i++;
                dArr[i] = fArr[iArr[i2]];
            }
        }
    }

    int a(String str) {
        return this.M0.get(str).c();
    }

    int a(String str, double[] dArr, int i) {
        ConstraintAttribute constraintAttribute = this.M0.get(str);
        if (constraintAttribute.c() == 1) {
            dArr[i] = constraintAttribute.b();
            return 1;
        }
        int c2 = constraintAttribute.c();
        float[] fArr = new float[c2];
        constraintAttribute.a(fArr);
        for (int i2 = 0; i2 < c2; i2++) {
            i++;
            dArr[i] = fArr[i2];
        }
        return c2;
    }

    void a(float f, float f2, float f3, float f4) {
        this.G0 = f;
        this.H0 = f2;
        this.I0 = f3;
        this.J0 = f4;
    }

    /* renamed from: a */
    public int compareTo(o oVar) {
        return Float.compare(this.F0, oVar.F0);
    }

    public void a(View view) {
        this.q0 = view.getVisibility();
        this.o0 = view.getVisibility() != 0 ? 0.0f : view.getAlpha();
        this.r0 = false;
        if (Build.VERSION.SDK_INT >= 21) {
            this.s0 = view.getElevation();
        }
        this.t0 = view.getRotation();
        this.u0 = view.getRotationX();
        this.v0 = view.getRotationY();
        this.w0 = view.getScaleX();
        this.x0 = view.getScaleY();
        this.y0 = view.getPivotX();
        this.z0 = view.getPivotY();
        this.A0 = view.getTranslationX();
        this.B0 = view.getTranslationY();
        if (Build.VERSION.SDK_INT >= 21) {
            this.C0 = view.getTranslationZ();
        }
    }

    public void a(c.a aVar) {
        c.d dVar = aVar.f599b;
        this.p0 = dVar.f612c;
        int i = dVar.f611b;
        this.q0 = i;
        this.o0 = (i == 0 || this.p0 != 0) ? aVar.f599b.f613d : 0.0f;
        c.e eVar = aVar.e;
        this.r0 = eVar.l;
        this.s0 = eVar.m;
        this.t0 = eVar.f615b;
        this.u0 = eVar.f616c;
        this.v0 = eVar.f617d;
        this.w0 = eVar.e;
        this.x0 = eVar.f;
        this.y0 = eVar.g;
        this.z0 = eVar.h;
        this.A0 = eVar.i;
        this.B0 = eVar.j;
        this.C0 = eVar.k;
        this.D0 = b.c.a.a.c.a(aVar.f600c.f608c);
        c.C0012c cVar = aVar.f600c;
        this.K0 = cVar.g;
        this.E0 = cVar.e;
        this.L0 = aVar.f599b.e;
        for (String str : aVar.f.keySet()) {
            ConstraintAttribute constraintAttribute = aVar.f.get(str);
            if (constraintAttribute.a() != ConstraintAttribute.AttributeType.STRING_TYPE) {
                this.M0.put(str, constraintAttribute);
            }
        }
    }

    public void a(HashMap<String, u> hashMap, int i) {
        for (String str : hashMap.keySet()) {
            u uVar = hashMap.get(str);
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
                        c2 = 11;
                        break;
                    }
                    break;
                case -1225497656:
                    if (str.equals("translationY")) {
                        c2 = '\f';
                        break;
                    }
                    break;
                case -1225497655:
                    if (str.equals("translationZ")) {
                        c2 = '\r';
                        break;
                    }
                    break;
                case -1001078227:
                    if (str.equals(NotificationCompat.l0)) {
                        c2 = '\b';
                        break;
                    }
                    break;
                case -908189618:
                    if (str.equals("scaleX")) {
                        c2 = '\t';
                        break;
                    }
                    break;
                case -908189617:
                    if (str.equals("scaleY")) {
                        c2 = '\n';
                        break;
                    }
                    break;
                case -760884510:
                    if (str.equals("transformPivotX")) {
                        c2 = 5;
                        break;
                    }
                    break;
                case -760884509:
                    if (str.equals("transformPivotY")) {
                        c2 = 6;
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
                        c2 = 7;
                        break;
                    }
                    break;
                case 92909918:
                    if (str.equals("alpha")) {
                        c2 = 0;
                        break;
                    }
                    break;
            }
            float f = 1.0f;
            float f2 = 0.0f;
            switch (c2) {
                case 0:
                    if (!Float.isNaN(this.o0)) {
                        f = this.o0;
                    }
                    uVar.a(i, f);
                    break;
                case 1:
                    if (!Float.isNaN(this.s0)) {
                        f2 = this.s0;
                    }
                    uVar.a(i, f2);
                    break;
                case 2:
                    if (!Float.isNaN(this.t0)) {
                        f2 = this.t0;
                    }
                    uVar.a(i, f2);
                    break;
                case 3:
                    if (!Float.isNaN(this.u0)) {
                        f2 = this.u0;
                    }
                    uVar.a(i, f2);
                    break;
                case 4:
                    if (!Float.isNaN(this.v0)) {
                        f2 = this.v0;
                    }
                    uVar.a(i, f2);
                    break;
                case 5:
                    if (!Float.isNaN(this.y0)) {
                        f2 = this.y0;
                    }
                    uVar.a(i, f2);
                    break;
                case 6:
                    if (!Float.isNaN(this.z0)) {
                        f2 = this.z0;
                    }
                    uVar.a(i, f2);
                    break;
                case 7:
                    if (!Float.isNaN(this.K0)) {
                        f2 = this.K0;
                    }
                    uVar.a(i, f2);
                    break;
                case '\b':
                    if (!Float.isNaN(this.L0)) {
                        f2 = this.L0;
                    }
                    uVar.a(i, f2);
                    break;
                case '\t':
                    if (!Float.isNaN(this.w0)) {
                        f = this.w0;
                    }
                    uVar.a(i, f);
                    break;
                case '\n':
                    if (!Float.isNaN(this.x0)) {
                        f = this.x0;
                    }
                    uVar.a(i, f);
                    break;
                case 11:
                    if (!Float.isNaN(this.A0)) {
                        f2 = this.A0;
                    }
                    uVar.a(i, f2);
                    break;
                case '\f':
                    if (!Float.isNaN(this.B0)) {
                        f2 = this.B0;
                    }
                    uVar.a(i, f2);
                    break;
                case '\r':
                    if (!Float.isNaN(this.C0)) {
                        f2 = this.C0;
                    }
                    uVar.a(i, f2);
                    break;
                default:
                    if (str.startsWith("CUSTOM")) {
                        String str2 = str.split(",")[1];
                        if (this.M0.containsKey(str2)) {
                            ConstraintAttribute constraintAttribute = this.M0.get(str2);
                            if (uVar instanceof u.b) {
                                ((u.b) uVar).a(i, constraintAttribute);
                                break;
                            } else {
                                Log.e("MotionPaths", str + " splineSet not a CustomSet frame = " + i + ", value" + constraintAttribute.b() + uVar);
                                break;
                            }
                        } else {
                            Log.e("MotionPaths", "UNKNOWN customName " + str2);
                            break;
                        }
                    } else {
                        Log.e("MotionPaths", "UNKNOWN spline " + str);
                        break;
                    }
            }
        }
    }

    public void a(ConstraintWidget constraintWidget, androidx.constraintlayout.widget.c cVar, int i) {
        a(constraintWidget.Q(), constraintWidget.R(), constraintWidget.P(), constraintWidget.o());
        a(cVar.e(i));
    }
}
