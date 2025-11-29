package androidx.constraintlayout.motion.widget;

import android.graphics.RectF;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.motion.widget.i;
import androidx.constraintlayout.motion.widget.u;
import androidx.constraintlayout.motion.widget.v;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.c;
import b.c.a.a.b;
import b.c.a.a.c;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: MotionController.java */
/* loaded from: classes.dex */
public class p {
    public static final int D = 0;
    public static final int E = 1;
    public static final int F = 2;
    public static final int G = 3;
    public static final int H = 4;
    public static final int I = 5;
    public static final int J = 0;
    public static final int K = 1;
    public static final int L = 2;
    public static final int M = 3;
    public static final int N = 4;
    public static final int O = 5;
    public static final int P = 6;
    private static final String Q = "MotionController";
    private static final boolean R = false;
    private static final boolean S = false;
    private n[] A;
    String[] C;

    /* renamed from: a  reason: collision with root package name */
    View f396a;

    /* renamed from: b  reason: collision with root package name */
    int f397b;

    /* renamed from: c  reason: collision with root package name */
    String f398c;
    private b[] i;
    private b j;
    private int[] n;
    private double[] o;
    private double[] p;
    private String[] q;
    private int[] r;
    private HashMap<String, v> x;
    private HashMap<String, u> y;
    private HashMap<String, i> z;

    /* renamed from: d  reason: collision with root package name */
    private int f399d = -1;
    private r e = new r();
    private r f = new r();
    private o g = new o();
    private o h = new o();
    float k = Float.NaN;
    float l = 0.0f;
    float m = 1.0f;
    private int s = 4;
    private float[] t = new float[this.s];
    private ArrayList<r> u = new ArrayList<>();
    private float[] v = new float[1];
    private ArrayList<e> w = new ArrayList<>();
    private int B = e.f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public p(View view) {
        b(view);
    }

    private float g() {
        float f;
        float[] fArr = new float[2];
        float f2 = 1.0f / 99;
        double d2 = 0.0d;
        double d3 = 0.0d;
        int i = 0;
        float f3 = 0.0f;
        while (i < 100) {
            float f4 = i * f2;
            double d4 = f4;
            c cVar = this.e.o0;
            float f5 = Float.NaN;
            Iterator<r> it = this.u.iterator();
            float f6 = 0.0f;
            while (it.hasNext()) {
                r next = it.next();
                c cVar2 = next.o0;
                if (cVar2 != null) {
                    float f7 = next.q0;
                    if (f7 < f4) {
                        f6 = f7;
                        cVar = cVar2;
                    } else if (Float.isNaN(f5)) {
                        f5 = next.q0;
                    }
                }
                f2 = f2;
            }
            if (cVar != null) {
                if (Float.isNaN(f5)) {
                    f5 = 1.0f;
                }
                d4 = (((float) cVar.a((f4 - f6) / f)) * (f5 - f6)) + f6;
            }
            this.i[0].a(d4, this.o);
            this.e.b(this.n, this.o, fArr, 0);
            if (i > 0) {
                f3 = (float) (f3 + Math.hypot(d3 - fArr[1], d2 - fArr[0]));
            }
            d2 = fArr[0];
            d3 = fArr[1];
            i++;
            f2 = f2;
        }
        return f3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public r a(int i) {
        return this.u.get(i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float b() {
        return this.f.s0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float c() {
        return this.f.t0;
    }

    float d() {
        return this.e.s0;
    }

    float e() {
        return this.e.t0;
    }

    String f() {
        return this.f396a.getContext().getResources().getResourceEntryName(this.f396a.getId());
    }

    public String toString() {
        return " start: x: " + this.e.s0 + " y: " + this.e.t0 + " end: x: " + this.f.s0 + " y: " + this.f.t0;
    }

    void a(float[] fArr, int i) {
        float f;
        float f2 = 1.0f / (i - 1);
        HashMap<String, u> hashMap = this.y;
        if (hashMap != null) {
            hashMap.get("translationX");
        }
        HashMap<String, u> hashMap2 = this.y;
        if (hashMap2 != null) {
            hashMap2.get("translationY");
        }
        HashMap<String, i> hashMap3 = this.z;
        if (hashMap3 != null) {
            hashMap3.get("translationX");
        }
        HashMap<String, i> hashMap4 = this.z;
        if (hashMap4 != null) {
            hashMap4.get("translationY");
        }
        for (int i2 = 0; i2 < i; i2++) {
            float f3 = i2 * f2;
            float f4 = 0.0f;
            if (this.m != 1.0f) {
                if (f3 < this.l) {
                    f3 = 0.0f;
                }
                float f5 = this.l;
                if (f3 > f5 && f3 < 1.0d) {
                    f3 = (f3 - f5) * this.m;
                }
            }
            double d2 = f3;
            c cVar = this.e.o0;
            float f6 = Float.NaN;
            Iterator<r> it = this.u.iterator();
            while (it.hasNext()) {
                r next = it.next();
                c cVar2 = next.o0;
                if (cVar2 != null) {
                    float f7 = next.q0;
                    if (f7 < f3) {
                        cVar = cVar2;
                        f4 = f7;
                    } else if (Float.isNaN(f6)) {
                        f6 = next.q0;
                    }
                }
            }
            if (cVar != null) {
                if (Float.isNaN(f6)) {
                    f6 = 1.0f;
                }
                d2 = (((float) cVar.a((f3 - f4) / f)) * (f6 - f4)) + f4;
            }
            this.i[0].a(d2, this.o);
            b bVar = this.j;
            if (bVar != null) {
                double[] dArr = this.o;
                if (dArr.length > 0) {
                    bVar.a(d2, dArr);
                }
            }
            this.e.a(this.n, this.o, fArr, i2 * 2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(float[] fArr, int i) {
        float f;
        int i2 = i;
        float f2 = 1.0f;
        float f3 = 1.0f / (i2 - 1);
        HashMap<String, u> hashMap = this.y;
        i iVar = null;
        u uVar = hashMap == null ? null : hashMap.get("translationX");
        HashMap<String, u> hashMap2 = this.y;
        u uVar2 = hashMap2 == null ? null : hashMap2.get("translationY");
        HashMap<String, i> hashMap3 = this.z;
        i iVar2 = hashMap3 == null ? null : hashMap3.get("translationX");
        HashMap<String, i> hashMap4 = this.z;
        if (hashMap4 != null) {
            iVar = hashMap4.get("translationY");
        }
        int i3 = 0;
        while (i3 < i2) {
            float f4 = i3 * f3;
            float f5 = 0.0f;
            if (this.m != f2) {
                if (f4 < this.l) {
                    f4 = 0.0f;
                }
                float f6 = this.l;
                if (f4 > f6 && f4 < 1.0d) {
                    f4 = (f4 - f6) * this.m;
                }
            }
            double d2 = f4;
            c cVar = this.e.o0;
            float f7 = Float.NaN;
            Iterator<r> it = this.u.iterator();
            while (it.hasNext()) {
                r next = it.next();
                c cVar2 = next.o0;
                if (cVar2 != null) {
                    float f8 = next.q0;
                    if (f8 < f4) {
                        f5 = f8;
                        cVar = cVar2;
                    } else if (Float.isNaN(f7)) {
                        f7 = next.q0;
                    }
                }
            }
            if (cVar != null) {
                if (Float.isNaN(f7)) {
                    f7 = 1.0f;
                }
                d2 = (((float) cVar.a((f4 - f5) / f)) * (f7 - f5)) + f5;
            }
            this.i[0].a(d2, this.o);
            b bVar = this.j;
            if (bVar != null) {
                double[] dArr = this.o;
                if (dArr.length > 0) {
                    bVar.a(d2, dArr);
                }
            }
            int i4 = i3 * 2;
            this.e.b(this.n, this.o, fArr, i4);
            if (iVar2 != null) {
                fArr[i4] = fArr[i4] + iVar2.a(f4);
            } else if (uVar != null) {
                fArr[i4] = fArr[i4] + uVar.a(f4);
            }
            if (iVar != null) {
                int i5 = i4 + 1;
                fArr[i5] = fArr[i5] + iVar.a(f4);
            } else if (uVar2 != null) {
                int i6 = i4 + 1;
                fArr[i6] = fArr[i6] + uVar2.a(f4);
            }
            i3++;
            i2 = i;
            f2 = 1.0f;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c(float[] fArr, int i) {
        float f = 1.0f / (i - 1);
        for (int i2 = 0; i2 < i; i2++) {
            this.i[0].a(a(i2 * f, (float[]) null), this.o);
            this.e.c(this.n, this.o, fArr, i2 * 8);
        }
    }

    public void c(int i) {
        this.B = i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public l a(int i, int i2, float f, float f2) {
        RectF rectF = new RectF();
        r rVar = this.e;
        rectF.left = rVar.s0;
        rectF.top = rVar.t0;
        rectF.right = rectF.left + rVar.u0;
        rectF.bottom = rectF.top + rVar.v0;
        RectF rectF2 = new RectF();
        r rVar2 = this.f;
        rectF2.left = rVar2.s0;
        rectF2.top = rVar2.t0;
        rectF2.right = rectF2.left + rVar2.u0;
        rectF2.bottom = rectF2.top + rVar2.v0;
        Iterator<e> it = this.w.iterator();
        while (it.hasNext()) {
            e next = it.next();
            if (next instanceof l) {
                l lVar = (l) next;
                if (lVar.a(i, i2, rectF, rectF2, f, f2)) {
                    return lVar;
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int b(float[] fArr, int[] iArr) {
        if (fArr == null) {
            return 0;
        }
        double[] a2 = this.i[0].a();
        if (iArr != null) {
            Iterator<r> it = this.u.iterator();
            int i = 0;
            while (it.hasNext()) {
                i++;
                iArr[i] = it.next().A0;
            }
        }
        int i2 = 0;
        for (double d2 : a2) {
            this.i[0].a(d2, this.o);
            this.e.b(this.n, this.o, fArr, i2);
            i2 += 2;
        }
        return i2 / 2;
    }

    private void b(r rVar) {
        rVar.a((int) this.f396a.getX(), (int) this.f396a.getY(), this.f396a.getWidth(), this.f396a.getHeight());
    }

    public void b(View view) {
        this.f396a = view;
        this.f397b = view.getId();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.LayoutParams) {
            this.f398c = ((ConstraintLayout.LayoutParams) layoutParams).a();
        }
    }

    int a(float[] fArr, int[] iArr) {
        if (fArr == null) {
            return 0;
        }
        double[] a2 = this.i[0].a();
        if (iArr != null) {
            Iterator<r> it = this.u.iterator();
            int i = 0;
            while (it.hasNext()) {
                i++;
                iArr[i] = it.next().A0;
            }
        }
        int i2 = 0;
        for (double d2 : a2) {
            this.i[0].a(d2, this.o);
            this.e.a(this.n, this.o, fArr, i2);
            i2 += 2;
        }
        return i2 / 2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(ConstraintWidget constraintWidget, androidx.constraintlayout.widget.c cVar) {
        r rVar = this.e;
        rVar.q0 = 0.0f;
        rVar.r0 = 0.0f;
        b(rVar);
        this.e.a(constraintWidget.Q(), constraintWidget.R(), constraintWidget.P(), constraintWidget.o());
        c.a e = cVar.e(this.f397b);
        this.e.a(e);
        this.k = e.f600c.f;
        this.g.a(constraintWidget, cVar, this.f397b);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int a(String str, float[] fArr, int i) {
        u uVar = this.y.get(str);
        if (uVar == null) {
            return -1;
        }
        for (int i2 = 0; i2 < fArr.length; i2++) {
            fArr[i2] = uVar.a(i2 / (fArr.length - 1));
        }
        return fArr.length;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(float f, float[] fArr, int i) {
        this.i[0].a(a(f, (float[]) null), this.o);
        this.e.c(this.n, this.o, fArr, i);
    }

    public void b(int i) {
        this.e.p0 = i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float a(int i, float f, float f2) {
        r rVar = this.f;
        float f3 = rVar.s0;
        r rVar2 = this.e;
        float f4 = rVar2.s0;
        float f5 = f3 - f4;
        float f6 = rVar.t0;
        float f7 = rVar2.t0;
        float f8 = f6 - f7;
        float f9 = f4 + (rVar2.u0 / 2.0f);
        float f10 = f7 + (rVar2.v0 / 2.0f);
        float hypot = (float) Math.hypot(f5, f8);
        if (hypot < 1.0E-7d) {
            return Float.NaN;
        }
        float f11 = f - f9;
        float f12 = f2 - f10;
        if (((float) Math.hypot(f11, f12)) == 0.0f) {
            return 0.0f;
        }
        float f13 = (f11 * f5) + (f12 * f8);
        if (i == 0) {
            return f13 / hypot;
        }
        if (i == 1) {
            return (float) Math.sqrt((hypot * hypot) - (f13 * f13));
        }
        if (i == 2) {
            return f11 / f5;
        }
        if (i == 3) {
            return f12 / f5;
        }
        if (i == 4) {
            return f11 / f8;
        }
        if (i != 5) {
            return 0.0f;
        }
        return f12 / f8;
    }

    private void a(r rVar) {
        int binarySearch = Collections.binarySearch(this.u, rVar);
        if (binarySearch == 0) {
            Log.e(Q, " KeyPath positon \"" + rVar.r0 + "\" outside of range");
        }
        this.u.add((-binarySearch) - 1, rVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(ArrayList<e> arrayList) {
        this.w.addAll(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(e eVar) {
        this.w.add(eVar);
    }

    public void a(int i, int i2, float f, long j) {
        ArrayList arrayList;
        v vVar;
        ConstraintAttribute constraintAttribute;
        u uVar;
        ConstraintAttribute constraintAttribute2;
        new HashSet();
        HashSet<String> hashSet = new HashSet<>();
        HashSet<String> hashSet2 = new HashSet<>();
        HashSet<String> hashSet3 = new HashSet<>();
        HashMap<String, Integer> hashMap = new HashMap<>();
        int i3 = this.B;
        if (i3 != e.f) {
            this.e.y0 = i3;
        }
        this.g.a(this.h, hashSet2);
        ArrayList<e> arrayList2 = this.w;
        if (arrayList2 != null) {
            Iterator<e> it = arrayList2.iterator();
            arrayList = null;
            while (it.hasNext()) {
                e next = it.next();
                if (next instanceof k) {
                    k kVar = (k) next;
                    a(new r(i, i2, kVar, this.e, this.f));
                    int i4 = kVar.y;
                    if (i4 != e.f) {
                        this.f399d = i4;
                    }
                } else if (next instanceof h) {
                    next.a(hashSet3);
                } else if (next instanceof m) {
                    next.a(hashSet);
                } else if (next instanceof n) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add((n) next);
                } else {
                    next.b(hashMap);
                    next.a(hashSet2);
                }
            }
        } else {
            arrayList = null;
        }
        if (arrayList != null) {
            this.A = (n[]) arrayList.toArray(new n[0]);
        }
        char c2 = 1;
        if (!hashSet2.isEmpty()) {
            this.y = new HashMap<>();
            Iterator<String> it2 = hashSet2.iterator();
            while (it2.hasNext()) {
                String next2 = it2.next();
                if (next2.startsWith("CUSTOM,")) {
                    SparseArray sparseArray = new SparseArray();
                    String str = next2.split(",")[c2];
                    Iterator<e> it3 = this.w.iterator();
                    while (it3.hasNext()) {
                        e next3 = it3.next();
                        HashMap<String, ConstraintAttribute> hashMap2 = next3.e;
                        if (!(hashMap2 == null || (constraintAttribute2 = hashMap2.get(str)) == null)) {
                            sparseArray.append(next3.f355a, constraintAttribute2);
                        }
                    }
                    uVar = u.a(next2, sparseArray);
                } else {
                    uVar = u.b(next2);
                }
                if (uVar != null) {
                    uVar.a(next2);
                    this.y.put(next2, uVar);
                }
                c2 = 1;
            }
            ArrayList<e> arrayList3 = this.w;
            if (arrayList3 != null) {
                Iterator<e> it4 = arrayList3.iterator();
                while (it4.hasNext()) {
                    e next4 = it4.next();
                    if (next4 instanceof f) {
                        next4.a(this.y);
                    }
                }
            }
            this.g.a(this.y, 0);
            this.h.a(this.y, 100);
            for (String str2 : this.y.keySet()) {
                this.y.get(str2).a(hashMap.containsKey(str2) ? hashMap.get(str2).intValue() : 0);
            }
        }
        if (!hashSet.isEmpty()) {
            if (this.x == null) {
                this.x = new HashMap<>();
            }
            Iterator<String> it5 = hashSet.iterator();
            while (it5.hasNext()) {
                String next5 = it5.next();
                if (!this.x.containsKey(next5)) {
                    if (next5.startsWith("CUSTOM,")) {
                        SparseArray sparseArray2 = new SparseArray();
                        String str3 = next5.split(",")[1];
                        Iterator<e> it6 = this.w.iterator();
                        while (it6.hasNext()) {
                            e next6 = it6.next();
                            HashMap<String, ConstraintAttribute> hashMap3 = next6.e;
                            if (!(hashMap3 == null || (constraintAttribute = hashMap3.get(str3)) == null)) {
                                sparseArray2.append(next6.f355a, constraintAttribute);
                            }
                        }
                        vVar = v.a(next5, sparseArray2);
                    } else {
                        vVar = v.a(next5, j);
                    }
                    if (vVar != null) {
                        vVar.a(next5);
                        this.x.put(next5, vVar);
                    }
                }
            }
            ArrayList<e> arrayList4 = this.w;
            if (arrayList4 != null) {
                Iterator<e> it7 = arrayList4.iterator();
                while (it7.hasNext()) {
                    e next7 = it7.next();
                    if (next7 instanceof m) {
                        ((m) next7).c(this.x);
                    }
                }
            }
            for (String str4 : this.x.keySet()) {
                this.x.get(str4).a(hashMap.containsKey(str4) ? hashMap.get(str4).intValue() : 0);
            }
        }
        r[] rVarArr = new r[this.u.size() + 2];
        rVarArr[0] = this.e;
        rVarArr[rVarArr.length - 1] = this.f;
        if (this.u.size() > 0 && this.f399d == -1) {
            this.f399d = 0;
        }
        Iterator<r> it8 = this.u.iterator();
        int i5 = 1;
        while (it8.hasNext()) {
            i5++;
            rVarArr[i5] = it8.next();
        }
        HashSet hashSet4 = new HashSet();
        for (String str5 : this.f.z0.keySet()) {
            if (this.e.z0.containsKey(str5)) {
                if (!hashSet2.contains("CUSTOM," + str5)) {
                    hashSet4.add(str5);
                }
            }
        }
        this.q = (String[]) hashSet4.toArray(new String[0]);
        this.r = new int[this.q.length];
        int i6 = 0;
        while (true) {
            String[] strArr = this.q;
            if (i6 >= strArr.length) {
                break;
            }
            String str6 = strArr[i6];
            this.r[i6] = 0;
            int i7 = 0;
            while (true) {
                if (i7 >= rVarArr.length) {
                    break;
                } else if (rVarArr[i7].z0.containsKey(str6)) {
                    int[] iArr = this.r;
                    iArr[i6] = iArr[i6] + rVarArr[i7].z0.get(str6).c();
                    break;
                } else {
                    i7++;
                }
            }
            i6++;
        }
        boolean z = rVarArr[0].y0 != e.f;
        boolean[] zArr = new boolean[18 + this.q.length];
        for (int i8 = 1; i8 < rVarArr.length; i8++) {
            rVarArr[i8].a(rVarArr[i8 - 1], zArr, this.q, z);
        }
        int i9 = 0;
        for (int i10 = 1; i10 < zArr.length; i10++) {
            if (zArr[i10]) {
                i9++;
            }
        }
        this.n = new int[i9];
        int[] iArr2 = this.n;
        this.o = new double[iArr2.length];
        this.p = new double[iArr2.length];
        int i11 = 0;
        for (int i12 = 1; i12 < zArr.length; i12++) {
            if (zArr[i12]) {
                i11++;
                this.n[i11] = i12;
            }
        }
        double[][] dArr = (double[][]) Array.newInstance(double.class, rVarArr.length, this.n.length);
        double[] dArr2 = new double[rVarArr.length];
        for (int i13 = 0; i13 < rVarArr.length; i13++) {
            rVarArr[i13].a(dArr[i13], this.n);
            dArr2[i13] = rVarArr[i13].q0;
        }
        int i14 = 0;
        while (true) {
            int[] iArr3 = this.n;
            if (i14 >= iArr3.length) {
                break;
            }
            if (iArr3[i14] < r.P0.length) {
                String str7 = r.P0[this.n[i14]] + " [";
                for (int i15 = 0; i15 < rVarArr.length; i15++) {
                    str7 = str7 + dArr[i15][i14];
                }
            }
            i14++;
        }
        this.i = new b[this.q.length + 1];
        int i16 = 0;
        while (true) {
            String[] strArr2 = this.q;
            if (i16 >= strArr2.length) {
                break;
            }
            String str8 = strArr2[i16];
            double[] dArr3 = null;
            int i17 = 0;
            double[][] dArr4 = null;
            for (int i18 = 0; i18 < rVarArr.length; i18++) {
                if (rVarArr[i18].b(str8)) {
                    if (dArr4 == null) {
                        dArr3 = new double[rVarArr.length];
                        dArr4 = (double[][]) Array.newInstance(double.class, rVarArr.length, rVarArr[i18].a(str8));
                    }
                    dArr3[i17] = rVarArr[i18].q0;
                    rVarArr[i18].a(str8, dArr4[i17], 0);
                    i17++;
                }
            }
            i16++;
            this.i[i16] = b.a(this.f399d, Arrays.copyOf(dArr3, i17), (double[][]) Arrays.copyOf(dArr4, i17));
        }
        this.i[0] = b.a(this.f399d, dArr2, dArr);
        if (rVarArr[0].y0 != e.f) {
            int length = rVarArr.length;
            int[] iArr4 = new int[length];
            double[] dArr5 = new double[length];
            double[][] dArr6 = (double[][]) Array.newInstance(double.class, length, 2);
            for (int i19 = 0; i19 < length; i19++) {
                iArr4[i19] = rVarArr[i19].y0;
                dArr5[i19] = rVarArr[i19].q0;
                dArr6[i19][0] = rVarArr[i19].s0;
                dArr6[i19][1] = rVarArr[i19].t0;
            }
            this.j = b.a(iArr4, dArr5, dArr6);
        }
        float f2 = Float.NaN;
        this.z = new HashMap<>();
        if (this.w != null) {
            Iterator<String> it9 = hashSet3.iterator();
            while (it9.hasNext()) {
                String next8 = it9.next();
                i b2 = i.b(next8);
                if (b2 != null) {
                    if (b2.b() && Float.isNaN(f2)) {
                        f2 = g();
                    }
                    b2.a(next8);
                    this.z.put(next8, b2);
                }
            }
            Iterator<e> it10 = this.w.iterator();
            while (it10.hasNext()) {
                e next9 = it10.next();
                if (next9 instanceof h) {
                    ((h) next9).c(this.z);
                }
            }
            for (i iVar : this.z.values()) {
                iVar.c(f2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(View view) {
        r rVar = this.e;
        rVar.q0 = 0.0f;
        rVar.r0 = 0.0f;
        rVar.a(view.getX(), view.getY(), view.getWidth(), view.getHeight());
        this.g.b(view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(ConstraintWidget constraintWidget, androidx.constraintlayout.widget.c cVar) {
        r rVar = this.f;
        rVar.q0 = 1.0f;
        rVar.r0 = 1.0f;
        b(rVar);
        this.f.a(constraintWidget.Q(), constraintWidget.R(), constraintWidget.P(), constraintWidget.o());
        this.f.a(cVar.e(this.f397b));
        this.h.a(constraintWidget, cVar, this.f397b);
    }

    private float a(float f, float[] fArr) {
        float f2 = 0.0f;
        float f3 = 1.0f;
        if (fArr != null) {
            fArr[0] = 1.0f;
        } else if (this.m != 1.0d) {
            if (f < this.l) {
                f = 0.0f;
            }
            float f4 = this.l;
            if (f > f4 && f < 1.0d) {
                f = (f - f4) * this.m;
            }
        }
        b.c.a.a.c cVar = this.e.o0;
        float f5 = Float.NaN;
        Iterator<r> it = this.u.iterator();
        while (it.hasNext()) {
            r next = it.next();
            b.c.a.a.c cVar2 = next.o0;
            if (cVar2 != null) {
                float f6 = next.q0;
                if (f6 < f) {
                    cVar = cVar2;
                    f2 = f6;
                } else if (Float.isNaN(f5)) {
                    f5 = next.q0;
                }
            }
        }
        if (cVar != null) {
            if (!Float.isNaN(f5)) {
                f3 = f5;
            }
            float f7 = f3 - f2;
            double d2 = (f - f2) / f7;
            f = (((float) cVar.a(d2)) * f7) + f2;
            if (fArr != null) {
                fArr[0] = (float) cVar.b(d2);
            }
        }
        return f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean a(View view, float f, long j, g gVar) {
        boolean z;
        v.d dVar;
        float a2 = a(f, (float[]) null);
        HashMap<String, u> hashMap = this.y;
        if (hashMap != null) {
            for (u uVar : hashMap.values()) {
                uVar.a(view, a2);
            }
        }
        HashMap<String, v> hashMap2 = this.x;
        if (hashMap2 != null) {
            dVar = null;
            boolean z2 = false;
            for (v vVar : hashMap2.values()) {
                if (vVar instanceof v.d) {
                    dVar = (v.d) vVar;
                } else {
                    z2 |= vVar.a(view, a2, j, gVar);
                }
            }
            z = z2;
        } else {
            dVar = null;
            z = false;
        }
        b[] bVarArr = this.i;
        if (bVarArr != null) {
            double d2 = a2;
            bVarArr[0].a(d2, this.o);
            this.i[0].b(d2, this.p);
            b bVar = this.j;
            if (bVar != null) {
                double[] dArr = this.o;
                if (dArr.length > 0) {
                    bVar.a(d2, dArr);
                    this.j.b(d2, this.p);
                }
            }
            this.e.a(view, this.n, this.o, this.p, (double[]) null);
            HashMap<String, u> hashMap3 = this.y;
            if (hashMap3 != null) {
                for (u uVar2 : hashMap3.values()) {
                    if (uVar2 instanceof u.d) {
                        double[] dArr2 = this.p;
                        d2 = d2;
                        ((u.d) uVar2).a(view, a2, dArr2[0], dArr2[1]);
                    } else {
                        d2 = d2;
                    }
                }
            }
            if (dVar != null) {
                double[] dArr3 = this.p;
                z = dVar.a(view, gVar, a2, j, dArr3[0], dArr3[1]) | z;
            }
            int i = 1;
            while (true) {
                b[] bVarArr2 = this.i;
                if (i >= bVarArr2.length) {
                    break;
                }
                bVarArr2[i].a(d2, this.t);
                this.e.z0.get(this.q[i - 1]).a(view, this.t);
                i++;
            }
            o oVar = this.g;
            if (oVar.p0 == 0) {
                if (a2 <= 0.0f) {
                    view.setVisibility(oVar.q0);
                } else if (a2 >= 1.0f) {
                    view.setVisibility(this.h.q0);
                } else if (this.h.q0 != oVar.q0) {
                    view.setVisibility(0);
                }
            }
            if (this.A != null) {
                int i2 = 0;
                while (true) {
                    n[] nVarArr = this.A;
                    if (i2 >= nVarArr.length) {
                        break;
                    }
                    nVarArr[i2].a(a2, view);
                    i2++;
                }
            }
        } else {
            r rVar = this.e;
            float f2 = rVar.s0;
            r rVar2 = this.f;
            float f3 = f2 + ((rVar2.s0 - f2) * a2);
            float f4 = rVar.t0;
            float f5 = f4 + ((rVar2.t0 - f4) * a2);
            float f6 = rVar.u0;
            float f7 = rVar2.u0;
            float f8 = rVar.v0;
            float f9 = rVar2.v0;
            float f10 = f3 + 0.5f;
            int i3 = (int) f10;
            float f11 = f5 + 0.5f;
            int i4 = (int) f11;
            int i5 = (int) (f10 + ((f7 - f6) * a2) + f6);
            int i6 = (int) (f11 + ((f9 - f8) * a2) + f8);
            int i7 = i5 - i3;
            int i8 = i6 - i4;
            if (!(f7 == f6 && f9 == f8)) {
                view.measure(View.MeasureSpec.makeMeasureSpec(i7, 1073741824), View.MeasureSpec.makeMeasureSpec(i8, 1073741824));
            }
            view.layout(i3, i4, i5, i6);
        }
        HashMap<String, i> hashMap4 = this.z;
        if (hashMap4 != null) {
            for (i iVar : hashMap4.values()) {
                if (iVar instanceof i.h) {
                    double[] dArr4 = this.p;
                    ((i.h) iVar).a(view, a2, dArr4[0], dArr4[1]);
                } else {
                    iVar.a(view, a2);
                }
            }
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(float f, float f2, float f3, float[] fArr) {
        double[] dArr;
        float a2 = a(f, this.v);
        b[] bVarArr = this.i;
        int i = 0;
        if (bVarArr != null) {
            double d2 = a2;
            bVarArr[0].b(d2, this.p);
            this.i[0].a(d2, this.o);
            float f4 = this.v[0];
            while (true) {
                dArr = this.p;
                if (i >= dArr.length) {
                    break;
                }
                dArr[i] = dArr[i] * f4;
                i++;
            }
            b bVar = this.j;
            if (bVar != null) {
                double[] dArr2 = this.o;
                if (dArr2.length > 0) {
                    bVar.a(d2, dArr2);
                    this.j.b(d2, this.p);
                    this.e.a(f2, f3, fArr, this.n, this.p, this.o);
                    return;
                }
                return;
            }
            this.e.a(f2, f3, fArr, this.n, dArr, this.o);
            return;
        }
        r rVar = this.f;
        float f5 = rVar.s0;
        r rVar2 = this.e;
        float f6 = f5 - rVar2.s0;
        float f7 = rVar.t0 - rVar2.t0;
        float f8 = (rVar.u0 - rVar2.u0) + f6;
        float f9 = (rVar.v0 - rVar2.v0) + f7;
        fArr[0] = (f6 * (1.0f - f2)) + (f8 * f2);
        fArr[1] = (f7 * (1.0f - f3)) + (f9 * f3);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(float f, int i, int i2, float f2, float f3, float[] fArr) {
        float a2 = a(f, this.v);
        HashMap<String, u> hashMap = this.y;
        i iVar = null;
        u uVar = hashMap == null ? null : hashMap.get("translationX");
        HashMap<String, u> hashMap2 = this.y;
        u uVar2 = hashMap2 == null ? null : hashMap2.get("translationY");
        HashMap<String, u> hashMap3 = this.y;
        u uVar3 = hashMap3 == null ? null : hashMap3.get("rotation");
        HashMap<String, u> hashMap4 = this.y;
        u uVar4 = hashMap4 == null ? null : hashMap4.get("scaleX");
        HashMap<String, u> hashMap5 = this.y;
        u uVar5 = hashMap5 == null ? null : hashMap5.get("scaleY");
        HashMap<String, i> hashMap6 = this.z;
        i iVar2 = hashMap6 == null ? null : hashMap6.get("translationX");
        HashMap<String, i> hashMap7 = this.z;
        i iVar3 = hashMap7 == null ? null : hashMap7.get("translationY");
        HashMap<String, i> hashMap8 = this.z;
        i iVar4 = hashMap8 == null ? null : hashMap8.get("rotation");
        HashMap<String, i> hashMap9 = this.z;
        i iVar5 = hashMap9 == null ? null : hashMap9.get("scaleX");
        HashMap<String, i> hashMap10 = this.z;
        if (hashMap10 != null) {
            iVar = hashMap10.get("scaleY");
        }
        b.c.a.a.i iVar6 = new b.c.a.a.i();
        iVar6.a();
        iVar6.a(uVar3, a2);
        iVar6.b(uVar, uVar2, a2);
        iVar6.a(uVar4, uVar5, a2);
        iVar6.a(iVar4, a2);
        iVar6.b(iVar2, iVar3, a2);
        iVar6.a(iVar5, iVar, a2);
        b bVar = this.j;
        if (bVar != null) {
            double[] dArr = this.o;
            if (dArr.length > 0) {
                double d2 = a2;
                bVar.a(d2, dArr);
                this.j.b(d2, this.p);
                this.e.a(f2, f3, fArr, this.n, this.p, this.o);
            }
            iVar6.a(f2, f3, i, i2, fArr);
            return;
        }
        int i3 = 0;
        if (this.i != null) {
            double a3 = a(a2, this.v);
            this.i[0].b(a3, this.p);
            this.i[0].a(a3, this.o);
            float f4 = this.v[0];
            while (true) {
                double[] dArr2 = this.p;
                if (i3 < dArr2.length) {
                    dArr2[i3] = dArr2[i3] * f4;
                    i3++;
                } else {
                    this.e.a(f2, f3, fArr, this.n, dArr2, this.o);
                    iVar6.a(f2, f3, i, i2, fArr);
                    return;
                }
            }
        } else {
            r rVar = this.f;
            float f5 = rVar.s0;
            r rVar2 = this.e;
            float f6 = f5 - rVar2.s0;
            float f7 = rVar.t0 - rVar2.t0;
            float f8 = (rVar.v0 - rVar2.v0) + f7;
            fArr[0] = (f6 * (1.0f - f2)) + (((rVar.u0 - rVar2.u0) + f6) * f2);
            fArr[1] = (f7 * (1.0f - f3)) + (f8 * f3);
            iVar6.a();
            iVar6.a(uVar3, a2);
            iVar6.b(uVar, uVar2, a2);
            iVar6.a(uVar4, uVar5, a2);
            iVar6.a(iVar4, a2);
            iVar6.b(iVar2, iVar3, a2);
            iVar6.a(iVar5, iVar, a2);
            iVar6.a(f2, f3, i, i2, fArr);
        }
    }

    public int a() {
        int i = this.e.p0;
        Iterator<r> it = this.u.iterator();
        while (it.hasNext()) {
            i = Math.max(i, it.next().p0);
        }
        return Math.max(i, this.f.p0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(View view, l lVar, float f, float f2, String[] strArr, float[] fArr) {
        RectF rectF = new RectF();
        r rVar = this.e;
        rectF.left = rVar.s0;
        rectF.top = rVar.t0;
        rectF.right = rectF.left + rVar.u0;
        rectF.bottom = rectF.top + rVar.v0;
        RectF rectF2 = new RectF();
        r rVar2 = this.f;
        rectF2.left = rVar2.s0;
        rectF2.top = rVar2.t0;
        rectF2.right = rectF2.left + rVar2.u0;
        rectF2.bottom = rectF2.top + rVar2.v0;
        lVar.a(view, rectF, rectF2, f, f2, strArr, fArr);
    }

    public int a(int[] iArr, float[] fArr) {
        Iterator<e> it = this.w.iterator();
        int i = 0;
        int i2 = 0;
        while (it.hasNext()) {
            e next = it.next();
            i++;
            int i3 = next.f355a;
            iArr[i] = (next.f358d * 1000) + i3;
            this.i[0].a(i3 / 100.0f, this.o);
            this.e.b(this.n, this.o, fArr, i2);
            i2 += 2;
        }
        return i;
    }

    public int a(int i, int[] iArr) {
        float[] fArr = new float[2];
        Iterator<e> it = this.w.iterator();
        int i2 = 0;
        int i3 = 0;
        while (it.hasNext()) {
            e next = it.next();
            if (next.f358d == i || i != -1) {
                iArr[i3] = 0;
                int i4 = i3 + 1;
                iArr[i4] = next.f358d;
                int i5 = i4 + 1;
                int i6 = next.f355a;
                iArr[i5] = i6;
                this.i[0].a(i6 / 100.0f, this.o);
                this.e.b(this.n, this.o, fArr, 0);
                int i7 = i5 + 1;
                iArr[i7] = Float.floatToIntBits(fArr[0]);
                int i8 = i7 + 1;
                iArr[i8] = Float.floatToIntBits(fArr[1]);
                if (next instanceof k) {
                    k kVar = (k) next;
                    int i9 = i8 + 1;
                    iArr[i9] = kVar.J;
                    int i10 = i9 + 1;
                    iArr[i10] = Float.floatToIntBits(kVar.F);
                    i8 = i10 + 1;
                    iArr[i8] = Float.floatToIntBits(kVar.G);
                }
                int i11 = i8 + 1;
                iArr[i3] = i11 - i3;
                i2++;
                i3 = i11;
            }
        }
        return i2;
    }
}
