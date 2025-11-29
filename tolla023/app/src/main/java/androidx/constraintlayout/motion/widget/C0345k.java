package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import androidx.constraintlayout.motion.widget.AbstractC0374s;
import androidx.constraintlayout.widget.C0402a;
import androidx.constraintlayout.widget.C0416f;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* renamed from: androidx.constraintlayout.motion.widget.k */
/* loaded from: classes.dex */
public class C0345k extends AbstractC0318c {

    /* renamed from: g */
    private String f1613g;

    /* renamed from: h */
    private int f1614h = -1;

    /* renamed from: i */
    private float f1615i = Float.NaN;

    /* renamed from: j */
    private float f1616j = Float.NaN;

    /* renamed from: k */
    private float f1617k = Float.NaN;

    /* renamed from: l */
    private float f1618l = Float.NaN;

    /* renamed from: m */
    private float f1619m = Float.NaN;

    /* renamed from: n */
    private float f1620n = Float.NaN;

    /* renamed from: o */
    private float f1621o = Float.NaN;

    /* renamed from: p */
    private float f1622p = Float.NaN;

    /* renamed from: q */
    private float f1623q = Float.NaN;

    /* renamed from: r */
    private float f1624r = Float.NaN;

    /* renamed from: s */
    private float f1625s = Float.NaN;

    /* renamed from: t */
    private float f1626t = Float.NaN;

    /* renamed from: u */
    private int f1627u = 0;

    /* renamed from: v */
    private float f1628v = Float.NaN;

    /* renamed from: w */
    private float f1629w = 0.0f;

    /* renamed from: androidx.constraintlayout.motion.widget.k$a */
    /* loaded from: classes.dex */
    private static class C0346a {

        /* renamed from: a */
        private static SparseIntArray f1630a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f1630a = sparseIntArray;
            sparseIntArray.append(C0416f.f2159D4, 1);
            f1630a.append(C0416f.f2240M4, 2);
            f1630a.append(C0416f.f2204I4, 4);
            f1630a.append(C0416f.f2213J4, 5);
            f1630a.append(C0416f.f2222K4, 6);
            f1630a.append(C0416f.f2186G4, 7);
            f1630a.append(C0416f.f2294S4, 8);
            f1630a.append(C0416f.f2285R4, 9);
            f1630a.append(C0416f.f2276Q4, 10);
            f1630a.append(C0416f.f2258O4, 12);
            f1630a.append(C0416f.f2249N4, 13);
            f1630a.append(C0416f.f2195H4, 14);
            f1630a.append(C0416f.f2168E4, 15);
            f1630a.append(C0416f.f2177F4, 16);
            f1630a.append(C0416f.f2231L4, 17);
            f1630a.append(C0416f.f2267P4, 18);
            f1630a.append(C0416f.f2312U4, 20);
            f1630a.append(C0416f.f2303T4, 21);
            f1630a.append(C0416f.f2321V4, 19);
        }

        /* renamed from: a */
        public static void m26185a(C0345k c0345k, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArray.getIndex(i);
                switch (f1630a.get(index)) {
                    case 1:
                        c0345k.f1615i = typedArray.getFloat(index, c0345k.f1615i);
                        break;
                    case 2:
                        c0345k.f1616j = typedArray.getDimension(index, c0345k.f1616j);
                        break;
                    case 3:
                    case 11:
                    default:
                        Log.e("KeyTimeCycle", "unused attribute 0x" + Integer.toHexString(index) + "   " + f1630a.get(index));
                        break;
                    case 4:
                        c0345k.f1617k = typedArray.getFloat(index, c0345k.f1617k);
                        break;
                    case 5:
                        c0345k.f1618l = typedArray.getFloat(index, c0345k.f1618l);
                        break;
                    case 6:
                        c0345k.f1619m = typedArray.getFloat(index, c0345k.f1619m);
                        break;
                    case 7:
                        c0345k.f1621o = typedArray.getFloat(index, c0345k.f1621o);
                        break;
                    case 8:
                        c0345k.f1620n = typedArray.getFloat(index, c0345k.f1620n);
                        break;
                    case 9:
                        c0345k.f1613g = typedArray.getString(index);
                        break;
                    case 10:
                        if (MotionLayout.f1407x) {
                            int resourceId = typedArray.getResourceId(index, c0345k.f1528c);
                            c0345k.f1528c = resourceId;
                            if (resourceId != -1) {
                                break;
                            }
                            c0345k.f1529d = typedArray.getString(index);
                            break;
                        } else {
                            if (typedArray.peekValue(index).type != 3) {
                                c0345k.f1528c = typedArray.getResourceId(index, c0345k.f1528c);
                                break;
                            }
                            c0345k.f1529d = typedArray.getString(index);
                        }
                    case 12:
                        c0345k.f1527b = typedArray.getInt(index, c0345k.f1527b);
                        break;
                    case 13:
                        c0345k.f1614h = typedArray.getInteger(index, c0345k.f1614h);
                        break;
                    case 14:
                        c0345k.f1622p = typedArray.getFloat(index, c0345k.f1622p);
                        break;
                    case 15:
                        c0345k.f1623q = typedArray.getDimension(index, c0345k.f1623q);
                        break;
                    case 16:
                        c0345k.f1624r = typedArray.getDimension(index, c0345k.f1624r);
                        break;
                    case 17:
                        if (Build.VERSION.SDK_INT >= 21) {
                            c0345k.f1625s = typedArray.getDimension(index, c0345k.f1625s);
                            break;
                        } else {
                            break;
                        }
                    case 18:
                        c0345k.f1626t = typedArray.getFloat(index, c0345k.f1626t);
                        break;
                    case 19:
                        c0345k.f1627u = typedArray.getInt(index, c0345k.f1627u);
                        break;
                    case 20:
                        c0345k.f1628v = typedArray.getFloat(index, c0345k.f1628v);
                        break;
                    case 21:
                        c0345k.f1629w = typedArray.peekValue(index).type == 5 ? typedArray.getDimension(index, c0345k.f1629w) : typedArray.getFloat(index, c0345k.f1629w);
                        break;
                }
            }
        }
    }

    public C0345k() {
        this.f1530e = 3;
        this.f1531f = new HashMap<>();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0086, code lost:
        if (r1.equals("scaleY") == false) goto L9;
     */
    /* renamed from: M */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m26208M(HashMap<String, AbstractC0374s> hashMap) {
        int i;
        float f;
        Iterator<String> it = hashMap.keySet().iterator();
        while (it.hasNext()) {
            String next = it.next();
            AbstractC0374s abstractC0374s = hashMap.get(next);
            char c = 7;
            if (!next.startsWith("CUSTOM")) {
                switch (next.hashCode()) {
                    case -1249320806:
                        if (next.equals("rotationX")) {
                            c = 0;
                            break;
                        }
                        c = 65535;
                        break;
                    case -1249320805:
                        if (next.equals("rotationY")) {
                            c = 1;
                            break;
                        }
                        c = 65535;
                        break;
                    case -1225497657:
                        if (next.equals("translationX")) {
                            c = 2;
                            break;
                        }
                        c = 65535;
                        break;
                    case -1225497656:
                        if (next.equals("translationY")) {
                            c = 3;
                            break;
                        }
                        c = 65535;
                        break;
                    case -1225497655:
                        if (next.equals("translationZ")) {
                            c = 4;
                            break;
                        }
                        c = 65535;
                        break;
                    case -1001078227:
                        if (next.equals("progress")) {
                            c = 5;
                            break;
                        }
                        c = 65535;
                        break;
                    case -908189618:
                        if (next.equals("scaleX")) {
                            c = 6;
                            break;
                        }
                        c = 65535;
                        break;
                    case -908189617:
                        break;
                    case -40300674:
                        if (next.equals("rotation")) {
                            c = '\b';
                            break;
                        }
                        c = 65535;
                        break;
                    case -4379043:
                        if (next.equals("elevation")) {
                            c = '\t';
                            break;
                        }
                        c = 65535;
                        break;
                    case 37232917:
                        if (next.equals("transitionPathRotate")) {
                            c = '\n';
                            break;
                        }
                        c = 65535;
                        break;
                    case 92909918:
                        if (next.equals("alpha")) {
                            c = 11;
                            break;
                        }
                        c = 65535;
                        break;
                    default:
                        c = 65535;
                        break;
                }
                switch (c) {
                    case 0:
                        if (Float.isNaN(this.f1618l)) {
                            break;
                        } else {
                            i = this.f1527b;
                            f = this.f1618l;
                            abstractC0374s.mo26022e(i, f, this.f1628v, this.f1627u, this.f1629w);
                            break;
                        }
                    case 1:
                        if (Float.isNaN(this.f1619m)) {
                            break;
                        } else {
                            i = this.f1527b;
                            f = this.f1619m;
                            abstractC0374s.mo26022e(i, f, this.f1628v, this.f1627u, this.f1629w);
                            break;
                        }
                    case 2:
                        if (Float.isNaN(this.f1623q)) {
                            break;
                        } else {
                            i = this.f1527b;
                            f = this.f1623q;
                            abstractC0374s.mo26022e(i, f, this.f1628v, this.f1627u, this.f1629w);
                            break;
                        }
                    case 3:
                        if (Float.isNaN(this.f1624r)) {
                            break;
                        } else {
                            i = this.f1527b;
                            f = this.f1624r;
                            abstractC0374s.mo26022e(i, f, this.f1628v, this.f1627u, this.f1629w);
                            break;
                        }
                    case 4:
                        if (Float.isNaN(this.f1625s)) {
                            break;
                        } else {
                            i = this.f1527b;
                            f = this.f1625s;
                            abstractC0374s.mo26022e(i, f, this.f1628v, this.f1627u, this.f1629w);
                            break;
                        }
                    case 5:
                        if (Float.isNaN(this.f1626t)) {
                            break;
                        } else {
                            i = this.f1527b;
                            f = this.f1626t;
                            abstractC0374s.mo26022e(i, f, this.f1628v, this.f1627u, this.f1629w);
                            break;
                        }
                    case 6:
                        if (Float.isNaN(this.f1621o)) {
                            break;
                        } else {
                            i = this.f1527b;
                            f = this.f1621o;
                            abstractC0374s.mo26022e(i, f, this.f1628v, this.f1627u, this.f1629w);
                            break;
                        }
                    case 7:
                        if (Float.isNaN(this.f1622p)) {
                            break;
                        } else {
                            i = this.f1527b;
                            f = this.f1622p;
                            abstractC0374s.mo26022e(i, f, this.f1628v, this.f1627u, this.f1629w);
                            break;
                        }
                    case '\b':
                        if (Float.isNaN(this.f1617k)) {
                            break;
                        } else {
                            i = this.f1527b;
                            f = this.f1617k;
                            abstractC0374s.mo26022e(i, f, this.f1628v, this.f1627u, this.f1629w);
                            break;
                        }
                    case '\t':
                        if (Float.isNaN(this.f1616j)) {
                            break;
                        } else {
                            i = this.f1527b;
                            f = this.f1616j;
                            abstractC0374s.mo26022e(i, f, this.f1628v, this.f1627u, this.f1629w);
                            break;
                        }
                    case '\n':
                        if (Float.isNaN(this.f1620n)) {
                            break;
                        } else {
                            i = this.f1527b;
                            f = this.f1620n;
                            abstractC0374s.mo26022e(i, f, this.f1628v, this.f1627u, this.f1629w);
                            break;
                        }
                    case 11:
                        if (Float.isNaN(this.f1615i)) {
                            break;
                        } else {
                            i = this.f1527b;
                            f = this.f1615i;
                            abstractC0374s.mo26022e(i, f, this.f1628v, this.f1627u, this.f1629w);
                            break;
                        }
                    default:
                        Log.e("KeyTimeCycles", "UNKNOWN addValues \"" + next + "\"");
                        break;
                }
            } else {
                C0402a c0402a = this.f1531f.get(next.substring(7));
                if (c0402a != null) {
                    ((AbstractC0374s.C0376b) abstractC0374s).m26020j(this.f1527b, c0402a, this.f1628v, this.f1627u, this.f1629w);
                }
            }
        }
    }

    @Override // androidx.constraintlayout.motion.widget.AbstractC0318c
    /* renamed from: a */
    public void mo26184a(HashMap<String, AbstractC0357r> hashMap) {
        throw new IllegalArgumentException(" KeyTimeCycles do not support SplineSet");
    }

    @Override // androidx.constraintlayout.motion.widget.AbstractC0318c
    /* renamed from: b */
    public void mo26183b(HashSet<String> hashSet) {
        if (!Float.isNaN(this.f1615i)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.f1616j)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.f1617k)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.f1618l)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.f1619m)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.f1623q)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.f1624r)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.f1625s)) {
            hashSet.add("translationZ");
        }
        if (!Float.isNaN(this.f1620n)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.f1621o)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.f1622p)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.f1626t)) {
            hashSet.add("progress");
        }
        if (this.f1531f.size() > 0) {
            Iterator<String> it = this.f1531f.keySet().iterator();
            while (it.hasNext()) {
                hashSet.add("CUSTOM," + it.next());
            }
        }
    }

    @Override // androidx.constraintlayout.motion.widget.AbstractC0318c
    /* renamed from: c */
    public void mo26182c(Context context, AttributeSet attributeSet) {
        C0346a.m26185a(this, context.obtainStyledAttributes(attributeSet, C0416f.f2150C4));
    }

    @Override // androidx.constraintlayout.motion.widget.AbstractC0318c
    /* renamed from: e */
    public void mo26207e(HashMap<String, Integer> hashMap) {
        if (this.f1614h == -1) {
            return;
        }
        if (!Float.isNaN(this.f1615i)) {
            hashMap.put("alpha", Integer.valueOf(this.f1614h));
        }
        if (!Float.isNaN(this.f1616j)) {
            hashMap.put("elevation", Integer.valueOf(this.f1614h));
        }
        if (!Float.isNaN(this.f1617k)) {
            hashMap.put("rotation", Integer.valueOf(this.f1614h));
        }
        if (!Float.isNaN(this.f1618l)) {
            hashMap.put("rotationX", Integer.valueOf(this.f1614h));
        }
        if (!Float.isNaN(this.f1619m)) {
            hashMap.put("rotationY", Integer.valueOf(this.f1614h));
        }
        if (!Float.isNaN(this.f1623q)) {
            hashMap.put("translationX", Integer.valueOf(this.f1614h));
        }
        if (!Float.isNaN(this.f1624r)) {
            hashMap.put("translationY", Integer.valueOf(this.f1614h));
        }
        if (!Float.isNaN(this.f1625s)) {
            hashMap.put("translationZ", Integer.valueOf(this.f1614h));
        }
        if (!Float.isNaN(this.f1620n)) {
            hashMap.put("transitionPathRotate", Integer.valueOf(this.f1614h));
        }
        if (!Float.isNaN(this.f1621o)) {
            hashMap.put("scaleX", Integer.valueOf(this.f1614h));
        }
        if (!Float.isNaN(this.f1621o)) {
            hashMap.put("scaleY", Integer.valueOf(this.f1614h));
        }
        if (!Float.isNaN(this.f1626t)) {
            hashMap.put("progress", Integer.valueOf(this.f1614h));
        }
        if (this.f1531f.size() <= 0) {
            return;
        }
        Iterator<String> it = this.f1531f.keySet().iterator();
        while (it.hasNext()) {
            hashMap.put("CUSTOM," + it.next(), Integer.valueOf(this.f1614h));
        }
    }
}
