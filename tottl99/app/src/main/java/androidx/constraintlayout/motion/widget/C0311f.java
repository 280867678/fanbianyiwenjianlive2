package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import androidx.constraintlayout.widget.C0391a;
import androidx.constraintlayout.widget.C0405f;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* renamed from: androidx.constraintlayout.motion.widget.f */
/* loaded from: classes.dex */
public class C0311f extends AbstractC0307c {

    /* renamed from: g */
    private String f1551g = null;

    /* renamed from: h */
    private int f1552h = 0;

    /* renamed from: i */
    private int f1553i = -1;

    /* renamed from: j */
    private float f1554j = Float.NaN;

    /* renamed from: k */
    private float f1555k = 0.0f;

    /* renamed from: l */
    private float f1556l = Float.NaN;

    /* renamed from: m */
    private int f1557m = -1;

    /* renamed from: n */
    private float f1558n = Float.NaN;

    /* renamed from: o */
    private float f1559o = Float.NaN;

    /* renamed from: p */
    private float f1560p = Float.NaN;

    /* renamed from: q */
    private float f1561q = Float.NaN;

    /* renamed from: r */
    private float f1562r = Float.NaN;

    /* renamed from: s */
    private float f1563s = Float.NaN;

    /* renamed from: t */
    private float f1564t = Float.NaN;

    /* renamed from: u */
    private float f1565u = Float.NaN;

    /* renamed from: v */
    private float f1566v = Float.NaN;

    /* renamed from: w */
    private float f1567w = Float.NaN;

    /* renamed from: x */
    private float f1568x = Float.NaN;

    /* renamed from: androidx.constraintlayout.motion.widget.f$a */
    /* loaded from: classes.dex */
    private static class C0312a {

        /* renamed from: a */
        private static SparseIntArray f1569a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f1569a = sparseIntArray;
            sparseIntArray.append(C0405f.f2446i4, 1);
            f1569a.append(C0405f.f2426g4, 2);
            f1569a.append(C0405f.f2456j4, 3);
            f1569a.append(C0405f.f2416f4, 4);
            f1569a.append(C0405f.f2496n4, 5);
            f1569a.append(C0405f.f2486m4, 6);
            f1569a.append(C0405f.f2476l4, 7);
            f1569a.append(C0405f.f2505o4, 8);
            f1569a.append(C0405f.f2320V3, 9);
            f1569a.append(C0405f.f2406e4, 10);
            f1569a.append(C0405f.f2366a4, 11);
            f1569a.append(C0405f.f2376b4, 12);
            f1569a.append(C0405f.f2386c4, 13);
            f1569a.append(C0405f.f2466k4, 14);
            f1569a.append(C0405f.f2347Y3, 15);
            f1569a.append(C0405f.f2356Z3, 16);
            f1569a.append(C0405f.f2329W3, 17);
            f1569a.append(C0405f.f2338X3, 18);
            f1569a.append(C0405f.f2396d4, 19);
            f1569a.append(C0405f.f2436h4, 20);
        }

        /* renamed from: b */
        public static void m1818b(C0311f c0311f, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArray.getIndex(i);
                switch (f1569a.get(index)) {
                    case 1:
                        if (MotionLayout.f1407x) {
                            int resourceId = typedArray.getResourceId(index, c0311f.f1528c);
                            c0311f.f1528c = resourceId;
                            if (resourceId != -1) {
                                break;
                            }
                            c0311f.f1529d = typedArray.getString(index);
                            break;
                        } else {
                            if (typedArray.peekValue(index).type != 3) {
                                c0311f.f1528c = typedArray.getResourceId(index, c0311f.f1528c);
                                break;
                            }
                            c0311f.f1529d = typedArray.getString(index);
                        }
                    case 2:
                        c0311f.f1527b = typedArray.getInt(index, c0311f.f1527b);
                        break;
                    case 3:
                        c0311f.f1551g = typedArray.getString(index);
                        break;
                    case 4:
                        c0311f.f1552h = typedArray.getInteger(index, c0311f.f1552h);
                        break;
                    case 5:
                        c0311f.f1553i = typedArray.getInt(index, c0311f.f1553i);
                        break;
                    case 6:
                        c0311f.f1554j = typedArray.getFloat(index, c0311f.f1554j);
                        break;
                    case 7:
                        c0311f.f1555k = typedArray.peekValue(index).type == 5 ? typedArray.getDimension(index, c0311f.f1555k) : typedArray.getFloat(index, c0311f.f1555k);
                        break;
                    case 8:
                        c0311f.f1557m = typedArray.getInt(index, c0311f.f1557m);
                        break;
                    case 9:
                        c0311f.f1558n = typedArray.getFloat(index, c0311f.f1558n);
                        break;
                    case 10:
                        c0311f.f1559o = typedArray.getDimension(index, c0311f.f1559o);
                        break;
                    case 11:
                        c0311f.f1560p = typedArray.getFloat(index, c0311f.f1560p);
                        break;
                    case 12:
                        c0311f.f1562r = typedArray.getFloat(index, c0311f.f1562r);
                        break;
                    case 13:
                        c0311f.f1563s = typedArray.getFloat(index, c0311f.f1563s);
                        break;
                    case 14:
                        c0311f.f1561q = typedArray.getFloat(index, c0311f.f1561q);
                        break;
                    case 15:
                        c0311f.f1564t = typedArray.getFloat(index, c0311f.f1564t);
                        break;
                    case 16:
                        c0311f.f1565u = typedArray.getFloat(index, c0311f.f1565u);
                        break;
                    case 17:
                        c0311f.f1566v = typedArray.getDimension(index, c0311f.f1566v);
                        break;
                    case 18:
                        c0311f.f1567w = typedArray.getDimension(index, c0311f.f1567w);
                        break;
                    case 19:
                        if (Build.VERSION.SDK_INT >= 21) {
                            c0311f.f1568x = typedArray.getDimension(index, c0311f.f1568x);
                            break;
                        } else {
                            break;
                        }
                    case 20:
                        c0311f.f1556l = typedArray.getFloat(index, c0311f.f1556l);
                        break;
                    default:
                        Log.e("KeyCycle", "unused attribute 0x" + Integer.toHexString(index) + "   " + f1569a.get(index));
                        break;
                }
            }
        }
    }

    public C0311f() {
        this.f1530e = 4;
        this.f1531f = new HashMap<>();
    }

    /* renamed from: O */
    public void mo2171O(HashMap<String, AbstractC0313g> hashMap) {
        for (String str : hashMap.keySet()) {
            if (str.startsWith("CUSTOM")) {
                C0391a c0391a = this.f1531f.get(str.substring(7));
                if (c0391a != null && c0391a.mo2440c() == C0391a.EnumC0393b.FLOAT_TYPE) {
                    hashMap.get(str).mo2176e(this.f1527b, this.f1553i, this.f1557m, this.f1554j, this.f1555k, c0391a.mo2441d(), c0391a);
                }
            } else {
                float mo2172P = mo2172P(str);
                if (!Float.isNaN(mo2172P)) {
                    hashMap.get(str).mo2175d(this.f1527b, this.f1553i, this.f1557m, this.f1554j, this.f1555k, mo2172P);
                }
            }
        }
    }

    /* renamed from: P */
    public float mo2172P(String str) {
        str.hashCode();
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
            case -40300674:
                if (str.equals("rotation")) {
                    c = '\b';
                    break;
                }
                break;
            case -4379043:
                if (str.equals("elevation")) {
                    c = '\t';
                    break;
                }
                break;
            case 37232917:
                if (str.equals("transitionPathRotate")) {
                    c = '\n';
                    break;
                }
                break;
            case 92909918:
                if (str.equals("alpha")) {
                    c = 11;
                    break;
                }
                break;
            case 156108012:
                if (str.equals("waveOffset")) {
                    c = '\f';
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return this.f1562r;
            case 1:
                return this.f1563s;
            case 2:
                return this.f1566v;
            case 3:
                return this.f1567w;
            case 4:
                return this.f1568x;
            case 5:
                return this.f1556l;
            case 6:
                return this.f1564t;
            case 7:
                return this.f1565u;
            case '\b':
                return this.f1560p;
            case '\t':
                return this.f1559o;
            case '\n':
                return this.f1561q;
            case 11:
                return this.f1558n;
            case '\f':
                return this.f1555k;
            default:
                Log.v("KeyCycle", "WARNING! KeyCycle UNKNOWN  " + str);
                return Float.NaN;
        }
    }

    @Override // androidx.constraintlayout.motion.widget.AbstractC0307c
    /* renamed from: a */
    public void mo2164a(HashMap<String, AbstractC0346r> hashMap) {
        int i;
        float f;
        C0305a.m1733e("KeyCycle", "add " + hashMap.size() + " values", 2);
        for (String str : hashMap.keySet()) {
            AbstractC0346r abstractC0346r = hashMap.get(str);
            str.hashCode();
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
                case -40300674:
                    if (str.equals("rotation")) {
                        c = '\b';
                        break;
                    }
                    break;
                case -4379043:
                    if (str.equals("elevation")) {
                        c = '\t';
                        break;
                    }
                    break;
                case 37232917:
                    if (str.equals("transitionPathRotate")) {
                        c = '\n';
                        break;
                    }
                    break;
                case 92909918:
                    if (str.equals("alpha")) {
                        c = 11;
                        break;
                    }
                    break;
                case 156108012:
                    if (str.equals("waveOffset")) {
                        c = '\f';
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    i = this.f1527b;
                    f = this.f1562r;
                    break;
                case 1:
                    i = this.f1527b;
                    f = this.f1563s;
                    break;
                case 2:
                    i = this.f1527b;
                    f = this.f1566v;
                    break;
                case 3:
                    i = this.f1527b;
                    f = this.f1567w;
                    break;
                case 4:
                    i = this.f1527b;
                    f = this.f1568x;
                    break;
                case 5:
                    i = this.f1527b;
                    f = this.f1556l;
                    break;
                case 6:
                    i = this.f1527b;
                    f = this.f1564t;
                    break;
                case 7:
                    i = this.f1527b;
                    f = this.f1565u;
                    break;
                case '\b':
                    i = this.f1527b;
                    f = this.f1560p;
                    break;
                case '\t':
                    i = this.f1527b;
                    f = this.f1559o;
                    break;
                case '\n':
                    i = this.f1527b;
                    f = this.f1561q;
                    break;
                case 11:
                    i = this.f1527b;
                    f = this.f1558n;
                    break;
                case '\f':
                    i = this.f1527b;
                    f = this.f1555k;
                    break;
                default:
                    Log.v("KeyCycle", "WARNING KeyCycle UNKNOWN  " + str);
                    continue;
            }
            abstractC0346r.mo2284e(i, f);
        }
    }

    @Override // androidx.constraintlayout.motion.widget.AbstractC0307c
    /* renamed from: b */
    public void mo2165b(HashSet<String> hashSet) {
        if (!Float.isNaN(this.f1558n)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.f1559o)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.f1560p)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.f1562r)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.f1563s)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.f1564t)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.f1565u)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.f1561q)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.f1566v)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.f1567w)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.f1568x)) {
            hashSet.add("translationZ");
        }
        if (this.f1531f.size() > 0) {
            Iterator<String> it = this.f1531f.keySet().iterator();
            while (it.hasNext()) {
                hashSet.add("CUSTOM," + it.next());
            }
        }
    }

    @Override // androidx.constraintlayout.motion.widget.AbstractC0307c
    /* renamed from: c */
    public void mo2166c(Context context, AttributeSet attributeSet) {
        C0312a.m1818b(this, context.obtainStyledAttributes(attributeSet, C0405f.f2311U3));
    }
}
