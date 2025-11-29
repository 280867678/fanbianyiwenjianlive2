package androidx.constraintlayout.motion.widget;

import android.graphics.RectF;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.motion.p016a.CurveFit;
import androidx.constraintlayout.motion.p016a.Easing;
import androidx.constraintlayout.motion.p016a.VelocityMatrix;
import androidx.constraintlayout.motion.widget.KeyCycleOscillator;
import androidx.constraintlayout.motion.widget.SplineSet;
import androidx.constraintlayout.motion.widget.TimeCycleSplineSet;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* renamed from: androidx.constraintlayout.motion.widget.p */
/* loaded from: classes.dex */
public class MotionController {

    /* renamed from: a */
    public static final int f2477a = 0;

    /* renamed from: b */
    public static final int f2478b = 1;

    /* renamed from: c */
    public static final int f2479c = 2;

    /* renamed from: d */
    public static final int f2480d = 3;

    /* renamed from: e */
    public static final int f2481e = 4;

    /* renamed from: f */
    public static final int f2482f = 5;

    /* renamed from: g */
    public static final int f2483g = 0;

    /* renamed from: h */
    public static final int f2484h = 1;

    /* renamed from: i */
    public static final int f2485i = 2;

    /* renamed from: j */
    public static final int f2486j = 3;

    /* renamed from: k */
    public static final int f2487k = 4;

    /* renamed from: l */
    public static final int f2488l = 5;

    /* renamed from: m */
    public static final int f2489m = 6;

    /* renamed from: u */
    private static final String f2490u = "MotionController";

    /* renamed from: v */
    private static final boolean f2491v = false;

    /* renamed from: w */
    private static final boolean f2492w = false;

    /* renamed from: C */
    private CurveFit[] f2495C;

    /* renamed from: D */
    private CurveFit f2496D;

    /* renamed from: E */
    private int[] f2497E;

    /* renamed from: F */
    private double[] f2498F;

    /* renamed from: G */
    private double[] f2499G;

    /* renamed from: H */
    private String[] f2500H;

    /* renamed from: I */
    private int[] f2501I;

    /* renamed from: O */
    private HashMap<String, TimeCycleSplineSet> f2507O;

    /* renamed from: P */
    private HashMap<String, SplineSet> f2508P;

    /* renamed from: Q */
    private HashMap<String, KeyCycleOscillator> f2509Q;

    /* renamed from: R */
    private KeyTrigger[] f2510R;

    /* renamed from: n */
    View f2512n;

    /* renamed from: o */
    int f2513o;

    /* renamed from: p */
    String f2514p;

    /* renamed from: t */
    String[] f2518t;

    /* renamed from: x */
    private int f2519x = -1;

    /* renamed from: y */
    private MotionPaths f2520y = new MotionPaths();

    /* renamed from: z */
    private MotionPaths f2521z = new MotionPaths();

    /* renamed from: A */
    private MotionConstrainedPoint f2493A = new MotionConstrainedPoint();

    /* renamed from: B */
    private MotionConstrainedPoint f2494B = new MotionConstrainedPoint();

    /* renamed from: q */
    float f2515q = Float.NaN;

    /* renamed from: r */
    float f2516r = 0.0f;

    /* renamed from: s */
    float f2517s = 1.0f;

    /* renamed from: J */
    private int f2502J = 4;

    /* renamed from: K */
    private float[] f2503K = new float[this.f2502J];

    /* renamed from: L */
    private ArrayList<MotionPaths> f2504L = new ArrayList<>();

    /* renamed from: M */
    private float[] f2505M = new float[1];

    /* renamed from: N */
    private ArrayList<Key> f2506N = new ArrayList<>();

    /* renamed from: S */
    private int f2511S = Key.f2195a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public MotionPaths m41680a(int i) {
        return this.f2504L.get(i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public MotionController(View view) {
        m41675a(view);
    }

    /* renamed from: a */
    float m41685a() {
        return this.f2520y.f2541r;
    }

    /* renamed from: b */
    float m41664b() {
        return this.f2520y.f2542s;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public float m41657c() {
        return this.f2521z.f2541r;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public float m41654d() {
        return this.f2521z.f2542s;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m41667a(float[] fArr, int i) {
        float f;
        int i2 = i;
        float f2 = 1.0f;
        float f3 = 1.0f / (i2 - 1);
        HashMap<String, SplineSet> hashMap = this.f2508P;
        KeyCycleOscillator iVar = null;
        SplineSet uVar = hashMap == null ? null : hashMap.get("translationX");
        HashMap<String, SplineSet> hashMap2 = this.f2508P;
        SplineSet uVar2 = hashMap2 == null ? null : hashMap2.get("translationY");
        HashMap<String, KeyCycleOscillator> hashMap3 = this.f2509Q;
        KeyCycleOscillator iVar2 = hashMap3 == null ? null : hashMap3.get("translationX");
        HashMap<String, KeyCycleOscillator> hashMap4 = this.f2509Q;
        if (hashMap4 != null) {
            iVar = hashMap4.get("translationY");
        }
        int i3 = 0;
        while (i3 < i2) {
            float f4 = i3 * f3;
            float f5 = 0.0f;
            if (this.f2517s != f2) {
                if (f4 < this.f2516r) {
                    f4 = 0.0f;
                }
                float f6 = this.f2516r;
                if (f4 > f6 && f4 < 1.0d) {
                    f4 = (f4 - f6) * this.f2517s;
                }
            }
            double d = f4;
            Easing cVar = this.f2520y.f2537n;
            float f7 = Float.NaN;
            Iterator<MotionPaths> it = this.f2504L.iterator();
            while (it.hasNext()) {
                MotionPaths next = it.next();
                if (next.f2537n != null) {
                    if (next.f2539p < f4) {
                        cVar = next.f2537n;
                        f5 = next.f2539p;
                    } else if (Float.isNaN(f7)) {
                        f7 = next.f2539p;
                    }
                }
            }
            if (cVar != null) {
                if (Float.isNaN(f7)) {
                    f7 = 1.0f;
                }
                d = (((float) cVar.mo42069a((f4 - f5) / f)) * (f7 - f5)) + f5;
            }
            this.f2495C[0].mo42049a(d, this.f2498F);
            CurveFit bVar = this.f2496D;
            if (bVar != null) {
                double[] dArr = this.f2498F;
                if (dArr.length > 0) {
                    bVar.mo42049a(d, dArr);
                }
            }
            int i4 = i3 * 2;
            this.f2520y.m41636a(this.f2497E, this.f2498F, fArr, i4);
            if (iVar2 != null) {
                fArr[i4] = fArr[i4] + iVar2.m41795a(f4);
            } else if (uVar != null) {
                fArr[i4] = fArr[i4] + uVar.m41518a(f4);
            }
            if (iVar != null) {
                int i5 = i4 + 1;
                fArr[i5] = fArr[i5] + iVar.m41795a(f4);
            } else if (uVar2 != null) {
                int i6 = i4 + 1;
                fArr[i6] = fArr[i6] + uVar2.m41518a(f4);
            }
            i3++;
            i2 = i;
            f2 = 1.0f;
        }
    }

    /* renamed from: b */
    void m41659b(float[] fArr, int i) {
        float f;
        float f2 = 1.0f / (i - 1);
        HashMap<String, SplineSet> hashMap = this.f2508P;
        if (hashMap != null) {
            hashMap.get("translationX");
        }
        HashMap<String, SplineSet> hashMap2 = this.f2508P;
        if (hashMap2 != null) {
            hashMap2.get("translationY");
        }
        HashMap<String, KeyCycleOscillator> hashMap3 = this.f2509Q;
        if (hashMap3 != null) {
            hashMap3.get("translationX");
        }
        HashMap<String, KeyCycleOscillator> hashMap4 = this.f2509Q;
        if (hashMap4 != null) {
            hashMap4.get("translationY");
        }
        for (int i2 = 0; i2 < i; i2++) {
            float f3 = i2 * f2;
            float f4 = 0.0f;
            if (this.f2517s != 1.0f) {
                if (f3 < this.f2516r) {
                    f3 = 0.0f;
                }
                float f5 = this.f2516r;
                if (f3 > f5 && f3 < 1.0d) {
                    f3 = (f3 - f5) * this.f2517s;
                }
            }
            double d = f3;
            Easing cVar = this.f2520y.f2537n;
            float f6 = Float.NaN;
            Iterator<MotionPaths> it = this.f2504L.iterator();
            while (it.hasNext()) {
                MotionPaths next = it.next();
                if (next.f2537n != null) {
                    if (next.f2539p < f3) {
                        cVar = next.f2537n;
                        f4 = next.f2539p;
                    } else if (Float.isNaN(f6)) {
                        f6 = next.f2539p;
                    }
                }
            }
            if (cVar != null) {
                if (Float.isNaN(f6)) {
                    f6 = 1.0f;
                }
                d = (((float) cVar.mo42069a((f3 - f4) / f)) * (f6 - f4)) + f4;
            }
            this.f2495C[0].mo42049a(d, this.f2498F);
            CurveFit bVar = this.f2496D;
            if (bVar != null) {
                double[] dArr = this.f2498F;
                if (dArr.length > 0) {
                    bVar.mo42049a(d, dArr);
                }
            }
            this.f2520y.m41632b(this.f2497E, this.f2498F, fArr, i2 * 2);
        }
    }

    /* renamed from: g */
    private float m41651g() {
        float f;
        float[] fArr = new float[2];
        float f2 = 1.0f / 99;
        double d = 0.0d;
        double d2 = 0.0d;
        float f3 = 0.0f;
        for (int i = 0; i < 100; i++) {
            float f4 = i * f2;
            double d3 = f4;
            Easing cVar = this.f2520y.f2537n;
            float f5 = Float.NaN;
            Iterator<MotionPaths> it = this.f2504L.iterator();
            float f6 = 0.0f;
            while (it.hasNext()) {
                MotionPaths next = it.next();
                if (next.f2537n != null) {
                    if (next.f2539p < f4) {
                        Easing cVar2 = next.f2537n;
                        f6 = next.f2539p;
                        cVar = cVar2;
                    } else if (Float.isNaN(f5)) {
                        f5 = next.f2539p;
                    }
                }
            }
            if (cVar != null) {
                if (Float.isNaN(f5)) {
                    f5 = 1.0f;
                }
                d3 = (((float) cVar.mo42069a((f4 - f6) / f)) * (f5 - f6)) + f6;
            }
            this.f2495C[0].mo42049a(d3, this.f2498F);
            this.f2520y.m41636a(this.f2497E, this.f2498F, fArr, 0);
            if (i > 0) {
                f3 = (float) (f3 + Math.hypot(d2 - fArr[1], d - fArr[0]));
            }
            d = fArr[0];
            d2 = fArr[1];
        }
        return f3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public KeyPositionBase m41678a(int i, int i2, float f, float f2) {
        RectF rectF = new RectF();
        rectF.left = this.f2520y.f2541r;
        rectF.top = this.f2520y.f2542s;
        rectF.right = rectF.left + this.f2520y.f2543t;
        rectF.bottom = rectF.top + this.f2520y.f2544u;
        RectF rectF2 = new RectF();
        rectF2.left = this.f2521z.f2541r;
        rectF2.top = this.f2521z.f2542s;
        rectF2.right = rectF2.left + this.f2521z.f2543t;
        rectF2.bottom = rectF2.top + this.f2521z.f2544u;
        Iterator<Key> it = this.f2506N.iterator();
        while (it.hasNext()) {
            Key next = it.next();
            if (next instanceof KeyPositionBase) {
                KeyPositionBase lVar = (KeyPositionBase) next;
                if (lVar.mo41758a(i, i2, rectF, rectF2, f, f2)) {
                    return lVar;
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public int m41666a(float[] fArr, int[] iArr) {
        if (fArr == null) {
            return 0;
        }
        double[] a = this.f2495C[0].mo42052a();
        if (iArr != null) {
            Iterator<MotionPaths> it = this.f2504L.iterator();
            int i = 0;
            while (it.hasNext()) {
                i++;
                iArr[i] = it.next().f2549z;
            }
        }
        int i2 = 0;
        for (double d : a) {
            this.f2495C[0].mo42049a(d, this.f2498F);
            this.f2520y.m41636a(this.f2497E, this.f2498F, fArr, i2);
            i2 += 2;
        }
        return i2 / 2;
    }

    /* renamed from: b */
    int m41658b(float[] fArr, int[] iArr) {
        if (fArr == null) {
            return 0;
        }
        double[] a = this.f2495C[0].mo42052a();
        if (iArr != null) {
            Iterator<MotionPaths> it = this.f2504L.iterator();
            int i = 0;
            while (it.hasNext()) {
                i++;
                iArr[i] = it.next().f2549z;
            }
        }
        int i2 = 0;
        for (double d : a) {
            this.f2495C[0].mo42049a(d, this.f2498F);
            this.f2520y.m41632b(this.f2497E, this.f2498F, fArr, i2);
            i2 += 2;
        }
        return i2 / 2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public int m41669a(String str, float[] fArr, int i) {
        SplineSet uVar = this.f2508P.get(str);
        if (uVar == null) {
            return -1;
        }
        for (int i2 = 0; i2 < fArr.length; i2++) {
            fArr[i2] = uVar.m41518a(i2 / (fArr.length - 1));
        }
        return fArr.length;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m41681a(float f, float[] fArr, int i) {
        this.f2495C[0].mo42049a(m41682a(f, (float[]) null), this.f2498F);
        this.f2520y.m41631c(this.f2497E, this.f2498F, fArr, i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m41655c(float[] fArr, int i) {
        float f = 1.0f / (i - 1);
        for (int i2 = 0; i2 < i; i2++) {
            this.f2495C[0].mo42049a(m41682a(i2 * f, (float[]) null), this.f2498F);
            this.f2520y.m41631c(this.f2497E, this.f2498F, fArr, i2 * 8);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public float m41679a(int i, float f, float f2) {
        float f3 = this.f2521z.f2541r - this.f2520y.f2541r;
        float f4 = this.f2521z.f2542s - this.f2520y.f2542s;
        float f5 = this.f2520y.f2541r + (this.f2520y.f2543t / 2.0f);
        float f6 = this.f2520y.f2542s + (this.f2520y.f2544u / 2.0f);
        float hypot = (float) Math.hypot(f3, f4);
        if (hypot < 1.0E-7d) {
            return Float.NaN;
        }
        float f7 = f - f5;
        float f8 = f2 - f6;
        if (((float) Math.hypot(f7, f8)) == 0.0f) {
            return 0.0f;
        }
        float f9 = (f7 * f3) + (f8 * f4);
        switch (i) {
            case 0:
                return f9 / hypot;
            case 1:
                return (float) Math.sqrt((hypot * hypot) - (f9 * f9));
            case 2:
                return f7 / f3;
            case 3:
                return f8 / f3;
            case 4:
                return f7 / f4;
            case 5:
                return f8 / f4;
            default:
                return 0.0f;
        }
    }

    /* renamed from: a */
    private void m41671a(MotionPaths rVar) {
        int binarySearch = Collections.binarySearch(this.f2504L, rVar);
        if (binarySearch == 0) {
            Log.e(f2490u, " KeyPath positon \"" + rVar.f2540q + "\" outside of range");
        }
        this.f2504L.add((-binarySearch) - 1, rVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m41668a(ArrayList<Key> arrayList) {
        this.f2506N.addAll(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m41672a(Key eVar) {
        this.f2506N.add(eVar);
    }

    /* renamed from: b */
    public void m41663b(int i) {
        this.f2511S = i;
    }

    /* renamed from: a */
    public void m41677a(int i, int i2, float f, long j) {
        ArrayList arrayList;
        TimeCycleSplineSet vVar;
        ConstraintAttribute constraintAttribute;
        SplineSet uVar;
        ConstraintAttribute constraintAttribute2;
        new HashSet();
        HashSet<String> hashSet = new HashSet<>();
        HashSet<String> hashSet2 = new HashSet<>();
        HashSet<String> hashSet3 = new HashSet<>();
        HashMap<String, Integer> hashMap = new HashMap<>();
        if (this.f2511S != Key.f2195a) {
            this.f2520y.f2547x = this.f2511S;
        }
        this.f2493A.m41695a(this.f2494B, hashSet2);
        ArrayList<Key> arrayList2 = this.f2506N;
        double[] dArr = null;
        if (arrayList2 != null) {
            Iterator<Key> it = arrayList2.iterator();
            arrayList = null;
            while (it.hasNext()) {
                Key next = it.next();
                if (next instanceof KeyPosition) {
                    KeyPosition kVar = (KeyPosition) next;
                    m41671a(new MotionPaths(i, i2, kVar, this.f2520y, this.f2521z));
                    if (kVar.f2369O != Key.f2195a) {
                        this.f2519x = kVar.f2369O;
                    }
                } else if (next instanceof KeyCycle) {
                    next.mo41708a(hashSet3);
                } else if (next instanceof KeyTimeCycle) {
                    next.mo41708a(hashSet);
                } else if (next instanceof KeyTrigger) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add((KeyTrigger) next);
                } else {
                    next.mo41748b(hashMap);
                    next.mo41708a(hashSet2);
                }
            }
        } else {
            arrayList = null;
        }
        if (arrayList != null) {
            this.f2510R = (KeyTrigger[]) arrayList.toArray(new KeyTrigger[0]);
        }
        if (!hashSet2.isEmpty()) {
            this.f2508P = new HashMap<>();
            Iterator<String> it2 = hashSet2.iterator();
            while (it2.hasNext()) {
                String next2 = it2.next();
                if (next2.startsWith("CUSTOM,")) {
                    SparseArray sparseArray = new SparseArray();
                    String str = next2.split(",")[1];
                    Iterator<Key> it3 = this.f2506N.iterator();
                    while (it3.hasNext()) {
                        Key next3 = it3.next();
                        if (!(next3.f2218f == null || (constraintAttribute2 = next3.f2218f.get(str)) == null)) {
                            sparseArray.append(next3.f2214b, constraintAttribute2);
                        }
                    }
                    uVar = SplineSet.m41516a(next2, sparseArray);
                } else {
                    uVar = SplineSet.m41514b(next2);
                }
                if (uVar != null) {
                    uVar.m41517a(next2);
                    this.f2508P.put(next2, uVar);
                }
            }
            ArrayList<Key> arrayList3 = this.f2506N;
            if (arrayList3 != null) {
                Iterator<Key> it4 = arrayList3.iterator();
                while (it4.hasNext()) {
                    Key next4 = it4.next();
                    if (next4 instanceof KeyAttributes) {
                        next4.mo41709a(this.f2508P);
                    }
                }
            }
            this.f2493A.m41689a(this.f2508P, 0);
            this.f2494B.m41689a(this.f2508P, 100);
            for (String str2 : this.f2508P.keySet()) {
                this.f2508P.get(str2).mo41513a(hashMap.containsKey(str2) ? hashMap.get(str2).intValue() : 0);
            }
        }
        if (!hashSet.isEmpty()) {
            if (this.f2507O == null) {
                this.f2507O = new HashMap<>();
            }
            Iterator<String> it5 = hashSet.iterator();
            while (it5.hasNext()) {
                String next5 = it5.next();
                if (!this.f2507O.containsKey(next5)) {
                    if (next5.startsWith("CUSTOM,")) {
                        SparseArray sparseArray2 = new SparseArray();
                        String str3 = next5.split(",")[1];
                        Iterator<Key> it6 = this.f2506N.iterator();
                        while (it6.hasNext()) {
                            Key next6 = it6.next();
                            if (!(next6.f2218f == null || (constraintAttribute = next6.f2218f.get(str3)) == null)) {
                                sparseArray2.append(next6.f2214b, constraintAttribute);
                            }
                        }
                        vVar = TimeCycleSplineSet.m41499a(next5, sparseArray2);
                    } else {
                        vVar = TimeCycleSplineSet.m41500a(next5, j);
                    }
                    if (vVar != null) {
                        vVar.m41501a(next5);
                        this.f2507O.put(next5, vVar);
                    }
                }
            }
            ArrayList<Key> arrayList4 = this.f2506N;
            if (arrayList4 != null) {
                Iterator<Key> it7 = arrayList4.iterator();
                while (it7.hasNext()) {
                    Key next7 = it7.next();
                    if (next7 instanceof KeyTimeCycle) {
                        ((KeyTimeCycle) next7).m41745c(this.f2507O);
                    }
                }
            }
            for (String str4 : this.f2507O.keySet()) {
                this.f2507O.get(str4).mo41498a(hashMap.containsKey(str4) ? hashMap.get(str4).intValue() : 0);
            }
        }
        MotionPaths[] rVarArr = new MotionPaths[this.f2504L.size() + 2];
        rVarArr[0] = this.f2520y;
        rVarArr[rVarArr.length - 1] = this.f2521z;
        if (this.f2504L.size() > 0 && this.f2519x == -1) {
            this.f2519x = 0;
        }
        Iterator<MotionPaths> it8 = this.f2504L.iterator();
        int i3 = 1;
        while (it8.hasNext()) {
            i3++;
            rVarArr[i3] = it8.next();
        }
        HashSet hashSet4 = new HashSet();
        for (String str5 : this.f2521z.f2548y.keySet()) {
            if (this.f2520y.f2548y.containsKey(str5)) {
                if (!hashSet2.contains("CUSTOM," + str5)) {
                    hashSet4.add(str5);
                }
            }
        }
        this.f2500H = (String[]) hashSet4.toArray(new String[0]);
        this.f2501I = new int[this.f2500H.length];
        int i4 = 0;
        while (true) {
            String[] strArr = this.f2500H;
            if (i4 >= strArr.length) {
                break;
            }
            String str6 = strArr[i4];
            this.f2501I[i4] = 0;
            int i5 = 0;
            while (true) {
                if (i5 >= rVarArr.length) {
                    break;
                } else if (rVarArr[i5].f2548y.containsKey(str6)) {
                    int[] iArr = this.f2501I;
                    iArr[i4] = iArr[i4] + rVarArr[i5].f2548y.get(str6).m40717b();
                    break;
                } else {
                    i5++;
                }
            }
            i4++;
        }
        boolean z = rVarArr[0].f2547x != Key.f2195a;
        boolean[] zArr = new boolean[18 + this.f2500H.length];
        for (int i6 = 1; i6 < rVarArr.length; i6++) {
            rVarArr[i6].m41641a(rVarArr[i6 - 1], zArr, this.f2500H, z);
        }
        int i7 = 0;
        for (int i8 = 1; i8 < zArr.length; i8++) {
            if (zArr[i8]) {
                i7++;
            }
        }
        this.f2497E = new int[i7];
        int[] iArr2 = this.f2497E;
        this.f2498F = new double[iArr2.length];
        this.f2499G = new double[iArr2.length];
        int i9 = 0;
        for (int i10 = 1; i10 < zArr.length; i10++) {
            if (zArr[i10]) {
                i9++;
                this.f2497E[i9] = i10;
            }
        }
        double[][] dArr2 = (double[][]) Array.newInstance(double.class, rVarArr.length, this.f2497E.length);
        double[] dArr3 = new double[rVarArr.length];
        for (int i11 = 0; i11 < rVarArr.length; i11++) {
            rVarArr[i11].m41637a(dArr2[i11], this.f2497E);
            dArr3[i11] = rVarArr[i11].f2539p;
        }
        int i12 = 0;
        while (true) {
            int[] iArr3 = this.f2497E;
            if (i12 >= iArr3.length) {
                break;
            }
            if (iArr3[i12] < MotionPaths.f2534m.length) {
                String str7 = MotionPaths.f2534m[this.f2497E[i12]] + " [";
                for (int i13 = 0; i13 < rVarArr.length; i13++) {
                    str7 = str7 + dArr2[i13][i12];
                }
            }
            i12++;
        }
        this.f2495C = new CurveFit[this.f2500H.length + 1];
        int i14 = 0;
        while (true) {
            String[] strArr2 = this.f2500H;
            if (i14 >= strArr2.length) {
                break;
            }
            String str8 = strArr2[i14];
            double[] dArr4 = dArr;
            double[][] dArr5 = (double[][]) dArr;
            int i15 = 0;
            for (int i16 = 0; i16 < rVarArr.length; i16++) {
                if (rVarArr[i16].m41639a(str8)) {
                    if (dArr5 == null) {
                        dArr4 = new double[rVarArr.length];
                        dArr5 = (double[][]) Array.newInstance(double.class, rVarArr.length, rVarArr[i16].m41633b(str8));
                    }
                    dArr3 = dArr3;
                    dArr4[i15] = rVarArr[i16].f2539p;
                    rVarArr[i16].m41638a(str8, dArr5[i15], 0);
                    i15++;
                } else {
                    dArr3 = dArr3;
                }
            }
            i14++;
            this.f2495C[i14] = CurveFit.m42072a(this.f2519x, Arrays.copyOf(dArr4, i15), (double[][]) Arrays.copyOf(dArr5, i15));
            dArr3 = dArr3;
            dArr = null;
        }
        this.f2495C[0] = CurveFit.m42072a(this.f2519x, dArr3, dArr2);
        if (rVarArr[0].f2547x != Key.f2195a) {
            int length = rVarArr.length;
            int[] iArr4 = new int[length];
            double[] dArr6 = new double[length];
            double[][] dArr7 = (double[][]) Array.newInstance(double.class, length, 2);
            for (int i17 = 0; i17 < length; i17++) {
                iArr4[i17] = rVarArr[i17].f2547x;
                dArr6[i17] = rVarArr[i17].f2539p;
                dArr7[i17][0] = rVarArr[i17].f2541r;
                dArr7[i17][1] = rVarArr[i17].f2542s;
            }
            this.f2496D = CurveFit.m42071a(iArr4, dArr6, dArr7);
        }
        float f2 = Float.NaN;
        this.f2509Q = new HashMap<>();
        if (this.f2506N != null) {
            Iterator<String> it9 = hashSet3.iterator();
            while (it9.hasNext()) {
                String next8 = it9.next();
                KeyCycleOscillator b = KeyCycleOscillator.m41789b(next8);
                if (b != null) {
                    if (b.m41796a() && Float.isNaN(f2)) {
                        f2 = m41651g();
                    }
                    b.m41792a(next8);
                    this.f2509Q.put(next8, b);
                }
            }
            Iterator<Key> it10 = this.f2506N.iterator();
            while (it10.hasNext()) {
                Key next9 = it10.next();
                if (next9 instanceof KeyCycle) {
                    ((KeyCycle) next9).m41824c(this.f2509Q);
                }
            }
            for (KeyCycleOscillator iVar : this.f2509Q.values()) {
                iVar.m41788c(f2);
            }
        }
    }

    public String toString() {
        return " start: x: " + this.f2520y.f2541r + " y: " + this.f2520y.f2542s + " end: x: " + this.f2521z.f2541r + " y: " + this.f2521z.f2542s;
    }

    /* renamed from: b */
    private void m41661b(MotionPaths rVar) {
        rVar.m41648a((int) this.f2512n.getX(), (int) this.f2512n.getY(), this.f2512n.getWidth(), this.f2512n.getHeight());
    }

    /* renamed from: a */
    public void m41675a(View view) {
        this.f2512n = view;
        this.f2513o = view.getId();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.LayoutParams) {
            this.f2514p = ((ConstraintLayout.LayoutParams) layoutParams).m40667d();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m41662b(View view) {
        MotionPaths rVar = this.f2520y;
        rVar.f2539p = 0.0f;
        rVar.f2540q = 0.0f;
        rVar.m41648a(view.getX(), view.getY(), view.getWidth(), view.getHeight());
        this.f2493A.m41687b(view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m41670a(ConstraintWidget constraintWidget, ConstraintSet cVar) {
        MotionPaths rVar = this.f2520y;
        rVar.f2539p = 0.0f;
        rVar.f2540q = 0.0f;
        m41661b(rVar);
        this.f2520y.m41648a(constraintWidget.m41144G(), constraintWidget.m41143H(), constraintWidget.m41142I(), constraintWidget.m41139L());
        ConstraintSet.C0422a a = cVar.m40596a(this.f2513o);
        this.f2520y.m41640a(a);
        this.f2515q = a.f3815c.f3946f;
        this.f2493A.m41693a(constraintWidget, cVar, this.f2513o);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m41660b(ConstraintWidget constraintWidget, ConstraintSet cVar) {
        MotionPaths rVar = this.f2521z;
        rVar.f2539p = 1.0f;
        rVar.f2540q = 1.0f;
        m41661b(rVar);
        this.f2521z.m41648a(constraintWidget.m41144G(), constraintWidget.m41143H(), constraintWidget.m41142I(), constraintWidget.m41139L());
        this.f2521z.m41640a(cVar.m40596a(this.f2513o));
        this.f2494B.m41693a(constraintWidget, cVar, this.f2513o);
    }

    /* renamed from: a */
    private float m41682a(float f, float[] fArr) {
        float f2 = 0.0f;
        float f3 = 1.0f;
        if (fArr != null) {
            fArr[0] = 1.0f;
        } else if (this.f2517s != 1.0d) {
            if (f < this.f2516r) {
                f = 0.0f;
            }
            float f4 = this.f2516r;
            if (f > f4 && f < 1.0d) {
                f = (f - f4) * this.f2517s;
            }
        }
        Easing cVar = this.f2520y.f2537n;
        float f5 = Float.NaN;
        Iterator<MotionPaths> it = this.f2504L.iterator();
        while (it.hasNext()) {
            MotionPaths next = it.next();
            if (next.f2537n != null) {
                if (next.f2539p < f) {
                    cVar = next.f2537n;
                    f2 = next.f2539p;
                } else if (Float.isNaN(f5)) {
                    f5 = next.f2539p;
                }
            }
        }
        if (cVar != null) {
            if (!Float.isNaN(f5)) {
                f3 = f5;
            }
            float f6 = f3 - f2;
            double d = (f - f2) / f6;
            f = (((float) cVar.mo42069a(d)) * f6) + f2;
            if (fArr != null) {
                fArr[0] = (float) cVar.mo42067b(d);
            }
        }
        return f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m41674a(View view, float f, long j, KeyCache gVar) {
        boolean z;
        TimeCycleSplineSet.C0366d dVar;
        double d;
        float a = m41682a(f, (float[]) null);
        HashMap<String, SplineSet> hashMap = this.f2508P;
        if (hashMap != null) {
            for (SplineSet uVar : hashMap.values()) {
                uVar.mo41506a(view, a);
            }
        }
        HashMap<String, TimeCycleSplineSet> hashMap2 = this.f2507O;
        if (hashMap2 != null) {
            dVar = null;
            boolean z2 = false;
            for (TimeCycleSplineSet vVar : hashMap2.values()) {
                if (vVar instanceof TimeCycleSplineSet.C0366d) {
                    dVar = (TimeCycleSplineSet.C0366d) vVar;
                } else {
                    z2 |= vVar.mo41491a(view, a, j, gVar);
                }
            }
            z = z2;
        } else {
            dVar = null;
            z = false;
        }
        CurveFit[] bVarArr = this.f2495C;
        if (bVarArr != null) {
            double d2 = a;
            bVarArr[0].mo42049a(d2, this.f2498F);
            this.f2495C[0].mo42045b(d2, this.f2499G);
            CurveFit bVar = this.f2496D;
            if (bVar != null) {
                double[] dArr = this.f2498F;
                if (dArr.length > 0) {
                    bVar.mo42049a(d2, dArr);
                    this.f2496D.mo42045b(d2, this.f2499G);
                }
            }
            this.f2520y.m41644a(view, this.f2497E, this.f2498F, this.f2499G, (double[]) null);
            HashMap<String, SplineSet> hashMap3 = this.f2508P;
            if (hashMap3 != null) {
                for (SplineSet uVar2 : hashMap3.values()) {
                    if (uVar2 instanceof SplineSet.C0350d) {
                        double[] dArr2 = this.f2499G;
                        d2 = d2;
                        ((SplineSet.C0350d) uVar2).m41510a(view, a, dArr2[0], dArr2[1]);
                    } else {
                        d2 = d2;
                    }
                }
                d = d2;
            } else {
                d = d2;
            }
            if (dVar != null) {
                double[] dArr3 = this.f2499G;
                z = dVar.m41495a(view, gVar, a, j, dArr3[0], dArr3[1]) | z;
            }
            int i = 1;
            while (true) {
                CurveFit[] bVarArr2 = this.f2495C;
                if (i >= bVarArr2.length) {
                    break;
                }
                bVarArr2[i].mo42048a(d, this.f2503K);
                this.f2520y.f2548y.get(this.f2500H[i - 1]).m40723a(view, this.f2503K);
                i++;
            }
            if (this.f2493A.f2456c == 0) {
                if (a <= 0.0f) {
                    view.setVisibility(this.f2493A.f2457d);
                } else if (a >= 1.0f) {
                    view.setVisibility(this.f2494B.f2457d);
                } else if (this.f2494B.f2457d != this.f2493A.f2457d) {
                    view.setVisibility(0);
                }
            }
            if (this.f2510R != null) {
                int i2 = 0;
                while (true) {
                    KeyTrigger[] nVarArr = this.f2510R;
                    if (i2 >= nVarArr.length) {
                        break;
                    }
                    nVarArr[i2].m41718a(a, view);
                    i2++;
                }
            }
        } else {
            float f2 = this.f2520y.f2541r + ((this.f2521z.f2541r - this.f2520y.f2541r) * a);
            float f3 = this.f2520y.f2542s + ((this.f2521z.f2542s - this.f2520y.f2542s) * a);
            float f4 = f2 + 0.5f;
            int i3 = (int) f4;
            float f5 = f3 + 0.5f;
            int i4 = (int) f5;
            int i5 = (int) (f4 + this.f2520y.f2543t + ((this.f2521z.f2543t - this.f2520y.f2543t) * a));
            int i6 = (int) (f5 + this.f2520y.f2544u + ((this.f2521z.f2544u - this.f2520y.f2544u) * a));
            int i7 = i5 - i3;
            int i8 = i6 - i4;
            if (!(this.f2521z.f2543t == this.f2520y.f2543t && this.f2521z.f2544u == this.f2520y.f2544u)) {
                view.measure(View.MeasureSpec.makeMeasureSpec(i7, 1073741824), View.MeasureSpec.makeMeasureSpec(i8, 1073741824));
            }
            view.layout(i3, i4, i5, i6);
        }
        HashMap<String, KeyCycleOscillator> hashMap4 = this.f2509Q;
        if (hashMap4 != null) {
            for (KeyCycleOscillator iVar : hashMap4.values()) {
                if (iVar instanceof KeyCycleOscillator.C0329g) {
                    double[] dArr4 = this.f2499G;
                    ((KeyCycleOscillator.C0329g) iVar).m41775a(view, a, dArr4[0], dArr4[1]);
                } else {
                    iVar.mo41774a(view, a);
                }
            }
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m41684a(float f, float f2, float f3, float[] fArr) {
        double[] dArr;
        float a = m41682a(f, this.f2505M);
        CurveFit[] bVarArr = this.f2495C;
        int i = 0;
        if (bVarArr != null) {
            double d = a;
            bVarArr[0].mo42045b(d, this.f2499G);
            this.f2495C[0].mo42049a(d, this.f2498F);
            float f4 = this.f2505M[0];
            while (true) {
                dArr = this.f2499G;
                if (i >= dArr.length) {
                    break;
                }
                dArr[i] = dArr[i] * f4;
                i++;
            }
            CurveFit bVar = this.f2496D;
            if (bVar != null) {
                double[] dArr2 = this.f2498F;
                if (dArr2.length > 0) {
                    bVar.mo42049a(d, dArr2);
                    this.f2496D.mo42045b(d, this.f2499G);
                    this.f2520y.m41646a(f2, f3, fArr, this.f2497E, this.f2499G, this.f2498F);
                    return;
                }
                return;
            }
            this.f2520y.m41646a(f2, f3, fArr, this.f2497E, dArr, this.f2498F);
            return;
        }
        float f5 = this.f2521z.f2541r - this.f2520y.f2541r;
        float f6 = this.f2521z.f2542s - this.f2520y.f2542s;
        float f7 = (this.f2521z.f2544u - this.f2520y.f2544u) + f6;
        fArr[0] = (f5 * (1.0f - f2)) + (((this.f2521z.f2543t - this.f2520y.f2543t) + f5) * f2);
        fArr[1] = (f6 * (1.0f - f3)) + (f7 * f3);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m41683a(float f, int i, int i2, float f2, float f3, float[] fArr) {
        float a = m41682a(f, this.f2505M);
        HashMap<String, SplineSet> hashMap = this.f2508P;
        KeyCycleOscillator iVar = null;
        SplineSet uVar = hashMap == null ? null : hashMap.get("translationX");
        HashMap<String, SplineSet> hashMap2 = this.f2508P;
        SplineSet uVar2 = hashMap2 == null ? null : hashMap2.get("translationY");
        HashMap<String, SplineSet> hashMap3 = this.f2508P;
        SplineSet uVar3 = hashMap3 == null ? null : hashMap3.get("rotation");
        HashMap<String, SplineSet> hashMap4 = this.f2508P;
        SplineSet uVar4 = hashMap4 == null ? null : hashMap4.get("scaleX");
        HashMap<String, SplineSet> hashMap5 = this.f2508P;
        SplineSet uVar5 = hashMap5 == null ? null : hashMap5.get("scaleY");
        HashMap<String, KeyCycleOscillator> hashMap6 = this.f2509Q;
        KeyCycleOscillator iVar2 = hashMap6 == null ? null : hashMap6.get("translationX");
        HashMap<String, KeyCycleOscillator> hashMap7 = this.f2509Q;
        KeyCycleOscillator iVar3 = hashMap7 == null ? null : hashMap7.get("translationY");
        HashMap<String, KeyCycleOscillator> hashMap8 = this.f2509Q;
        KeyCycleOscillator iVar4 = hashMap8 == null ? null : hashMap8.get("rotation");
        HashMap<String, KeyCycleOscillator> hashMap9 = this.f2509Q;
        KeyCycleOscillator iVar5 = hashMap9 == null ? null : hashMap9.get("scaleX");
        HashMap<String, KeyCycleOscillator> hashMap10 = this.f2509Q;
        if (hashMap10 != null) {
            iVar = hashMap10.get("scaleY");
        }
        VelocityMatrix iVar6 = new VelocityMatrix();
        iVar6.m42032a();
        iVar6.m42028a(uVar3, a);
        iVar6.m42027a(uVar, uVar2, a);
        iVar6.m42025b(uVar4, uVar5, a);
        iVar6.m42030a(iVar4, a);
        iVar6.m42029a(iVar2, iVar3, a);
        iVar6.m42026b(iVar5, iVar, a);
        CurveFit bVar = this.f2496D;
        if (bVar != null) {
            double[] dArr = this.f2498F;
            if (dArr.length > 0) {
                double d = a;
                bVar.mo42049a(d, dArr);
                this.f2496D.mo42045b(d, this.f2499G);
                this.f2520y.m41646a(f2, f3, fArr, this.f2497E, this.f2499G, this.f2498F);
            }
            iVar6.m42031a(f2, f3, i, i2, fArr);
            return;
        }
        int i3 = 0;
        if (this.f2495C != null) {
            double a2 = m41682a(a, this.f2505M);
            this.f2495C[0].mo42045b(a2, this.f2499G);
            this.f2495C[0].mo42049a(a2, this.f2498F);
            float f4 = this.f2505M[0];
            while (true) {
                double[] dArr2 = this.f2499G;
                if (i3 < dArr2.length) {
                    dArr2[i3] = dArr2[i3] * f4;
                    i3++;
                } else {
                    this.f2520y.m41646a(f2, f3, fArr, this.f2497E, dArr2, this.f2498F);
                    iVar6.m42031a(f2, f3, i, i2, fArr);
                    return;
                }
            }
        } else {
            float f5 = this.f2521z.f2541r - this.f2520y.f2541r;
            float f6 = this.f2521z.f2542s - this.f2520y.f2542s;
            float f7 = (this.f2521z.f2544u - this.f2520y.f2544u) + f6;
            fArr[0] = (f5 * (1.0f - f2)) + (((this.f2521z.f2543t - this.f2520y.f2543t) + f5) * f2);
            fArr[1] = (f6 * (1.0f - f3)) + (f7 * f3);
            iVar6.m42032a();
            iVar6.m42028a(uVar3, a);
            iVar6.m42027a(uVar, uVar2, a);
            iVar6.m42025b(uVar4, uVar5, a);
            iVar6.m42030a(iVar4, a);
            iVar6.m42029a(iVar2, iVar3, a);
            iVar6.m42026b(iVar5, iVar, a);
            iVar6.m42031a(f2, f3, i, i2, fArr);
        }
    }

    /* renamed from: e */
    public int m41653e() {
        int i = this.f2520y.f2538o;
        Iterator<MotionPaths> it = this.f2504L.iterator();
        while (it.hasNext()) {
            i = Math.max(i, it.next().f2538o);
        }
        return Math.max(i, this.f2521z.f2538o);
    }

    /* renamed from: c */
    public void m41656c(int i) {
        this.f2520y.f2538o = i;
    }

    /* renamed from: f */
    String m41652f() {
        return this.f2512n.getContext().getResources().getResourceEntryName(this.f2512n.getId());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m41673a(View view, KeyPositionBase lVar, float f, float f2, String[] strArr, float[] fArr) {
        RectF rectF = new RectF();
        rectF.left = this.f2520y.f2541r;
        rectF.top = this.f2520y.f2542s;
        rectF.right = rectF.left + this.f2520y.f2543t;
        rectF.bottom = rectF.top + this.f2520y.f2544u;
        RectF rectF2 = new RectF();
        rectF2.left = this.f2521z.f2541r;
        rectF2.top = this.f2521z.f2542s;
        rectF2.right = rectF2.left + this.f2521z.f2543t;
        rectF2.bottom = rectF2.top + this.f2521z.f2544u;
        lVar.mo41757a(view, rectF, rectF2, f, f2, strArr, fArr);
    }

    /* renamed from: a */
    public int m41665a(int[] iArr, float[] fArr) {
        Iterator<Key> it = this.f2506N.iterator();
        int i = 0;
        int i2 = 0;
        while (it.hasNext()) {
            Key next = it.next();
            i++;
            iArr[i] = next.f2214b + (next.f2217e * 1000);
            this.f2495C[0].mo42049a(next.f2214b / 100.0f, this.f2498F);
            this.f2520y.m41636a(this.f2497E, this.f2498F, fArr, i2);
            i2 += 2;
        }
        return i;
    }

    /* renamed from: a */
    public int m41676a(int i, int[] iArr) {
        float[] fArr = new float[2];
        Iterator<Key> it = this.f2506N.iterator();
        int i2 = 0;
        int i3 = 0;
        while (it.hasNext()) {
            Key next = it.next();
            if (next.f2217e == i || i != -1) {
                iArr[i3] = 0;
                int i4 = i3 + 1;
                iArr[i4] = next.f2217e;
                int i5 = i4 + 1;
                iArr[i5] = next.f2214b;
                this.f2495C[0].mo42049a(next.f2214b / 100.0f, this.f2498F);
                this.f2520y.m41636a(this.f2497E, this.f2498F, fArr, 0);
                int i6 = i5 + 1;
                iArr[i6] = Float.floatToIntBits(fArr[0]);
                int i7 = i6 + 1;
                iArr[i7] = Float.floatToIntBits(fArr[1]);
                if (next instanceof KeyPosition) {
                    KeyPosition kVar = (KeyPosition) next;
                    int i8 = i7 + 1;
                    iArr[i8] = kVar.f2351L;
                    int i9 = i8 + 1;
                    iArr[i9] = Float.floatToIntBits(kVar.f2347E);
                    i7 = i9 + 1;
                    iArr[i7] = Float.floatToIntBits(kVar.f2348F);
                }
                int i10 = i7 + 1;
                iArr[i3] = i10 - i3;
                i2++;
                i3 = i10;
            }
        }
        return i2;
    }
}
