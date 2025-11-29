package tencent.p705w;

import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import tencent.p020a0.ConstraintAttribute;
import tencent.p583s1.outline;
import tencent.p674v.ArcCurveFit;
import tencent.p674v.CurveFit;
import tencent.p674v.Easing;
import tencent.p705w.KeyCycleOscillator;
import tencent.p705w.SplineSet;
import tencent.p705w.TimeCycleSplineSet;

/* renamed from: tencent.w.m */
/* loaded from: classes.dex */
public class MotionController {

    /* renamed from: a */
    public View f22966a;

    /* renamed from: b */
    public int f22967b;

    /* renamed from: h */
    public CurveFit[] f22973h;

    /* renamed from: i */
    public CurveFit f22974i;

    /* renamed from: m */
    public int[] f22978m;

    /* renamed from: n */
    public double[] f22979n;

    /* renamed from: o */
    public double[] f22980o;

    /* renamed from: p */
    public String[] f22981p;

    /* renamed from: q */
    public int[] f22982q;

    /* renamed from: w */
    public HashMap<String, TimeCycleSplineSet> f22988w;

    /* renamed from: x */
    public HashMap<String, SplineSet> f22989x;

    /* renamed from: y */
    public HashMap<String, KeyCycleOscillator> f22990y;

    /* renamed from: z */
    public KeyTrigger[] f22991z;

    /* renamed from: c */
    public int f22968c = -1;

    /* renamed from: d */
    public MotionPaths f22969d = new MotionPaths();

    /* renamed from: e */
    public MotionPaths f22970e = new MotionPaths();

    /* renamed from: f */
    public MotionConstrainedPoint f22971f = new MotionConstrainedPoint();

    /* renamed from: g */
    public MotionConstrainedPoint f22972g = new MotionConstrainedPoint();

    /* renamed from: j */
    public float f22975j = Float.NaN;

    /* renamed from: k */
    public float f22976k = 0.0f;

    /* renamed from: l */
    public float f22977l = 1.0f;

    /* renamed from: r */
    public int f22983r = 4;

    /* renamed from: s */
    public float[] f22984s = new float[4];

    /* renamed from: t */
    public ArrayList<MotionPaths> f22985t = new ArrayList<>();

    /* renamed from: u */
    public float[] f22986u = new float[1];

    /* renamed from: v */
    public ArrayList<AbstractC5979b> f22987v = new ArrayList<>();

    /* renamed from: A */
    public int f22965A = -1;

    public MotionController(View view) {
        this.f22966a = view;
        this.f22967b = view.getId();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.C0102a) {
            String str = ((ConstraintLayout.C0102a) layoutParams).f723U;
        }
    }

    /* renamed from: a */
    public final float m2018a(float f, float[] fArr) {
        float f2 = 0.0f;
        float f3 = 1.0f;
        if (fArr != null) {
            fArr[0] = 1.0f;
        } else {
            float f4 = this.f22977l;
            if (f4 != 1.0d) {
                float f5 = this.f22976k;
                if (f < f5) {
                    f = 0.0f;
                }
                if (f > f5 && f < 1.0d) {
                    f = (f - f5) * f4;
                }
            }
        }
        Easing cVar = this.f22969d.f22993a;
        float f6 = Float.NaN;
        Iterator<MotionPaths> it = this.f22985t.iterator();
        while (it.hasNext()) {
            MotionPaths next = it.next();
            Easing cVar2 = next.f22993a;
            if (cVar2 != null) {
                float f7 = next.f22995c;
                if (f7 < f) {
                    cVar = cVar2;
                    f2 = f7;
                } else if (Float.isNaN(f6)) {
                    f6 = next.f22995c;
                }
            }
        }
        if (cVar != null) {
            if (!Float.isNaN(f6)) {
                f3 = f6;
            }
            float f8 = f3 - f2;
            double d = (f - f2) / f8;
            f = (((float) cVar.mo2975a(d)) * f8) + f2;
            if (fArr != null) {
                fArr[0] = (float) cVar.mo2974b(d);
            }
        }
        return f;
    }

    /* renamed from: b */
    public void m2017b(float f, float f2, float f3, float[] fArr) {
        double[] dArr;
        float a = m2018a(f, this.f22986u);
        CurveFit[] bVarArr = this.f22973h;
        int i = 0;
        if (bVarArr != null) {
            double d = a;
            bVarArr[0].mo2967f(d, this.f22980o);
            this.f22973h[0].mo2970c(d, this.f22979n);
            float f4 = this.f22986u[0];
            while (true) {
                dArr = this.f22980o;
                if (i >= dArr.length) {
                    break;
                }
                dArr[i] = dArr[i] * f4;
                i++;
            }
            CurveFit bVar = this.f22974i;
            if (bVar != null) {
                double[] dArr2 = this.f22979n;
                if (dArr2.length > 0) {
                    bVar.mo2970c(d, dArr2);
                    this.f22974i.mo2967f(d, this.f22980o);
                    this.f22969d.m2008h(f2, f3, fArr, this.f22978m, this.f22980o, this.f22979n);
                    return;
                }
                return;
            }
            this.f22969d.m2008h(f2, f3, fArr, this.f22978m, dArr, this.f22979n);
            return;
        }
        MotionPaths oVar = this.f22970e;
        float f5 = oVar.f22997e;
        MotionPaths oVar2 = this.f22969d;
        float f6 = f5 - oVar2.f22997e;
        float f7 = oVar.f22998f - oVar2.f22998f;
        fArr[0] = (((oVar.f22999g - oVar2.f22999g) + f6) * f2) + ((1.0f - f2) * f6);
        fArr[1] = (((oVar.f23000h - oVar2.f23000h) + f7) * f3) + ((1.0f - f3) * f7);
    }

    /* JADX WARN: Removed duplicated region for block: B:147:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0373  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x037a  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0394  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0429  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x049c  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0431 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:244:0x04a4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:274:0x050d A[ADDED_TO_REGION, SYNTHETIC] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m2016c(android.view.View r25, float r26, long r27, tencent.p705w.KeyCache r29) {
        /*
            Method dump skipped, instructions count: 1446
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p705w.MotionController.m2016c(android.view.View, float, long, tencent.w.d):boolean");
    }

    /* renamed from: d */
    public final void m2015d(MotionPaths oVar) {
        oVar.m2009g((int) this.f22966a.getX(), (int) this.f22966a.getY(), this.f22966a.getWidth(), this.f22966a.getHeight());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: e */
    public void m2014e(int i, int i2, long j) {
        String str;
        String str2;
        String str3;
        String str4;
        ArrayList arrayList;
        HashSet<String> hashSet;
        HashSet<String> hashSet2;
        Object obj;
        Object obj2;
        Object obj3;
        String str5;
        String str6;
        String str7;
        String str8;
        Object obj4;
        Object obj5;
        MotionController mVar;
        Object obj6;
        float f;
        Iterator<String> it;
        Iterator<AbstractC5979b> it2;
        HashMap<String, KeyCycleOscillator> hashMap;
        char c;
        Object obj7;
        Object obj8;
        Object obj9;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        float f2;
        char c2;
        char c3;
        ConstraintAttribute aVar;
        Iterator<String> it3;
        Object obj10;
        Object obj11;
        Object obj12;
        String str14;
        String str15;
        String str16;
        String str17;
        String str18;
        String str19;
        String str20;
        KeyCycleOscillator.C5984c cVar;
        String str21;
        String str22;
        String str23;
        String str24;
        Object obj13;
        String str25;
        String str26;
        float f3;
        char c4;
        KeyCycleOscillator iVar;
        char c5;
        char c6;
        char c7;
        char c8;
        String str27;
        String str28;
        double[][] dArr;
        float[] fArr;
        int[] iArr;
        Object obj14;
        HashSet<String> hashSet3;
        char c9;
        Object obj15;
        Object obj16;
        Object obj17;
        Object obj18;
        Object obj19;
        char c10;
        HashMap<String, Integer> hashMap2;
        Iterator<String> it4;
        Object obj20;
        TimeCycleSplineSet.C6020b bVar;
        Object obj21;
        Object obj22;
        char c11;
        char c12;
        ConstraintAttribute aVar2;
        Iterator<String> it5;
        HashSet<String> hashSet4;
        HashSet<String> hashSet5;
        Object obj23;
        Object obj24;
        String str29;
        String str30;
        String str31;
        String str32;
        Object obj25;
        SplineSet.C6005b bVar2;
        char c13;
        Object obj26;
        SplineSet qVar;
        char c14;
        ConstraintAttribute aVar3;
        String str33;
        String str34;
        String str35;
        int binarySearch;
        MotionController mVar2 = this;
        new HashSet();
        HashSet<String> hashSet6 = new HashSet<>();
        HashSet<String> hashSet7 = new HashSet<>();
        HashSet<String> hashSet8 = new HashSet<>();
        HashMap<String, Integer> hashMap3 = new HashMap<>();
        int i3 = mVar2.f22965A;
        if (i3 != -1) {
            mVar2.f22969d.f23002j = i3;
        }
        MotionConstrainedPoint lVar = mVar2.f22971f;
        MotionConstrainedPoint lVar2 = mVar2.f22972g;
        if (lVar.m2020b(lVar.f22948a, lVar2.f22948a)) {
            hashSet7.add("alpha");
        }
        if (lVar.m2020b(lVar.f22951d, lVar2.f22951d)) {
            hashSet7.add("elevation");
        }
        int i4 = lVar.f22950c;
        int i5 = lVar2.f22950c;
        if (i4 != i5 && lVar.f22949b == 0 && (i4 == 0 || i5 == 0)) {
            hashSet7.add("alpha");
        }
        String str36 = "rotation";
        if (lVar.m2020b(lVar.f22952e, lVar2.f22952e)) {
            hashSet7.add(str36);
        }
        String str37 = "transitionPathRotate";
        if (!Float.isNaN(lVar.f22962o) || !Float.isNaN(lVar2.f22962o)) {
            hashSet7.add(str37);
        }
        String str38 = "progress";
        if (!Float.isNaN(lVar.f22963p) || !Float.isNaN(lVar2.f22963p)) {
            hashSet7.add(str38);
        }
        if (lVar.m2020b(lVar.f22953f, lVar2.f22953f)) {
            hashSet7.add("rotationX");
        }
        if (lVar.m2020b(lVar.f22954g, lVar2.f22954g)) {
            hashSet7.add("rotationY");
        }
        if (lVar.m2020b(lVar.f22957j, lVar2.f22957j)) {
            hashSet7.add("transformPivotX");
        }
        if (lVar.m2020b(lVar.f22958k, lVar2.f22958k)) {
            hashSet7.add("transformPivotY");
        }
        String str39 = "scaleX";
        if (lVar.m2020b(lVar.f22955h, lVar2.f22955h)) {
            hashSet7.add(str39);
        }
        Object obj27 = "rotationX";
        String str40 = "scaleY";
        if (lVar.m2020b(lVar.f22956i, lVar2.f22956i)) {
            hashSet7.add(str40);
        }
        Object obj28 = "rotationY";
        if (lVar.m2020b(lVar.f22959l, lVar2.f22959l)) {
            hashSet7.add("translationX");
        }
        Object obj29 = "translationX";
        String str41 = "translationY";
        if (lVar.m2020b(lVar.f22960m, lVar2.f22960m)) {
            hashSet7.add(str41);
        }
        boolean b = lVar.m2020b(lVar.f22961n, lVar2.f22961n);
        String str42 = "translationZ";
        if (b) {
            hashSet7.add(str42);
        }
        ArrayList<AbstractC5979b> arrayList2 = mVar2.f22987v;
        if (arrayList2 != null) {
            Iterator<AbstractC5979b> it6 = arrayList2.iterator();
            arrayList = null;
            while (it6.hasNext()) {
                AbstractC5979b next = it6.next();
                it6 = it6;
                AbstractC5979b bVar3 = next;
                str41 = str41;
                if (bVar3 instanceof KeyPosition) {
                    KeyPosition hVar = (KeyPosition) bVar3;
                    str34 = str42;
                    str33 = str38;
                    MotionPaths oVar = new MotionPaths(i, i2, hVar, mVar2.f22969d, mVar2.f22970e);
                    if (Collections.binarySearch(mVar2.f22985t, oVar) == 0) {
                        StringBuilder T = outline.m3646T(" KeyPath positon \"");
                        str35 = str39;
                        T.append(oVar.f22996d);
                        T.append("\" outside of range");
                        Log.e("MotionController", T.toString());
                    } else {
                        str35 = str39;
                    }
                    mVar2.f22985t.add((-binarySearch) - 1, oVar);
                    int i6 = hVar.f22910e;
                    if (i6 != -1) {
                        mVar2.f22968c = i6;
                    }
                } else {
                    str34 = str42;
                    str33 = str38;
                    str35 = str39;
                    if (bVar3 instanceof KeyCycle) {
                        bVar3.mo2024b(hashSet8);
                    } else if (bVar3 instanceof KeyTimeCycle) {
                        bVar3.mo2024b(hashSet6);
                    } else if (bVar3 instanceof KeyTrigger) {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add((KeyTrigger) bVar3);
                    } else {
                        bVar3.mo2026d(hashMap3);
                        bVar3.mo2024b(hashSet7);
                    }
                }
                str39 = str35;
                str42 = str34;
                str38 = str33;
            }
            str2 = str42;
            str = str38;
            str4 = str41;
            str3 = str39;
        } else {
            str2 = str42;
            str = str38;
            str4 = str41;
            str3 = str39;
            arrayList = null;
        }
        if (arrayList != null) {
            mVar2.f22991z = (KeyTrigger[]) arrayList.toArray(new KeyTrigger[0]);
        }
        char c15 = 1;
        if (!hashSet7.isEmpty()) {
            mVar2.f22989x = new HashMap<>();
            Iterator<String> it7 = hashSet7.iterator();
            while (it7.hasNext()) {
                String next2 = it7.next();
                if (next2.startsWith("CUSTOM,")) {
                    SparseArray sparseArray = new SparseArray();
                    String str43 = next2.split(",")[c15];
                    Iterator<AbstractC5979b> it8 = mVar2.f22987v.iterator();
                    while (it8.hasNext()) {
                        AbstractC5979b next3 = it8.next();
                        it7 = it7;
                        HashMap<String, ConstraintAttribute> hashMap4 = next3.f22843d;
                        if (!(hashMap4 == null || (aVar3 = hashMap4.get(str43)) == null)) {
                            sparseArray.append(next3.f22840a, aVar3);
                        }
                    }
                    it5 = it7;
                    SplineSet.C6005b bVar4 = new SplineSet.C6005b(next2, sparseArray);
                    obj24 = obj29;
                    str29 = str4;
                    str30 = str2;
                    str31 = str;
                    hashSet5 = hashSet7;
                    hashSet4 = hashSet8;
                    bVar2 = bVar4;
                    obj25 = obj28;
                    str32 = str3;
                    obj23 = obj27;
                } else {
                    it5 = it7;
                    switch (next2.hashCode()) {
                        case -1249320806:
                            obj24 = obj29;
                            str29 = str4;
                            str32 = str3;
                            str30 = str2;
                            str31 = str;
                            hashSet5 = hashSet7;
                            hashSet4 = hashSet8;
                            obj26 = obj27;
                            obj25 = obj28;
                            if (next2.equals(obj26)) {
                                c13 = 0;
                                break;
                            }
                            c13 = 65535;
                            break;
                        case -1249320805:
                            obj24 = obj29;
                            str29 = str4;
                            str32 = str3;
                            str30 = str2;
                            str31 = str;
                            hashSet4 = hashSet8;
                            obj25 = obj28;
                            if (next2.equals(obj25)) {
                                c13 = 1;
                                hashSet5 = hashSet7;
                                obj26 = obj27;
                                break;
                            }
                            hashSet5 = hashSet7;
                            obj26 = obj27;
                            c13 = 65535;
                            break;
                        case -1225497657:
                            obj24 = obj29;
                            str29 = str4;
                            str32 = str3;
                            str30 = str2;
                            str31 = str;
                            if (next2.equals(obj24)) {
                                c13 = 2;
                                hashSet4 = hashSet8;
                                obj25 = obj28;
                                hashSet5 = hashSet7;
                                obj26 = obj27;
                                break;
                            }
                            hashSet5 = hashSet7;
                            hashSet4 = hashSet8;
                            obj26 = obj27;
                            obj25 = obj28;
                            c13 = 65535;
                            break;
                        case -1225497656:
                            str29 = str4;
                            str32 = str3;
                            str30 = str2;
                            str31 = str;
                            hashSet4 = hashSet8;
                            obj25 = obj28;
                            if (!next2.equals(str29)) {
                                obj24 = obj29;
                                hashSet5 = hashSet7;
                                obj26 = obj27;
                                c13 = 65535;
                                break;
                            } else {
                                obj24 = obj29;
                                hashSet5 = hashSet7;
                                obj26 = obj27;
                                c13 = 3;
                                break;
                            }
                        case -1225497655:
                            str32 = str3;
                            str30 = str2;
                            str31 = str;
                            obj24 = obj29;
                            if (!next2.equals(str30)) {
                                str29 = str4;
                                hashSet5 = hashSet7;
                                hashSet4 = hashSet8;
                                obj26 = obj27;
                                obj25 = obj28;
                                c13 = 65535;
                                break;
                            } else {
                                str29 = str4;
                                hashSet5 = hashSet7;
                                hashSet4 = hashSet8;
                                obj26 = obj27;
                                obj25 = obj28;
                                c13 = 4;
                                break;
                            }
                        case -1001078227:
                            str32 = str3;
                            str31 = str;
                            if (!next2.equals(str31)) {
                                obj24 = obj29;
                                str29 = str4;
                                str30 = str2;
                                hashSet5 = hashSet7;
                                hashSet4 = hashSet8;
                                obj26 = obj27;
                                obj25 = obj28;
                                c13 = 65535;
                                break;
                            } else {
                                c13 = 5;
                                obj24 = obj29;
                                str29 = str4;
                                hashSet5 = hashSet7;
                                hashSet4 = hashSet8;
                                obj26 = obj27;
                                obj25 = obj28;
                                str30 = str2;
                                break;
                            }
                        case -908189618:
                            str32 = str3;
                            if (!next2.equals(str32)) {
                                obj24 = obj29;
                                str29 = str4;
                                str30 = str2;
                                str31 = str;
                                hashSet5 = hashSet7;
                                hashSet4 = hashSet8;
                                obj26 = obj27;
                                obj25 = obj28;
                                c13 = 65535;
                                break;
                            } else {
                                c13 = 6;
                                obj24 = obj29;
                                str29 = str4;
                                str30 = str2;
                                hashSet5 = hashSet7;
                                hashSet4 = hashSet8;
                                obj26 = obj27;
                                obj25 = obj28;
                                str31 = str;
                                break;
                            }
                        case -908189617:
                            if (next2.equals(str40)) {
                                c14 = 7;
                                obj24 = obj29;
                                str29 = str4;
                                str30 = str2;
                                str31 = str;
                                hashSet5 = hashSet7;
                                hashSet4 = hashSet8;
                                obj26 = obj27;
                                obj25 = obj28;
                                c13 = c14;
                                str32 = str3;
                                break;
                            }
                            obj24 = obj29;
                            str29 = str4;
                            str32 = str3;
                            str30 = str2;
                            str31 = str;
                            hashSet5 = hashSet7;
                            hashSet4 = hashSet8;
                            obj26 = obj27;
                            obj25 = obj28;
                            c13 = 65535;
                            break;
                        case -797520672:
                            if (next2.equals("waveVariesBy")) {
                                c14 = '\b';
                                obj24 = obj29;
                                str29 = str4;
                                str30 = str2;
                                str31 = str;
                                hashSet5 = hashSet7;
                                hashSet4 = hashSet8;
                                obj26 = obj27;
                                obj25 = obj28;
                                c13 = c14;
                                str32 = str3;
                                break;
                            }
                            obj24 = obj29;
                            str29 = str4;
                            str32 = str3;
                            str30 = str2;
                            str31 = str;
                            hashSet5 = hashSet7;
                            hashSet4 = hashSet8;
                            obj26 = obj27;
                            obj25 = obj28;
                            c13 = 65535;
                            break;
                        case -760884510:
                            if (next2.equals("transformPivotX")) {
                                c14 = '\t';
                                obj24 = obj29;
                                str29 = str4;
                                str30 = str2;
                                str31 = str;
                                hashSet5 = hashSet7;
                                hashSet4 = hashSet8;
                                obj26 = obj27;
                                obj25 = obj28;
                                c13 = c14;
                                str32 = str3;
                                break;
                            }
                            obj24 = obj29;
                            str29 = str4;
                            str32 = str3;
                            str30 = str2;
                            str31 = str;
                            hashSet5 = hashSet7;
                            hashSet4 = hashSet8;
                            obj26 = obj27;
                            obj25 = obj28;
                            c13 = 65535;
                            break;
                        case -760884509:
                            if (next2.equals("transformPivotY")) {
                                c14 = '\n';
                                obj24 = obj29;
                                str29 = str4;
                                str30 = str2;
                                str31 = str;
                                hashSet5 = hashSet7;
                                hashSet4 = hashSet8;
                                obj26 = obj27;
                                obj25 = obj28;
                                c13 = c14;
                                str32 = str3;
                                break;
                            }
                            obj24 = obj29;
                            str29 = str4;
                            str32 = str3;
                            str30 = str2;
                            str31 = str;
                            hashSet5 = hashSet7;
                            hashSet4 = hashSet8;
                            obj26 = obj27;
                            obj25 = obj28;
                            c13 = 65535;
                            break;
                        case -40300674:
                            if (next2.equals(str36)) {
                                c14 = 11;
                                obj24 = obj29;
                                str29 = str4;
                                str30 = str2;
                                str31 = str;
                                hashSet5 = hashSet7;
                                hashSet4 = hashSet8;
                                obj26 = obj27;
                                obj25 = obj28;
                                c13 = c14;
                                str32 = str3;
                                break;
                            }
                            obj24 = obj29;
                            str29 = str4;
                            str32 = str3;
                            str30 = str2;
                            str31 = str;
                            hashSet5 = hashSet7;
                            hashSet4 = hashSet8;
                            obj26 = obj27;
                            obj25 = obj28;
                            c13 = 65535;
                            break;
                        case -4379043:
                            if (next2.equals("elevation")) {
                                c14 = '\f';
                                obj24 = obj29;
                                str29 = str4;
                                str30 = str2;
                                str31 = str;
                                hashSet5 = hashSet7;
                                hashSet4 = hashSet8;
                                obj26 = obj27;
                                obj25 = obj28;
                                c13 = c14;
                                str32 = str3;
                                break;
                            }
                            obj24 = obj29;
                            str29 = str4;
                            str32 = str3;
                            str30 = str2;
                            str31 = str;
                            hashSet5 = hashSet7;
                            hashSet4 = hashSet8;
                            obj26 = obj27;
                            obj25 = obj28;
                            c13 = 65535;
                            break;
                        case 37232917:
                            if (next2.equals(str37)) {
                                c14 = '\r';
                                obj24 = obj29;
                                str29 = str4;
                                str30 = str2;
                                str31 = str;
                                hashSet5 = hashSet7;
                                hashSet4 = hashSet8;
                                obj26 = obj27;
                                obj25 = obj28;
                                c13 = c14;
                                str32 = str3;
                                break;
                            }
                            obj24 = obj29;
                            str29 = str4;
                            str32 = str3;
                            str30 = str2;
                            str31 = str;
                            hashSet5 = hashSet7;
                            hashSet4 = hashSet8;
                            obj26 = obj27;
                            obj25 = obj28;
                            c13 = 65535;
                            break;
                        case 92909918:
                            if (next2.equals("alpha")) {
                                c14 = 14;
                                obj24 = obj29;
                                str29 = str4;
                                str30 = str2;
                                str31 = str;
                                hashSet5 = hashSet7;
                                hashSet4 = hashSet8;
                                obj26 = obj27;
                                obj25 = obj28;
                                c13 = c14;
                                str32 = str3;
                                break;
                            }
                            obj24 = obj29;
                            str29 = str4;
                            str32 = str3;
                            str30 = str2;
                            str31 = str;
                            hashSet5 = hashSet7;
                            hashSet4 = hashSet8;
                            obj26 = obj27;
                            obj25 = obj28;
                            c13 = 65535;
                            break;
                        case 156108012:
                            if (next2.equals("waveOffset")) {
                                c14 = 15;
                                obj24 = obj29;
                                str29 = str4;
                                str30 = str2;
                                str31 = str;
                                hashSet5 = hashSet7;
                                hashSet4 = hashSet8;
                                obj26 = obj27;
                                obj25 = obj28;
                                c13 = c14;
                                str32 = str3;
                                break;
                            }
                            obj24 = obj29;
                            str29 = str4;
                            str32 = str3;
                            str30 = str2;
                            str31 = str;
                            hashSet5 = hashSet7;
                            hashSet4 = hashSet8;
                            obj26 = obj27;
                            obj25 = obj28;
                            c13 = 65535;
                            break;
                        default:
                            obj24 = obj29;
                            str29 = str4;
                            str32 = str3;
                            str30 = str2;
                            str31 = str;
                            hashSet5 = hashSet7;
                            hashSet4 = hashSet8;
                            obj26 = obj27;
                            obj25 = obj28;
                            c13 = 65535;
                            break;
                    }
                    switch (c13) {
                        case 0:
                            qVar = new SplineSet.C6012i();
                            break;
                        case 1:
                            qVar = new SplineSet.C6013j();
                            break;
                        case 2:
                            qVar = new SplineSet.C6016m();
                            break;
                        case 3:
                            qVar = new SplineSet.C6017n();
                            break;
                        case 4:
                            qVar = new SplineSet.C6018o();
                            break;
                        case 5:
                            qVar = new SplineSet.C6010g();
                            break;
                        case 6:
                            qVar = new SplineSet.C6014k();
                            break;
                        case 7:
                            qVar = new SplineSet.C6015l();
                            break;
                        case '\b':
                            qVar = new SplineSet.C6004a();
                            break;
                        case '\t':
                            qVar = new SplineSet.C6008e();
                            break;
                        case '\n':
                            qVar = new SplineSet.C6009f();
                            break;
                        case 11:
                            qVar = new SplineSet.C6011h();
                            break;
                        case '\f':
                            qVar = new SplineSet.C6006c();
                            break;
                        case '\r':
                            qVar = new SplineSet.C6007d();
                            break;
                        case 14:
                            qVar = new SplineSet.C6004a();
                            break;
                        case 15:
                            qVar = new SplineSet.C6004a();
                            break;
                        default:
                            qVar = null;
                            break;
                    }
                    obj23 = obj26;
                    bVar2 = qVar;
                }
                if (bVar2 == null) {
                    c15 = 1;
                    str3 = str32;
                    str = str31;
                    str2 = str30;
                    obj27 = obj23;
                    it7 = it5;
                    obj28 = obj25;
                    hashSet8 = hashSet4;
                    str4 = str29;
                    hashSet7 = hashSet5;
                    obj29 = obj24;
                } else {
                    bVar2.f23050e = next2;
                    obj28 = obj25;
                    mVar2.f22989x.put(next2, bVar2);
                    c15 = 1;
                    str3 = str32;
                    str = str31;
                    str2 = str30;
                    hashSet8 = hashSet4;
                    it7 = it5;
                    str4 = str29;
                    hashSet7 = hashSet5;
                    obj29 = obj24;
                    obj27 = obj23;
                }
            }
            obj3 = obj29;
            str5 = str4;
            str8 = str3;
            str6 = str2;
            str7 = str;
            hashSet2 = hashSet7;
            hashSet = hashSet8;
            obj2 = obj28;
            obj = obj27;
            ArrayList<AbstractC5979b> arrayList3 = mVar2.f22987v;
            if (arrayList3 != null) {
                Iterator<AbstractC5979b> it9 = arrayList3.iterator();
                while (it9.hasNext()) {
                    AbstractC5979b next4 = it9.next();
                    if (next4 instanceof KeyAttributes) {
                        next4.mo2025a(mVar2.f22989x);
                    }
                }
            }
            mVar2.f22971f.m2021a(mVar2.f22989x, 0);
            mVar2.f22972g.m2021a(mVar2.f22989x, 100);
            Iterator<String> it10 = mVar2.f22989x.keySet().iterator();
            while (it10.hasNext()) {
                String next5 = it10.next();
                it10 = it10;
                mVar2.f22989x.get(next5).mo1989d(hashMap3.containsKey(next5) ? hashMap3.get(next5).intValue() : 0);
            }
        } else {
            obj3 = obj29;
            str5 = str4;
            str8 = str3;
            str6 = str2;
            str7 = str;
            hashSet2 = hashSet7;
            hashSet = hashSet8;
            obj = obj27;
            obj2 = obj28;
        }
        if (!hashSet6.isEmpty()) {
            if (mVar2.f22988w == null) {
                mVar2.f22988w = new HashMap<>();
            }
            Iterator<String> it11 = hashSet6.iterator();
            while (it11.hasNext()) {
                String next6 = it11.next();
                if (!mVar2.f22988w.containsKey(next6)) {
                    if (!next6.startsWith("CUSTOM,")) {
                        it4 = it11;
                        hashMap2 = hashMap3;
                        switch (next6.hashCode()) {
                            case -1249320806:
                                obj22 = obj2;
                                obj21 = obj;
                                if (next6.equals(obj21)) {
                                    c11 = 0;
                                    break;
                                }
                                c11 = 65535;
                                break;
                            case -1249320805:
                                obj22 = obj2;
                                if (next6.equals(obj22)) {
                                    c11 = 1;
                                    obj21 = obj;
                                    break;
                                }
                                obj21 = obj;
                                c11 = 65535;
                                break;
                            case -1225497657:
                                if (next6.equals(obj3)) {
                                    c12 = 2;
                                    c11 = c12;
                                    obj22 = obj2;
                                    obj21 = obj;
                                    break;
                                }
                                obj22 = obj2;
                                obj21 = obj;
                                c11 = 65535;
                                break;
                            case -1225497656:
                                if (next6.equals(str5)) {
                                    c12 = 3;
                                    c11 = c12;
                                    obj22 = obj2;
                                    obj21 = obj;
                                    break;
                                }
                                obj22 = obj2;
                                obj21 = obj;
                                c11 = 65535;
                                break;
                            case -1225497655:
                                if (next6.equals(str6)) {
                                    c12 = 4;
                                    c11 = c12;
                                    obj22 = obj2;
                                    obj21 = obj;
                                    break;
                                }
                                obj22 = obj2;
                                obj21 = obj;
                                c11 = 65535;
                                break;
                            case -1001078227:
                                if (next6.equals(str7)) {
                                    c12 = 5;
                                    c11 = c12;
                                    obj22 = obj2;
                                    obj21 = obj;
                                    break;
                                }
                                obj22 = obj2;
                                obj21 = obj;
                                c11 = 65535;
                                break;
                            case -908189618:
                                if (next6.equals(str8)) {
                                    c12 = 6;
                                    c11 = c12;
                                    obj22 = obj2;
                                    obj21 = obj;
                                    break;
                                }
                                obj22 = obj2;
                                obj21 = obj;
                                c11 = 65535;
                                break;
                            case -908189617:
                                if (next6.equals(str40)) {
                                    c12 = 7;
                                    c11 = c12;
                                    obj22 = obj2;
                                    obj21 = obj;
                                    break;
                                }
                                obj22 = obj2;
                                obj21 = obj;
                                c11 = 65535;
                                break;
                            case -40300674:
                                if (next6.equals(str36)) {
                                    c12 = '\b';
                                    c11 = c12;
                                    obj22 = obj2;
                                    obj21 = obj;
                                    break;
                                }
                                obj22 = obj2;
                                obj21 = obj;
                                c11 = 65535;
                                break;
                            case -4379043:
                                if (next6.equals("elevation")) {
                                    c12 = '\t';
                                    c11 = c12;
                                    obj22 = obj2;
                                    obj21 = obj;
                                    break;
                                }
                                obj22 = obj2;
                                obj21 = obj;
                                c11 = 65535;
                                break;
                            case 37232917:
                                if (next6.equals(str37)) {
                                    c12 = '\n';
                                    c11 = c12;
                                    obj22 = obj2;
                                    obj21 = obj;
                                    break;
                                }
                                obj22 = obj2;
                                obj21 = obj;
                                c11 = 65535;
                                break;
                            case 92909918:
                                if (next6.equals("alpha")) {
                                    c12 = 11;
                                    c11 = c12;
                                    obj22 = obj2;
                                    obj21 = obj;
                                    break;
                                }
                                obj22 = obj2;
                                obj21 = obj;
                                c11 = 65535;
                                break;
                            default:
                                obj22 = obj2;
                                obj21 = obj;
                                c11 = 65535;
                                break;
                        }
                        switch (c11) {
                            case 0:
                                bVar = new TimeCycleSplineSet.C6025g();
                                obj20 = obj3;
                                bVar.f23062i = j;
                                break;
                            case 1:
                                bVar = new TimeCycleSplineSet.C6026h();
                                obj20 = obj3;
                                bVar.f23062i = j;
                                break;
                            case 2:
                                bVar = new TimeCycleSplineSet.C6029k();
                                obj20 = obj3;
                                bVar.f23062i = j;
                                break;
                            case 3:
                                bVar = new TimeCycleSplineSet.C6030l();
                                obj20 = obj3;
                                bVar.f23062i = j;
                                break;
                            case 4:
                                bVar = new TimeCycleSplineSet.C6031m();
                                obj20 = obj3;
                                bVar.f23062i = j;
                                break;
                            case 5:
                                bVar = new TimeCycleSplineSet.C6023e();
                                obj20 = obj3;
                                bVar.f23062i = j;
                                break;
                            case 6:
                                bVar = new TimeCycleSplineSet.C6027i();
                                obj20 = obj3;
                                bVar.f23062i = j;
                                break;
                            case 7:
                                bVar = new TimeCycleSplineSet.C6028j();
                                obj20 = obj3;
                                bVar.f23062i = j;
                                break;
                            case '\b':
                                bVar = new TimeCycleSplineSet.C6024f();
                                obj20 = obj3;
                                bVar.f23062i = j;
                                break;
                            case '\t':
                                bVar = new TimeCycleSplineSet.C6021c();
                                obj20 = obj3;
                                bVar.f23062i = j;
                                break;
                            case '\n':
                                bVar = new TimeCycleSplineSet.C6022d();
                                obj20 = obj3;
                                bVar.f23062i = j;
                                break;
                            case 11:
                                bVar = new TimeCycleSplineSet.C6019a();
                                obj20 = obj3;
                                bVar.f23062i = j;
                                break;
                            default:
                                obj20 = obj3;
                                bVar = null;
                                break;
                        }
                    } else {
                        SparseArray sparseArray2 = new SparseArray();
                        String str44 = next6.split(",")[1];
                        it4 = it11;
                        Iterator<AbstractC5979b> it12 = mVar2.f22987v.iterator();
                        while (it12.hasNext()) {
                            AbstractC5979b next7 = it12.next();
                            it12 = it12;
                            AbstractC5979b bVar5 = next7;
                            hashMap3 = hashMap3;
                            HashMap<String, ConstraintAttribute> hashMap5 = bVar5.f22843d;
                            if (!(hashMap5 == null || (aVar2 = hashMap5.get(str44)) == null)) {
                                sparseArray2.append(bVar5.f22840a, aVar2);
                            }
                        }
                        hashMap2 = hashMap3;
                        bVar = new TimeCycleSplineSet.C6020b(next6, sparseArray2);
                        obj22 = obj2;
                        obj21 = obj;
                        obj20 = obj3;
                    }
                    if (bVar != null) {
                        bVar.f23059f = next6;
                        mVar2.f22988w.put(next6, bVar);
                    }
                    obj = obj21;
                    obj3 = obj20;
                    hashMap3 = hashMap2;
                    obj2 = obj22;
                    it11 = it4;
                }
            }
            HashMap<String, Integer> hashMap6 = hashMap3;
            Object obj30 = obj2;
            Object obj31 = obj;
            Object obj32 = obj3;
            ArrayList<AbstractC5979b> arrayList4 = mVar2.f22987v;
            if (arrayList4 != null) {
                Iterator<AbstractC5979b> it13 = arrayList4.iterator();
                while (it13.hasNext()) {
                    AbstractC5979b next8 = it13.next();
                    if (next8 instanceof KeyTimeCycle) {
                        KeyTimeCycle jVar = (KeyTimeCycle) next8;
                        HashMap<String, TimeCycleSplineSet> hashMap7 = mVar2.f22988w;
                        Objects.requireNonNull(jVar);
                        Iterator<String> it14 = hashMap7.keySet().iterator();
                        while (it14.hasNext()) {
                            Iterator<AbstractC5979b> it15 = it13;
                            String next9 = it14.next();
                            TimeCycleSplineSet rVar = hashMap7.get(next9);
                            HashMap<String, TimeCycleSplineSet> hashMap8 = hashMap7;
                            if (next9.startsWith("CUSTOM")) {
                                ConstraintAttribute aVar4 = jVar.f22843d.get(next9.substring(7));
                                if (aVar4 != null) {
                                    TimeCycleSplineSet.C6020b bVar6 = (TimeCycleSplineSet.C6020b) rVar;
                                    it14 = it14;
                                    int i7 = jVar.f22840a;
                                    float f4 = jVar.f22925s;
                                    obj31 = obj31;
                                    int i8 = jVar.f22924r;
                                    obj30 = obj30;
                                    float f5 = jVar.f22926t;
                                    jVar = jVar;
                                    bVar6.f23064k.append(i7, aVar4);
                                    bVar6.f23065l.append(i7, new float[]{f4, f5});
                                    bVar6.f23055b = Math.max(bVar6.f23055b, i8);
                                    it13 = it15;
                                    hashMap7 = hashMap8;
                                } else {
                                    it13 = it15;
                                    hashMap7 = hashMap8;
                                }
                            } else {
                                Object obj33 = obj30;
                                Object obj34 = obj31;
                                KeyTimeCycle jVar2 = jVar;
                                it14 = it14;
                                switch (next9.hashCode()) {
                                    case -1249320806:
                                        obj17 = obj32;
                                        obj15 = obj34;
                                        obj16 = obj33;
                                        if (next9.equals(obj15)) {
                                            c9 = 0;
                                            break;
                                        }
                                        c9 = 65535;
                                        break;
                                    case -1249320805:
                                        obj17 = obj32;
                                        obj16 = obj33;
                                        if (!next9.equals(obj16)) {
                                            obj15 = obj34;
                                            c9 = 65535;
                                            break;
                                        } else {
                                            c9 = 1;
                                            obj15 = obj34;
                                            break;
                                        }
                                    case -1225497657:
                                        obj17 = obj32;
                                        if (next9.equals(obj17)) {
                                            c9 = 2;
                                            obj15 = obj34;
                                            obj16 = obj33;
                                            break;
                                        }
                                        obj15 = obj34;
                                        obj16 = obj33;
                                        c9 = 65535;
                                        break;
                                    case -1225497656:
                                        if (next9.equals(str5)) {
                                            c10 = 3;
                                            c9 = c10;
                                            obj17 = obj32;
                                            obj15 = obj34;
                                            obj16 = obj33;
                                            break;
                                        }
                                        obj17 = obj32;
                                        obj15 = obj34;
                                        obj16 = obj33;
                                        c9 = 65535;
                                        break;
                                    case -1225497655:
                                        if (next9.equals(str6)) {
                                            c10 = 4;
                                            c9 = c10;
                                            obj17 = obj32;
                                            obj15 = obj34;
                                            obj16 = obj33;
                                            break;
                                        }
                                        obj17 = obj32;
                                        obj15 = obj34;
                                        obj16 = obj33;
                                        c9 = 65535;
                                        break;
                                    case -1001078227:
                                        if (next9.equals(str7)) {
                                            c10 = 5;
                                            c9 = c10;
                                            obj17 = obj32;
                                            obj15 = obj34;
                                            obj16 = obj33;
                                            break;
                                        }
                                        obj17 = obj32;
                                        obj15 = obj34;
                                        obj16 = obj33;
                                        c9 = 65535;
                                        break;
                                    case -908189618:
                                        if (next9.equals(str8)) {
                                            c10 = 6;
                                            c9 = c10;
                                            obj17 = obj32;
                                            obj15 = obj34;
                                            obj16 = obj33;
                                            break;
                                        }
                                        obj17 = obj32;
                                        obj15 = obj34;
                                        obj16 = obj33;
                                        c9 = 65535;
                                        break;
                                    case -908189617:
                                        if (next9.equals(str40)) {
                                            c10 = 7;
                                            c9 = c10;
                                            obj17 = obj32;
                                            obj15 = obj34;
                                            obj16 = obj33;
                                            break;
                                        }
                                        obj17 = obj32;
                                        obj15 = obj34;
                                        obj16 = obj33;
                                        c9 = 65535;
                                        break;
                                    case -40300674:
                                        if (next9.equals(str36)) {
                                            c10 = '\b';
                                            c9 = c10;
                                            obj17 = obj32;
                                            obj15 = obj34;
                                            obj16 = obj33;
                                            break;
                                        }
                                        obj17 = obj32;
                                        obj15 = obj34;
                                        obj16 = obj33;
                                        c9 = 65535;
                                        break;
                                    case -4379043:
                                        if (next9.equals("elevation")) {
                                            c10 = '\t';
                                            c9 = c10;
                                            obj17 = obj32;
                                            obj15 = obj34;
                                            obj16 = obj33;
                                            break;
                                        }
                                        obj17 = obj32;
                                        obj15 = obj34;
                                        obj16 = obj33;
                                        c9 = 65535;
                                        break;
                                    case 37232917:
                                        if (next9.equals(str37)) {
                                            c10 = '\n';
                                            c9 = c10;
                                            obj17 = obj32;
                                            obj15 = obj34;
                                            obj16 = obj33;
                                            break;
                                        }
                                        obj17 = obj32;
                                        obj15 = obj34;
                                        obj16 = obj33;
                                        c9 = 65535;
                                        break;
                                    case 92909918:
                                        if (next9.equals("alpha")) {
                                            c10 = 11;
                                            c9 = c10;
                                            obj17 = obj32;
                                            obj15 = obj34;
                                            obj16 = obj33;
                                            break;
                                        }
                                        obj17 = obj32;
                                        obj15 = obj34;
                                        obj16 = obj33;
                                        c9 = 65535;
                                        break;
                                    default:
                                        obj17 = obj32;
                                        obj15 = obj34;
                                        obj16 = obj33;
                                        c9 = 65535;
                                        break;
                                }
                                switch (c9) {
                                    case 0:
                                        obj18 = obj16;
                                        obj19 = obj15;
                                        jVar = jVar2;
                                        if (!Float.isNaN(jVar.f22915i)) {
                                            rVar.mo1985c(jVar.f22840a, jVar.f22915i, jVar.f22925s, jVar.f22924r, jVar.f22926t);
                                            break;
                                        }
                                        break;
                                    case 1:
                                        obj18 = obj16;
                                        obj19 = obj15;
                                        jVar = jVar2;
                                        if (!Float.isNaN(jVar.f22916j)) {
                                            rVar.mo1985c(jVar.f22840a, jVar.f22916j, jVar.f22925s, jVar.f22924r, jVar.f22926t);
                                            break;
                                        }
                                        break;
                                    case 2:
                                        obj18 = obj16;
                                        obj19 = obj15;
                                        jVar = jVar2;
                                        if (!Float.isNaN(jVar.f22920n)) {
                                            rVar.mo1985c(jVar.f22840a, jVar.f22920n, jVar.f22925s, jVar.f22924r, jVar.f22926t);
                                            break;
                                        }
                                        break;
                                    case 3:
                                        obj18 = obj16;
                                        obj19 = obj15;
                                        jVar = jVar2;
                                        if (!Float.isNaN(jVar.f22921o)) {
                                            rVar.mo1985c(jVar.f22840a, jVar.f22921o, jVar.f22925s, jVar.f22924r, jVar.f22926t);
                                            break;
                                        }
                                        break;
                                    case 4:
                                        obj18 = obj16;
                                        obj19 = obj15;
                                        jVar = jVar2;
                                        if (!Float.isNaN(jVar.f22922p)) {
                                            rVar.mo1985c(jVar.f22840a, jVar.f22922p, jVar.f22925s, jVar.f22924r, jVar.f22926t);
                                            break;
                                        }
                                        break;
                                    case 5:
                                        obj18 = obj16;
                                        obj19 = obj15;
                                        jVar = jVar2;
                                        if (!Float.isNaN(jVar.f22923q)) {
                                            rVar.mo1985c(jVar.f22840a, jVar.f22923q, jVar.f22925s, jVar.f22924r, jVar.f22926t);
                                            break;
                                        }
                                        break;
                                    case 6:
                                        obj18 = obj16;
                                        obj19 = obj15;
                                        jVar = jVar2;
                                        if (!Float.isNaN(jVar.f22918l)) {
                                            rVar.mo1985c(jVar.f22840a, jVar.f22918l, jVar.f22925s, jVar.f22924r, jVar.f22926t);
                                            break;
                                        }
                                        break;
                                    case 7:
                                        obj18 = obj16;
                                        obj19 = obj15;
                                        jVar = jVar2;
                                        if (!Float.isNaN(jVar.f22919m)) {
                                            rVar.mo1985c(jVar.f22840a, jVar.f22919m, jVar.f22925s, jVar.f22924r, jVar.f22926t);
                                            break;
                                        }
                                        break;
                                    case '\b':
                                        obj18 = obj16;
                                        obj19 = obj15;
                                        jVar = jVar2;
                                        if (!Float.isNaN(jVar.f22914h)) {
                                            rVar.mo1985c(jVar.f22840a, jVar.f22914h, jVar.f22925s, jVar.f22924r, jVar.f22926t);
                                            break;
                                        }
                                        break;
                                    case '\t':
                                        obj18 = obj16;
                                        obj19 = obj15;
                                        jVar = jVar2;
                                        if (!Float.isNaN(jVar.f22913g)) {
                                            rVar.mo1985c(jVar.f22840a, jVar.f22913g, jVar.f22925s, jVar.f22924r, jVar.f22926t);
                                            break;
                                        }
                                        break;
                                    case '\n':
                                        obj18 = obj16;
                                        obj19 = obj15;
                                        jVar = jVar2;
                                        if (!Float.isNaN(jVar.f22917k)) {
                                            rVar.mo1985c(jVar.f22840a, jVar.f22917k, jVar.f22925s, jVar.f22924r, jVar.f22926t);
                                            break;
                                        }
                                        break;
                                    case 11:
                                        jVar = jVar2;
                                        if (!Float.isNaN(jVar.f22912f)) {
                                            obj19 = obj15;
                                            obj18 = obj16;
                                            rVar.mo1985c(jVar.f22840a, jVar.f22912f, jVar.f22925s, jVar.f22924r, jVar.f22926t);
                                            break;
                                        } else {
                                            obj18 = obj16;
                                            obj19 = obj15;
                                            break;
                                        }
                                    default:
                                        obj18 = obj16;
                                        obj19 = obj15;
                                        jVar = jVar2;
                                        Log.e("KeyTimeCycles", "UNKNOWN addValues \"" + next9 + "\"");
                                        break;
                                }
                                it13 = it15;
                                obj31 = obj19;
                                hashMap7 = hashMap8;
                                obj30 = obj18;
                                obj32 = obj17;
                            }
                        }
                    }
                    obj30 = obj30;
                    it13 = it13;
                    obj32 = obj32;
                    obj31 = obj31;
                    mVar2 = this;
                }
            }
            obj4 = obj30;
            obj6 = obj32;
            obj5 = obj31;
            mVar = this;
            for (String str45 : mVar.f22988w.keySet()) {
                HashMap<String, Integer> hashMap9 = hashMap6;
                mVar.f22988w.get(str45).mo1984e(hashMap9.containsKey(str45) ? hashMap9.get(str45).intValue() : 0);
                hashMap6 = hashMap9;
            }
        } else {
            mVar = mVar2;
            obj6 = obj3;
            obj4 = obj2;
            obj5 = obj;
        }
        int size = mVar.f22985t.size() + 2;
        MotionPaths[] oVarArr = new MotionPaths[size];
        oVarArr[0] = mVar.f22969d;
        oVarArr[size - 1] = mVar.f22970e;
        if (mVar.f22985t.size() > 0 && mVar.f22968c == -1) {
            mVar.f22968c = 0;
        }
        Iterator<MotionPaths> it16 = mVar.f22985t.iterator();
        int i9 = 1;
        while (it16.hasNext()) {
            i9++;
            oVarArr[i9] = it16.next();
        }
        HashSet hashSet9 = new HashSet();
        Iterator<String> it17 = mVar.f22970e.f23003k.keySet().iterator();
        while (it17.hasNext()) {
            String next10 = it17.next();
            it17 = it17;
            if (mVar.f22969d.f23003k.containsKey(next10)) {
                StringBuilder sb = new StringBuilder();
                obj14 = obj6;
                sb.append("CUSTOM,");
                sb.append(next10);
                String sb2 = sb.toString();
                hashSet3 = hashSet2;
                if (!hashSet3.contains(sb2)) {
                    hashSet9.add(next10);
                }
            } else {
                obj14 = obj6;
                hashSet3 = hashSet2;
            }
            hashSet2 = hashSet3;
            obj6 = obj14;
        }
        Object obj35 = obj6;
        String[] strArr = (String[]) hashSet9.toArray(new String[0]);
        mVar.f22981p = strArr;
        mVar.f22982q = new int[strArr.length];
        int i10 = 0;
        while (true) {
            String[] strArr2 = mVar.f22981p;
            if (i10 < strArr2.length) {
                String str46 = strArr2[i10];
                mVar.f22982q[i10] = 0;
                int i11 = 0;
                while (true) {
                    if (i11 >= size) {
                        break;
                    } else if (oVarArr[i11].f23003k.containsKey(str46)) {
                        int[] iArr2 = mVar.f22982q;
                        iArr2[i10] = oVarArr[i11].f23003k.get(str46).m9956d() + iArr2[i10];
                    } else {
                        i11++;
                    }
                }
                i10++;
            } else {
                boolean z = oVarArr[0].f23002j != -1;
                int length = strArr2.length + 18;
                boolean[] zArr = new boolean[length];
                for (int i12 = 1; i12 < size; i12++) {
                    str5 = str5;
                    MotionPaths oVar2 = oVarArr[i12];
                    str6 = str6;
                    MotionPaths oVar3 = oVarArr[i12 - 1];
                    Objects.requireNonNull(oVar2);
                    str7 = str7;
                    str8 = str8;
                    zArr[0] = zArr[0] | oVar2.m2011b(oVar2.f22996d, oVar3.f22996d);
                    str40 = str40;
                    zArr[1] = zArr[1] | oVar2.m2011b(oVar2.f22997e, oVar3.f22997e) | z;
                    zArr[2] = zArr[2] | oVar2.m2011b(oVar2.f22998f, oVar3.f22998f) | z;
                    zArr[3] = oVar2.m2011b(oVar2.f22999g, oVar3.f22999g) | zArr[3];
                    zArr[4] = zArr[4] | oVar2.m2011b(oVar2.f23000h, oVar3.f23000h);
                }
                String str47 = str8;
                String str48 = str7;
                String str49 = str6;
                String str50 = str5;
                String str51 = str40;
                int i13 = 0;
                for (int i14 = 1; i14 < length; i14++) {
                    if (zArr[i14]) {
                        i13++;
                    }
                }
                int[] iArr3 = new int[i13];
                mVar.f22978m = iArr3;
                mVar.f22979n = new double[iArr3.length];
                mVar.f22980o = new double[iArr3.length];
                int i15 = 0;
                for (int i16 = 1; i16 < length; i16++) {
                    if (zArr[i16]) {
                        i15++;
                        mVar.f22978m[i15] = i16;
                    }
                }
                double[][] dArr2 = (double[][]) Array.newInstance(double.class, size, mVar.f22978m.length);
                double[] dArr3 = new double[size];
                for (int i17 = 0; i17 < size; i17++) {
                    MotionPaths oVar4 = oVarArr[i17];
                    double[] dArr4 = dArr2[i17];
                    int[] iArr4 = mVar.f22978m;
                    float[] fArr2 = {oVar4.f22996d, oVar4.f22997e, oVar4.f22998f, oVar4.f22999g, oVar4.f23000h, oVar4.f23001i};
                    int i18 = 0;
                    int i19 = 0;
                    while (i18 < iArr4.length) {
                        str36 = str36;
                        if (iArr4[i18] < 6) {
                            i19++;
                            iArr = iArr4;
                            fArr = fArr2;
                            dArr4[i19] = fArr2[iArr4[i18]];
                        } else {
                            iArr = iArr4;
                            fArr = fArr2;
                        }
                        i18++;
                        iArr4 = iArr;
                        fArr2 = fArr;
                    }
                    dArr3[i17] = oVarArr[i17].f22995c;
                }
                String str52 = str36;
                int i20 = 0;
                while (true) {
                    int[] iArr5 = mVar.f22978m;
                    if (i20 < iArr5.length) {
                        if (iArr5[i20] < MotionPaths.f22992o.length) {
                            String M = outline.m3653M(new StringBuilder(), MotionPaths.f22992o[mVar.f22978m[i20]], " [");
                            for (int i21 = 0; i21 < size; i21++) {
                                StringBuilder T2 = outline.m3646T(M);
                                T2.append(dArr2[i21][i20]);
                                M = T2.toString();
                            }
                        }
                        i20++;
                    } else {
                        mVar.f22973h = new CurveFit[mVar.f22981p.length + 1];
                        int i22 = 0;
                        while (true) {
                            String[] strArr3 = mVar.f22981p;
                            if (i22 < strArr3.length) {
                                String str53 = strArr3[i22];
                                int i23 = 0;
                                int i24 = 0;
                                double[] dArr5 = null;
                                double[][] dArr6 = null;
                                while (i23 < size) {
                                    if (oVarArr[i23].f23003k.containsKey(str53)) {
                                        if (dArr6 == null) {
                                            dArr5 = new double[size];
                                            dArr6 = (double[][]) Array.newInstance(double.class, size, oVarArr[i23].f23003k.get(str53).m9956d());
                                        }
                                        dArr5[i24] = oVarArr[i23].f22995c;
                                        MotionPaths oVar5 = oVarArr[i23];
                                        double[] dArr7 = dArr6[i24];
                                        ConstraintAttribute aVar5 = oVar5.f23003k.get(str53);
                                        str27 = str53;
                                        dArr5 = dArr5;
                                        if (aVar5.m9956d() == 1) {
                                            dArr = dArr6;
                                            dArr7[0] = aVar5.m9958b();
                                        } else {
                                            dArr = dArr6;
                                            int d = aVar5.m9956d();
                                            float[] fArr3 = new float[d];
                                            aVar5.m9957c(fArr3);
                                            int i25 = 0;
                                            for (int i26 = 0; i26 < d; i26++) {
                                                i25++;
                                                d = d;
                                                float f6 = fArr3[i26];
                                                str37 = str37;
                                                fArr3 = fArr3;
                                                dArr7[i25] = f6;
                                            }
                                        }
                                        str28 = str37;
                                        i24++;
                                        dArr6 = dArr;
                                    } else {
                                        str27 = str53;
                                        str28 = str37;
                                    }
                                    i23++;
                                    str53 = str27;
                                    str37 = str28;
                                }
                                str37 = str37;
                                i22++;
                                mVar.f22973h[i22] = CurveFit.m2977a(mVar.f22968c, Arrays.copyOf(dArr5, i24), (double[][]) Arrays.copyOf(dArr6, i24));
                            } else {
                                String str54 = str37;
                                mVar.f22973h[0] = CurveFit.m2977a(mVar.f22968c, dArr3, dArr2);
                                if (oVarArr[0].f23002j != -1) {
                                    int[] iArr6 = new int[size];
                                    double[] dArr8 = new double[size];
                                    double[][] dArr9 = (double[][]) Array.newInstance(double.class, size, 2);
                                    for (int i27 = 0; i27 < size; i27++) {
                                        iArr6[i27] = oVarArr[i27].f23002j;
                                        dArr8[i27] = oVarArr[i27].f22995c;
                                        dArr9[i27][0] = oVarArr[i27].f22997e;
                                        dArr9[i27][1] = oVarArr[i27].f22998f;
                                    }
                                    mVar.f22974i = new ArcCurveFit(iArr6, dArr8, dArr9);
                                }
                                float f7 = Float.NaN;
                                mVar.f22990y = new HashMap<>();
                                if (mVar.f22987v != null) {
                                    Iterator<String> it18 = hashSet.iterator();
                                    while (it18.hasNext()) {
                                        String next11 = it18.next();
                                        if (next11.startsWith("CUSTOM")) {
                                            it3 = it18;
                                            cVar = new KeyCycleOscillator.C5984c();
                                            obj10 = obj5;
                                            obj12 = obj35;
                                            str14 = str50;
                                            str18 = str51;
                                            str16 = str48;
                                            str17 = str47;
                                            str19 = str52;
                                            str15 = str49;
                                            obj11 = obj4;
                                            str20 = str54;
                                        } else {
                                            switch (next11.hashCode()) {
                                                case -1249320806:
                                                    obj10 = obj5;
                                                    obj12 = obj35;
                                                    str14 = str50;
                                                    str18 = str51;
                                                    str16 = str48;
                                                    str17 = str47;
                                                    str19 = str52;
                                                    str15 = str49;
                                                    obj11 = obj4;
                                                    str20 = str54;
                                                    if (next11.equals(obj10)) {
                                                        c4 = 0;
                                                        break;
                                                    }
                                                    c4 = 65535;
                                                    break;
                                                case -1249320805:
                                                    obj12 = obj35;
                                                    str14 = str50;
                                                    str18 = str51;
                                                    str16 = str48;
                                                    str17 = str47;
                                                    str19 = str52;
                                                    str15 = str49;
                                                    obj11 = obj4;
                                                    str20 = str54;
                                                    if (!next11.equals(obj11)) {
                                                        obj10 = obj5;
                                                        c4 = 65535;
                                                        break;
                                                    } else {
                                                        c4 = 1;
                                                        obj10 = obj5;
                                                        break;
                                                    }
                                                case -1225497657:
                                                    obj12 = obj35;
                                                    str14 = str50;
                                                    str18 = str51;
                                                    str16 = str48;
                                                    str17 = str47;
                                                    str19 = str52;
                                                    str15 = str49;
                                                    str20 = str54;
                                                    if (!next11.equals(obj12)) {
                                                        obj10 = obj5;
                                                        obj11 = obj4;
                                                        c4 = 65535;
                                                        break;
                                                    } else {
                                                        c4 = 2;
                                                        obj10 = obj5;
                                                        obj11 = obj4;
                                                        break;
                                                    }
                                                case -1225497656:
                                                    str14 = str50;
                                                    str18 = str51;
                                                    str16 = str48;
                                                    str17 = str47;
                                                    str19 = str52;
                                                    str15 = str49;
                                                    str20 = str54;
                                                    if (!next11.equals(str14)) {
                                                        obj10 = obj5;
                                                        obj12 = obj35;
                                                        obj11 = obj4;
                                                        c4 = 65535;
                                                        break;
                                                    } else {
                                                        c5 = 3;
                                                        obj10 = obj5;
                                                        obj11 = obj4;
                                                        c4 = c5;
                                                        obj12 = obj35;
                                                        break;
                                                    }
                                                case -1225497655:
                                                    str18 = str51;
                                                    str16 = str48;
                                                    str17 = str47;
                                                    str19 = str52;
                                                    str15 = str49;
                                                    str20 = str54;
                                                    if (!next11.equals(str15)) {
                                                        obj10 = obj5;
                                                        obj12 = obj35;
                                                        str14 = str50;
                                                        obj11 = obj4;
                                                        c4 = 65535;
                                                        break;
                                                    } else {
                                                        str14 = str50;
                                                        c5 = 4;
                                                        obj10 = obj5;
                                                        obj11 = obj4;
                                                        c4 = c5;
                                                        obj12 = obj35;
                                                        break;
                                                    }
                                                case -1001078227:
                                                    str18 = str51;
                                                    str16 = str48;
                                                    str17 = str47;
                                                    str19 = str52;
                                                    str20 = str54;
                                                    if (!next11.equals(str16)) {
                                                        obj10 = obj5;
                                                        obj12 = obj35;
                                                        str14 = str50;
                                                        str15 = str49;
                                                        obj11 = obj4;
                                                        c4 = 65535;
                                                        break;
                                                    } else {
                                                        c4 = 5;
                                                        obj10 = obj5;
                                                        obj12 = obj35;
                                                        str14 = str50;
                                                        obj11 = obj4;
                                                        str15 = str49;
                                                        break;
                                                    }
                                                case -908189618:
                                                    str18 = str51;
                                                    str17 = str47;
                                                    str19 = str52;
                                                    str20 = str54;
                                                    if (!next11.equals(str17)) {
                                                        obj10 = obj5;
                                                        obj12 = obj35;
                                                        str14 = str50;
                                                        str16 = str48;
                                                        str15 = str49;
                                                        obj11 = obj4;
                                                        c4 = 65535;
                                                        break;
                                                    } else {
                                                        c4 = 6;
                                                        obj10 = obj5;
                                                        obj12 = obj35;
                                                        str14 = str50;
                                                        str15 = str49;
                                                        obj11 = obj4;
                                                        str16 = str48;
                                                        break;
                                                    }
                                                case -908189617:
                                                    str18 = str51;
                                                    str19 = str52;
                                                    str20 = str54;
                                                    if (next11.equals(str18)) {
                                                        c4 = 7;
                                                        obj10 = obj5;
                                                        obj12 = obj35;
                                                        str14 = str50;
                                                        str16 = str48;
                                                        str15 = str49;
                                                        obj11 = obj4;
                                                        str17 = str47;
                                                        break;
                                                    }
                                                    obj10 = obj5;
                                                    obj12 = obj35;
                                                    str14 = str50;
                                                    str16 = str48;
                                                    str17 = str47;
                                                    str15 = str49;
                                                    obj11 = obj4;
                                                    c4 = 65535;
                                                    break;
                                                case -797520672:
                                                    str19 = str52;
                                                    str20 = str54;
                                                    if (next11.equals("waveVariesBy")) {
                                                        c6 = '\b';
                                                        obj10 = obj5;
                                                        obj12 = obj35;
                                                        str14 = str50;
                                                        str16 = str48;
                                                        str17 = str47;
                                                        str15 = str49;
                                                        obj11 = obj4;
                                                        c4 = c6;
                                                        str18 = str51;
                                                        break;
                                                    }
                                                    str18 = str51;
                                                    obj10 = obj5;
                                                    obj12 = obj35;
                                                    str14 = str50;
                                                    str16 = str48;
                                                    str17 = str47;
                                                    str15 = str49;
                                                    obj11 = obj4;
                                                    c4 = 65535;
                                                    break;
                                                case -40300674:
                                                    str19 = str52;
                                                    str20 = str54;
                                                    if (next11.equals(str19)) {
                                                        c6 = '\t';
                                                        obj10 = obj5;
                                                        obj12 = obj35;
                                                        str14 = str50;
                                                        str16 = str48;
                                                        str17 = str47;
                                                        str15 = str49;
                                                        obj11 = obj4;
                                                        c4 = c6;
                                                        str18 = str51;
                                                        break;
                                                    }
                                                    str18 = str51;
                                                    obj10 = obj5;
                                                    obj12 = obj35;
                                                    str14 = str50;
                                                    str16 = str48;
                                                    str17 = str47;
                                                    str15 = str49;
                                                    obj11 = obj4;
                                                    c4 = 65535;
                                                    break;
                                                case -4379043:
                                                    str20 = str54;
                                                    if (!next11.equals("elevation")) {
                                                        str19 = str52;
                                                        str18 = str51;
                                                        obj10 = obj5;
                                                        obj12 = obj35;
                                                        str14 = str50;
                                                        str16 = str48;
                                                        str17 = str47;
                                                        str15 = str49;
                                                        obj11 = obj4;
                                                        c4 = 65535;
                                                        break;
                                                    } else {
                                                        c7 = '\n';
                                                        obj10 = obj5;
                                                        obj12 = obj35;
                                                        str14 = str50;
                                                        str18 = str51;
                                                        str16 = str48;
                                                        str17 = str47;
                                                        str15 = str49;
                                                        obj11 = obj4;
                                                        c4 = c7;
                                                        str19 = str52;
                                                        break;
                                                    }
                                                case 37232917:
                                                    str20 = str54;
                                                    if (!next11.equals(str20)) {
                                                        obj10 = obj5;
                                                        obj12 = obj35;
                                                        str14 = str50;
                                                        str18 = str51;
                                                        str16 = str48;
                                                        str17 = str47;
                                                        str19 = str52;
                                                        str15 = str49;
                                                        obj11 = obj4;
                                                        c4 = 65535;
                                                        break;
                                                    } else {
                                                        c7 = 11;
                                                        obj10 = obj5;
                                                        obj12 = obj35;
                                                        str14 = str50;
                                                        str18 = str51;
                                                        str16 = str48;
                                                        str17 = str47;
                                                        str15 = str49;
                                                        obj11 = obj4;
                                                        c4 = c7;
                                                        str19 = str52;
                                                        break;
                                                    }
                                                case 92909918:
                                                    if (next11.equals("alpha")) {
                                                        c8 = '\f';
                                                        c7 = c8;
                                                        str20 = str54;
                                                        obj10 = obj5;
                                                        obj12 = obj35;
                                                        str14 = str50;
                                                        str18 = str51;
                                                        str16 = str48;
                                                        str17 = str47;
                                                        str15 = str49;
                                                        obj11 = obj4;
                                                        c4 = c7;
                                                        str19 = str52;
                                                        break;
                                                    }
                                                    obj10 = obj5;
                                                    obj12 = obj35;
                                                    str14 = str50;
                                                    str18 = str51;
                                                    str16 = str48;
                                                    str17 = str47;
                                                    str19 = str52;
                                                    str15 = str49;
                                                    obj11 = obj4;
                                                    str20 = str54;
                                                    c4 = 65535;
                                                    break;
                                                case 156108012:
                                                    if (next11.equals("waveOffset")) {
                                                        c8 = '\r';
                                                        c7 = c8;
                                                        str20 = str54;
                                                        obj10 = obj5;
                                                        obj12 = obj35;
                                                        str14 = str50;
                                                        str18 = str51;
                                                        str16 = str48;
                                                        str17 = str47;
                                                        str15 = str49;
                                                        obj11 = obj4;
                                                        c4 = c7;
                                                        str19 = str52;
                                                        break;
                                                    }
                                                    obj10 = obj5;
                                                    obj12 = obj35;
                                                    str14 = str50;
                                                    str18 = str51;
                                                    str16 = str48;
                                                    str17 = str47;
                                                    str19 = str52;
                                                    str15 = str49;
                                                    obj11 = obj4;
                                                    str20 = str54;
                                                    c4 = 65535;
                                                    break;
                                                default:
                                                    obj10 = obj5;
                                                    obj12 = obj35;
                                                    str14 = str50;
                                                    str18 = str51;
                                                    str16 = str48;
                                                    str17 = str47;
                                                    str19 = str52;
                                                    str15 = str49;
                                                    obj11 = obj4;
                                                    str20 = str54;
                                                    c4 = 65535;
                                                    break;
                                            }
                                            switch (c4) {
                                                case 0:
                                                    iVar = new KeyCycleOscillator.C5990i();
                                                    break;
                                                case 1:
                                                    iVar = new KeyCycleOscillator.C5991j();
                                                    break;
                                                case 2:
                                                    iVar = new KeyCycleOscillator.C5994m();
                                                    break;
                                                case 3:
                                                    iVar = new KeyCycleOscillator.C5995n();
                                                    break;
                                                case 4:
                                                    iVar = new KeyCycleOscillator.C5996o();
                                                    break;
                                                case 5:
                                                    iVar = new KeyCycleOscillator.C5988g();
                                                    break;
                                                case 6:
                                                    iVar = new KeyCycleOscillator.C5992k();
                                                    break;
                                                case 7:
                                                    iVar = new KeyCycleOscillator.C5993l();
                                                    break;
                                                case '\b':
                                                    iVar = new KeyCycleOscillator.C5983b();
                                                    break;
                                                case '\t':
                                                    iVar = new KeyCycleOscillator.C5989h();
                                                    break;
                                                case '\n':
                                                    iVar = new KeyCycleOscillator.C5986e();
                                                    break;
                                                case 11:
                                                    iVar = new KeyCycleOscillator.C5987f();
                                                    break;
                                                case '\f':
                                                    iVar = new KeyCycleOscillator.C5983b();
                                                    break;
                                                case '\r':
                                                    iVar = new KeyCycleOscillator.C5983b();
                                                    break;
                                                default:
                                                    iVar = null;
                                                    break;
                                            }
                                            it3 = it18;
                                            cVar = iVar;
                                        }
                                        if (cVar == null) {
                                            it18 = it3;
                                            str54 = str20;
                                            str52 = str19;
                                            str51 = str18;
                                            str47 = str17;
                                            str48 = str16;
                                            str49 = str15;
                                            str50 = str14;
                                            obj35 = obj12;
                                            obj4 = obj11;
                                            obj5 = obj10;
                                        } else {
                                            obj5 = obj10;
                                            obj4 = obj11;
                                            if (!(cVar.f22883e == 1) || !Float.isNaN(f7)) {
                                                str23 = str18;
                                                str22 = str17;
                                                str21 = str16;
                                                str49 = str15;
                                                str24 = str14;
                                                obj13 = obj12;
                                            } else {
                                                float[] fArr4 = new float[2];
                                                float f8 = 1.0f / 99;
                                                double d2 = 0.0d;
                                                float f9 = 0.0f;
                                                int i28 = 0;
                                                str24 = str14;
                                                double d3 = 0.0d;
                                                obj13 = obj12;
                                                while (i28 < 100) {
                                                    float f10 = i28 * f8;
                                                    str16 = str16;
                                                    str15 = str15;
                                                    double d4 = f10;
                                                    Easing cVar2 = mVar.f22969d.f22993a;
                                                    Iterator<MotionPaths> it19 = mVar.f22985t.iterator();
                                                    float f11 = 0.0f;
                                                    float f12 = Float.NaN;
                                                    while (it19.hasNext()) {
                                                        MotionPaths next12 = it19.next();
                                                        it19 = it19;
                                                        MotionPaths oVar6 = next12;
                                                        f8 = f8;
                                                        Easing cVar3 = oVar6.f22993a;
                                                        if (cVar3 != null) {
                                                            float f13 = oVar6.f22995c;
                                                            if (f13 < f10) {
                                                                f11 = f13;
                                                                cVar2 = cVar3;
                                                            } else if (Float.isNaN(f12)) {
                                                                f12 = oVar6.f22995c;
                                                            }
                                                        }
                                                    }
                                                    f8 = f8;
                                                    if (cVar2 != null) {
                                                        if (Float.isNaN(f12)) {
                                                            f12 = 1.0f;
                                                        }
                                                        d4 = (((float) cVar2.mo2975a((f10 - f11) / f3)) * (f12 - f11)) + f11;
                                                    }
                                                    mVar.f22973h[0].mo2970c(d4, mVar.f22979n);
                                                    char c16 = 0;
                                                    mVar.f22969d.m2010f(mVar.f22978m, mVar.f22979n, fArr4, 0);
                                                    if (i28 > 0) {
                                                        str26 = str18;
                                                        str25 = str17;
                                                        f9 = (float) (Math.hypot(d2 - fArr4[1], d3 - fArr4[0]) + f9);
                                                        c16 = 0;
                                                    } else {
                                                        str26 = str18;
                                                        str25 = str17;
                                                    }
                                                    d3 = fArr4[c16];
                                                    d2 = fArr4[1];
                                                    i28++;
                                                    str18 = str26;
                                                    str17 = str25;
                                                }
                                                str23 = str18;
                                                str22 = str17;
                                                str21 = str16;
                                                str49 = str15;
                                                f7 = f9;
                                            }
                                            cVar.f22881c = next11;
                                            mVar.f22990y.put(next11, cVar);
                                            it18 = it3;
                                            str54 = str20;
                                            str50 = str24;
                                            str47 = str22;
                                            str48 = str21;
                                            str52 = str19;
                                            obj35 = obj13;
                                            str51 = str23;
                                        }
                                    }
                                    String str55 = str51;
                                    String str56 = str47;
                                    String str57 = str52;
                                    String str58 = str54;
                                    Object obj36 = obj35;
                                    String str59 = str50;
                                    Object obj37 = obj4;
                                    String str60 = str48;
                                    Iterator<AbstractC5979b> it20 = mVar.f22987v.iterator();
                                    while (it20.hasNext()) {
                                        AbstractC5979b next13 = it20.next();
                                        if (next13 instanceof KeyCycle) {
                                            KeyCycle eVar = (KeyCycle) next13;
                                            HashMap<String, KeyCycleOscillator> hashMap10 = mVar.f22990y;
                                            Objects.requireNonNull(eVar);
                                            Iterator<String> it21 = hashMap10.keySet().iterator();
                                            while (it21.hasNext()) {
                                                String next14 = it21.next();
                                                if (!next14.startsWith("CUSTOM") || (aVar = eVar.f22843d.get(next14.substring(7))) == null || aVar.f5125b != ConstraintAttribute.EnumC0811a.FLOAT_TYPE) {
                                                    f = f7;
                                                    it2 = it20;
                                                    hashMap = hashMap10;
                                                    it = it21;
                                                } else {
                                                    KeyCycleOscillator fVar = hashMap10.get(next14);
                                                    int i29 = eVar.f22840a;
                                                    int i30 = eVar.f22862f;
                                                    int i31 = eVar.f22866j;
                                                    it2 = it20;
                                                    it = it21;
                                                    f = f7;
                                                    hashMap = hashMap10;
                                                    fVar.f22884f.add(new KeyCycleOscillator.C5997p(i29, eVar.f22863g, eVar.f22864h, aVar.m9958b()));
                                                    if (i31 != -1) {
                                                        fVar.f22883e = i31;
                                                    }
                                                    fVar.f22882d = i30;
                                                    fVar.f22880b = aVar;
                                                }
                                                switch (next14.hashCode()) {
                                                    case -1249320806:
                                                        obj7 = obj5;
                                                        obj8 = obj37;
                                                        obj9 = obj36;
                                                        str9 = str59;
                                                        str13 = str55;
                                                        str12 = str56;
                                                        str10 = str49;
                                                        str11 = str60;
                                                        if (next14.equals(obj7)) {
                                                            c = 0;
                                                            break;
                                                        }
                                                        c = 65535;
                                                        break;
                                                    case -1249320805:
                                                        obj8 = obj37;
                                                        obj9 = obj36;
                                                        str9 = str59;
                                                        str13 = str55;
                                                        str12 = str56;
                                                        str10 = str49;
                                                        str11 = str60;
                                                        if (!next14.equals(obj8)) {
                                                            obj7 = obj5;
                                                            c = 65535;
                                                            break;
                                                        } else {
                                                            c = 1;
                                                            obj7 = obj5;
                                                            break;
                                                        }
                                                    case -1225497657:
                                                        obj9 = obj36;
                                                        str9 = str59;
                                                        str13 = str55;
                                                        str12 = str56;
                                                        str10 = str49;
                                                        str11 = str60;
                                                        if (!next14.equals(obj9)) {
                                                            obj7 = obj5;
                                                            obj8 = obj37;
                                                            c = 65535;
                                                            break;
                                                        } else {
                                                            c = 2;
                                                            obj7 = obj5;
                                                            obj8 = obj37;
                                                            break;
                                                        }
                                                    case -1225497656:
                                                        str9 = str59;
                                                        str13 = str55;
                                                        str12 = str56;
                                                        str10 = str49;
                                                        str11 = str60;
                                                        if (!next14.equals(str9)) {
                                                            obj7 = obj5;
                                                            obj8 = obj37;
                                                            obj9 = obj36;
                                                            c = 65535;
                                                            break;
                                                        } else {
                                                            c2 = 3;
                                                            c = c2;
                                                            obj7 = obj5;
                                                            obj8 = obj37;
                                                            obj9 = obj36;
                                                            break;
                                                        }
                                                    case -1225497655:
                                                        str13 = str55;
                                                        str12 = str56;
                                                        str10 = str49;
                                                        str11 = str60;
                                                        if (next14.equals(str10)) {
                                                            c2 = 4;
                                                            str9 = str59;
                                                            c = c2;
                                                            obj7 = obj5;
                                                            obj8 = obj37;
                                                            obj9 = obj36;
                                                            break;
                                                        }
                                                        obj7 = obj5;
                                                        obj8 = obj37;
                                                        obj9 = obj36;
                                                        str9 = str59;
                                                        c = 65535;
                                                        break;
                                                    case -1001078227:
                                                        str13 = str55;
                                                        str12 = str56;
                                                        str11 = str60;
                                                        if (!next14.equals(str11)) {
                                                            str10 = str49;
                                                            obj7 = obj5;
                                                            obj8 = obj37;
                                                            obj9 = obj36;
                                                            str9 = str59;
                                                            c = 65535;
                                                            break;
                                                        } else {
                                                            c = 5;
                                                            obj7 = obj5;
                                                            obj8 = obj37;
                                                            obj9 = obj36;
                                                            str9 = str59;
                                                            str10 = str49;
                                                            break;
                                                        }
                                                    case -908189618:
                                                        str13 = str55;
                                                        str12 = str56;
                                                        if (!next14.equals(str12)) {
                                                            obj7 = obj5;
                                                            obj8 = obj37;
                                                            obj9 = obj36;
                                                            str9 = str59;
                                                            str10 = str49;
                                                            str11 = str60;
                                                            c = 65535;
                                                            break;
                                                        } else {
                                                            c = 6;
                                                            obj7 = obj5;
                                                            obj8 = obj37;
                                                            obj9 = obj36;
                                                            str9 = str59;
                                                            str10 = str49;
                                                            str11 = str60;
                                                            break;
                                                        }
                                                    case -908189617:
                                                        str13 = str55;
                                                        if (!next14.equals(str13)) {
                                                            obj7 = obj5;
                                                            obj8 = obj37;
                                                            obj9 = obj36;
                                                            str9 = str59;
                                                            str12 = str56;
                                                            str10 = str49;
                                                            str11 = str60;
                                                            c = 65535;
                                                            break;
                                                        } else {
                                                            c = 7;
                                                            obj7 = obj5;
                                                            obj8 = obj37;
                                                            obj9 = obj36;
                                                            str9 = str59;
                                                            str12 = str56;
                                                            str10 = str49;
                                                            str11 = str60;
                                                            break;
                                                        }
                                                    case -40300674:
                                                        if (next14.equals(str57)) {
                                                            c3 = '\b';
                                                            c2 = c3;
                                                            str9 = str59;
                                                            str13 = str55;
                                                            str12 = str56;
                                                            str10 = str49;
                                                            str11 = str60;
                                                            c = c2;
                                                            obj7 = obj5;
                                                            obj8 = obj37;
                                                            obj9 = obj36;
                                                            break;
                                                        }
                                                        obj7 = obj5;
                                                        obj8 = obj37;
                                                        obj9 = obj36;
                                                        str9 = str59;
                                                        str13 = str55;
                                                        str12 = str56;
                                                        str10 = str49;
                                                        str11 = str60;
                                                        c = 65535;
                                                        break;
                                                    case -4379043:
                                                        if (next14.equals("elevation")) {
                                                            c3 = '\t';
                                                            c2 = c3;
                                                            str9 = str59;
                                                            str13 = str55;
                                                            str12 = str56;
                                                            str10 = str49;
                                                            str11 = str60;
                                                            c = c2;
                                                            obj7 = obj5;
                                                            obj8 = obj37;
                                                            obj9 = obj36;
                                                            break;
                                                        }
                                                        obj7 = obj5;
                                                        obj8 = obj37;
                                                        obj9 = obj36;
                                                        str9 = str59;
                                                        str13 = str55;
                                                        str12 = str56;
                                                        str10 = str49;
                                                        str11 = str60;
                                                        c = 65535;
                                                        break;
                                                    case 37232917:
                                                        if (next14.equals(str58)) {
                                                            c3 = '\n';
                                                            c2 = c3;
                                                            str9 = str59;
                                                            str13 = str55;
                                                            str12 = str56;
                                                            str10 = str49;
                                                            str11 = str60;
                                                            c = c2;
                                                            obj7 = obj5;
                                                            obj8 = obj37;
                                                            obj9 = obj36;
                                                            break;
                                                        }
                                                        obj7 = obj5;
                                                        obj8 = obj37;
                                                        obj9 = obj36;
                                                        str9 = str59;
                                                        str13 = str55;
                                                        str12 = str56;
                                                        str10 = str49;
                                                        str11 = str60;
                                                        c = 65535;
                                                        break;
                                                    case 92909918:
                                                        if (next14.equals("alpha")) {
                                                            c3 = 11;
                                                            c2 = c3;
                                                            str9 = str59;
                                                            str13 = str55;
                                                            str12 = str56;
                                                            str10 = str49;
                                                            str11 = str60;
                                                            c = c2;
                                                            obj7 = obj5;
                                                            obj8 = obj37;
                                                            obj9 = obj36;
                                                            break;
                                                        }
                                                        obj7 = obj5;
                                                        obj8 = obj37;
                                                        obj9 = obj36;
                                                        str9 = str59;
                                                        str13 = str55;
                                                        str12 = str56;
                                                        str10 = str49;
                                                        str11 = str60;
                                                        c = 65535;
                                                        break;
                                                    case 156108012:
                                                        if (next14.equals("waveOffset")) {
                                                            c3 = '\f';
                                                            c2 = c3;
                                                            str9 = str59;
                                                            str13 = str55;
                                                            str12 = str56;
                                                            str10 = str49;
                                                            str11 = str60;
                                                            c = c2;
                                                            obj7 = obj5;
                                                            obj8 = obj37;
                                                            obj9 = obj36;
                                                            break;
                                                        }
                                                        obj7 = obj5;
                                                        obj8 = obj37;
                                                        obj9 = obj36;
                                                        str9 = str59;
                                                        str13 = str55;
                                                        str12 = str56;
                                                        str10 = str49;
                                                        str11 = str60;
                                                        c = 65535;
                                                        break;
                                                    default:
                                                        obj7 = obj5;
                                                        obj8 = obj37;
                                                        obj9 = obj36;
                                                        str9 = str59;
                                                        str13 = str55;
                                                        str12 = str56;
                                                        str10 = str49;
                                                        str11 = str60;
                                                        c = 65535;
                                                        break;
                                                }
                                                switch (c) {
                                                    case 0:
                                                        f2 = eVar.f22871o;
                                                        break;
                                                    case 1:
                                                        f2 = eVar.f22872p;
                                                        break;
                                                    case 2:
                                                        f2 = eVar.f22875s;
                                                        break;
                                                    case 3:
                                                        f2 = eVar.f22876t;
                                                        break;
                                                    case 4:
                                                        f2 = eVar.f22877u;
                                                        break;
                                                    case 5:
                                                        f2 = eVar.f22865i;
                                                        break;
                                                    case 6:
                                                        f2 = eVar.f22873q;
                                                        break;
                                                    case 7:
                                                        f2 = eVar.f22874r;
                                                        break;
                                                    case '\b':
                                                        f2 = eVar.f22869m;
                                                        break;
                                                    case '\t':
                                                        f2 = eVar.f22868l;
                                                        break;
                                                    case '\n':
                                                        f2 = eVar.f22870n;
                                                        break;
                                                    case 11:
                                                        f2 = eVar.f22867k;
                                                        break;
                                                    case '\f':
                                                        f2 = eVar.f22864h;
                                                        break;
                                                    default:
                                                        Log.v("WARNING! KeyCycle", "  UNKNOWN  " + next14);
                                                        f2 = Float.NaN;
                                                        break;
                                                }
                                                if (!Float.isNaN(f2)) {
                                                    HashMap<String, KeyCycleOscillator> hashMap11 = hashMap;
                                                    KeyCycleOscillator fVar2 = hashMap11.get(next14);
                                                    str55 = str13;
                                                    int i32 = eVar.f22840a;
                                                    str56 = str12;
                                                    int i33 = eVar.f22862f;
                                                    str60 = str11;
                                                    int i34 = eVar.f22866j;
                                                    str58 = str58;
                                                    float f14 = eVar.f22863g;
                                                    str57 = str57;
                                                    float f15 = eVar.f22864h;
                                                    eVar = eVar;
                                                    str49 = str10;
                                                    fVar2.f22884f.add(new KeyCycleOscillator.C5997p(i32, f14, f15, f2));
                                                    if (i34 != -1) {
                                                        fVar2.f22883e = i34;
                                                    }
                                                    fVar2.f22882d = i33;
                                                    it20 = it2;
                                                    f7 = f;
                                                    obj37 = obj8;
                                                    hashMap10 = hashMap11;
                                                    str59 = str9;
                                                    obj36 = obj9;
                                                    obj5 = obj7;
                                                    it21 = it;
                                                } else {
                                                    str55 = str13;
                                                    str56 = str12;
                                                    str60 = str11;
                                                    str49 = str10;
                                                    str59 = str9;
                                                    obj36 = obj9;
                                                    obj37 = obj8;
                                                    obj5 = obj7;
                                                    hashMap10 = hashMap;
                                                    it20 = it2;
                                                    it21 = it;
                                                    f7 = f;
                                                }
                                            }
                                        }
                                        f7 = f7;
                                        it20 = it20;
                                        str58 = str58;
                                        obj5 = obj5;
                                        obj37 = obj37;
                                        obj36 = obj36;
                                        str59 = str59;
                                        str55 = str55;
                                        str56 = str56;
                                        str57 = str57;
                                        mVar = this;
                                    }
                                    float f16 = f7;
                                    for (KeyCycleOscillator fVar3 : mVar.f22990y.values()) {
                                        fVar3.m2030d(f16);
                                    }
                                    return;
                                }
                                return;
                            }
                        }
                    }
                }
            }
        }
    }

    public String toString() {
        StringBuilder T = outline.m3646T(" start: x: ");
        T.append(this.f22969d.f22997e);
        T.append(" y: ");
        T.append(this.f22969d.f22998f);
        T.append(" end: x: ");
        T.append(this.f22970e.f22997e);
        T.append(" y: ");
        T.append(this.f22970e.f22998f);
        return T.toString();
    }
}
