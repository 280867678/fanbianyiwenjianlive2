package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import androidx.constraintlayout.widget.R;
import androidx.core.app.NotificationCompat;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: KeyAttributes.java */
/* loaded from: classes.dex */
public class f extends e {
    static final String P = "KeyAttribute";
    private static final String Q = "KeyAttribute";
    public static final int R = 1;
    private String y;
    private int z = -1;
    private boolean A = false;
    private float B = Float.NaN;
    private float C = Float.NaN;
    private float D = Float.NaN;
    private float E = Float.NaN;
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

    /* compiled from: KeyAttributes.java */
    /* loaded from: classes.dex */
    private static class a {

        /* renamed from: a  reason: collision with root package name */
        private static final int f359a = 1;

        /* renamed from: b  reason: collision with root package name */
        private static final int f360b = 2;

        /* renamed from: c  reason: collision with root package name */
        private static final int f361c = 4;

        /* renamed from: d  reason: collision with root package name */
        private static final int f362d = 5;
        private static final int e = 6;
        private static final int f = 8;
        private static final int g = 7;
        private static final int h = 9;
        private static final int i = 10;
        private static final int j = 12;
        private static final int k = 13;
        private static final int l = 14;
        private static final int m = 15;
        private static final int n = 16;
        private static final int o = 17;
        private static final int p = 18;
        private static final int q = 19;
        private static final int r = 20;
        private static SparseIntArray s = new SparseIntArray();

        static {
            s.append(R.styleable.KeyAttribute_android_alpha, 1);
            s.append(R.styleable.KeyAttribute_android_elevation, 2);
            s.append(R.styleable.KeyAttribute_android_rotation, 4);
            s.append(R.styleable.KeyAttribute_android_rotationX, 5);
            s.append(R.styleable.KeyAttribute_android_rotationY, 6);
            s.append(R.styleable.KeyAttribute_android_transformPivotX, 19);
            s.append(R.styleable.KeyAttribute_android_transformPivotY, 20);
            s.append(R.styleable.KeyAttribute_android_scaleX, 7);
            s.append(R.styleable.KeyAttribute_transitionPathRotate, 8);
            s.append(R.styleable.KeyAttribute_transitionEasing, 9);
            s.append(R.styleable.KeyAttribute_motionTarget, 10);
            s.append(R.styleable.KeyAttribute_framePosition, 12);
            s.append(R.styleable.KeyAttribute_curveFit, 13);
            s.append(R.styleable.KeyAttribute_android_scaleY, 14);
            s.append(R.styleable.KeyAttribute_android_translationX, 15);
            s.append(R.styleable.KeyAttribute_android_translationY, 16);
            s.append(R.styleable.KeyAttribute_android_translationZ, 17);
            s.append(R.styleable.KeyAttribute_motionProgress, 18);
        }

        private a() {
        }

        public static void a(f fVar, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = typedArray.getIndex(i2);
                switch (s.get(index)) {
                    case 1:
                        fVar.B = typedArray.getFloat(index, fVar.B);
                        break;
                    case 2:
                        fVar.C = typedArray.getDimension(index, fVar.C);
                        break;
                    case 3:
                    case 11:
                    default:
                        Log.e("KeyAttribute", "unused attribute 0x" + Integer.toHexString(index) + "   " + s.get(index));
                        break;
                    case 4:
                        fVar.D = typedArray.getFloat(index, fVar.D);
                        break;
                    case 5:
                        fVar.E = typedArray.getFloat(index, fVar.E);
                        break;
                    case 6:
                        fVar.F = typedArray.getFloat(index, fVar.F);
                        break;
                    case 7:
                        fVar.J = typedArray.getFloat(index, fVar.J);
                        break;
                    case 8:
                        fVar.I = typedArray.getFloat(index, fVar.I);
                        break;
                    case 9:
                        fVar.y = typedArray.getString(index);
                        break;
                    case 10:
                        if (!MotionLayout.p2) {
                            if (typedArray.peekValue(index).type == 3) {
                                fVar.f357c = typedArray.getString(index);
                                break;
                            } else {
                                fVar.f356b = typedArray.getResourceId(index, fVar.f356b);
                                break;
                            }
                        } else {
                            fVar.f356b = typedArray.getResourceId(index, fVar.f356b);
                            if (fVar.f356b == -1) {
                                fVar.f357c = typedArray.getString(index);
                                break;
                            } else {
                                break;
                            }
                        }
                    case 12:
                        fVar.f355a = typedArray.getInt(index, fVar.f355a);
                        break;
                    case 13:
                        fVar.z = typedArray.getInteger(index, fVar.z);
                        break;
                    case 14:
                        fVar.K = typedArray.getFloat(index, fVar.K);
                        break;
                    case 15:
                        fVar.L = typedArray.getDimension(index, fVar.L);
                        break;
                    case 16:
                        fVar.M = typedArray.getDimension(index, fVar.M);
                        break;
                    case 17:
                        if (Build.VERSION.SDK_INT >= 21) {
                            fVar.N = typedArray.getDimension(index, fVar.N);
                            break;
                        } else {
                            break;
                        }
                    case 18:
                        fVar.O = typedArray.getFloat(index, fVar.O);
                        break;
                    case 19:
                        fVar.G = typedArray.getDimension(index, fVar.G);
                        break;
                    case 20:
                        fVar.H = typedArray.getDimension(index, fVar.H);
                        break;
                }
            }
        }
    }

    public f() {
        this.f358d = 1;
        this.e = new HashMap<>();
    }

    @Override // androidx.constraintlayout.motion.widget.e
    public void b(HashMap<String, Integer> hashMap) {
        if (this.z != -1) {
            if (!Float.isNaN(this.B)) {
                hashMap.put("alpha", Integer.valueOf(this.z));
            }
            if (!Float.isNaN(this.C)) {
                hashMap.put("elevation", Integer.valueOf(this.z));
            }
            if (!Float.isNaN(this.D)) {
                hashMap.put("rotation", Integer.valueOf(this.z));
            }
            if (!Float.isNaN(this.E)) {
                hashMap.put("rotationX", Integer.valueOf(this.z));
            }
            if (!Float.isNaN(this.F)) {
                hashMap.put("rotationY", Integer.valueOf(this.z));
            }
            if (!Float.isNaN(this.G)) {
                hashMap.put("transformPivotX", Integer.valueOf(this.z));
            }
            if (!Float.isNaN(this.H)) {
                hashMap.put("transformPivotY", Integer.valueOf(this.z));
            }
            if (!Float.isNaN(this.L)) {
                hashMap.put("translationX", Integer.valueOf(this.z));
            }
            if (!Float.isNaN(this.M)) {
                hashMap.put("translationY", Integer.valueOf(this.z));
            }
            if (!Float.isNaN(this.N)) {
                hashMap.put("translationZ", Integer.valueOf(this.z));
            }
            if (!Float.isNaN(this.I)) {
                hashMap.put("transitionPathRotate", Integer.valueOf(this.z));
            }
            if (!Float.isNaN(this.J)) {
                hashMap.put("scaleX", Integer.valueOf(this.z));
            }
            if (!Float.isNaN(this.K)) {
                hashMap.put("scaleY", Integer.valueOf(this.z));
            }
            if (!Float.isNaN(this.O)) {
                hashMap.put(NotificationCompat.l0, Integer.valueOf(this.z));
            }
            if (this.e.size() > 0) {
                Iterator<String> it = this.e.keySet().iterator();
                while (it.hasNext()) {
                    hashMap.put("CUSTOM," + it.next(), Integer.valueOf(this.z));
                }
            }
        }
    }

    @Override // androidx.constraintlayout.motion.widget.e
    public void a(Context context, AttributeSet attributeSet) {
        a.a(this, context.obtainStyledAttributes(attributeSet, R.styleable.KeyAttribute));
    }

    int a() {
        return this.z;
    }

    @Override // androidx.constraintlayout.motion.widget.e
    public void a(HashSet<String> hashSet) {
        if (!Float.isNaN(this.B)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.C)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.D)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.E)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.F)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.G)) {
            hashSet.add("transformPivotX");
        }
        if (!Float.isNaN(this.H)) {
            hashSet.add("transformPivotY");
        }
        if (!Float.isNaN(this.L)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.M)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.N)) {
            hashSet.add("translationZ");
        }
        if (!Float.isNaN(this.I)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.J)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.K)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.O)) {
            hashSet.add(NotificationCompat.l0);
        }
        if (this.e.size() > 0) {
            Iterator<String> it = this.e.keySet().iterator();
            while (it.hasNext()) {
                hashSet.add("CUSTOM," + it.next());
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0054, code lost:
        if (r1.equals("transitionPathRotate") != false) goto L_0x00d9;
     */
    @Override // androidx.constraintlayout.motion.widget.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(java.util.HashMap<java.lang.String, androidx.constraintlayout.motion.widget.u> r7) {
        /*
            Method dump skipped, instructions count: 578
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.f.a(java.util.HashMap):void");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // androidx.constraintlayout.motion.widget.e
    public void a(String str, Object obj) {
        char c2;
        switch (str.hashCode()) {
            case -1913008125:
                if (str.equals("motionProgress")) {
                    c2 = 3;
                    break;
                }
                c2 = 65535;
                break;
            case -1812823328:
                if (str.equals("transitionEasing")) {
                    c2 = 11;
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
                    c2 = 14;
                    break;
                }
                c2 = 65535;
                break;
            case -1225497656:
                if (str.equals("translationY")) {
                    c2 = 15;
                    break;
                }
                c2 = 65535;
                break;
            case -987906986:
                if (str.equals("pivotX")) {
                    c2 = 7;
                    break;
                }
                c2 = 65535;
                break;
            case -987906985:
                if (str.equals("pivotY")) {
                    c2 = '\b';
                    break;
                }
                c2 = 65535;
                break;
            case -908189618:
                if (str.equals("scaleX")) {
                    c2 = '\t';
                    break;
                }
                c2 = 65535;
                break;
            case -908189617:
                if (str.equals("scaleY")) {
                    c2 = '\n';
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
                    c2 = '\r';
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
            case 579057826:
                if (str.equals("curveFit")) {
                    c2 = 1;
                    break;
                }
                c2 = 65535;
                break;
            case 1317633238:
                if (str.equals("mTranslationZ")) {
                    c2 = 16;
                    break;
                }
                c2 = 65535;
                break;
            case 1941332754:
                if (str.equals("visibility")) {
                    c2 = '\f';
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
                this.B = b(obj);
                return;
            case 1:
                this.z = c(obj);
                return;
            case 2:
                this.C = b(obj);
                return;
            case 3:
                this.O = b(obj);
                return;
            case 4:
                this.D = b(obj);
                return;
            case 5:
                this.E = b(obj);
                return;
            case 6:
                this.F = b(obj);
                return;
            case 7:
                this.G = b(obj);
                return;
            case '\b':
                this.H = b(obj);
                return;
            case '\t':
                this.J = b(obj);
                return;
            case '\n':
                this.K = b(obj);
                return;
            case 11:
                this.y = obj.toString();
                return;
            case '\f':
                this.A = a(obj);
                return;
            case '\r':
                this.I = b(obj);
                return;
            case 14:
                this.L = b(obj);
                return;
            case 15:
                this.M = b(obj);
                return;
            case 16:
                this.N = b(obj);
                return;
            default:
                return;
        }
    }
}
