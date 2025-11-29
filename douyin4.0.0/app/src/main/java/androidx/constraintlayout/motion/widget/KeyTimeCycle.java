package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import androidx.constraintlayout.widget.C0416R;
import androidx.core.app.NotificationCompat;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* renamed from: androidx.constraintlayout.motion.widget.m */
/* loaded from: classes.dex */
public class KeyTimeCycle extends Key {

    /* renamed from: A */
    private static final String f2370A = "KeyTimeCycle";

    /* renamed from: y */
    static final String f2371y = "KeyTimeCycle";

    /* renamed from: z */
    public static final int f2372z = 3;

    /* renamed from: B */
    private String f2373B;

    /* renamed from: C */
    private int f2374C = -1;

    /* renamed from: D */
    private float f2375D = Float.NaN;

    /* renamed from: E */
    private float f2376E = Float.NaN;

    /* renamed from: F */
    private float f2377F = Float.NaN;

    /* renamed from: G */
    private float f2378G = Float.NaN;

    /* renamed from: H */
    private float f2379H = Float.NaN;

    /* renamed from: I */
    private float f2380I = Float.NaN;

    /* renamed from: J */
    private float f2381J = Float.NaN;

    /* renamed from: K */
    private float f2382K = Float.NaN;

    /* renamed from: L */
    private float f2383L = Float.NaN;

    /* renamed from: M */
    private float f2384M = Float.NaN;

    /* renamed from: N */
    private float f2385N = Float.NaN;

    /* renamed from: O */
    private float f2386O = Float.NaN;

    /* renamed from: P */
    private int f2387P = 0;

    /* renamed from: Q */
    private float f2388Q = Float.NaN;

    /* renamed from: R */
    private float f2389R = 0.0f;

    public KeyTimeCycle() {
        this.f2217e = 3;
        this.f2218f = new HashMap<>();
    }

    @Override // androidx.constraintlayout.motion.widget.Key
    /* renamed from: a */
    public void mo41717a(Context context, AttributeSet attributeSet) {
        C0341a.m41720a(this, context.obtainStyledAttributes(attributeSet, C0416R.styleable.KeyTimeCycle));
    }

    @Override // androidx.constraintlayout.motion.widget.Key
    /* renamed from: a */
    public void mo41708a(HashSet<String> hashSet) {
        if (!Float.isNaN(this.f2375D)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.f2376E)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.f2377F)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.f2378G)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.f2379H)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.f2383L)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.f2384M)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.f2385N)) {
            hashSet.add("translationZ");
        }
        if (!Float.isNaN(this.f2380I)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.f2381J)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.f2382K)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.f2386O)) {
            hashSet.add(NotificationCompat.f4168al);
        }
        if (this.f2218f.size() > 0) {
            Iterator<String> it = this.f2218f.keySet().iterator();
            while (it.hasNext()) {
                hashSet.add("CUSTOM," + it.next());
            }
        }
    }

    @Override // androidx.constraintlayout.motion.widget.Key
    /* renamed from: b */
    public void mo41748b(HashMap<String, Integer> hashMap) {
        if (this.f2374C != -1) {
            if (!Float.isNaN(this.f2375D)) {
                hashMap.put("alpha", Integer.valueOf(this.f2374C));
            }
            if (!Float.isNaN(this.f2376E)) {
                hashMap.put("elevation", Integer.valueOf(this.f2374C));
            }
            if (!Float.isNaN(this.f2377F)) {
                hashMap.put("rotation", Integer.valueOf(this.f2374C));
            }
            if (!Float.isNaN(this.f2378G)) {
                hashMap.put("rotationX", Integer.valueOf(this.f2374C));
            }
            if (!Float.isNaN(this.f2379H)) {
                hashMap.put("rotationY", Integer.valueOf(this.f2374C));
            }
            if (!Float.isNaN(this.f2383L)) {
                hashMap.put("translationX", Integer.valueOf(this.f2374C));
            }
            if (!Float.isNaN(this.f2384M)) {
                hashMap.put("translationY", Integer.valueOf(this.f2374C));
            }
            if (!Float.isNaN(this.f2385N)) {
                hashMap.put("translationZ", Integer.valueOf(this.f2374C));
            }
            if (!Float.isNaN(this.f2380I)) {
                hashMap.put("transitionPathRotate", Integer.valueOf(this.f2374C));
            }
            if (!Float.isNaN(this.f2381J)) {
                hashMap.put("scaleX", Integer.valueOf(this.f2374C));
            }
            if (!Float.isNaN(this.f2381J)) {
                hashMap.put("scaleY", Integer.valueOf(this.f2374C));
            }
            if (!Float.isNaN(this.f2386O)) {
                hashMap.put(NotificationCompat.f4168al, Integer.valueOf(this.f2374C));
            }
            if (this.f2218f.size() > 0) {
                Iterator<String> it = this.f2218f.keySet().iterator();
                while (it.hasNext()) {
                    hashMap.put("CUSTOM," + it.next(), Integer.valueOf(this.f2374C));
                }
            }
        }
    }

    @Override // androidx.constraintlayout.motion.widget.Key
    /* renamed from: a */
    public void mo41709a(HashMap<String, SplineSet> hashMap) {
        throw new IllegalArgumentException(" KeyTimeCycles do not support SplineSet");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x007c, code lost:
        if (r1.equals("scaleY") != false) goto L_0x00ca;
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m41745c(java.util.HashMap<java.lang.String, androidx.constraintlayout.motion.widget.TimeCycleSplineSet> r11) {
        /*
            Method dump skipped, instructions count: 590
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.KeyTimeCycle.m41745c(java.util.HashMap):void");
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
                this.f2375D = m41874a(obj);
                return;
            case 1:
                this.f2374C = m41872b(obj);
                return;
            case 2:
                this.f2376E = m41874a(obj);
                return;
            case 3:
                this.f2386O = m41874a(obj);
                return;
            case 4:
                this.f2377F = m41874a(obj);
                return;
            case 5:
                this.f2378G = m41874a(obj);
                return;
            case 6:
                this.f2379H = m41874a(obj);
                return;
            case 7:
                this.f2381J = m41874a(obj);
                return;
            case '\b':
                this.f2382K = m41874a(obj);
                return;
            case '\t':
                this.f2373B = obj.toString();
                return;
            case '\n':
                this.f2380I = m41874a(obj);
                return;
            case 11:
                this.f2383L = m41874a(obj);
                return;
            case '\f':
                this.f2384M = m41874a(obj);
                return;
            case '\r':
                this.f2385N = m41874a(obj);
                return;
            default:
                return;
        }
    }

    /* compiled from: KeyTimeCycle.java */
    /* renamed from: androidx.constraintlayout.motion.widget.m$a */
    /* loaded from: classes.dex */
    private static class C0341a {

        /* renamed from: a */
        private static final int f2390a = 1;

        /* renamed from: b */
        private static final int f2391b = 2;

        /* renamed from: c */
        private static final int f2392c = 4;

        /* renamed from: d */
        private static final int f2393d = 5;

        /* renamed from: e */
        private static final int f2394e = 6;

        /* renamed from: f */
        private static final int f2395f = 8;

        /* renamed from: g */
        private static final int f2396g = 7;

        /* renamed from: h */
        private static final int f2397h = 9;

        /* renamed from: i */
        private static final int f2398i = 10;

        /* renamed from: j */
        private static final int f2399j = 12;

        /* renamed from: k */
        private static final int f2400k = 13;

        /* renamed from: l */
        private static final int f2401l = 14;

        /* renamed from: m */
        private static final int f2402m = 15;

        /* renamed from: n */
        private static final int f2403n = 16;

        /* renamed from: o */
        private static final int f2404o = 17;

        /* renamed from: p */
        private static final int f2405p = 18;

        /* renamed from: q */
        private static final int f2406q = 19;

        /* renamed from: r */
        private static final int f2407r = 20;

        /* renamed from: s */
        private static final int f2408s = 21;

        /* renamed from: t */
        private static SparseIntArray f2409t = new SparseIntArray();

        private C0341a() {
        }

        static {
            f2409t.append(C0416R.styleable.KeyTimeCycle_android_alpha, 1);
            f2409t.append(C0416R.styleable.KeyTimeCycle_android_elevation, 2);
            f2409t.append(C0416R.styleable.KeyTimeCycle_android_rotation, 4);
            f2409t.append(C0416R.styleable.KeyTimeCycle_android_rotationX, 5);
            f2409t.append(C0416R.styleable.KeyTimeCycle_android_rotationY, 6);
            f2409t.append(C0416R.styleable.KeyTimeCycle_android_scaleX, 7);
            f2409t.append(C0416R.styleable.KeyTimeCycle_transitionPathRotate, 8);
            f2409t.append(C0416R.styleable.KeyTimeCycle_transitionEasing, 9);
            f2409t.append(C0416R.styleable.KeyTimeCycle_motionTarget, 10);
            f2409t.append(C0416R.styleable.KeyTimeCycle_framePosition, 12);
            f2409t.append(C0416R.styleable.KeyTimeCycle_curveFit, 13);
            f2409t.append(C0416R.styleable.KeyTimeCycle_android_scaleY, 14);
            f2409t.append(C0416R.styleable.KeyTimeCycle_android_translationX, 15);
            f2409t.append(C0416R.styleable.KeyTimeCycle_android_translationY, 16);
            f2409t.append(C0416R.styleable.KeyTimeCycle_android_translationZ, 17);
            f2409t.append(C0416R.styleable.KeyTimeCycle_motionProgress, 18);
            f2409t.append(C0416R.styleable.KeyTimeCycle_wavePeriod, 20);
            f2409t.append(C0416R.styleable.KeyTimeCycle_waveOffset, 21);
            f2409t.append(C0416R.styleable.KeyTimeCycle_waveShape, 19);
        }

        /* renamed from: a */
        public static void m41720a(KeyTimeCycle mVar, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArray.getIndex(i);
                switch (f2409t.get(index)) {
                    case 1:
                        mVar.f2375D = typedArray.getFloat(index, mVar.f2375D);
                        break;
                    case 2:
                        mVar.f2376E = typedArray.getDimension(index, mVar.f2376E);
                        break;
                    case 3:
                    case 11:
                    default:
                        Log.e("KeyTimeCycle", "unused attribute 0x" + Integer.toHexString(index) + "   " + f2409t.get(index));
                        break;
                    case 4:
                        mVar.f2377F = typedArray.getFloat(index, mVar.f2377F);
                        break;
                    case 5:
                        mVar.f2378G = typedArray.getFloat(index, mVar.f2378G);
                        break;
                    case 6:
                        mVar.f2379H = typedArray.getFloat(index, mVar.f2379H);
                        break;
                    case 7:
                        mVar.f2381J = typedArray.getFloat(index, mVar.f2381J);
                        break;
                    case 8:
                        mVar.f2380I = typedArray.getFloat(index, mVar.f2380I);
                        break;
                    case 9:
                        mVar.f2373B = typedArray.getString(index);
                        break;
                    case 10:
                        if (!MotionLayout.f2063h) {
                            if (typedArray.peekValue(index).type == 3) {
                                mVar.f2216d = typedArray.getString(index);
                                break;
                            } else {
                                mVar.f2215c = typedArray.getResourceId(index, mVar.f2215c);
                                break;
                            }
                        } else {
                            mVar.f2215c = typedArray.getResourceId(index, mVar.f2215c);
                            if (mVar.f2215c == -1) {
                                mVar.f2216d = typedArray.getString(index);
                                break;
                            } else {
                                break;
                            }
                        }
                    case 12:
                        mVar.f2214b = typedArray.getInt(index, mVar.f2214b);
                        break;
                    case 13:
                        mVar.f2374C = typedArray.getInteger(index, mVar.f2374C);
                        break;
                    case 14:
                        mVar.f2382K = typedArray.getFloat(index, mVar.f2382K);
                        break;
                    case 15:
                        mVar.f2383L = typedArray.getDimension(index, mVar.f2383L);
                        break;
                    case 16:
                        mVar.f2384M = typedArray.getDimension(index, mVar.f2384M);
                        break;
                    case 17:
                        if (Build.VERSION.SDK_INT >= 21) {
                            mVar.f2385N = typedArray.getDimension(index, mVar.f2385N);
                            break;
                        } else {
                            break;
                        }
                    case 18:
                        mVar.f2386O = typedArray.getFloat(index, mVar.f2386O);
                        break;
                    case 19:
                        mVar.f2387P = typedArray.getInt(index, mVar.f2387P);
                        break;
                    case 20:
                        mVar.f2388Q = typedArray.getFloat(index, mVar.f2388Q);
                        break;
                    case 21:
                        if (typedArray.peekValue(index).type == 5) {
                            mVar.f2389R = typedArray.getDimension(index, mVar.f2389R);
                            break;
                        } else {
                            mVar.f2389R = typedArray.getFloat(index, mVar.f2389R);
                            break;
                        }
                }
            }
        }
    }
}
