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

/* renamed from: androidx.constraintlayout.motion.widget.f */
/* loaded from: classes.dex */
public class KeyAttributes extends Key {

    /* renamed from: A */
    private static final String f2219A = "KeyAttribute";

    /* renamed from: y */
    static final String f2220y = "KeyAttribute";

    /* renamed from: z */
    public static final int f2221z = 1;

    /* renamed from: B */
    private String f2222B;

    /* renamed from: C */
    private int f2223C = -1;

    /* renamed from: D */
    private boolean f2224D = false;

    /* renamed from: E */
    private float f2225E = Float.NaN;

    /* renamed from: F */
    private float f2226F = Float.NaN;

    /* renamed from: G */
    private float f2227G = Float.NaN;

    /* renamed from: H */
    private float f2228H = Float.NaN;

    /* renamed from: I */
    private float f2229I = Float.NaN;

    /* renamed from: J */
    private float f2230J = Float.NaN;

    /* renamed from: K */
    private float f2231K = Float.NaN;

    /* renamed from: L */
    private float f2232L = Float.NaN;

    /* renamed from: M */
    private float f2233M = Float.NaN;

    /* renamed from: N */
    private float f2234N = Float.NaN;

    /* renamed from: O */
    private float f2235O = Float.NaN;

    /* renamed from: P */
    private float f2236P = Float.NaN;

    /* renamed from: Q */
    private float f2237Q = Float.NaN;

    /* renamed from: R */
    private float f2238R = Float.NaN;

    public KeyAttributes() {
        this.f2217e = 1;
        this.f2218f = new HashMap<>();
    }

    @Override // androidx.constraintlayout.motion.widget.Key
    /* renamed from: a */
    public void mo41717a(Context context, AttributeSet attributeSet) {
        C0320a.m41838a(this, context.obtainStyledAttributes(attributeSet, C0416R.styleable.KeyAttribute));
    }

    /* renamed from: a */
    int m41870a() {
        return this.f2223C;
    }

    @Override // androidx.constraintlayout.motion.widget.Key
    /* renamed from: a */
    public void mo41708a(HashSet<String> hashSet) {
        if (!Float.isNaN(this.f2225E)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.f2226F)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.f2227G)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.f2228H)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.f2229I)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.f2230J)) {
            hashSet.add("transformPivotX");
        }
        if (!Float.isNaN(this.f2231K)) {
            hashSet.add("transformPivotY");
        }
        if (!Float.isNaN(this.f2235O)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.f2236P)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.f2237Q)) {
            hashSet.add("translationZ");
        }
        if (!Float.isNaN(this.f2232L)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.f2233M)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.f2234N)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.f2238R)) {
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
        if (this.f2223C != -1) {
            if (!Float.isNaN(this.f2225E)) {
                hashMap.put("alpha", Integer.valueOf(this.f2223C));
            }
            if (!Float.isNaN(this.f2226F)) {
                hashMap.put("elevation", Integer.valueOf(this.f2223C));
            }
            if (!Float.isNaN(this.f2227G)) {
                hashMap.put("rotation", Integer.valueOf(this.f2223C));
            }
            if (!Float.isNaN(this.f2228H)) {
                hashMap.put("rotationX", Integer.valueOf(this.f2223C));
            }
            if (!Float.isNaN(this.f2229I)) {
                hashMap.put("rotationY", Integer.valueOf(this.f2223C));
            }
            if (!Float.isNaN(this.f2230J)) {
                hashMap.put("transformPivotX", Integer.valueOf(this.f2223C));
            }
            if (!Float.isNaN(this.f2231K)) {
                hashMap.put("transformPivotY", Integer.valueOf(this.f2223C));
            }
            if (!Float.isNaN(this.f2235O)) {
                hashMap.put("translationX", Integer.valueOf(this.f2223C));
            }
            if (!Float.isNaN(this.f2236P)) {
                hashMap.put("translationY", Integer.valueOf(this.f2223C));
            }
            if (!Float.isNaN(this.f2237Q)) {
                hashMap.put("translationZ", Integer.valueOf(this.f2223C));
            }
            if (!Float.isNaN(this.f2232L)) {
                hashMap.put("transitionPathRotate", Integer.valueOf(this.f2223C));
            }
            if (!Float.isNaN(this.f2233M)) {
                hashMap.put("scaleX", Integer.valueOf(this.f2223C));
            }
            if (!Float.isNaN(this.f2234N)) {
                hashMap.put("scaleY", Integer.valueOf(this.f2223C));
            }
            if (!Float.isNaN(this.f2238R)) {
                hashMap.put(NotificationCompat.f4168al, Integer.valueOf(this.f2223C));
            }
            if (this.f2218f.size() > 0) {
                Iterator<String> it = this.f2218f.keySet().iterator();
                while (it.hasNext()) {
                    hashMap.put("CUSTOM," + it.next(), Integer.valueOf(this.f2223C));
                }
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0054, code lost:
        if (r1.equals("transitionPathRotate") != false) goto L_0x00d9;
     */
    @Override // androidx.constraintlayout.motion.widget.Key
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo41709a(java.util.HashMap<java.lang.String, androidx.constraintlayout.motion.widget.SplineSet> r7) {
        /*
            Method dump skipped, instructions count: 578
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.KeyAttributes.mo41709a(java.util.HashMap):void");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // androidx.constraintlayout.motion.widget.Key
    /* renamed from: a */
    public void mo41710a(String str, Object obj) {
        char c;
        switch (str.hashCode()) {
            case -1913008125:
                if (str.equals("motionProgress")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case -1812823328:
                if (str.equals("transitionEasing")) {
                    c = 11;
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
                    c = 14;
                    break;
                }
                c = 65535;
                break;
            case -1225497656:
                if (str.equals("translationY")) {
                    c = 15;
                    break;
                }
                c = 65535;
                break;
            case -987906986:
                if (str.equals("pivotX")) {
                    c = 7;
                    break;
                }
                c = 65535;
                break;
            case -987906985:
                if (str.equals("pivotY")) {
                    c = '\b';
                    break;
                }
                c = 65535;
                break;
            case -908189618:
                if (str.equals("scaleX")) {
                    c = '\t';
                    break;
                }
                c = 65535;
                break;
            case -908189617:
                if (str.equals("scaleY")) {
                    c = '\n';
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
                    c = '\r';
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
                    c = 16;
                    break;
                }
                c = 65535;
                break;
            case 1941332754:
                if (str.equals("visibility")) {
                    c = '\f';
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
                this.f2225E = m41874a(obj);
                return;
            case 1:
                this.f2223C = m41872b(obj);
                return;
            case 2:
                this.f2226F = m41874a(obj);
                return;
            case 3:
                this.f2238R = m41874a(obj);
                return;
            case 4:
                this.f2227G = m41874a(obj);
                return;
            case 5:
                this.f2228H = m41874a(obj);
                return;
            case 6:
                this.f2229I = m41874a(obj);
                return;
            case 7:
                this.f2230J = m41874a(obj);
                return;
            case '\b':
                this.f2231K = m41874a(obj);
                return;
            case '\t':
                this.f2233M = m41874a(obj);
                return;
            case '\n':
                this.f2234N = m41874a(obj);
                return;
            case 11:
                this.f2222B = obj.toString();
                return;
            case '\f':
                this.f2224D = m41871c(obj);
                return;
            case '\r':
                this.f2232L = m41874a(obj);
                return;
            case 14:
                this.f2235O = m41874a(obj);
                return;
            case 15:
                this.f2236P = m41874a(obj);
                return;
            case 16:
                this.f2237Q = m41874a(obj);
                return;
            default:
                return;
        }
    }

    /* compiled from: KeyAttributes.java */
    /* renamed from: androidx.constraintlayout.motion.widget.f$a */
    /* loaded from: classes.dex */
    private static class C0320a {

        /* renamed from: a */
        private static final int f2239a = 1;

        /* renamed from: b */
        private static final int f2240b = 2;

        /* renamed from: c */
        private static final int f2241c = 4;

        /* renamed from: d */
        private static final int f2242d = 5;

        /* renamed from: e */
        private static final int f2243e = 6;

        /* renamed from: f */
        private static final int f2244f = 8;

        /* renamed from: g */
        private static final int f2245g = 7;

        /* renamed from: h */
        private static final int f2246h = 9;

        /* renamed from: i */
        private static final int f2247i = 10;

        /* renamed from: j */
        private static final int f2248j = 12;

        /* renamed from: k */
        private static final int f2249k = 13;

        /* renamed from: l */
        private static final int f2250l = 14;

        /* renamed from: m */
        private static final int f2251m = 15;

        /* renamed from: n */
        private static final int f2252n = 16;

        /* renamed from: o */
        private static final int f2253o = 17;

        /* renamed from: p */
        private static final int f2254p = 18;

        /* renamed from: q */
        private static final int f2255q = 19;

        /* renamed from: r */
        private static final int f2256r = 20;

        /* renamed from: s */
        private static SparseIntArray f2257s = new SparseIntArray();

        private C0320a() {
        }

        static {
            f2257s.append(C0416R.styleable.KeyAttribute_android_alpha, 1);
            f2257s.append(C0416R.styleable.KeyAttribute_android_elevation, 2);
            f2257s.append(C0416R.styleable.KeyAttribute_android_rotation, 4);
            f2257s.append(C0416R.styleable.KeyAttribute_android_rotationX, 5);
            f2257s.append(C0416R.styleable.KeyAttribute_android_rotationY, 6);
            f2257s.append(C0416R.styleable.KeyAttribute_android_transformPivotX, 19);
            f2257s.append(C0416R.styleable.KeyAttribute_android_transformPivotY, 20);
            f2257s.append(C0416R.styleable.KeyAttribute_android_scaleX, 7);
            f2257s.append(C0416R.styleable.KeyAttribute_transitionPathRotate, 8);
            f2257s.append(C0416R.styleable.KeyAttribute_transitionEasing, 9);
            f2257s.append(C0416R.styleable.KeyAttribute_motionTarget, 10);
            f2257s.append(C0416R.styleable.KeyAttribute_framePosition, 12);
            f2257s.append(C0416R.styleable.KeyAttribute_curveFit, 13);
            f2257s.append(C0416R.styleable.KeyAttribute_android_scaleY, 14);
            f2257s.append(C0416R.styleable.KeyAttribute_android_translationX, 15);
            f2257s.append(C0416R.styleable.KeyAttribute_android_translationY, 16);
            f2257s.append(C0416R.styleable.KeyAttribute_android_translationZ, 17);
            f2257s.append(C0416R.styleable.KeyAttribute_motionProgress, 18);
        }

        /* renamed from: a */
        public static void m41838a(KeyAttributes fVar, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArray.getIndex(i);
                switch (f2257s.get(index)) {
                    case 1:
                        fVar.f2225E = typedArray.getFloat(index, fVar.f2225E);
                        break;
                    case 2:
                        fVar.f2226F = typedArray.getDimension(index, fVar.f2226F);
                        break;
                    case 3:
                    case 11:
                    default:
                        Log.e("KeyAttribute", "unused attribute 0x" + Integer.toHexString(index) + "   " + f2257s.get(index));
                        break;
                    case 4:
                        fVar.f2227G = typedArray.getFloat(index, fVar.f2227G);
                        break;
                    case 5:
                        fVar.f2228H = typedArray.getFloat(index, fVar.f2228H);
                        break;
                    case 6:
                        fVar.f2229I = typedArray.getFloat(index, fVar.f2229I);
                        break;
                    case 7:
                        fVar.f2233M = typedArray.getFloat(index, fVar.f2233M);
                        break;
                    case 8:
                        fVar.f2232L = typedArray.getFloat(index, fVar.f2232L);
                        break;
                    case 9:
                        fVar.f2222B = typedArray.getString(index);
                        break;
                    case 10:
                        if (!MotionLayout.f2063h) {
                            if (typedArray.peekValue(index).type == 3) {
                                fVar.f2216d = typedArray.getString(index);
                                break;
                            } else {
                                fVar.f2215c = typedArray.getResourceId(index, fVar.f2215c);
                                break;
                            }
                        } else {
                            fVar.f2215c = typedArray.getResourceId(index, fVar.f2215c);
                            if (fVar.f2215c == -1) {
                                fVar.f2216d = typedArray.getString(index);
                                break;
                            } else {
                                break;
                            }
                        }
                    case 12:
                        fVar.f2214b = typedArray.getInt(index, fVar.f2214b);
                        break;
                    case 13:
                        fVar.f2223C = typedArray.getInteger(index, fVar.f2223C);
                        break;
                    case 14:
                        fVar.f2234N = typedArray.getFloat(index, fVar.f2234N);
                        break;
                    case 15:
                        fVar.f2235O = typedArray.getDimension(index, fVar.f2235O);
                        break;
                    case 16:
                        fVar.f2236P = typedArray.getDimension(index, fVar.f2236P);
                        break;
                    case 17:
                        if (Build.VERSION.SDK_INT >= 21) {
                            fVar.f2237Q = typedArray.getDimension(index, fVar.f2237Q);
                            break;
                        } else {
                            break;
                        }
                    case 18:
                        fVar.f2238R = typedArray.getFloat(index, fVar.f2238R);
                        break;
                    case 19:
                        fVar.f2230J = typedArray.getDimension(index, fVar.f2230J);
                        break;
                    case 20:
                        fVar.f2231K = typedArray.getDimension(index, fVar.f2231K);
                        break;
                }
            }
        }
    }
}
