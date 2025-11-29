package androidx.constraintlayout.motion.widget;

import android.os.Build;
import android.util.Log;
import android.view.View;
import androidx.constraintlayout.motion.p016a.Easing;
import androidx.constraintlayout.motion.widget.SplineSet;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.core.app.NotificationCompat;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.constraintlayout.motion.widget.o */
/* loaded from: classes.dex */
public class MotionConstrainedPoint implements Comparable<MotionConstrainedPoint> {

    /* renamed from: a */
    public static final String f2444a = "MotionPaths";

    /* renamed from: b */
    public static final boolean f2445b = false;

    /* renamed from: f */
    static final int f2446f = 1;

    /* renamed from: g */
    static final int f2447g = 2;

    /* renamed from: h */
    static String[] f2448h = {"position", "x", "y", "width", "height", "pathRotate"};

    /* renamed from: A */
    private float f2449A;

    /* renamed from: B */
    private float f2450B;

    /* renamed from: C */
    private float f2451C;

    /* renamed from: D */
    private float f2452D;

    /* renamed from: E */
    private float f2453E;

    /* renamed from: d */
    int f2457d;

    /* renamed from: y */
    private Easing f2475y;

    /* renamed from: m */
    private float f2463m = 1.0f;

    /* renamed from: c */
    int f2456c = 0;

    /* renamed from: n */
    private boolean f2464n = false;

    /* renamed from: o */
    private float f2465o = 0.0f;

    /* renamed from: p */
    private float f2466p = 0.0f;

    /* renamed from: q */
    private float f2467q = 0.0f;

    /* renamed from: e */
    public float f2458e = 0.0f;

    /* renamed from: r */
    private float f2468r = 1.0f;

    /* renamed from: s */
    private float f2469s = 1.0f;

    /* renamed from: t */
    private float f2470t = Float.NaN;

    /* renamed from: u */
    private float f2471u = Float.NaN;

    /* renamed from: v */
    private float f2472v = 0.0f;

    /* renamed from: w */
    private float f2473w = 0.0f;

    /* renamed from: x */
    private float f2474x = 0.0f;

    /* renamed from: z */
    private int f2476z = 0;

    /* renamed from: F */
    private float f2454F = Float.NaN;

    /* renamed from: G */
    private float f2455G = Float.NaN;

    /* renamed from: i */
    LinkedHashMap<String, ConstraintAttribute> f2459i = new LinkedHashMap<>();

    /* renamed from: j */
    int f2460j = 0;

    /* renamed from: k */
    double[] f2461k = new double[18];

    /* renamed from: l */
    double[] f2462l = new double[18];

    /* renamed from: a */
    private boolean m41699a(float f, float f2) {
        return (Float.isNaN(f) || Float.isNaN(f2)) ? Float.isNaN(f) != Float.isNaN(f2) : Math.abs(f - f2) > 1.0E-6f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m41695a(MotionConstrainedPoint oVar, HashSet<String> hashSet) {
        if (m41699a(this.f2463m, oVar.f2463m)) {
            hashSet.add("alpha");
        }
        if (m41699a(this.f2465o, oVar.f2465o)) {
            hashSet.add("elevation");
        }
        int i = this.f2457d;
        int i2 = oVar.f2457d;
        if (i != i2 && this.f2456c == 0 && (i == 0 || i2 == 0)) {
            hashSet.add("alpha");
        }
        if (m41699a(this.f2466p, oVar.f2466p)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.f2454F) || !Float.isNaN(oVar.f2454F)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.f2455G) || !Float.isNaN(oVar.f2455G)) {
            hashSet.add(NotificationCompat.f4168al);
        }
        if (m41699a(this.f2467q, oVar.f2467q)) {
            hashSet.add("rotationX");
        }
        if (m41699a(this.f2458e, oVar.f2458e)) {
            hashSet.add("rotationY");
        }
        if (m41699a(this.f2470t, oVar.f2470t)) {
            hashSet.add("transformPivotX");
        }
        if (m41699a(this.f2471u, oVar.f2471u)) {
            hashSet.add("transformPivotY");
        }
        if (m41699a(this.f2468r, oVar.f2468r)) {
            hashSet.add("scaleX");
        }
        if (m41699a(this.f2469s, oVar.f2469s)) {
            hashSet.add("scaleY");
        }
        if (m41699a(this.f2472v, oVar.f2472v)) {
            hashSet.add("translationX");
        }
        if (m41699a(this.f2473w, oVar.f2473w)) {
            hashSet.add("translationY");
        }
        if (m41699a(this.f2474x, oVar.f2474x)) {
            hashSet.add("translationZ");
        }
    }

    /* renamed from: a */
    void m41694a(MotionConstrainedPoint oVar, boolean[] zArr, String[] strArr) {
        zArr[0] = zArr[0] | m41699a(this.f2449A, oVar.f2449A);
        zArr[1] = zArr[1] | m41699a(this.f2450B, oVar.f2450B);
        zArr[2] = zArr[2] | m41699a(this.f2451C, oVar.f2451C);
        zArr[3] = zArr[3] | m41699a(this.f2452D, oVar.f2452D);
        zArr[4] = m41699a(this.f2453E, oVar.f2453E) | zArr[4];
    }

    /* renamed from: a */
    void m41688a(double[] dArr, int[] iArr) {
        float[] fArr = {this.f2449A, this.f2450B, this.f2451C, this.f2452D, this.f2453E, this.f2463m, this.f2465o, this.f2466p, this.f2467q, this.f2458e, this.f2468r, this.f2469s, this.f2470t, this.f2471u, this.f2472v, this.f2473w, this.f2474x, this.f2454F};
        int i = 0;
        for (int i2 = 0; i2 < iArr.length; i2++) {
            if (iArr[i2] < fArr.length) {
                i++;
                dArr[i] = fArr[iArr[i2]];
            }
        }
    }

    /* renamed from: a */
    boolean m41691a(String str) {
        return this.f2459i.containsKey(str);
    }

    /* renamed from: b */
    int m41686b(String str) {
        return this.f2459i.get(str).m40717b();
    }

    /* renamed from: a */
    int m41690a(String str, double[] dArr, int i) {
        ConstraintAttribute constraintAttribute = this.f2459i.get(str);
        if (constraintAttribute.m40717b() == 1) {
            dArr[i] = constraintAttribute.m40714c();
            return 1;
        }
        int b = constraintAttribute.m40717b();
        float[] fArr = new float[b];
        constraintAttribute.m40718a(fArr);
        for (int i2 = 0; i2 < b; i2++) {
            i++;
            dArr[i] = fArr[i2];
        }
        return b;
    }

    /* renamed from: a */
    void m41698a(float f, float f2, float f3, float f4) {
        this.f2450B = f;
        this.f2451C = f2;
        this.f2452D = f3;
        this.f2453E = f4;
    }

    /* renamed from: a */
    public int compareTo(MotionConstrainedPoint oVar) {
        return Float.compare(this.f2449A, oVar.f2449A);
    }

    /* renamed from: a */
    public void m41697a(View view) {
        this.f2457d = view.getVisibility();
        this.f2463m = view.getVisibility() != 0 ? 0.0f : view.getAlpha();
        this.f2464n = false;
        if (Build.VERSION.SDK_INT >= 21) {
            this.f2465o = view.getElevation();
        }
        this.f2466p = view.getRotation();
        this.f2467q = view.getRotationX();
        this.f2458e = view.getRotationY();
        this.f2468r = view.getScaleX();
        this.f2469s = view.getScaleY();
        this.f2470t = view.getPivotX();
        this.f2471u = view.getPivotY();
        this.f2472v = view.getTranslationX();
        this.f2473w = view.getTranslationY();
        if (Build.VERSION.SDK_INT >= 21) {
            this.f2474x = view.getTranslationZ();
        }
    }

    /* renamed from: a */
    public void m41692a(ConstraintSet.C0422a aVar) {
        this.f2456c = aVar.f3814b.f3950c;
        this.f2457d = aVar.f3814b.f3949b;
        this.f2463m = (aVar.f3814b.f3949b == 0 || this.f2456c != 0) ? aVar.f3814b.f3951d : 0.0f;
        this.f2464n = aVar.f3817e.f3976l;
        this.f2465o = aVar.f3817e.f3977m;
        this.f2466p = aVar.f3817e.f3966b;
        this.f2467q = aVar.f3817e.f3967c;
        this.f2458e = aVar.f3817e.f3968d;
        this.f2468r = aVar.f3817e.f3969e;
        this.f2469s = aVar.f3817e.f3970f;
        this.f2470t = aVar.f3817e.f3971g;
        this.f2471u = aVar.f3817e.f3972h;
        this.f2472v = aVar.f3817e.f3973i;
        this.f2473w = aVar.f3817e.f3974j;
        this.f2474x = aVar.f3817e.f3975k;
        this.f2475y = Easing.m42070a(aVar.f3815c.f3943c);
        this.f2454F = aVar.f3815c.f3947g;
        this.f2476z = aVar.f3815c.f3945e;
        this.f2455G = aVar.f3814b.f3952e;
        for (String str : aVar.f3818f.keySet()) {
            ConstraintAttribute constraintAttribute = aVar.f3818f.get(str);
            if (constraintAttribute.m40728a() != ConstraintAttribute.AttributeType.STRING_TYPE) {
                this.f2459i.put(str, constraintAttribute);
            }
        }
    }

    /* renamed from: a */
    public void m41689a(HashMap<String, SplineSet> hashMap, int i) {
        for (String str : hashMap.keySet()) {
            SplineSet uVar = hashMap.get(str);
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
                        c = 11;
                        break;
                    }
                    break;
                case -1225497656:
                    if (str.equals("translationY")) {
                        c = '\f';
                        break;
                    }
                    break;
                case -1225497655:
                    if (str.equals("translationZ")) {
                        c = '\r';
                        break;
                    }
                    break;
                case -1001078227:
                    if (str.equals(NotificationCompat.f4168al)) {
                        c = '\b';
                        break;
                    }
                    break;
                case -908189618:
                    if (str.equals("scaleX")) {
                        c = '\t';
                        break;
                    }
                    break;
                case -908189617:
                    if (str.equals("scaleY")) {
                        c = '\n';
                        break;
                    }
                    break;
                case -760884510:
                    if (str.equals("transformPivotX")) {
                        c = 5;
                        break;
                    }
                    break;
                case -760884509:
                    if (str.equals("transformPivotY")) {
                        c = 6;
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
                        c = 7;
                        break;
                    }
                    break;
                case 92909918:
                    if (str.equals("alpha")) {
                        c = 0;
                        break;
                    }
                    break;
            }
            float f = 1.0f;
            float f2 = 0.0f;
            switch (c) {
                case 0:
                    if (!Float.isNaN(this.f2463m)) {
                        f = this.f2463m;
                    }
                    uVar.mo41512a(i, f);
                    break;
                case 1:
                    if (!Float.isNaN(this.f2465o)) {
                        f2 = this.f2465o;
                    }
                    uVar.mo41512a(i, f2);
                    break;
                case 2:
                    if (!Float.isNaN(this.f2466p)) {
                        f2 = this.f2466p;
                    }
                    uVar.mo41512a(i, f2);
                    break;
                case 3:
                    if (!Float.isNaN(this.f2467q)) {
                        f2 = this.f2467q;
                    }
                    uVar.mo41512a(i, f2);
                    break;
                case 4:
                    if (!Float.isNaN(this.f2458e)) {
                        f2 = this.f2458e;
                    }
                    uVar.mo41512a(i, f2);
                    break;
                case 5:
                    if (!Float.isNaN(this.f2470t)) {
                        f2 = this.f2470t;
                    }
                    uVar.mo41512a(i, f2);
                    break;
                case 6:
                    if (!Float.isNaN(this.f2471u)) {
                        f2 = this.f2471u;
                    }
                    uVar.mo41512a(i, f2);
                    break;
                case 7:
                    if (!Float.isNaN(this.f2454F)) {
                        f2 = this.f2454F;
                    }
                    uVar.mo41512a(i, f2);
                    break;
                case '\b':
                    if (!Float.isNaN(this.f2455G)) {
                        f2 = this.f2455G;
                    }
                    uVar.mo41512a(i, f2);
                    break;
                case '\t':
                    if (!Float.isNaN(this.f2468r)) {
                        f = this.f2468r;
                    }
                    uVar.mo41512a(i, f);
                    break;
                case '\n':
                    if (!Float.isNaN(this.f2469s)) {
                        f = this.f2469s;
                    }
                    uVar.mo41512a(i, f);
                    break;
                case 11:
                    if (!Float.isNaN(this.f2472v)) {
                        f2 = this.f2472v;
                    }
                    uVar.mo41512a(i, f2);
                    break;
                case '\f':
                    if (!Float.isNaN(this.f2473w)) {
                        f2 = this.f2473w;
                    }
                    uVar.mo41512a(i, f2);
                    break;
                case '\r':
                    if (!Float.isNaN(this.f2474x)) {
                        f2 = this.f2474x;
                    }
                    uVar.mo41512a(i, f2);
                    break;
                default:
                    if (str.startsWith("CUSTOM")) {
                        String str2 = str.split(",")[1];
                        if (this.f2459i.containsKey(str2)) {
                            ConstraintAttribute constraintAttribute = this.f2459i.get(str2);
                            if (uVar instanceof SplineSet.C0348b) {
                                ((SplineSet.C0348b) uVar).m41511a(i, constraintAttribute);
                                break;
                            } else {
                                Log.e("MotionPaths", str + " splineSet not a CustomSet frame = " + i + ", value" + constraintAttribute.m40714c() + uVar);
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

    /* renamed from: b */
    public void m41687b(View view) {
        m41698a(view.getX(), view.getY(), view.getWidth(), view.getHeight());
        m41697a(view);
    }

    /* renamed from: a */
    public void m41693a(ConstraintWidget constraintWidget, ConstraintSet cVar, int i) {
        m41698a(constraintWidget.m41144G(), constraintWidget.m41143H(), constraintWidget.m41142I(), constraintWidget.m41139L());
        m41692a(cVar.m40596a(i));
    }
}
