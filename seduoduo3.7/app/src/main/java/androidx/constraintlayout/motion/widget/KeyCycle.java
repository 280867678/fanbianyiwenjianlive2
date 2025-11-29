package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import androidx.constraintlayout.widget.C0220R;
import androidx.constraintlayout.widget.ConstraintAttribute;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes.dex */
public class KeyCycle extends Key {

    /* renamed from: g */
    public String f1690g = null;

    /* renamed from: h */
    public int f1691h = 0;

    /* renamed from: i */
    public int f1692i = -1;

    /* renamed from: j */
    public float f1693j = Float.NaN;

    /* renamed from: k */
    public float f1694k = 0.0f;

    /* renamed from: l */
    public float f1695l = Float.NaN;

    /* renamed from: m */
    public int f1696m = -1;

    /* renamed from: n */
    public float f1697n = Float.NaN;

    /* renamed from: o */
    public float f1698o = Float.NaN;

    /* renamed from: p */
    public float f1699p = Float.NaN;

    /* renamed from: q */
    public float f1700q = Float.NaN;

    /* renamed from: r */
    public float f1701r = Float.NaN;

    /* renamed from: s */
    public float f1702s = Float.NaN;

    /* renamed from: t */
    public float f1703t = Float.NaN;

    /* renamed from: u */
    public float f1704u = Float.NaN;

    /* renamed from: v */
    public float f1705v = Float.NaN;

    /* renamed from: w */
    public float f1706w = Float.NaN;

    /* renamed from: x */
    public float f1707x = Float.NaN;

    /* loaded from: classes.dex */
    private static class Loader {

        /* renamed from: a */
        public static SparseIntArray f1708a = new SparseIntArray();

        static {
            f1708a.append(C0220R.styleable.KeyCycle_motionTarget, 1);
            f1708a.append(C0220R.styleable.KeyCycle_framePosition, 2);
            f1708a.append(C0220R.styleable.KeyCycle_transitionEasing, 3);
            f1708a.append(C0220R.styleable.KeyCycle_curveFit, 4);
            f1708a.append(C0220R.styleable.KeyCycle_waveShape, 5);
            f1708a.append(C0220R.styleable.KeyCycle_wavePeriod, 6);
            f1708a.append(C0220R.styleable.KeyCycle_waveOffset, 7);
            f1708a.append(C0220R.styleable.KeyCycle_waveVariesBy, 8);
            f1708a.append(C0220R.styleable.KeyCycle_android_alpha, 9);
            f1708a.append(C0220R.styleable.KeyCycle_android_elevation, 10);
            f1708a.append(C0220R.styleable.KeyCycle_android_rotation, 11);
            f1708a.append(C0220R.styleable.KeyCycle_android_rotationX, 12);
            f1708a.append(C0220R.styleable.KeyCycle_android_rotationY, 13);
            f1708a.append(C0220R.styleable.KeyCycle_transitionPathRotate, 14);
            f1708a.append(C0220R.styleable.KeyCycle_android_scaleX, 15);
            f1708a.append(C0220R.styleable.KeyCycle_android_scaleY, 16);
            f1708a.append(C0220R.styleable.KeyCycle_android_translationX, 17);
            f1708a.append(C0220R.styleable.KeyCycle_android_translationY, 18);
            f1708a.append(C0220R.styleable.KeyCycle_android_translationZ, 19);
            f1708a.append(C0220R.styleable.KeyCycle_motionProgress, 20);
        }

        /* renamed from: b */
        public static void m41284b(KeyCycle keyCycle, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArray.getIndex(i);
                switch (f1708a.get(index)) {
                    case 1:
                        if (!MotionLayout.f1851y) {
                            if (typedArray.peekValue(index).type == 3) {
                                keyCycle.f1668d = typedArray.getString(index);
                                break;
                            } else {
                                keyCycle.f1667c = typedArray.getResourceId(index, keyCycle.f1667c);
                                break;
                            }
                        } else {
                            keyCycle.f1667c = typedArray.getResourceId(index, keyCycle.f1667c);
                            if (keyCycle.f1667c == -1) {
                                keyCycle.f1668d = typedArray.getString(index);
                                break;
                            } else {
                                break;
                            }
                        }
                    case 2:
                        keyCycle.f1666b = typedArray.getInt(index, keyCycle.f1666b);
                        break;
                    case 3:
                        keyCycle.f1690g = typedArray.getString(index);
                        break;
                    case 4:
                        keyCycle.f1691h = typedArray.getInteger(index, keyCycle.f1691h);
                        break;
                    case 5:
                        keyCycle.f1692i = typedArray.getInt(index, keyCycle.f1692i);
                        break;
                    case 6:
                        keyCycle.f1693j = typedArray.getFloat(index, keyCycle.f1693j);
                        break;
                    case 7:
                        if (typedArray.peekValue(index).type == 5) {
                            keyCycle.f1694k = typedArray.getDimension(index, keyCycle.f1694k);
                            break;
                        } else {
                            keyCycle.f1694k = typedArray.getFloat(index, keyCycle.f1694k);
                            break;
                        }
                    case 8:
                        keyCycle.f1696m = typedArray.getInt(index, keyCycle.f1696m);
                        break;
                    case 9:
                        keyCycle.f1697n = typedArray.getFloat(index, keyCycle.f1697n);
                        break;
                    case 10:
                        keyCycle.f1698o = typedArray.getDimension(index, keyCycle.f1698o);
                        break;
                    case 11:
                        keyCycle.f1699p = typedArray.getFloat(index, keyCycle.f1699p);
                        break;
                    case 12:
                        keyCycle.f1701r = typedArray.getFloat(index, keyCycle.f1701r);
                        break;
                    case 13:
                        keyCycle.f1702s = typedArray.getFloat(index, keyCycle.f1702s);
                        break;
                    case 14:
                        keyCycle.f1700q = typedArray.getFloat(index, keyCycle.f1700q);
                        break;
                    case 15:
                        keyCycle.f1703t = typedArray.getFloat(index, keyCycle.f1703t);
                        break;
                    case 16:
                        keyCycle.f1704u = typedArray.getFloat(index, keyCycle.f1704u);
                        break;
                    case 17:
                        keyCycle.f1705v = typedArray.getDimension(index, keyCycle.f1705v);
                        break;
                    case 18:
                        keyCycle.f1706w = typedArray.getDimension(index, keyCycle.f1706w);
                        break;
                    case 19:
                        if (Build.VERSION.SDK_INT >= 21) {
                            keyCycle.f1707x = typedArray.getDimension(index, keyCycle.f1707x);
                            break;
                        } else {
                            break;
                        }
                    case 20:
                        keyCycle.f1695l = typedArray.getFloat(index, keyCycle.f1695l);
                        break;
                    default:
                        Log.e("KeyCycle", "unused attribute 0x" + Integer.toHexString(index) + "   " + f1708a.get(index));
                        break;
                }
            }
        }
    }

    public KeyCycle() {
        this.f1669e = 4;
        this.f1670f = new HashMap<>();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: b */
    public float m41315b(String str) {
        char c;
        switch (str.hashCode()) {
            case -1249320806:
                if (str.equals("rotationX")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case -1249320805:
                if (str.equals("rotationY")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case -1225497657:
                if (str.equals("translationX")) {
                    c = '\b';
                    break;
                }
                c = 65535;
                break;
            case -1225497656:
                if (str.equals("translationY")) {
                    c = '\t';
                    break;
                }
                c = 65535;
                break;
            case -1225497655:
                if (str.equals("translationZ")) {
                    c = '\n';
                    break;
                }
                c = 65535;
                break;
            case -1001078227:
                if (str.equals("progress")) {
                    c = '\f';
                    break;
                }
                c = 65535;
                break;
            case -908189618:
                if (str.equals("scaleX")) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            case -908189617:
                if (str.equals("scaleY")) {
                    c = 7;
                    break;
                }
                c = 65535;
                break;
            case -40300674:
                if (str.equals("rotation")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case -4379043:
                if (str.equals("elevation")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 37232917:
                if (str.equals("transitionPathRotate")) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case 92909918:
                if (str.equals("alpha")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 156108012:
                if (str.equals("waveOffset")) {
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
                return this.f1697n;
            case 1:
                return this.f1698o;
            case 2:
                return this.f1699p;
            case 3:
                return this.f1701r;
            case 4:
                return this.f1702s;
            case 5:
                return this.f1700q;
            case 6:
                return this.f1703t;
            case 7:
                return this.f1704u;
            case '\b':
                return this.f1705v;
            case '\t':
                return this.f1706w;
            case '\n':
                return this.f1707x;
            case 11:
                return this.f1694k;
            case '\f':
                return this.f1695l;
            default:
                Log.v("WARNING! KeyCycle", "  UNKNOWN  " + str);
                return Float.NaN;
        }
    }

    /* renamed from: c */
    public void m41311c(HashMap<String, KeyCycleOscillator> hashMap) {
        for (String str : hashMap.keySet()) {
            if (str.startsWith("CUSTOM")) {
                ConstraintAttribute constraintAttribute = this.f1670f.get(str.substring(7));
                if (constraintAttribute != null && constraintAttribute.m40554a() == ConstraintAttribute.AttributeType.FLOAT_TYPE) {
                    hashMap.get(str).m41280a(this.f1666b, this.f1692i, this.f1696m, this.f1693j, this.f1694k, constraintAttribute.m40546b(), constraintAttribute);
                }
            }
            float b = m41315b(str);
            if (!Float.isNaN(b)) {
                hashMap.get(str).m41281a(this.f1666b, this.f1692i, this.f1696m, this.f1693j, this.f1694k, b);
            }
        }
    }

    @Override // androidx.constraintlayout.motion.widget.Key
    /* renamed from: a */
    public void mo41227a(Context context, AttributeSet attributeSet) {
        Loader.m41284b(this, context.obtainStyledAttributes(attributeSet, C0220R.styleable.KeyCycle));
    }

    @Override // androidx.constraintlayout.motion.widget.Key
    /* renamed from: a */
    public void mo41219a(HashSet<String> hashSet) {
        if (!Float.isNaN(this.f1697n)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.f1698o)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.f1699p)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.f1701r)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.f1702s)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.f1703t)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.f1704u)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.f1700q)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.f1705v)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.f1706w)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.f1707x)) {
            hashSet.add("translationZ");
        }
        if (this.f1670f.size() > 0) {
            Iterator<String> it = this.f1670f.keySet().iterator();
            while (it.hasNext()) {
                hashSet.add("CUSTOM," + it.next());
            }
        }
    }

    @Override // androidx.constraintlayout.motion.widget.Key
    /* renamed from: a */
    public void mo41220a(HashMap<String, SplineSet> hashMap) {
        Debug.m41358a("KeyCycle", "add " + hashMap.size() + " values", 2);
        for (String str : hashMap.keySet()) {
            SplineSet splineSet = hashMap.get(str);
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
                        c = '\b';
                        break;
                    }
                    break;
                case -1225497656:
                    if (str.equals("translationY")) {
                        c = '\t';
                        break;
                    }
                    break;
                case -1225497655:
                    if (str.equals("translationZ")) {
                        c = '\n';
                        break;
                    }
                    break;
                case -1001078227:
                    if (str.equals("progress")) {
                        c = '\f';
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
                        c = 5;
                        break;
                    }
                    break;
                case 92909918:
                    if (str.equals("alpha")) {
                        c = 0;
                        break;
                    }
                    break;
                case 156108012:
                    if (str.equals("waveOffset")) {
                        c = 11;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    splineSet.mo40989a(this.f1666b, this.f1697n);
                    break;
                case 1:
                    splineSet.mo40989a(this.f1666b, this.f1698o);
                    break;
                case 2:
                    splineSet.mo40989a(this.f1666b, this.f1699p);
                    break;
                case 3:
                    splineSet.mo40989a(this.f1666b, this.f1701r);
                    break;
                case 4:
                    splineSet.mo40989a(this.f1666b, this.f1702s);
                    break;
                case 5:
                    splineSet.mo40989a(this.f1666b, this.f1700q);
                    break;
                case 6:
                    splineSet.mo40989a(this.f1666b, this.f1703t);
                    break;
                case 7:
                    splineSet.mo40989a(this.f1666b, this.f1704u);
                    break;
                case '\b':
                    splineSet.mo40989a(this.f1666b, this.f1705v);
                    break;
                case '\t':
                    splineSet.mo40989a(this.f1666b, this.f1706w);
                    break;
                case '\n':
                    splineSet.mo40989a(this.f1666b, this.f1707x);
                    break;
                case 11:
                    splineSet.mo40989a(this.f1666b, this.f1694k);
                    break;
                case '\f':
                    splineSet.mo40989a(this.f1666b, this.f1695l);
                    break;
                default:
                    Log.v("WARNING KeyCycle", "  UNKNOWN  " + str);
                    break;
            }
        }
    }
}
