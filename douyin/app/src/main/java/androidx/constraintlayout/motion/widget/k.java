package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.R;
import b.c.a.a.c;
import java.util.HashMap;

/* compiled from: KeyPosition.java */
/* loaded from: classes.dex */
public class k extends l {
    private static final String M = "KeyPosition";
    static final String N = "KeyPosition";
    public static final int O = 2;
    public static final int P = 1;
    public static final int Q = 0;
    static final int R = 2;
    private static final String S = "percentY";
    private static final String T = "percentX";
    String A = null;
    int B = e.f;
    int C = 0;
    float D = Float.NaN;
    float E = Float.NaN;
    float F = Float.NaN;
    float G = Float.NaN;
    float H = Float.NaN;
    float I = Float.NaN;
    int J = 0;
    private float K = Float.NaN;
    private float L = Float.NaN;

    /* compiled from: KeyPosition.java */
    /* loaded from: classes.dex */
    private static class a {

        /* renamed from: a  reason: collision with root package name */
        private static final int f384a = 1;

        /* renamed from: b  reason: collision with root package name */
        private static final int f385b = 2;

        /* renamed from: c  reason: collision with root package name */
        private static final int f386c = 3;

        /* renamed from: d  reason: collision with root package name */
        private static final int f387d = 4;
        private static final int e = 5;
        private static final int f = 6;
        private static final int g = 7;
        private static final int h = 8;
        private static final int i = 9;
        private static final int j = 10;
        private static final int k = 11;
        private static final int l = 12;
        private static SparseIntArray m = new SparseIntArray();

        static {
            m.append(R.styleable.KeyPosition_motionTarget, 1);
            m.append(R.styleable.KeyPosition_framePosition, 2);
            m.append(R.styleable.KeyPosition_transitionEasing, 3);
            m.append(R.styleable.KeyPosition_curveFit, 4);
            m.append(R.styleable.KeyPosition_drawPath, 5);
            m.append(R.styleable.KeyPosition_percentX, 6);
            m.append(R.styleable.KeyPosition_percentY, 7);
            m.append(R.styleable.KeyPosition_keyPositionType, 9);
            m.append(R.styleable.KeyPosition_sizePercent, 8);
            m.append(R.styleable.KeyPosition_percentWidth, 11);
            m.append(R.styleable.KeyPosition_percentHeight, 12);
            m.append(R.styleable.KeyPosition_pathMotionArc, 10);
        }

        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void b(k kVar, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = typedArray.getIndex(i2);
                switch (m.get(index)) {
                    case 1:
                        if (!MotionLayout.p2) {
                            if (typedArray.peekValue(index).type == 3) {
                                kVar.f357c = typedArray.getString(index);
                                break;
                            } else {
                                kVar.f356b = typedArray.getResourceId(index, kVar.f356b);
                                break;
                            }
                        } else {
                            kVar.f356b = typedArray.getResourceId(index, kVar.f356b);
                            if (kVar.f356b == -1) {
                                kVar.f357c = typedArray.getString(index);
                                break;
                            } else {
                                break;
                            }
                        }
                    case 2:
                        kVar.f355a = typedArray.getInt(index, kVar.f355a);
                        break;
                    case 3:
                        if (typedArray.peekValue(index).type == 3) {
                            kVar.A = typedArray.getString(index);
                            break;
                        } else {
                            kVar.A = c.k[typedArray.getInteger(index, 0)];
                            break;
                        }
                    case 4:
                        kVar.y = typedArray.getInteger(index, kVar.y);
                        break;
                    case 5:
                        kVar.C = typedArray.getInt(index, kVar.C);
                        break;
                    case 6:
                        kVar.F = typedArray.getFloat(index, kVar.F);
                        break;
                    case 7:
                        kVar.G = typedArray.getFloat(index, kVar.G);
                        break;
                    case 8:
                        float f2 = typedArray.getFloat(index, kVar.E);
                        kVar.D = f2;
                        kVar.E = f2;
                        break;
                    case 9:
                        kVar.J = typedArray.getInt(index, kVar.J);
                        break;
                    case 10:
                        kVar.B = typedArray.getInt(index, kVar.B);
                        break;
                    case 11:
                        kVar.D = typedArray.getFloat(index, kVar.D);
                        break;
                    case 12:
                        kVar.E = typedArray.getFloat(index, kVar.E);
                        break;
                    default:
                        Log.e("KeyPosition", "unused attribute 0x" + Integer.toHexString(index) + "   " + m.get(index));
                        break;
                }
            }
            if (kVar.f355a == -1) {
                Log.e("KeyPosition", "no frame position");
            }
        }
    }

    public k() {
        this.f358d = 2;
    }

    private void b(float f, float f2, float f3, float f4) {
        float f5 = f3 - f;
        float f6 = f4 - f2;
        float f7 = this.F;
        float f8 = this.G;
        this.K = f + (f5 * f7) + ((-f6) * f8);
        this.L = f2 + (f6 * f7) + (f5 * f8);
    }

    @Override // androidx.constraintlayout.motion.widget.e
    public void a(Context context, AttributeSet attributeSet) {
        a.b(this, context.obtainStyledAttributes(attributeSet, R.styleable.KeyPosition));
    }

    @Override // androidx.constraintlayout.motion.widget.e
    public void a(HashMap<String, u> hashMap) {
    }

    @Override // androidx.constraintlayout.motion.widget.l
    void a(int i, int i2, float f, float f2, float f3, float f4) {
        int i3 = this.J;
        if (i3 == 1) {
            b(f, f2, f3, f4);
        } else if (i3 != 2) {
            a(f, f2, f3, f4);
        } else {
            a(i, i2);
        }
    }

    @Override // androidx.constraintlayout.motion.widget.l
    float b() {
        return this.L;
    }

    void b(RectF rectF, RectF rectF2, float f, float f2, String[] strArr, float[] fArr) {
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
            strArr[0] = T;
            strArr[1] = S;
            fArr[0] = f8;
            fArr[1] = f7;
        } else if (T.equals(strArr[0])) {
            fArr[0] = f8;
            fArr[1] = f7;
        }
    }

    private void a(int i, int i2) {
        float f = this.F;
        float f2 = 0;
        this.K = ((i - 0) * f) + f2;
        this.L = ((i2 - 0) * f) + f2;
    }

    private void a(float f, float f2, float f3, float f4) {
        float f5 = f3 - f;
        float f6 = f4 - f2;
        float f7 = 0.0f;
        float f8 = Float.isNaN(this.F) ? 0.0f : this.F;
        float f9 = Float.isNaN(this.I) ? 0.0f : this.I;
        float f10 = Float.isNaN(this.G) ? 0.0f : this.G;
        if (!Float.isNaN(this.H)) {
            f7 = this.H;
        }
        this.K = (int) (f + (f8 * f5) + (f7 * f6));
        this.L = (int) (f2 + (f5 * f9) + (f6 * f10));
    }

    @Override // androidx.constraintlayout.motion.widget.l
    float a() {
        return this.K;
    }

    @Override // androidx.constraintlayout.motion.widget.l
    public void a(View view, RectF rectF, RectF rectF2, float f, float f2, String[] strArr, float[] fArr) {
        int i = this.J;
        if (i == 1) {
            b(rectF, rectF2, f, f2, strArr, fArr);
        } else if (i != 2) {
            a(rectF, rectF2, f, f2, strArr, fArr);
        } else {
            b(view, rectF, rectF2, f, f2, strArr, fArr);
        }
    }

    void a(RectF rectF, RectF rectF2, float f, float f2, String[] strArr, float[] fArr) {
        float centerX = rectF.centerX();
        float centerY = rectF.centerY();
        float centerX2 = rectF2.centerX() - centerX;
        float centerY2 = rectF2.centerY() - centerY;
        if (strArr[0] == null) {
            strArr[0] = T;
            fArr[0] = (f - centerX) / centerX2;
            strArr[1] = S;
            fArr[1] = (f2 - centerY) / centerY2;
        } else if (T.equals(strArr[0])) {
            fArr[0] = (f - centerX) / centerX2;
            fArr[1] = (f2 - centerY) / centerY2;
        } else {
            fArr[1] = (f - centerX) / centerX2;
            fArr[0] = (f2 - centerY) / centerY2;
        }
    }

    void b(View view, RectF rectF, RectF rectF2, float f, float f2, String[] strArr, float[] fArr) {
        rectF.centerX();
        rectF.centerY();
        rectF2.centerX();
        rectF2.centerY();
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        int width = viewGroup.getWidth();
        int height = viewGroup.getHeight();
        if (strArr[0] == null) {
            strArr[0] = T;
            fArr[0] = f / width;
            strArr[1] = S;
            fArr[1] = f2 / height;
        } else if (T.equals(strArr[0])) {
            fArr[0] = f / width;
            fArr[1] = f2 / height;
        } else {
            fArr[1] = f / width;
            fArr[0] = f2 / height;
        }
    }

    @Override // androidx.constraintlayout.motion.widget.l
    public boolean a(int i, int i2, RectF rectF, RectF rectF2, float f, float f2) {
        a(i, i2, rectF.centerX(), rectF.centerY(), rectF2.centerX(), rectF2.centerY());
        return Math.abs(f - this.K) < 20.0f && Math.abs(f2 - this.L) < 20.0f;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // androidx.constraintlayout.motion.widget.e
    public void a(String str, Object obj) {
        char c2;
        switch (str.hashCode()) {
            case -1812823328:
                if (str.equals("transitionEasing")) {
                    c2 = 0;
                    break;
                }
                c2 = 65535;
                break;
            case -1127236479:
                if (str.equals("percentWidth")) {
                    c2 = 2;
                    break;
                }
                c2 = 65535;
                break;
            case -1017587252:
                if (str.equals("percentHeight")) {
                    c2 = 3;
                    break;
                }
                c2 = 65535;
                break;
            case -827014263:
                if (str.equals("drawPath")) {
                    c2 = 1;
                    break;
                }
                c2 = 65535;
                break;
            case -200259324:
                if (str.equals("sizePercent")) {
                    c2 = 4;
                    break;
                }
                c2 = 65535;
                break;
            case 428090547:
                if (str.equals(T)) {
                    c2 = 5;
                    break;
                }
                c2 = 65535;
                break;
            case 428090548:
                if (str.equals(S)) {
                    c2 = 6;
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
                this.A = obj.toString();
                return;
            case 1:
                this.C = c(obj);
                return;
            case 2:
                this.D = b(obj);
                return;
            case 3:
                this.E = b(obj);
                return;
            case 4:
                float b2 = b(obj);
                this.D = b2;
                this.E = b2;
                return;
            case 5:
                this.F = b(obj);
                return;
            case 6:
                this.G = b(obj);
                return;
            default:
                return;
        }
    }
}
