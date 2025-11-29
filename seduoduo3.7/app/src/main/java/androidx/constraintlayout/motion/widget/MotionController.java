package androidx.constraintlayout.motion.widget;

import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.motion.utils.CurveFit;
import androidx.constraintlayout.motion.utils.Easing;
import androidx.constraintlayout.motion.utils.VelocityMatrix;
import androidx.constraintlayout.motion.widget.KeyCycleOscillator;
import androidx.constraintlayout.motion.widget.SplineSet;
import androidx.constraintlayout.motion.widget.TimeCycleSplineSet;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import com.lody.virtual.remote.InstalledAppInfo;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes.dex */
public class MotionController {

    /* renamed from: A */
    public KeyTrigger[] f1819A;

    /* renamed from: a */
    public View f1821a;

    /* renamed from: b */
    public int f1822b;

    /* renamed from: c */
    public String f1823c;

    /* renamed from: i */
    public CurveFit[] f1829i;

    /* renamed from: j */
    public CurveFit f1830j;

    /* renamed from: n */
    public int[] f1834n;

    /* renamed from: o */
    public double[] f1835o;

    /* renamed from: p */
    public double[] f1836p;

    /* renamed from: q */
    public String[] f1837q;

    /* renamed from: r */
    public int[] f1838r;

    /* renamed from: x */
    public HashMap<String, TimeCycleSplineSet> f1844x;

    /* renamed from: y */
    public HashMap<String, SplineSet> f1845y;

    /* renamed from: z */
    public HashMap<String, KeyCycleOscillator> f1846z;

    /* renamed from: d */
    public int f1824d = -1;

    /* renamed from: e */
    public MotionPaths f1825e = new MotionPaths();

    /* renamed from: f */
    public MotionPaths f1826f = new MotionPaths();

    /* renamed from: g */
    public MotionConstrainedPoint f1827g = new MotionConstrainedPoint();

    /* renamed from: h */
    public MotionConstrainedPoint f1828h = new MotionConstrainedPoint();

    /* renamed from: k */
    public float f1831k = Float.NaN;

    /* renamed from: l */
    public float f1832l = 0.0f;

    /* renamed from: m */
    public float f1833m = 1.0f;

    /* renamed from: s */
    public int f1839s = 4;

    /* renamed from: t */
    public float[] f1840t = new float[this.f1839s];

    /* renamed from: u */
    public ArrayList<MotionPaths> f1841u = new ArrayList<>();

    /* renamed from: v */
    public float[] f1842v = new float[1];

    /* renamed from: w */
    public ArrayList<Key> f1843w = new ArrayList<>();

    /* renamed from: B */
    public int f1820B = Key.f1665a;

    public MotionController(View view) {
        m41184b(view);
    }

    /* renamed from: a */
    public MotionPaths m41196a(int i) {
        return this.f1841u.get(i);
    }

    /* renamed from: b */
    public float m41186b() {
        return this.f1826f.f1968f;
    }

    /* renamed from: c */
    public float m41181c() {
        return this.f1826f.f1969g;
    }

    /* renamed from: d */
    public final float m41180d() {
        float f;
        float f2;
        float[] fArr = new float[2];
        float f3 = 1.0f / 99;
        double d = 0.0d;
        double d2 = 0.0d;
        float f4 = 0.0f;
        for (int i = 0; i < 100; i++) {
            float f5 = i * f3;
            double d3 = f5;
            Easing easing = this.f1825e.f1964b;
            float f6 = Float.NaN;
            Iterator<MotionPaths> it = this.f1841u.iterator();
            float f7 = 0.0f;
            while (it.hasNext()) {
                MotionPaths next = it.next();
                Easing easing2 = next.f1964b;
                if (easing2 != null) {
                    f2 = f3;
                    float f8 = next.f1966d;
                    if (f8 < f5) {
                        f7 = f8;
                        easing = easing2;
                    } else if (Float.isNaN(f6)) {
                        f6 = next.f1966d;
                    }
                } else {
                    f2 = f3;
                }
                f3 = f2;
            }
            f3 = f3;
            if (easing != null) {
                if (Float.isNaN(f6)) {
                    f6 = 1.0f;
                }
                d3 = (((float) easing.mo41393a((f5 - f7) / f)) * (f6 - f7)) + f7;
            }
            this.f1829i[0].mo41386a(d3, this.f1835o);
            this.f1825e.m41076a(this.f1834n, this.f1835o, fArr, 0);
            if (i > 0) {
                f4 = (float) (f4 + Math.hypot(d2 - fArr[1], d - fArr[0]));
            }
            d = fArr[0];
            d2 = fArr[1];
        }
        return f4;
    }

    public String toString() {
        return " start: x: " + this.f1825e.f1968f + " y: " + this.f1825e.f1969g + " end: x: " + this.f1826f.f1968f + " y: " + this.f1826f.f1969g;
    }

    /* renamed from: a */
    public void m41188a(float[] fArr, int i) {
        float f;
        int i2 = i;
        float f2 = 1.0f;
        float f3 = 1.0f / (i2 - 1);
        HashMap<String, SplineSet> hashMap = this.f1845y;
        KeyCycleOscillator keyCycleOscillator = null;
        SplineSet splineSet = hashMap == null ? null : hashMap.get("translationX");
        HashMap<String, SplineSet> hashMap2 = this.f1845y;
        SplineSet splineSet2 = hashMap2 == null ? null : hashMap2.get("translationY");
        HashMap<String, KeyCycleOscillator> hashMap3 = this.f1846z;
        KeyCycleOscillator keyCycleOscillator2 = hashMap3 == null ? null : hashMap3.get("translationX");
        HashMap<String, KeyCycleOscillator> hashMap4 = this.f1846z;
        if (hashMap4 != null) {
            keyCycleOscillator = hashMap4.get("translationY");
        }
        int i3 = 0;
        while (i3 < i2) {
            float f4 = i3 * f3;
            float f5 = 0.0f;
            if (this.f1833m != f2) {
                if (f4 < this.f1832l) {
                    f4 = 0.0f;
                }
                float f6 = this.f1832l;
                if (f4 > f6 && f4 < 1.0d) {
                    f4 = (f4 - f6) * this.f1833m;
                }
            }
            double d = f4;
            Easing easing = this.f1825e.f1964b;
            float f7 = Float.NaN;
            Iterator<MotionPaths> it = this.f1841u.iterator();
            while (it.hasNext()) {
                MotionPaths next = it.next();
                Easing easing2 = next.f1964b;
                if (easing2 != null) {
                    float f8 = next.f1966d;
                    if (f8 < f4) {
                        f5 = f8;
                        easing = easing2;
                    } else if (Float.isNaN(f7)) {
                        f7 = next.f1966d;
                    }
                }
            }
            if (easing != null) {
                if (Float.isNaN(f7)) {
                    f7 = 1.0f;
                }
                d = (((float) easing.mo41393a((f4 - f5) / f)) * (f7 - f5)) + f5;
            }
            this.f1829i[0].mo41386a(d, this.f1835o);
            CurveFit curveFit = this.f1830j;
            if (curveFit != null) {
                double[] dArr = this.f1835o;
                if (dArr.length > 0) {
                    curveFit.mo41386a(d, dArr);
                }
            }
            int i4 = i3 * 2;
            this.f1825e.m41076a(this.f1834n, this.f1835o, fArr, i4);
            if (keyCycleOscillator2 != null) {
                fArr[i4] = fArr[i4] + keyCycleOscillator2.m41282a(f4);
            } else if (splineSet != null) {
                fArr[i4] = fArr[i4] + splineSet.m40995a(f4);
            }
            if (keyCycleOscillator != null) {
                int i5 = i4 + 1;
                fArr[i5] = fArr[i5] + keyCycleOscillator.m41282a(f4);
            } else if (splineSet2 != null) {
                int i6 = i4 + 1;
                fArr[i6] = fArr[i6] + splineSet2.m40995a(f4);
            }
            i3++;
            i2 = i;
            f2 = 1.0f;
        }
    }

    /* renamed from: b */
    public void m41185b(int i) {
        this.f1820B = i;
    }

    /* renamed from: b */
    public final void m41183b(MotionPaths motionPaths) {
        motionPaths.m41087a((int) this.f1821a.getX(), (int) this.f1821a.getY(), this.f1821a.getWidth(), this.f1821a.getHeight());
    }

    /* renamed from: b */
    public void m41184b(View view) {
        this.f1821a = view;
        this.f1822b = view.getId();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.LayoutParams) {
            this.f1823c = ((ConstraintLayout.LayoutParams) layoutParams).m40513a();
        }
    }

    /* renamed from: b */
    public void m41182b(ConstraintWidget constraintWidget, ConstraintSet constraintSet) {
        MotionPaths motionPaths = this.f1825e;
        motionPaths.f1966d = 0.0f;
        motionPaths.f1967e = 0.0f;
        m41183b(motionPaths);
        this.f1825e.m41087a(constraintWidget.m40820B(), constraintWidget.m40819C(), constraintWidget.m40821A(), constraintWidget.m40768k());
        ConstraintSet.Constraint d = constraintSet.m40475d(this.f1822b);
        this.f1825e.m41080a(d);
        this.f1831k = d.f2782c.f2855g;
        this.f1827g.m41205a(constraintWidget, constraintSet, this.f1822b);
    }

    /* renamed from: a */
    public int m41187a(float[] fArr, int[] iArr) {
        if (fArr == null) {
            return 0;
        }
        double[] a = this.f1829i[0].mo41389a();
        if (iArr != null) {
            Iterator<MotionPaths> it = this.f1841u.iterator();
            int i = 0;
            while (it.hasNext()) {
                i++;
                iArr[i] = it.next().f1976n;
            }
        }
        int i2 = 0;
        for (double d : a) {
            this.f1829i[0].mo41386a(d, this.f1835o);
            this.f1825e.m41076a(this.f1834n, this.f1835o, fArr, i2);
            i2 += 2;
        }
        return i2 / 2;
    }

    /* renamed from: a */
    public void m41197a(float f, float[] fArr, int i) {
        this.f1829i[0].mo41386a(m41198a(f, (float[]) null), this.f1835o);
        this.f1825e.m41073b(this.f1834n, this.f1835o, fArr, i);
    }

    /* renamed from: a */
    public final void m41191a(MotionPaths motionPaths) {
        int binarySearch = Collections.binarySearch(this.f1841u, motionPaths);
        if (binarySearch == 0) {
            Log.e("MotionController", " KeyPath positon \"" + motionPaths.f1967e + "\" outside of range");
        }
        this.f1841u.add((-binarySearch) - 1, motionPaths);
    }

    /* renamed from: a */
    public void m41189a(ArrayList<Key> arrayList) {
        this.f1843w.addAll(arrayList);
    }

    /* renamed from: a */
    public void m41192a(Key key) {
        this.f1843w.add(key);
    }

    /* renamed from: a */
    public void m41195a(int i, int i2, float f, long j) {
        ArrayList arrayList;
        TimeCycleSplineSet timeCycleSplineSet;
        ConstraintAttribute constraintAttribute;
        SplineSet splineSet;
        ConstraintAttribute constraintAttribute2;
        new HashSet();
        HashSet<String> hashSet = new HashSet<>();
        HashSet<String> hashSet2 = new HashSet<>();
        HashSet<String> hashSet3 = new HashSet<>();
        HashMap<String, Integer> hashMap = new HashMap<>();
        int i3 = this.f1820B;
        if (i3 != Key.f1665a) {
            this.f1825e.f1974l = i3;
        }
        this.f1827g.m41206a(this.f1828h, hashSet2);
        ArrayList<Key> arrayList2 = this.f1843w;
        if (arrayList2 != null) {
            Iterator<Key> it = arrayList2.iterator();
            arrayList = null;
            while (it.hasNext()) {
                Key next = it.next();
                if (next instanceof KeyPosition) {
                    KeyPosition keyPosition = (KeyPosition) next;
                    m41191a(new MotionPaths(i, i2, keyPosition, this.f1825e, this.f1826f));
                    int i4 = keyPosition.f1750g;
                    if (i4 != Key.f1665a) {
                        this.f1824d = i4;
                    }
                } else if (next instanceof KeyCycle) {
                    next.mo41219a(hashSet3);
                } else if (next instanceof KeyTimeCycle) {
                    next.mo41219a(hashSet);
                } else if (next instanceof KeyTrigger) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add((KeyTrigger) next);
                } else {
                    next.mo41257b(hashMap);
                    next.mo41219a(hashSet2);
                }
            }
        } else {
            arrayList = null;
        }
        if (arrayList != null) {
            this.f1819A = (KeyTrigger[]) arrayList.toArray(new KeyTrigger[0]);
        }
        if (!hashSet2.isEmpty()) {
            this.f1845y = new HashMap<>();
            Iterator<String> it2 = hashSet2.iterator();
            while (it2.hasNext()) {
                String next2 = it2.next();
                if (next2.startsWith("CUSTOM,")) {
                    SparseArray sparseArray = new SparseArray();
                    String str = next2.split(",")[1];
                    Iterator<Key> it3 = this.f1843w.iterator();
                    while (it3.hasNext()) {
                        Key next3 = it3.next();
                        HashMap<String, ConstraintAttribute> hashMap2 = next3.f1670f;
                        if (!(hashMap2 == null || (constraintAttribute2 = hashMap2.get(str)) == null)) {
                            sparseArray.append(next3.f1666b, constraintAttribute2);
                        }
                    }
                    splineSet = SplineSet.m40993a(next2, sparseArray);
                } else {
                    splineSet = SplineSet.m40994a(next2);
                }
                if (splineSet != null) {
                    splineSet.m40991b(next2);
                    this.f1845y.put(next2, splineSet);
                }
            }
            ArrayList<Key> arrayList3 = this.f1843w;
            if (arrayList3 != null) {
                Iterator<Key> it4 = arrayList3.iterator();
                while (it4.hasNext()) {
                    Key next4 = it4.next();
                    if (next4 instanceof KeyAttributes) {
                        next4.mo41220a(this.f1845y);
                    }
                }
            }
            this.f1827g.m41203a(this.f1845y, 0);
            this.f1828h.m41203a(this.f1845y, 100);
            for (String str2 : this.f1845y.keySet()) {
                this.f1845y.get(str2).mo40990a(hashMap.containsKey(str2) ? hashMap.get(str2).intValue() : 0);
            }
        }
        if (!hashSet.isEmpty()) {
            if (this.f1844x == null) {
                this.f1844x = new HashMap<>();
            }
            Iterator<String> it5 = hashSet.iterator();
            while (it5.hasNext()) {
                String next5 = it5.next();
                if (!this.f1844x.containsKey(next5)) {
                    if (next5.startsWith("CUSTOM,")) {
                        SparseArray sparseArray2 = new SparseArray();
                        String str3 = next5.split(",")[1];
                        Iterator<Key> it6 = this.f1843w.iterator();
                        while (it6.hasNext()) {
                            Key next6 = it6.next();
                            HashMap<String, ConstraintAttribute> hashMap3 = next6.f1670f;
                            if (!(hashMap3 == null || (constraintAttribute = hashMap3.get(str3)) == null)) {
                                sparseArray2.append(next6.f1666b, constraintAttribute);
                            }
                        }
                        timeCycleSplineSet = TimeCycleSplineSet.m40977a(next5, sparseArray2);
                    } else {
                        timeCycleSplineSet = TimeCycleSplineSet.m40978a(next5, j);
                    }
                    if (timeCycleSplineSet != null) {
                        timeCycleSplineSet.m40979a(next5);
                        this.f1844x.put(next5, timeCycleSplineSet);
                    }
                }
            }
            ArrayList<Key> arrayList4 = this.f1843w;
            if (arrayList4 != null) {
                Iterator<Key> it7 = arrayList4.iterator();
                while (it7.hasNext()) {
                    Key next7 = it7.next();
                    if (next7 instanceof KeyTimeCycle) {
                        ((KeyTimeCycle) next7).m41254c(this.f1844x);
                    }
                }
            }
            for (String str4 : this.f1844x.keySet()) {
                this.f1844x.get(str4).mo40976a(hashMap.containsKey(str4) ? hashMap.get(str4).intValue() : 0);
            }
        }
        MotionPaths[] motionPathsArr = new MotionPaths[this.f1841u.size() + 2];
        motionPathsArr[0] = this.f1825e;
        motionPathsArr[motionPathsArr.length - 1] = this.f1826f;
        if (this.f1841u.size() > 0 && this.f1824d == -1) {
            this.f1824d = 0;
        }
        Iterator<MotionPaths> it8 = this.f1841u.iterator();
        int i5 = 1;
        while (it8.hasNext()) {
            i5++;
            motionPathsArr[i5] = it8.next();
        }
        HashSet hashSet4 = new HashSet();
        for (String str5 : this.f1826f.f1975m.keySet()) {
            if (this.f1825e.f1975m.containsKey(str5)) {
                if (!hashSet2.contains("CUSTOM," + str5)) {
                    hashSet4.add(str5);
                }
            }
        }
        this.f1837q = (String[]) hashSet4.toArray(new String[0]);
        this.f1838r = new int[this.f1837q.length];
        int i6 = 0;
        while (true) {
            String[] strArr = this.f1837q;
            if (i6 >= strArr.length) {
                break;
            }
            String str6 = strArr[i6];
            this.f1838r[i6] = 0;
            int i7 = 0;
            while (true) {
                if (i7 >= motionPathsArr.length) {
                    break;
                } else if (motionPathsArr[i7].f1975m.containsKey(str6)) {
                    int[] iArr = this.f1838r;
                    iArr[i6] = iArr[i6] + motionPathsArr[i7].f1975m.get(str6).m40545c();
                    break;
                } else {
                    i7++;
                }
            }
            i6++;
        }
        boolean z = motionPathsArr[0].f1974l != Key.f1665a;
        boolean[] zArr = new boolean[18 + this.f1837q.length];
        for (int i8 = 1; i8 < motionPathsArr.length; i8++) {
            motionPathsArr[i8].m41081a(motionPathsArr[i8 - 1], zArr, this.f1837q, z);
        }
        int i9 = 0;
        for (int i10 = 1; i10 < zArr.length; i10++) {
            if (zArr[i10]) {
                i9++;
            }
        }
        this.f1834n = new int[i9];
        int[] iArr2 = this.f1834n;
        this.f1835o = new double[iArr2.length];
        this.f1836p = new double[iArr2.length];
        int i11 = 0;
        for (int i12 = 1; i12 < zArr.length; i12++) {
            if (zArr[i12]) {
                i11++;
                this.f1834n[i11] = i12;
            }
        }
        double[][] dArr = (double[][]) Array.newInstance(double.class, motionPathsArr.length, this.f1834n.length);
        double[] dArr2 = new double[motionPathsArr.length];
        for (int i13 = 0; i13 < motionPathsArr.length; i13++) {
            motionPathsArr[i13].m41077a(dArr[i13], this.f1834n);
            dArr2[i13] = motionPathsArr[i13].f1966d;
        }
        int i14 = 0;
        while (true) {
            int[] iArr3 = this.f1834n;
            if (i14 >= iArr3.length) {
                break;
            }
            if (iArr3[i14] < MotionPaths.f1963a.length) {
                String str7 = MotionPaths.f1963a[this.f1834n[i14]] + " [";
                for (int i15 = 0; i15 < motionPathsArr.length; i15++) {
                    str7 = str7 + dArr[i15][i14];
                }
            }
            i14++;
        }
        this.f1829i = new CurveFit[this.f1837q.length + 1];
        int i16 = 0;
        while (true) {
            String[] strArr2 = this.f1837q;
            if (i16 >= strArr2.length) {
                break;
            }
            String str8 = strArr2[i16];
            double[] dArr3 = null;
            int i17 = 0;
            double[][] dArr4 = null;
            for (int i18 = 0; i18 < motionPathsArr.length; i18++) {
                if (motionPathsArr[i18].m41074b(str8)) {
                    if (dArr4 == null) {
                        dArr3 = new double[motionPathsArr.length];
                        dArr4 = (double[][]) Array.newInstance(double.class, motionPathsArr.length, motionPathsArr[i18].m41079a(str8));
                    }
                    dArr3[i17] = motionPathsArr[i18].f1966d;
                    motionPathsArr[i18].m41078a(str8, dArr4[i17], 0);
                    i17++;
                }
            }
            i16++;
            this.f1829i[i16] = CurveFit.m41396a(this.f1824d, Arrays.copyOf(dArr3, i17), (double[][]) Arrays.copyOf(dArr4, i17));
        }
        this.f1829i[0] = CurveFit.m41396a(this.f1824d, dArr2, dArr);
        if (motionPathsArr[0].f1974l != Key.f1665a) {
            int length = motionPathsArr.length;
            int[] iArr4 = new int[length];
            double[] dArr5 = new double[length];
            double[][] dArr6 = (double[][]) Array.newInstance(double.class, length, 2);
            for (int i19 = 0; i19 < length; i19++) {
                iArr4[i19] = motionPathsArr[i19].f1974l;
                dArr5[i19] = motionPathsArr[i19].f1966d;
                dArr6[i19][0] = motionPathsArr[i19].f1968f;
                dArr6[i19][1] = motionPathsArr[i19].f1969g;
            }
            this.f1830j = CurveFit.m41395a(iArr4, dArr5, dArr6);
        }
        float f2 = Float.NaN;
        this.f1846z = new HashMap<>();
        if (this.f1843w != null) {
            Iterator<String> it9 = hashSet3.iterator();
            while (it9.hasNext()) {
                String next8 = it9.next();
                KeyCycleOscillator a = KeyCycleOscillator.m41279a(next8);
                if (a != null) {
                    if (a.m41283a() && Float.isNaN(f2)) {
                        f2 = m41180d();
                    }
                    a.m41277b(next8);
                    this.f1846z.put(next8, a);
                }
            }
            Iterator<Key> it10 = this.f1843w.iterator();
            while (it10.hasNext()) {
                Key next9 = it10.next();
                if (next9 instanceof KeyCycle) {
                    ((KeyCycle) next9).m41311c(this.f1846z);
                }
            }
            for (KeyCycleOscillator keyCycleOscillator : this.f1846z.values()) {
                keyCycleOscillator.m41276c(f2);
            }
        }
    }

    /* renamed from: a */
    public void m41194a(View view) {
        MotionPaths motionPaths = this.f1825e;
        motionPaths.f1966d = 0.0f;
        motionPaths.f1967e = 0.0f;
        motionPaths.m41087a(view.getX(), view.getY(), view.getWidth(), view.getHeight());
        this.f1827g.m41202b(view);
    }

    /* renamed from: a */
    public void m41190a(ConstraintWidget constraintWidget, ConstraintSet constraintSet) {
        MotionPaths motionPaths = this.f1826f;
        motionPaths.f1966d = 1.0f;
        motionPaths.f1967e = 1.0f;
        m41183b(motionPaths);
        this.f1826f.m41087a(constraintWidget.m40820B(), constraintWidget.m40819C(), constraintWidget.m40821A(), constraintWidget.m40768k());
        this.f1826f.m41080a(constraintSet.m40475d(this.f1822b));
        this.f1828h.m41205a(constraintWidget, constraintSet, this.f1822b);
    }

    /* renamed from: a */
    public final float m41198a(float f, float[] fArr) {
        float f2 = 0.0f;
        float f3 = 1.0f;
        if (fArr != null) {
            fArr[0] = 1.0f;
        } else if (this.f1833m != 1.0d) {
            if (f < this.f1832l) {
                f = 0.0f;
            }
            float f4 = this.f1832l;
            if (f > f4 && f < 1.0d) {
                f = (f - f4) * this.f1833m;
            }
        }
        Easing easing = this.f1825e.f1964b;
        float f5 = Float.NaN;
        Iterator<MotionPaths> it = this.f1841u.iterator();
        while (it.hasNext()) {
            MotionPaths next = it.next();
            Easing easing2 = next.f1964b;
            if (easing2 != null) {
                float f6 = next.f1966d;
                if (f6 < f) {
                    easing = easing2;
                    f2 = f6;
                } else if (Float.isNaN(f5)) {
                    f5 = next.f1966d;
                }
            }
        }
        if (easing != null) {
            if (!Float.isNaN(f5)) {
                f3 = f5;
            }
            float f7 = f3 - f2;
            double d = (f - f2) / f7;
            f = (((float) easing.mo41393a(d)) * f7) + f2;
            if (fArr != null) {
                fArr[0] = (float) easing.mo41392b(d);
            }
        }
        return f;
    }

    /* renamed from: a */
    public boolean m41193a(View view, float f, long j, KeyCache keyCache) {
        boolean z;
        TimeCycleSplineSet.PathRotate pathRotate;
        double d;
        float a = m41198a(f, (float[]) null);
        HashMap<String, SplineSet> hashMap = this.f1845y;
        if (hashMap != null) {
            for (SplineSet splineSet : hashMap.values()) {
                splineSet.mo40983a(view, a);
            }
        }
        HashMap<String, TimeCycleSplineSet> hashMap2 = this.f1844x;
        if (hashMap2 != null) {
            pathRotate = null;
            boolean z2 = false;
            for (TimeCycleSplineSet timeCycleSplineSet : hashMap2.values()) {
                if (timeCycleSplineSet instanceof TimeCycleSplineSet.PathRotate) {
                    pathRotate = (TimeCycleSplineSet.PathRotate) timeCycleSplineSet;
                } else {
                    z2 |= timeCycleSplineSet.mo40969a(view, a, j, keyCache);
                }
            }
            z = z2;
        } else {
            pathRotate = null;
            z = false;
        }
        CurveFit[] curveFitArr = this.f1829i;
        if (curveFitArr != null) {
            double d2 = a;
            curveFitArr[0].mo41386a(d2, this.f1835o);
            this.f1829i[0].mo41382b(d2, this.f1836p);
            CurveFit curveFit = this.f1830j;
            if (curveFit != null) {
                double[] dArr = this.f1835o;
                if (dArr.length > 0) {
                    curveFit.mo41386a(d2, dArr);
                    this.f1830j.mo41382b(d2, this.f1836p);
                }
            }
            this.f1825e.m41084a(view, this.f1834n, this.f1835o, this.f1836p, (double[]) null);
            HashMap<String, SplineSet> hashMap3 = this.f1845y;
            if (hashMap3 != null) {
                for (SplineSet splineSet2 : hashMap3.values()) {
                    if (splineSet2 instanceof SplineSet.PathRotate) {
                        double[] dArr2 = this.f1836p;
                        d = d2;
                        ((SplineSet.PathRotate) splineSet2).m40987a(view, a, dArr2[0], dArr2[1]);
                    } else {
                        d = d2;
                    }
                    d2 = d;
                }
            }
            double d3 = d2;
            if (pathRotate != null) {
                double[] dArr3 = this.f1836p;
                z = pathRotate.m40973a(view, keyCache, a, j, dArr3[0], dArr3[1]) | z;
            }
            int i = 1;
            while (true) {
                CurveFit[] curveFitArr2 = this.f1829i;
                if (i >= curveFitArr2.length) {
                    break;
                }
                curveFitArr2[i].mo41385a(d3, this.f1840t);
                this.f1825e.f1975m.get(this.f1837q[i - 1]).m40550a(view, this.f1840t);
                i++;
            }
            MotionConstrainedPoint motionConstrainedPoint = this.f1827g;
            if (motionConstrainedPoint.f1795c == 0) {
                if (a <= 0.0f) {
                    view.setVisibility(motionConstrainedPoint.f1796d);
                } else if (a >= 1.0f) {
                    view.setVisibility(this.f1828h.f1796d);
                } else if (this.f1828h.f1796d != motionConstrainedPoint.f1796d) {
                    view.setVisibility(0);
                }
            }
            if (this.f1819A != null) {
                int i2 = 0;
                while (true) {
                    KeyTrigger[] keyTriggerArr = this.f1819A;
                    if (i2 >= keyTriggerArr.length) {
                        break;
                    }
                    keyTriggerArr[i2].m41228a(a, view);
                    i2++;
                }
            }
        } else {
            MotionPaths motionPaths = this.f1825e;
            float f2 = motionPaths.f1968f;
            MotionPaths motionPaths2 = this.f1826f;
            float f3 = f2 + ((motionPaths2.f1968f - f2) * a);
            float f4 = motionPaths.f1969g;
            float f5 = f4 + ((motionPaths2.f1969g - f4) * a);
            float f6 = motionPaths.f1970h;
            float f7 = motionPaths2.f1970h;
            float f8 = motionPaths.f1971i;
            float f9 = motionPaths2.f1971i;
            float f10 = f3 + 0.5f;
            int i3 = (int) f10;
            float f11 = f5 + 0.5f;
            int i4 = (int) f11;
            int i5 = (int) (f10 + ((f7 - f6) * a) + f6);
            int i6 = (int) (f11 + ((f9 - f8) * a) + f8);
            int i7 = i5 - i3;
            int i8 = i6 - i4;
            if (!(f7 == f6 && f9 == f8)) {
                view.measure(View.MeasureSpec.makeMeasureSpec(i7, InstalledAppInfo.FLAG_ENABLED_XPOSED_MODULE), View.MeasureSpec.makeMeasureSpec(i8, InstalledAppInfo.FLAG_ENABLED_XPOSED_MODULE));
            }
            view.layout(i3, i4, i5, i6);
        }
        HashMap<String, KeyCycleOscillator> hashMap4 = this.f1846z;
        if (hashMap4 != null) {
            for (KeyCycleOscillator keyCycleOscillator : hashMap4.values()) {
                if (keyCycleOscillator instanceof KeyCycleOscillator.PathRotateSet) {
                    double[] dArr4 = this.f1836p;
                    ((KeyCycleOscillator.PathRotateSet) keyCycleOscillator).m41270a(view, a, dArr4[0], dArr4[1]);
                } else {
                    keyCycleOscillator.mo41269a(view, a);
                }
            }
        }
        return z;
    }

    /* renamed from: a */
    public void m41200a(float f, float f2, float f3, float[] fArr) {
        double[] dArr;
        float a = m41198a(f, this.f1842v);
        CurveFit[] curveFitArr = this.f1829i;
        int i = 0;
        if (curveFitArr != null) {
            double d = a;
            curveFitArr[0].mo41382b(d, this.f1836p);
            this.f1829i[0].mo41386a(d, this.f1835o);
            float f4 = this.f1842v[0];
            while (true) {
                dArr = this.f1836p;
                if (i >= dArr.length) {
                    break;
                }
                dArr[i] = dArr[i] * f4;
                i++;
            }
            CurveFit curveFit = this.f1830j;
            if (curveFit != null) {
                double[] dArr2 = this.f1835o;
                if (dArr2.length > 0) {
                    curveFit.mo41386a(d, dArr2);
                    this.f1830j.mo41382b(d, this.f1836p);
                    this.f1825e.m41086a(f2, f3, fArr, this.f1834n, this.f1836p, this.f1835o);
                    return;
                }
                return;
            }
            this.f1825e.m41086a(f2, f3, fArr, this.f1834n, dArr, this.f1835o);
            return;
        }
        MotionPaths motionPaths = this.f1826f;
        float f5 = motionPaths.f1968f;
        MotionPaths motionPaths2 = this.f1825e;
        float f6 = f5 - motionPaths2.f1968f;
        float f7 = motionPaths.f1969g - motionPaths2.f1969g;
        float f8 = (motionPaths.f1970h - motionPaths2.f1970h) + f6;
        float f9 = (motionPaths.f1971i - motionPaths2.f1971i) + f7;
        fArr[0] = (f6 * (1.0f - f2)) + (f8 * f2);
        fArr[1] = (f7 * (1.0f - f3)) + (f9 * f3);
    }

    /* renamed from: a */
    public void m41199a(float f, int i, int i2, float f2, float f3, float[] fArr) {
        float a = m41198a(f, this.f1842v);
        HashMap<String, SplineSet> hashMap = this.f1845y;
        KeyCycleOscillator keyCycleOscillator = null;
        SplineSet splineSet = hashMap == null ? null : hashMap.get("translationX");
        HashMap<String, SplineSet> hashMap2 = this.f1845y;
        SplineSet splineSet2 = hashMap2 == null ? null : hashMap2.get("translationY");
        HashMap<String, SplineSet> hashMap3 = this.f1845y;
        SplineSet splineSet3 = hashMap3 == null ? null : hashMap3.get("rotation");
        HashMap<String, SplineSet> hashMap4 = this.f1845y;
        SplineSet splineSet4 = hashMap4 == null ? null : hashMap4.get("scaleX");
        HashMap<String, SplineSet> hashMap5 = this.f1845y;
        SplineSet splineSet5 = hashMap5 == null ? null : hashMap5.get("scaleY");
        HashMap<String, KeyCycleOscillator> hashMap6 = this.f1846z;
        KeyCycleOscillator keyCycleOscillator2 = hashMap6 == null ? null : hashMap6.get("translationX");
        HashMap<String, KeyCycleOscillator> hashMap7 = this.f1846z;
        KeyCycleOscillator keyCycleOscillator3 = hashMap7 == null ? null : hashMap7.get("translationY");
        HashMap<String, KeyCycleOscillator> hashMap8 = this.f1846z;
        KeyCycleOscillator keyCycleOscillator4 = hashMap8 == null ? null : hashMap8.get("rotation");
        HashMap<String, KeyCycleOscillator> hashMap9 = this.f1846z;
        KeyCycleOscillator keyCycleOscillator5 = hashMap9 == null ? null : hashMap9.get("scaleX");
        HashMap<String, KeyCycleOscillator> hashMap10 = this.f1846z;
        if (hashMap10 != null) {
            keyCycleOscillator = hashMap10.get("scaleY");
        }
        VelocityMatrix velocityMatrix = new VelocityMatrix();
        velocityMatrix.m41370a();
        velocityMatrix.m41366a(splineSet3, a);
        velocityMatrix.m41363b(splineSet, splineSet2, a);
        velocityMatrix.m41365a(splineSet4, splineSet5, a);
        velocityMatrix.m41368a(keyCycleOscillator4, a);
        velocityMatrix.m41364b(keyCycleOscillator2, keyCycleOscillator3, a);
        velocityMatrix.m41367a(keyCycleOscillator5, keyCycleOscillator, a);
        CurveFit curveFit = this.f1830j;
        if (curveFit != null) {
            double[] dArr = this.f1835o;
            if (dArr.length > 0) {
                double d = a;
                curveFit.mo41386a(d, dArr);
                this.f1830j.mo41382b(d, this.f1836p);
                this.f1825e.m41086a(f2, f3, fArr, this.f1834n, this.f1836p, this.f1835o);
            }
            velocityMatrix.m41369a(f2, f3, i, i2, fArr);
            return;
        }
        int i3 = 0;
        if (this.f1829i != null) {
            double a2 = m41198a(a, this.f1842v);
            this.f1829i[0].mo41382b(a2, this.f1836p);
            this.f1829i[0].mo41386a(a2, this.f1835o);
            float f4 = this.f1842v[0];
            while (true) {
                double[] dArr2 = this.f1836p;
                if (i3 < dArr2.length) {
                    dArr2[i3] = dArr2[i3] * f4;
                    i3++;
                } else {
                    this.f1825e.m41086a(f2, f3, fArr, this.f1834n, dArr2, this.f1835o);
                    velocityMatrix.m41369a(f2, f3, i, i2, fArr);
                    return;
                }
            }
        } else {
            MotionPaths motionPaths = this.f1826f;
            float f5 = motionPaths.f1968f;
            MotionPaths motionPaths2 = this.f1825e;
            float f6 = f5 - motionPaths2.f1968f;
            float f7 = motionPaths.f1969g - motionPaths2.f1969g;
            KeyCycleOscillator keyCycleOscillator6 = keyCycleOscillator5;
            float f8 = (motionPaths.f1971i - motionPaths2.f1971i) + f7;
            fArr[0] = (f6 * (1.0f - f2)) + (((motionPaths.f1970h - motionPaths2.f1970h) + f6) * f2);
            fArr[1] = (f7 * (1.0f - f3)) + (f8 * f3);
            velocityMatrix.m41370a();
            velocityMatrix.m41366a(splineSet3, a);
            velocityMatrix.m41363b(splineSet, splineSet2, a);
            velocityMatrix.m41365a(splineSet4, splineSet5, a);
            velocityMatrix.m41368a(keyCycleOscillator4, a);
            velocityMatrix.m41364b(keyCycleOscillator2, keyCycleOscillator3, a);
            velocityMatrix.m41367a(keyCycleOscillator6, keyCycleOscillator, a);
            velocityMatrix.m41369a(f2, f3, i, i2, fArr);
        }
    }

    /* renamed from: a */
    public int m41201a() {
        int i = this.f1825e.f1965c;
        Iterator<MotionPaths> it = this.f1841u.iterator();
        while (it.hasNext()) {
            i = Math.max(i, it.next().f1965c);
        }
        return Math.max(i, this.f1826f.f1965c);
    }
}
