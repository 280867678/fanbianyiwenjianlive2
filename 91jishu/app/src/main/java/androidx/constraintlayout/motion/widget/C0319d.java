package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import androidx.constraintlayout.motion.widget.AbstractC0357r;
import androidx.constraintlayout.widget.C0402a;
import androidx.constraintlayout.widget.C0416f;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* renamed from: androidx.constraintlayout.motion.widget.d */
/* loaded from: classes.dex */
public class C0319d extends AbstractC0318c {

    /* renamed from: g */
    private String f1532g;

    /* renamed from: h */
    private int f1533h = -1;

    /* renamed from: i */
    private boolean f1534i = false;

    /* renamed from: j */
    private float f1535j = Float.NaN;

    /* renamed from: k */
    private float f1536k = Float.NaN;

    /* renamed from: l */
    private float f1537l = Float.NaN;

    /* renamed from: m */
    private float f1538m = Float.NaN;

    /* renamed from: n */
    private float f1539n = Float.NaN;

    /* renamed from: o */
    private float f1540o = Float.NaN;

    /* renamed from: p */
    private float f1541p = Float.NaN;

    /* renamed from: q */
    private float f1542q = Float.NaN;

    /* renamed from: r */
    private float f1543r = Float.NaN;

    /* renamed from: s */
    private float f1544s = Float.NaN;

    /* renamed from: t */
    private float f1545t = Float.NaN;

    /* renamed from: u */
    private float f1546u = Float.NaN;

    /* renamed from: v */
    private float f1547v = Float.NaN;

    /* renamed from: w */
    private float f1548w = Float.NaN;

    /* renamed from: androidx.constraintlayout.motion.widget.d$a */
    /* loaded from: classes.dex */
    private static class C0320a {

        /* renamed from: a */
        private static SparseIntArray f1549a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f1549a = sparseIntArray;
            sparseIntArray.append(C0416f.f2149C3, 1);
            f1549a.append(C0416f.f2248N3, 2);
            f1549a.append(C0416f.f2212J3, 4);
            f1549a.append(C0416f.f2221K3, 5);
            f1549a.append(C0416f.f2230L3, 6);
            f1549a.append(C0416f.f2158D3, 19);
            f1549a.append(C0416f.f2167E3, 20);
            f1549a.append(C0416f.f2194H3, 7);
            f1549a.append(C0416f.f2302T3, 8);
            f1549a.append(C0416f.f2293S3, 9);
            f1549a.append(C0416f.f2284R3, 10);
            f1549a.append(C0416f.f2266P3, 12);
            f1549a.append(C0416f.f2257O3, 13);
            f1549a.append(C0416f.f2203I3, 14);
            f1549a.append(C0416f.f2176F3, 15);
            f1549a.append(C0416f.f2185G3, 16);
            f1549a.append(C0416f.f2239M3, 17);
            f1549a.append(C0416f.f2275Q3, 18);
        }

        /* renamed from: a */
        public static void m25246a(C0319d c0319d, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArray.getIndex(i);
                switch (f1549a.get(index)) {
                    case 1:
                        c0319d.f1535j = typedArray.getFloat(index, c0319d.f1535j);
                        break;
                    case 2:
                        c0319d.f1536k = typedArray.getDimension(index, c0319d.f1536k);
                        break;
                    case 3:
                    case 11:
                    default:
                        Log.e("KeyAttribute", "unused attribute 0x" + Integer.toHexString(index) + "   " + f1549a.get(index));
                        break;
                    case 4:
                        c0319d.f1537l = typedArray.getFloat(index, c0319d.f1537l);
                        break;
                    case 5:
                        c0319d.f1538m = typedArray.getFloat(index, c0319d.f1538m);
                        break;
                    case 6:
                        c0319d.f1539n = typedArray.getFloat(index, c0319d.f1539n);
                        break;
                    case 7:
                        c0319d.f1543r = typedArray.getFloat(index, c0319d.f1543r);
                        break;
                    case 8:
                        c0319d.f1542q = typedArray.getFloat(index, c0319d.f1542q);
                        break;
                    case 9:
                        c0319d.f1532g = typedArray.getString(index);
                        break;
                    case 10:
                        if (MotionLayout.f1407x) {
                            int resourceId = typedArray.getResourceId(index, c0319d.f1528c);
                            c0319d.f1528c = resourceId;
                            if (resourceId != -1) {
                                break;
                            }
                            c0319d.f1529d = typedArray.getString(index);
                            break;
                        } else {
                            if (typedArray.peekValue(index).type != 3) {
                                c0319d.f1528c = typedArray.getResourceId(index, c0319d.f1528c);
                                break;
                            }
                            c0319d.f1529d = typedArray.getString(index);
                        }
                    case 12:
                        c0319d.f1527b = typedArray.getInt(index, c0319d.f1527b);
                        break;
                    case 13:
                        c0319d.f1533h = typedArray.getInteger(index, c0319d.f1533h);
                        break;
                    case 14:
                        c0319d.f1544s = typedArray.getFloat(index, c0319d.f1544s);
                        break;
                    case 15:
                        c0319d.f1545t = typedArray.getDimension(index, c0319d.f1545t);
                        break;
                    case 16:
                        c0319d.f1546u = typedArray.getDimension(index, c0319d.f1546u);
                        break;
                    case 17:
                        if (Build.VERSION.SDK_INT >= 21) {
                            c0319d.f1547v = typedArray.getDimension(index, c0319d.f1547v);
                            break;
                        } else {
                            break;
                        }
                    case 18:
                        c0319d.f1548w = typedArray.getFloat(index, c0319d.f1548w);
                        break;
                    case 19:
                        c0319d.f1540o = typedArray.getDimension(index, c0319d.f1540o);
                        break;
                    case 20:
                        c0319d.f1541p = typedArray.getDimension(index, c0319d.f1541p);
                        break;
                }
            }
        }
    }

    public C0319d() {
        this.f1530e = 1;
        this.f1531f = new HashMap<>();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x0097, code lost:
        if (r1.equals("scaleY") == false) goto L9;
     */
    @Override // androidx.constraintlayout.motion.widget.AbstractC0318c
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo25149a(HashMap<String, AbstractC0357r> hashMap) {
        int i;
        float f;
        Iterator<String> it = hashMap.keySet().iterator();
        while (it.hasNext()) {
            String next = it.next();
            AbstractC0357r abstractC0357r = hashMap.get(next);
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
                    case -760884510:
                        if (next.equals("transformPivotX")) {
                            c = '\b';
                            break;
                        }
                        c = 65535;
                        break;
                    case -760884509:
                        if (next.equals("transformPivotY")) {
                            c = '\t';
                            break;
                        }
                        c = 65535;
                        break;
                    case -40300674:
                        if (next.equals("rotation")) {
                            c = '\n';
                            break;
                        }
                        c = 65535;
                        break;
                    case -4379043:
                        if (next.equals("elevation")) {
                            c = 11;
                            break;
                        }
                        c = 65535;
                        break;
                    case 37232917:
                        if (next.equals("transitionPathRotate")) {
                            c = '\f';
                            break;
                        }
                        c = 65535;
                        break;
                    case 92909918:
                        if (next.equals("alpha")) {
                            c = '\r';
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
                        if (Float.isNaN(this.f1538m)) {
                            break;
                        } else {
                            i = this.f1527b;
                            f = this.f1538m;
                            abstractC0357r.mo25001e(i, f);
                            break;
                        }
                    case 1:
                        if (Float.isNaN(this.f1539n)) {
                            break;
                        } else {
                            i = this.f1527b;
                            f = this.f1539n;
                            abstractC0357r.mo25001e(i, f);
                            break;
                        }
                    case 2:
                        if (Float.isNaN(this.f1545t)) {
                            break;
                        } else {
                            i = this.f1527b;
                            f = this.f1545t;
                            abstractC0357r.mo25001e(i, f);
                            break;
                        }
                    case 3:
                        if (Float.isNaN(this.f1546u)) {
                            break;
                        } else {
                            i = this.f1527b;
                            f = this.f1546u;
                            abstractC0357r.mo25001e(i, f);
                            break;
                        }
                    case 4:
                        if (Float.isNaN(this.f1547v)) {
                            break;
                        } else {
                            i = this.f1527b;
                            f = this.f1547v;
                            abstractC0357r.mo25001e(i, f);
                            break;
                        }
                    case 5:
                        if (Float.isNaN(this.f1548w)) {
                            break;
                        } else {
                            i = this.f1527b;
                            f = this.f1548w;
                            abstractC0357r.mo25001e(i, f);
                            break;
                        }
                    case 6:
                        if (Float.isNaN(this.f1543r)) {
                            break;
                        } else {
                            i = this.f1527b;
                            f = this.f1543r;
                            abstractC0357r.mo25001e(i, f);
                            break;
                        }
                    case 7:
                        if (Float.isNaN(this.f1544s)) {
                            break;
                        } else {
                            i = this.f1527b;
                            f = this.f1544s;
                            abstractC0357r.mo25001e(i, f);
                            break;
                        }
                    case '\b':
                        if (Float.isNaN(this.f1538m)) {
                            break;
                        } else {
                            i = this.f1527b;
                            f = this.f1540o;
                            abstractC0357r.mo25001e(i, f);
                            break;
                        }
                    case '\t':
                        if (Float.isNaN(this.f1539n)) {
                            break;
                        } else {
                            i = this.f1527b;
                            f = this.f1541p;
                            abstractC0357r.mo25001e(i, f);
                            break;
                        }
                    case '\n':
                        if (Float.isNaN(this.f1537l)) {
                            break;
                        } else {
                            i = this.f1527b;
                            f = this.f1537l;
                            abstractC0357r.mo25001e(i, f);
                            break;
                        }
                    case 11:
                        if (Float.isNaN(this.f1536k)) {
                            break;
                        } else {
                            i = this.f1527b;
                            f = this.f1536k;
                            abstractC0357r.mo25001e(i, f);
                            break;
                        }
                    case '\f':
                        if (Float.isNaN(this.f1542q)) {
                            break;
                        } else {
                            i = this.f1527b;
                            f = this.f1542q;
                            abstractC0357r.mo25001e(i, f);
                            break;
                        }
                    case '\r':
                        if (Float.isNaN(this.f1535j)) {
                            break;
                        } else {
                            i = this.f1527b;
                            f = this.f1535j;
                            abstractC0357r.mo25001e(i, f);
                            break;
                        }
                    default:
                        Log.v("KeyAttributes", "UNKNOWN addValues \"" + next + "\"");
                        break;
                }
            } else {
                C0402a c0402a = this.f1531f.get(next.substring(7));
                if (c0402a != null) {
                    ((AbstractC0357r.C0359b) abstractC0357r).m24999i(this.f1527b, c0402a);
                }
            }
        }
    }

    @Override // androidx.constraintlayout.motion.widget.AbstractC0318c
    /* renamed from: b */
    public void mo25148b(HashSet<String> hashSet) {
        if (!Float.isNaN(this.f1535j)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.f1536k)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.f1537l)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.f1538m)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.f1539n)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.f1540o)) {
            hashSet.add("transformPivotX");
        }
        if (!Float.isNaN(this.f1541p)) {
            hashSet.add("transformPivotY");
        }
        if (!Float.isNaN(this.f1545t)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.f1546u)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.f1547v)) {
            hashSet.add("translationZ");
        }
        if (!Float.isNaN(this.f1542q)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.f1543r)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.f1544s)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.f1548w)) {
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
    public void mo25147c(Context context, AttributeSet attributeSet) {
        C0320a.m25246a(this, context.obtainStyledAttributes(attributeSet, C0416f.f2140B3));
    }

    @Override // androidx.constraintlayout.motion.widget.AbstractC0318c
    /* renamed from: e */
    public void mo25172e(HashMap<String, Integer> hashMap) {
        if (this.f1533h == -1) {
            return;
        }
        if (!Float.isNaN(this.f1535j)) {
            hashMap.put("alpha", Integer.valueOf(this.f1533h));
        }
        if (!Float.isNaN(this.f1536k)) {
            hashMap.put("elevation", Integer.valueOf(this.f1533h));
        }
        if (!Float.isNaN(this.f1537l)) {
            hashMap.put("rotation", Integer.valueOf(this.f1533h));
        }
        if (!Float.isNaN(this.f1538m)) {
            hashMap.put("rotationX", Integer.valueOf(this.f1533h));
        }
        if (!Float.isNaN(this.f1539n)) {
            hashMap.put("rotationY", Integer.valueOf(this.f1533h));
        }
        if (!Float.isNaN(this.f1540o)) {
            hashMap.put("transformPivotX", Integer.valueOf(this.f1533h));
        }
        if (!Float.isNaN(this.f1541p)) {
            hashMap.put("transformPivotY", Integer.valueOf(this.f1533h));
        }
        if (!Float.isNaN(this.f1545t)) {
            hashMap.put("translationX", Integer.valueOf(this.f1533h));
        }
        if (!Float.isNaN(this.f1546u)) {
            hashMap.put("translationY", Integer.valueOf(this.f1533h));
        }
        if (!Float.isNaN(this.f1547v)) {
            hashMap.put("translationZ", Integer.valueOf(this.f1533h));
        }
        if (!Float.isNaN(this.f1542q)) {
            hashMap.put("transitionPathRotate", Integer.valueOf(this.f1533h));
        }
        if (!Float.isNaN(this.f1543r)) {
            hashMap.put("scaleX", Integer.valueOf(this.f1533h));
        }
        if (!Float.isNaN(this.f1544s)) {
            hashMap.put("scaleY", Integer.valueOf(this.f1533h));
        }
        if (!Float.isNaN(this.f1548w)) {
            hashMap.put("progress", Integer.valueOf(this.f1533h));
        }
        if (this.f1531f.size() <= 0) {
            return;
        }
        Iterator<String> it = this.f1531f.keySet().iterator();
        while (it.hasNext()) {
            hashMap.put("CUSTOM," + it.next(), Integer.valueOf(this.f1533h));
        }
    }
}
