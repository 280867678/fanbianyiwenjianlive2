package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.motion.p016a.Easing;
import androidx.constraintlayout.widget.C0416R;
import java.util.HashMap;

/* renamed from: androidx.constraintlayout.motion.widget.k */
/* loaded from: classes.dex */
public class KeyPosition extends KeyPositionBase {

    /* renamed from: I */
    public static final int f2335I = 2;

    /* renamed from: J */
    public static final int f2336J = 1;

    /* renamed from: K */
    public static final int f2337K = 0;

    /* renamed from: M */
    static final int f2338M = 2;

    /* renamed from: P */
    private static final String f2339P = "KeyPosition";

    /* renamed from: S */
    private static final String f2340S = "percentY";

    /* renamed from: T */
    private static final String f2341T = "percentX";

    /* renamed from: y */
    static final String f2342y = "KeyPosition";

    /* renamed from: z */
    String f2354z = null;

    /* renamed from: A */
    int f2343A = f2195a;

    /* renamed from: B */
    int f2344B = 0;

    /* renamed from: C */
    float f2345C = Float.NaN;

    /* renamed from: D */
    float f2346D = Float.NaN;

    /* renamed from: E */
    float f2347E = Float.NaN;

    /* renamed from: F */
    float f2348F = Float.NaN;

    /* renamed from: G */
    float f2349G = Float.NaN;

    /* renamed from: H */
    float f2350H = Float.NaN;

    /* renamed from: L */
    int f2351L = 0;

    /* renamed from: Q */
    private float f2352Q = Float.NaN;

    /* renamed from: R */
    private float f2353R = Float.NaN;

    @Override // androidx.constraintlayout.motion.widget.Key
    /* renamed from: a */
    public void mo41709a(HashMap<String, SplineSet> hashMap) {
    }

    public KeyPosition() {
        this.f2217e = 2;
    }

    @Override // androidx.constraintlayout.motion.widget.Key
    /* renamed from: a */
    public void mo41717a(Context context, AttributeSet attributeSet) {
        C0340a.m41761b(this, context.obtainStyledAttributes(attributeSet, C0416R.styleable.KeyPosition));
    }

    @Override // androidx.constraintlayout.motion.widget.KeyPositionBase
    /* renamed from: a */
    void mo41759a(int i, int i2, float f, float f2, float f3, float f4) {
        switch (this.f2351L) {
            case 1:
                m41768a(f, f2, f3, f4);
                return;
            case 2:
                m41767a(i, i2);
                return;
            default:
                m41765b(f, f2, f3, f4);
                return;
        }
    }

    /* renamed from: a */
    private void m41767a(int i, int i2) {
        float f = this.f2347E;
        float f2 = 0;
        this.f2352Q = ((i - 0) * f) + f2;
        this.f2353R = ((i2 - 0) * f) + f2;
    }

    /* renamed from: a */
    private void m41768a(float f, float f2, float f3, float f4) {
        float f5 = f3 - f;
        float f6 = f4 - f2;
        float f7 = this.f2347E;
        float f8 = this.f2348F;
        this.f2352Q = f + (f5 * f7) + ((-f6) * f8);
        this.f2353R = f2 + (f6 * f7) + (f5 * f8);
    }

    /* renamed from: b */
    private void m41765b(float f, float f2, float f3, float f4) {
        float f5 = f3 - f;
        float f6 = f4 - f2;
        float f7 = 0.0f;
        float f8 = Float.isNaN(this.f2347E) ? 0.0f : this.f2347E;
        float f9 = Float.isNaN(this.f2350H) ? 0.0f : this.f2350H;
        float f10 = Float.isNaN(this.f2348F) ? 0.0f : this.f2348F;
        if (!Float.isNaN(this.f2349G)) {
            f7 = this.f2349G;
        }
        this.f2352Q = (int) (f + (f8 * f5) + (f7 * f6));
        this.f2353R = (int) (f2 + (f5 * f9) + (f6 * f10));
    }

    @Override // androidx.constraintlayout.motion.widget.KeyPositionBase
    /* renamed from: a */
    float mo41760a() {
        return this.f2352Q;
    }

    @Override // androidx.constraintlayout.motion.widget.KeyPositionBase
    /* renamed from: b */
    float mo41756b() {
        return this.f2353R;
    }

    @Override // androidx.constraintlayout.motion.widget.KeyPositionBase
    /* renamed from: a */
    public void mo41757a(View view, RectF rectF, RectF rectF2, float f, float f2, String[] strArr, float[] fArr) {
        switch (this.f2351L) {
            case 1:
                m41766a(rectF, rectF2, f, f2, strArr, fArr);
                return;
            case 2:
                m41763b(view, rectF, rectF2, f, f2, strArr, fArr);
                return;
            default:
                m41764b(rectF, rectF2, f, f2, strArr, fArr);
                return;
        }
    }

    /* renamed from: a */
    void m41766a(RectF rectF, RectF rectF2, float f, float f2, String[] strArr, float[] fArr) {
        float centerX = rectF.centerX();
        float centerY = rectF.centerY();
        float centerX2 = rectF2.centerX() - centerX;
        float centerY2 = rectF2.centerY() - centerY;
        float hypot = (float) Math.hypot(centerX2, centerY2);
        if (hypot < 1.0E-4d) {
            System.out.println("distance ~ 0");
            fArr[0] = 0.0f;
            fArr[1] = 0.0f;
            return;
        }
        float f3 = centerX2 / hypot;
        float f4 = centerY2 / hypot;
        float f5 = f2 - centerY;
        float f6 = f - centerX;
        float f7 = ((f3 * f5) - (f6 * f4)) / hypot;
        float f8 = ((f3 * f6) + (f4 * f5)) / hypot;
        if (strArr[0] == null) {
            strArr[0] = f2341T;
            strArr[1] = f2340S;
            fArr[0] = f8;
            fArr[1] = f7;
        } else if (f2341T.equals(strArr[0])) {
            fArr[0] = f8;
            fArr[1] = f7;
        }
    }

    /* renamed from: b */
    void m41763b(View view, RectF rectF, RectF rectF2, float f, float f2, String[] strArr, float[] fArr) {
        rectF.centerX();
        rectF.centerY();
        rectF2.centerX();
        rectF2.centerY();
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        int width = viewGroup.getWidth();
        int height = viewGroup.getHeight();
        if (strArr[0] == null) {
            strArr[0] = f2341T;
            fArr[0] = f / width;
            strArr[1] = f2340S;
            fArr[1] = f2 / height;
        } else if (f2341T.equals(strArr[0])) {
            fArr[0] = f / width;
            fArr[1] = f2 / height;
        } else {
            fArr[1] = f / width;
            fArr[0] = f2 / height;
        }
    }

    /* renamed from: b */
    void m41764b(RectF rectF, RectF rectF2, float f, float f2, String[] strArr, float[] fArr) {
        float centerX = rectF.centerX();
        float centerY = rectF.centerY();
        float centerX2 = rectF2.centerX() - centerX;
        float centerY2 = rectF2.centerY() - centerY;
        if (strArr[0] == null) {
            strArr[0] = f2341T;
            fArr[0] = (f - centerX) / centerX2;
            strArr[1] = f2340S;
            fArr[1] = (f2 - centerY) / centerY2;
        } else if (f2341T.equals(strArr[0])) {
            fArr[0] = (f - centerX) / centerX2;
            fArr[1] = (f2 - centerY) / centerY2;
        } else {
            fArr[1] = (f - centerX) / centerX2;
            fArr[0] = (f2 - centerY) / centerY2;
        }
    }

    @Override // androidx.constraintlayout.motion.widget.KeyPositionBase
    /* renamed from: a */
    public boolean mo41758a(int i, int i2, RectF rectF, RectF rectF2, float f, float f2) {
        mo41759a(i, i2, rectF.centerX(), rectF.centerY(), rectF2.centerX(), rectF2.centerY());
        return Math.abs(f - this.f2352Q) < 20.0f && Math.abs(f2 - this.f2353R) < 20.0f;
    }

    /* compiled from: KeyPosition.java */
    /* renamed from: androidx.constraintlayout.motion.widget.k$a */
    /* loaded from: classes.dex */
    private static class C0340a {

        /* renamed from: a */
        private static final int f2355a = 1;

        /* renamed from: b */
        private static final int f2356b = 2;

        /* renamed from: c */
        private static final int f2357c = 3;

        /* renamed from: d */
        private static final int f2358d = 4;

        /* renamed from: e */
        private static final int f2359e = 5;

        /* renamed from: f */
        private static final int f2360f = 6;

        /* renamed from: g */
        private static final int f2361g = 7;

        /* renamed from: h */
        private static final int f2362h = 8;

        /* renamed from: i */
        private static final int f2363i = 9;

        /* renamed from: j */
        private static final int f2364j = 10;

        /* renamed from: k */
        private static final int f2365k = 11;

        /* renamed from: l */
        private static final int f2366l = 12;

        /* renamed from: m */
        private static SparseIntArray f2367m = new SparseIntArray();

        private C0340a() {
        }

        static {
            f2367m.append(C0416R.styleable.KeyPosition_motionTarget, 1);
            f2367m.append(C0416R.styleable.KeyPosition_framePosition, 2);
            f2367m.append(C0416R.styleable.KeyPosition_transitionEasing, 3);
            f2367m.append(C0416R.styleable.KeyPosition_curveFit, 4);
            f2367m.append(C0416R.styleable.KeyPosition_drawPath, 5);
            f2367m.append(C0416R.styleable.KeyPosition_percentX, 6);
            f2367m.append(C0416R.styleable.KeyPosition_percentY, 7);
            f2367m.append(C0416R.styleable.KeyPosition_keyPositionType, 9);
            f2367m.append(C0416R.styleable.KeyPosition_sizePercent, 8);
            f2367m.append(C0416R.styleable.KeyPosition_percentWidth, 11);
            f2367m.append(C0416R.styleable.KeyPosition_percentHeight, 12);
            f2367m.append(C0416R.styleable.KeyPosition_pathMotionArc, 10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public static void m41761b(KeyPosition kVar, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArray.getIndex(i);
                switch (f2367m.get(index)) {
                    case 1:
                        if (!MotionLayout.f2063h) {
                            if (typedArray.peekValue(index).type == 3) {
                                kVar.f2216d = typedArray.getString(index);
                                break;
                            } else {
                                kVar.f2215c = typedArray.getResourceId(index, kVar.f2215c);
                                break;
                            }
                        } else {
                            kVar.f2215c = typedArray.getResourceId(index, kVar.f2215c);
                            if (kVar.f2215c == -1) {
                                kVar.f2216d = typedArray.getString(index);
                                break;
                            } else {
                                break;
                            }
                        }
                    case 2:
                        kVar.f2214b = typedArray.getInt(index, kVar.f2214b);
                        break;
                    case 3:
                        if (typedArray.peekValue(index).type == 3) {
                            kVar.f2354z = typedArray.getString(index);
                            break;
                        } else {
                            kVar.f2354z = Easing.f1975c[typedArray.getInteger(index, 0)];
                            break;
                        }
                    case 4:
                        kVar.f2369O = typedArray.getInteger(index, kVar.f2369O);
                        break;
                    case 5:
                        kVar.f2344B = typedArray.getInt(index, kVar.f2344B);
                        break;
                    case 6:
                        kVar.f2347E = typedArray.getFloat(index, kVar.f2347E);
                        break;
                    case 7:
                        kVar.f2348F = typedArray.getFloat(index, kVar.f2348F);
                        break;
                    case 8:
                        float f = typedArray.getFloat(index, kVar.f2346D);
                        kVar.f2345C = f;
                        kVar.f2346D = f;
                        break;
                    case 9:
                        kVar.f2351L = typedArray.getInt(index, kVar.f2351L);
                        break;
                    case 10:
                        kVar.f2343A = typedArray.getInt(index, kVar.f2343A);
                        break;
                    case 11:
                        kVar.f2345C = typedArray.getFloat(index, kVar.f2345C);
                        break;
                    case 12:
                        kVar.f2346D = typedArray.getFloat(index, kVar.f2346D);
                        break;
                    default:
                        Log.e("KeyPosition", "unused attribute 0x" + Integer.toHexString(index) + "   " + f2367m.get(index));
                        break;
                }
            }
            if (kVar.f2214b == -1) {
                Log.e("KeyPosition", "no frame position");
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
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case -1127236479:
                if (str.equals("percentWidth")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case -1017587252:
                if (str.equals("percentHeight")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case -827014263:
                if (str.equals("drawPath")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case -200259324:
                if (str.equals("sizePercent")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case 428090547:
                if (str.equals(f2341T)) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case 428090548:
                if (str.equals(f2340S)) {
                    c = 6;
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
                this.f2354z = obj.toString();
                return;
            case 1:
                this.f2344B = m41872b(obj);
                return;
            case 2:
                this.f2345C = m41874a(obj);
                return;
            case 3:
                this.f2346D = m41874a(obj);
                return;
            case 4:
                float a = m41874a(obj);
                this.f2345C = a;
                this.f2346D = a;
                return;
            case 5:
                this.f2347E = m41874a(obj);
                return;
            case 6:
                this.f2348F = m41874a(obj);
                return;
            default:
                return;
        }
    }
}
