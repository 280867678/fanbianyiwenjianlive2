package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.constraintlayout.widget.R;
import androidx.core.app.NotificationCompat;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: KeyCycle.java */
/* loaded from: classes.dex */
public class h extends e {
    private static final String Q = "KeyCycle";
    static final String R = "KeyCycle";
    public static final int S = 4;
    private String y = null;
    private int z = 0;
    private int A = -1;
    private float B = Float.NaN;
    private float C = 0.0f;
    private float D = Float.NaN;
    private int E = -1;
    private float F = Float.NaN;
    private float G = Float.NaN;
    private float H = Float.NaN;
    private float I = Float.NaN;
    private float J = Float.NaN;
    private float K = Float.NaN;
    private float L = Float.NaN;
    private float M = Float.NaN;
    private float N = Float.NaN;
    private float O = Float.NaN;
    private float P = Float.NaN;

    /* compiled from: KeyCycle.java */
    /* loaded from: classes.dex */
    private static class a {

        /* renamed from: a  reason: collision with root package name */
        private static final int f364a = 1;

        /* renamed from: b  reason: collision with root package name */
        private static final int f365b = 2;

        /* renamed from: c  reason: collision with root package name */
        private static final int f366c = 3;

        /* renamed from: d  reason: collision with root package name */
        private static final int f367d = 4;
        private static final int e = 5;
        private static final int f = 6;
        private static final int g = 7;
        private static final int h = 8;
        private static final int i = 9;
        private static final int j = 10;
        private static final int k = 11;
        private static final int l = 12;
        private static final int m = 13;
        private static final int n = 14;
        private static final int o = 15;
        private static final int p = 16;
        private static final int q = 17;
        private static final int r = 18;
        private static final int s = 19;
        private static final int t = 20;
        private static SparseIntArray u = new SparseIntArray();

        static {
            u.append(R.styleable.KeyCycle_motionTarget, 1);
            u.append(R.styleable.KeyCycle_framePosition, 2);
            u.append(R.styleable.KeyCycle_transitionEasing, 3);
            u.append(R.styleable.KeyCycle_curveFit, 4);
            u.append(R.styleable.KeyCycle_waveShape, 5);
            u.append(R.styleable.KeyCycle_wavePeriod, 6);
            u.append(R.styleable.KeyCycle_waveOffset, 7);
            u.append(R.styleable.KeyCycle_waveVariesBy, 8);
            u.append(R.styleable.KeyCycle_android_alpha, 9);
            u.append(R.styleable.KeyCycle_android_elevation, 10);
            u.append(R.styleable.KeyCycle_android_rotation, 11);
            u.append(R.styleable.KeyCycle_android_rotationX, 12);
            u.append(R.styleable.KeyCycle_android_rotationY, 13);
            u.append(R.styleable.KeyCycle_transitionPathRotate, 14);
            u.append(R.styleable.KeyCycle_android_scaleX, 15);
            u.append(R.styleable.KeyCycle_android_scaleY, 16);
            u.append(R.styleable.KeyCycle_android_translationX, 17);
            u.append(R.styleable.KeyCycle_android_translationY, 18);
            u.append(R.styleable.KeyCycle_android_translationZ, 19);
            u.append(R.styleable.KeyCycle_motionProgress, 20);
        }

        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void b(h hVar, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = typedArray.getIndex(i2);
                switch (u.get(index)) {
                    case 1:
                        if (!MotionLayout.p2) {
                            if (typedArray.peekValue(index).type == 3) {
                                hVar.f357c = typedArray.getString(index);
                                break;
                            } else {
                                hVar.f356b = typedArray.getResourceId(index, hVar.f356b);
                                break;
                            }
                        } else {
                            hVar.f356b = typedArray.getResourceId(index, hVar.f356b);
                            if (hVar.f356b == -1) {
                                hVar.f357c = typedArray.getString(index);
                                break;
                            } else {
                                break;
                            }
                        }
                    case 2:
                        hVar.f355a = typedArray.getInt(index, hVar.f355a);
                        break;
                    case 3:
                        hVar.y = typedArray.getString(index);
                        break;
                    case 4:
                        hVar.z = typedArray.getInteger(index, hVar.z);
                        break;
                    case 5:
                        hVar.A = typedArray.getInt(index, hVar.A);
                        break;
                    case 6:
                        hVar.B = typedArray.getFloat(index, hVar.B);
                        break;
                    case 7:
                        if (typedArray.peekValue(index).type == 5) {
                            hVar.C = typedArray.getDimension(index, hVar.C);
                            break;
                        } else {
                            hVar.C = typedArray.getFloat(index, hVar.C);
                            break;
                        }
                    case 8:
                        hVar.E = typedArray.getInt(index, hVar.E);
                        break;
                    case 9:
                        hVar.F = typedArray.getFloat(index, hVar.F);
                        break;
                    case 10:
                        hVar.G = typedArray.getDimension(index, hVar.G);
                        break;
                    case 11:
                        hVar.H = typedArray.getFloat(index, hVar.H);
                        break;
                    case 12:
                        hVar.J = typedArray.getFloat(index, hVar.J);
                        break;
                    case 13:
                        hVar.K = typedArray.getFloat(index, hVar.K);
                        break;
                    case 14:
                        hVar.I = typedArray.getFloat(index, hVar.I);
                        break;
                    case 15:
                        hVar.L = typedArray.getFloat(index, hVar.L);
                        break;
                    case 16:
                        hVar.M = typedArray.getFloat(index, hVar.M);
                        break;
                    case 17:
                        hVar.N = typedArray.getDimension(index, hVar.N);
                        break;
                    case 18:
                        hVar.O = typedArray.getDimension(index, hVar.O);
                        break;
                    case 19:
                        if (Build.VERSION.SDK_INT >= 21) {
                            hVar.P = typedArray.getDimension(index, hVar.P);
                            break;
                        } else {
                            break;
                        }
                    case 20:
                        hVar.D = typedArray.getFloat(index, hVar.D);
                        break;
                    default:
                        Log.e("KeyCycle", "unused attribute 0x" + Integer.toHexString(index) + "   " + u.get(index));
                        break;
                }
            }
        }
    }

    public h() {
        this.f358d = 4;
        this.e = new HashMap<>();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public float b(String str) {
        char c2;
        switch (str.hashCode()) {
            case -1249320806:
                if (str.equals("rotationX")) {
                    c2 = 3;
                    break;
                }
                c2 = 65535;
                break;
            case -1249320805:
                if (str.equals("rotationY")) {
                    c2 = 4;
                    break;
                }
                c2 = 65535;
                break;
            case -1225497657:
                if (str.equals("translationX")) {
                    c2 = '\b';
                    break;
                }
                c2 = 65535;
                break;
            case -1225497656:
                if (str.equals("translationY")) {
                    c2 = '\t';
                    break;
                }
                c2 = 65535;
                break;
            case -1225497655:
                if (str.equals("translationZ")) {
                    c2 = '\n';
                    break;
                }
                c2 = 65535;
                break;
            case -1001078227:
                if (str.equals(NotificationCompat.l0)) {
                    c2 = '\f';
                    break;
                }
                c2 = 65535;
                break;
            case -908189618:
                if (str.equals("scaleX")) {
                    c2 = 6;
                    break;
                }
                c2 = 65535;
                break;
            case -908189617:
                if (str.equals("scaleY")) {
                    c2 = 7;
                    break;
                }
                c2 = 65535;
                break;
            case -40300674:
                if (str.equals("rotation")) {
                    c2 = 2;
                    break;
                }
                c2 = 65535;
                break;
            case -4379043:
                if (str.equals("elevation")) {
                    c2 = 1;
                    break;
                }
                c2 = 65535;
                break;
            case 37232917:
                if (str.equals("transitionPathRotate")) {
                    c2 = 5;
                    break;
                }
                c2 = 65535;
                break;
            case 92909918:
                if (str.equals("alpha")) {
                    c2 = 0;
                    break;
                }
                c2 = 65535;
                break;
            case 156108012:
                if (str.equals("waveOffset")) {
                    c2 = 11;
                    break;
                }
                c2 = 65535;
                break;
            default:
                c2 = 65535;
                break;
        }
        switch (c2) {
            case 0:
                return this.F;
            case 1:
                return this.G;
            case 2:
                return this.H;
            case 3:
                return this.J;
            case 4:
                return this.K;
            case 5:
                return this.I;
            case 6:
                return this.L;
            case 7:
                return this.M;
            case '\b':
                return this.N;
            case '\t':
                return this.O;
            case '\n':
                return this.P;
            case 11:
                return this.C;
            case '\f':
                return this.D;
            default:
                Log.v("KeyCycle", "WARNING! KeyCycle UNKNOWN  " + str);
                return Float.NaN;
        }
    }

    public void c(HashMap<String, i> hashMap) {
        for (String str : hashMap.keySet()) {
            if (str.startsWith("CUSTOM")) {
                ConstraintAttribute constraintAttribute = this.e.get(str.substring(7));
                if (constraintAttribute != null && constraintAttribute.a() == ConstraintAttribute.AttributeType.FLOAT_TYPE) {
                    hashMap.get(str).a(this.f355a, this.A, this.E, this.B, this.C, constraintAttribute.b(), constraintAttribute);
                }
            } else {
                float b2 = b(str);
                if (!Float.isNaN(b2)) {
                    hashMap.get(str).a(this.f355a, this.A, this.E, this.B, this.C, b2);
                }
            }
        }
    }

    @Override // androidx.constraintlayout.motion.widget.e
    public void a(Context context, AttributeSet attributeSet) {
        a.b(this, context.obtainStyledAttributes(attributeSet, R.styleable.KeyCycle));
    }

    @Override // androidx.constraintlayout.motion.widget.e
    public void a(HashSet<String> hashSet) {
        if (!Float.isNaN(this.F)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.G)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.H)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.J)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.K)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.L)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.M)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.I)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.N)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.O)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.P)) {
            hashSet.add("translationZ");
        }
        if (this.e.size() > 0) {
            Iterator<String> it = this.e.keySet().iterator();
            while (it.hasNext()) {
                hashSet.add("CUSTOM," + it.next());
            }
        }
    }

    @Override // androidx.constraintlayout.motion.widget.e
    public void a(HashMap<String, u> hashMap) {
        c.a("KeyCycle", "add " + hashMap.size() + " values", 2);
        for (String str : hashMap.keySet()) {
            u uVar = hashMap.get(str);
            char c2 = 65535;
            switch (str.hashCode()) {
                case -1249320806:
                    if (str.equals("rotationX")) {
                        c2 = 3;
                        break;
                    }
                    break;
                case -1249320805:
                    if (str.equals("rotationY")) {
                        c2 = 4;
                        break;
                    }
                    break;
                case -1225497657:
                    if (str.equals("translationX")) {
                        c2 = '\b';
                        break;
                    }
                    break;
                case -1225497656:
                    if (str.equals("translationY")) {
                        c2 = '\t';
                        break;
                    }
                    break;
                case -1225497655:
                    if (str.equals("translationZ")) {
                        c2 = '\n';
                        break;
                    }
                    break;
                case -1001078227:
                    if (str.equals(NotificationCompat.l0)) {
                        c2 = '\f';
                        break;
                    }
                    break;
                case -908189618:
                    if (str.equals("scaleX")) {
                        c2 = 6;
                        break;
                    }
                    break;
                case -908189617:
                    if (str.equals("scaleY")) {
                        c2 = 7;
                        break;
                    }
                    break;
                case -40300674:
                    if (str.equals("rotation")) {
                        c2 = 2;
                        break;
                    }
                    break;
                case -4379043:
                    if (str.equals("elevation")) {
                        c2 = 1;
                        break;
                    }
                    break;
                case 37232917:
                    if (str.equals("transitionPathRotate")) {
                        c2 = 5;
                        break;
                    }
                    break;
                case 92909918:
                    if (str.equals("alpha")) {
                        c2 = 0;
                        break;
                    }
                    break;
                case 156108012:
                    if (str.equals("waveOffset")) {
                        c2 = 11;
                        break;
                    }
                    break;
            }
            switch (c2) {
                case 0:
                    uVar.a(this.f355a, this.F);
                    break;
                case 1:
                    uVar.a(this.f355a, this.G);
                    break;
                case 2:
                    uVar.a(this.f355a, this.H);
                    break;
                case 3:
                    uVar.a(this.f355a, this.J);
                    break;
                case 4:
                    uVar.a(this.f355a, this.K);
                    break;
                case 5:
                    uVar.a(this.f355a, this.I);
                    break;
                case 6:
                    uVar.a(this.f355a, this.L);
                    break;
                case 7:
                    uVar.a(this.f355a, this.M);
                    break;
                case '\b':
                    uVar.a(this.f355a, this.N);
                    break;
                case '\t':
                    uVar.a(this.f355a, this.O);
                    break;
                case '\n':
                    uVar.a(this.f355a, this.P);
                    break;
                case 11:
                    uVar.a(this.f355a, this.C);
                    break;
                case '\f':
                    uVar.a(this.f355a, this.D);
                    break;
                default:
                    Log.v("KeyCycle", "WARNING KeyCycle UNKNOWN  " + str);
                    break;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // androidx.constraintlayout.motion.widget.e
    public void a(String str, Object obj) {
        char c2;
        switch (str.hashCode()) {
            case -1812823328:
                if (str.equals("transitionEasing")) {
                    c2 = '\t';
                    break;
                }
                c2 = 65535;
                break;
            case -1249320806:
                if (str.equals("rotationX")) {
                    c2 = 5;
                    break;
                }
                c2 = 65535;
                break;
            case -1249320805:
                if (str.equals("rotationY")) {
                    c2 = 6;
                    break;
                }
                c2 = 65535;
                break;
            case -1225497657:
                if (str.equals("translationX")) {
                    c2 = 11;
                    break;
                }
                c2 = 65535;
                break;
            case -1225497656:
                if (str.equals("translationY")) {
                    c2 = '\f';
                    break;
                }
                c2 = 65535;
                break;
            case -1001078227:
                if (str.equals(NotificationCompat.l0)) {
                    c2 = 3;
                    break;
                }
                c2 = 65535;
                break;
            case -908189618:
                if (str.equals("scaleX")) {
                    c2 = 7;
                    break;
                }
                c2 = 65535;
                break;
            case -908189617:
                if (str.equals("scaleY")) {
                    c2 = '\b';
                    break;
                }
                c2 = 65535;
                break;
            case -40300674:
                if (str.equals("rotation")) {
                    c2 = 4;
                    break;
                }
                c2 = 65535;
                break;
            case -4379043:
                if (str.equals("elevation")) {
                    c2 = 2;
                    break;
                }
                c2 = 65535;
                break;
            case 37232917:
                if (str.equals("transitionPathRotate")) {
                    c2 = '\n';
                    break;
                }
                c2 = 65535;
                break;
            case 92909918:
                if (str.equals("alpha")) {
                    c2 = 0;
                    break;
                }
                c2 = 65535;
                break;
            case 156108012:
                if (str.equals("waveOffset")) {
                    c2 = 15;
                    break;
                }
                c2 = 65535;
                break;
            case 184161818:
                if (str.equals("wavePeriod")) {
                    c2 = 14;
                    break;
                }
                c2 = 65535;
                break;
            case 579057826:
                if (str.equals("curveFit")) {
                    c2 = 1;
                    break;
                }
                c2 = 65535;
                break;
            case 1317633238:
                if (str.equals("mTranslationZ")) {
                    c2 = '\r';
                    break;
                }
                c2 = 65535;
                break;
            default:
                c2 = 65535;
                break;
        }
        switch (c2) {
            case 0:
                this.F = b(obj);
                return;
            case 1:
                this.z = c(obj);
                return;
            case 2:
                this.G = b(obj);
                return;
            case 3:
                this.D = b(obj);
                return;
            case 4:
                this.H = b(obj);
                return;
            case 5:
                this.J = b(obj);
                return;
            case 6:
                this.K = b(obj);
                return;
            case 7:
                this.L = b(obj);
                return;
            case '\b':
                this.M = b(obj);
                return;
            case '\t':
                this.y = obj.toString();
                return;
            case '\n':
                this.I = b(obj);
                return;
            case 11:
                this.N = b(obj);
                return;
            case '\f':
                this.O = b(obj);
                return;
            case '\r':
                this.P = b(obj);
                return;
            case 14:
                this.B = b(obj);
                return;
            case 15:
                this.C = b(obj);
                return;
            default:
                return;
        }
    }
}
