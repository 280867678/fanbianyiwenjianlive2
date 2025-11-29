package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import androidx.constraintlayout.widget.C0416R;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.core.app.NotificationCompat;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* renamed from: androidx.constraintlayout.motion.widget.h */
/* loaded from: classes.dex */
public class KeyCycle extends Key {

    /* renamed from: A */
    private static final String f2259A = "KeyCycle";

    /* renamed from: y */
    static final String f2260y = "KeyCycle";

    /* renamed from: z */
    public static final int f2261z = 4;

    /* renamed from: B */
    private String f2262B = null;

    /* renamed from: C */
    private int f2263C = 0;

    /* renamed from: D */
    private int f2264D = -1;

    /* renamed from: E */
    private float f2265E = Float.NaN;

    /* renamed from: F */
    private float f2266F = 0.0f;

    /* renamed from: G */
    private float f2267G = Float.NaN;

    /* renamed from: H */
    private int f2268H = -1;

    /* renamed from: I */
    private float f2269I = Float.NaN;

    /* renamed from: J */
    private float f2270J = Float.NaN;

    /* renamed from: K */
    private float f2271K = Float.NaN;

    /* renamed from: L */
    private float f2272L = Float.NaN;

    /* renamed from: M */
    private float f2273M = Float.NaN;

    /* renamed from: N */
    private float f2274N = Float.NaN;

    /* renamed from: O */
    private float f2275O = Float.NaN;

    /* renamed from: P */
    private float f2276P = Float.NaN;

    /* renamed from: Q */
    private float f2277Q = Float.NaN;

    /* renamed from: R */
    private float f2278R = Float.NaN;

    /* renamed from: S */
    private float f2279S = Float.NaN;

    public KeyCycle() {
        this.f2217e = 4;
        this.f2218f = new HashMap<>();
    }

    @Override // androidx.constraintlayout.motion.widget.Key
    /* renamed from: a */
    public void mo41717a(Context context, AttributeSet attributeSet) {
        C0321a.m41797b(this, context.obtainStyledAttributes(attributeSet, C0416R.styleable.KeyCycle));
    }

    @Override // androidx.constraintlayout.motion.widget.Key
    /* renamed from: a */
    public void mo41708a(HashSet<String> hashSet) {
        if (!Float.isNaN(this.f2269I)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.f2270J)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.f2271K)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.f2273M)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.f2274N)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.f2275O)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.f2276P)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.f2272L)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.f2277Q)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.f2278R)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.f2279S)) {
            hashSet.add("translationZ");
        }
        if (this.f2218f.size() > 0) {
            Iterator<String> it = this.f2218f.keySet().iterator();
            while (it.hasNext()) {
                hashSet.add("CUSTOM," + it.next());
            }
        }
    }

    /* renamed from: c */
    public void m41824c(HashMap<String, KeyCycleOscillator> hashMap) {
        for (String str : hashMap.keySet()) {
            if (str.startsWith("CUSTOM")) {
                ConstraintAttribute constraintAttribute = this.f2218f.get(str.substring(7));
                if (constraintAttribute != null && constraintAttribute.m40728a() == ConstraintAttribute.AttributeType.FLOAT_TYPE) {
                    hashMap.get(str).m41793a(this.f2214b, this.f2264D, this.f2268H, this.f2265E, this.f2266F, constraintAttribute.m40714c(), constraintAttribute);
                }
            } else {
                float b = m41828b(str);
                if (!Float.isNaN(b)) {
                    hashMap.get(str).m41794a(this.f2214b, this.f2264D, this.f2268H, this.f2265E, this.f2266F, b);
                }
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: b */
    public float m41828b(String str) {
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
                if (str.equals(NotificationCompat.f4168al)) {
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
                return this.f2269I;
            case 1:
                return this.f2270J;
            case 2:
                return this.f2271K;
            case 3:
                return this.f2273M;
            case 4:
                return this.f2274N;
            case 5:
                return this.f2272L;
            case 6:
                return this.f2275O;
            case 7:
                return this.f2276P;
            case '\b':
                return this.f2277Q;
            case '\t':
                return this.f2278R;
            case '\n':
                return this.f2279S;
            case 11:
                return this.f2266F;
            case '\f':
                return this.f2267G;
            default:
                Log.v("KeyCycle", "WARNING! KeyCycle UNKNOWN  " + str);
                return Float.NaN;
        }
    }

    @Override // androidx.constraintlayout.motion.widget.Key
    /* renamed from: a */
    public void mo41709a(HashMap<String, SplineSet> hashMap) {
        Debug.m41900a("KeyCycle", "add " + hashMap.size() + " values", 2);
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
                    if (str.equals(NotificationCompat.f4168al)) {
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
                    uVar.mo41512a(this.f2214b, this.f2269I);
                    break;
                case 1:
                    uVar.mo41512a(this.f2214b, this.f2270J);
                    break;
                case 2:
                    uVar.mo41512a(this.f2214b, this.f2271K);
                    break;
                case 3:
                    uVar.mo41512a(this.f2214b, this.f2273M);
                    break;
                case 4:
                    uVar.mo41512a(this.f2214b, this.f2274N);
                    break;
                case 5:
                    uVar.mo41512a(this.f2214b, this.f2272L);
                    break;
                case 6:
                    uVar.mo41512a(this.f2214b, this.f2275O);
                    break;
                case 7:
                    uVar.mo41512a(this.f2214b, this.f2276P);
                    break;
                case '\b':
                    uVar.mo41512a(this.f2214b, this.f2277Q);
                    break;
                case '\t':
                    uVar.mo41512a(this.f2214b, this.f2278R);
                    break;
                case '\n':
                    uVar.mo41512a(this.f2214b, this.f2279S);
                    break;
                case 11:
                    uVar.mo41512a(this.f2214b, this.f2266F);
                    break;
                case '\f':
                    uVar.mo41512a(this.f2214b, this.f2267G);
                    break;
                default:
                    Log.v("KeyCycle", "WARNING KeyCycle UNKNOWN  " + str);
                    break;
            }
        }
    }

    /* compiled from: KeyCycle.java */
    /* renamed from: androidx.constraintlayout.motion.widget.h$a */
    /* loaded from: classes.dex */
    private static class C0321a {

        /* renamed from: a */
        private static final int f2280a = 1;

        /* renamed from: b */
        private static final int f2281b = 2;

        /* renamed from: c */
        private static final int f2282c = 3;

        /* renamed from: d */
        private static final int f2283d = 4;

        /* renamed from: e */
        private static final int f2284e = 5;

        /* renamed from: f */
        private static final int f2285f = 6;

        /* renamed from: g */
        private static final int f2286g = 7;

        /* renamed from: h */
        private static final int f2287h = 8;

        /* renamed from: i */
        private static final int f2288i = 9;

        /* renamed from: j */
        private static final int f2289j = 10;

        /* renamed from: k */
        private static final int f2290k = 11;

        /* renamed from: l */
        private static final int f2291l = 12;

        /* renamed from: m */
        private static final int f2292m = 13;

        /* renamed from: n */
        private static final int f2293n = 14;

        /* renamed from: o */
        private static final int f2294o = 15;

        /* renamed from: p */
        private static final int f2295p = 16;

        /* renamed from: q */
        private static final int f2296q = 17;

        /* renamed from: r */
        private static final int f2297r = 18;

        /* renamed from: s */
        private static final int f2298s = 19;

        /* renamed from: t */
        private static final int f2299t = 20;

        /* renamed from: u */
        private static SparseIntArray f2300u = new SparseIntArray();

        private C0321a() {
        }

        static {
            f2300u.append(C0416R.styleable.KeyCycle_motionTarget, 1);
            f2300u.append(C0416R.styleable.KeyCycle_framePosition, 2);
            f2300u.append(C0416R.styleable.KeyCycle_transitionEasing, 3);
            f2300u.append(C0416R.styleable.KeyCycle_curveFit, 4);
            f2300u.append(C0416R.styleable.KeyCycle_waveShape, 5);
            f2300u.append(C0416R.styleable.KeyCycle_wavePeriod, 6);
            f2300u.append(C0416R.styleable.KeyCycle_waveOffset, 7);
            f2300u.append(C0416R.styleable.KeyCycle_waveVariesBy, 8);
            f2300u.append(C0416R.styleable.KeyCycle_android_alpha, 9);
            f2300u.append(C0416R.styleable.KeyCycle_android_elevation, 10);
            f2300u.append(C0416R.styleable.KeyCycle_android_rotation, 11);
            f2300u.append(C0416R.styleable.KeyCycle_android_rotationX, 12);
            f2300u.append(C0416R.styleable.KeyCycle_android_rotationY, 13);
            f2300u.append(C0416R.styleable.KeyCycle_transitionPathRotate, 14);
            f2300u.append(C0416R.styleable.KeyCycle_android_scaleX, 15);
            f2300u.append(C0416R.styleable.KeyCycle_android_scaleY, 16);
            f2300u.append(C0416R.styleable.KeyCycle_android_translationX, 17);
            f2300u.append(C0416R.styleable.KeyCycle_android_translationY, 18);
            f2300u.append(C0416R.styleable.KeyCycle_android_translationZ, 19);
            f2300u.append(C0416R.styleable.KeyCycle_motionProgress, 20);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public static void m41797b(KeyCycle hVar, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArray.getIndex(i);
                switch (f2300u.get(index)) {
                    case 1:
                        if (!MotionLayout.f2063h) {
                            if (typedArray.peekValue(index).type == 3) {
                                hVar.f2216d = typedArray.getString(index);
                                break;
                            } else {
                                hVar.f2215c = typedArray.getResourceId(index, hVar.f2215c);
                                break;
                            }
                        } else {
                            hVar.f2215c = typedArray.getResourceId(index, hVar.f2215c);
                            if (hVar.f2215c == -1) {
                                hVar.f2216d = typedArray.getString(index);
                                break;
                            } else {
                                break;
                            }
                        }
                    case 2:
                        hVar.f2214b = typedArray.getInt(index, hVar.f2214b);
                        break;
                    case 3:
                        hVar.f2262B = typedArray.getString(index);
                        break;
                    case 4:
                        hVar.f2263C = typedArray.getInteger(index, hVar.f2263C);
                        break;
                    case 5:
                        hVar.f2264D = typedArray.getInt(index, hVar.f2264D);
                        break;
                    case 6:
                        hVar.f2265E = typedArray.getFloat(index, hVar.f2265E);
                        break;
                    case 7:
                        if (typedArray.peekValue(index).type == 5) {
                            hVar.f2266F = typedArray.getDimension(index, hVar.f2266F);
                            break;
                        } else {
                            hVar.f2266F = typedArray.getFloat(index, hVar.f2266F);
                            break;
                        }
                    case 8:
                        hVar.f2268H = typedArray.getInt(index, hVar.f2268H);
                        break;
                    case 9:
                        hVar.f2269I = typedArray.getFloat(index, hVar.f2269I);
                        break;
                    case 10:
                        hVar.f2270J = typedArray.getDimension(index, hVar.f2270J);
                        break;
                    case 11:
                        hVar.f2271K = typedArray.getFloat(index, hVar.f2271K);
                        break;
                    case 12:
                        hVar.f2273M = typedArray.getFloat(index, hVar.f2273M);
                        break;
                    case 13:
                        hVar.f2274N = typedArray.getFloat(index, hVar.f2274N);
                        break;
                    case 14:
                        hVar.f2272L = typedArray.getFloat(index, hVar.f2272L);
                        break;
                    case 15:
                        hVar.f2275O = typedArray.getFloat(index, hVar.f2275O);
                        break;
                    case 16:
                        hVar.f2276P = typedArray.getFloat(index, hVar.f2276P);
                        break;
                    case 17:
                        hVar.f2277Q = typedArray.getDimension(index, hVar.f2277Q);
                        break;
                    case 18:
                        hVar.f2278R = typedArray.getDimension(index, hVar.f2278R);
                        break;
                    case 19:
                        if (Build.VERSION.SDK_INT >= 21) {
                            hVar.f2279S = typedArray.getDimension(index, hVar.f2279S);
                            break;
                        } else {
                            break;
                        }
                    case 20:
                        hVar.f2267G = typedArray.getFloat(index, hVar.f2267G);
                        break;
                    default:
                        Log.e("KeyCycle", "unused attribute 0x" + Integer.toHexString(index) + "   " + f2300u.get(index));
                        break;
                }
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // androidx.constraintlayout.motion.widget.Key
    /* renamed from: a */
    public void mo41710a(String str, Object obj) {
        char c;
        switch (str.hashCode()) {
            case -1812823328:
                if (str.equals("transitionEasing")) {
                    c = '\t';
                    break;
                }
                c = 65535;
                break;
            case -1249320806:
                if (str.equals("rotationX")) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case -1249320805:
                if (str.equals("rotationY")) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            case -1225497657:
                if (str.equals("translationX")) {
                    c = 11;
                    break;
                }
                c = 65535;
                break;
            case -1225497656:
                if (str.equals("translationY")) {
                    c = '\f';
                    break;
                }
                c = 65535;
                break;
            case -1001078227:
                if (str.equals(NotificationCompat.f4168al)) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case -908189618:
                if (str.equals("scaleX")) {
                    c = 7;
                    break;
                }
                c = 65535;
                break;
            case -908189617:
                if (str.equals("scaleY")) {
                    c = '\b';
                    break;
                }
                c = 65535;
                break;
            case -40300674:
                if (str.equals("rotation")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case -4379043:
                if (str.equals("elevation")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 37232917:
                if (str.equals("transitionPathRotate")) {
                    c = '\n';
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
                    c = 15;
                    break;
                }
                c = 65535;
                break;
            case 184161818:
                if (str.equals("wavePeriod")) {
                    c = 14;
                    break;
                }
                c = 65535;
                break;
            case 579057826:
                if (str.equals("curveFit")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 1317633238:
                if (str.equals("mTranslationZ")) {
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
                this.f2269I = m41874a(obj);
                return;
            case 1:
                this.f2263C = m41872b(obj);
                return;
            case 2:
                this.f2270J = m41874a(obj);
                return;
            case 3:
                this.f2267G = m41874a(obj);
                return;
            case 4:
                this.f2271K = m41874a(obj);
                return;
            case 5:
                this.f2273M = m41874a(obj);
                return;
            case 6:
                this.f2274N = m41874a(obj);
                return;
            case 7:
                this.f2275O = m41874a(obj);
                return;
            case '\b':
                this.f2276P = m41874a(obj);
                return;
            case '\t':
                this.f2262B = obj.toString();
                return;
            case '\n':
                this.f2272L = m41874a(obj);
                return;
            case 11:
                this.f2277Q = m41874a(obj);
                return;
            case '\f':
                this.f2278R = m41874a(obj);
                return;
            case '\r':
                this.f2279S = m41874a(obj);
                return;
            case 14:
                this.f2265E = m41874a(obj);
                return;
            case 15:
                this.f2266F = m41874a(obj);
                return;
            default:
                return;
        }
    }
}
