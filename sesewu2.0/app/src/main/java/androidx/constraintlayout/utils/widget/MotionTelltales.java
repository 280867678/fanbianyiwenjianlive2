package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.ViewParent;
import android.view.animation.Interpolator;
import androidx.constraintlayout.motion.widget.MotionLayout;
import java.util.HashMap;
import tencent.p020a0.C0820f;
import tencent.p674v.CurveFit;
import tencent.p674v.VelocityMatrix;
import tencent.p705w.KeyCycleOscillator;
import tencent.p705w.MotionController;
import tencent.p705w.MotionInterpolator;
import tencent.p705w.MotionPaths;
import tencent.p705w.SplineSet;

/* loaded from: classes.dex */
public class MotionTelltales extends MockView {

    /* renamed from: l */
    public Paint f669l;

    /* renamed from: m */
    public MotionLayout f670m;

    /* renamed from: n */
    public float[] f671n;

    /* renamed from: o */
    public Matrix f672o;

    /* renamed from: p */
    public int f673p;

    /* renamed from: q */
    public int f674q;

    /* renamed from: r */
    public float f675r;

    public MotionTelltales(Context context) {
        super(context);
        this.f669l = new Paint();
        this.f671n = new float[2];
        this.f672o = new Matrix();
        this.f673p = 0;
        this.f674q = -65281;
        this.f675r = 0.25f;
        m12392a(context, null);
    }

    /* renamed from: a */
    private void m12392a(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0820f.f5272r);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == 0) {
                    this.f674q = obtainStyledAttributes.getColor(index, this.f674q);
                } else if (index == 2) {
                    this.f673p = obtainStyledAttributes.getInt(index, this.f673p);
                } else if (index == 1) {
                    this.f675r = obtainStyledAttributes.getFloat(index, this.f675r);
                }
            }
        }
        this.f669l.setColor(this.f674q);
        this.f669l.setStrokeWidth(5.0f);
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // androidx.constraintlayout.utils.widget.MockView, android.view.View
    public void onDraw(Canvas canvas) {
        float f;
        int i;
        int i2;
        int i3;
        int i4;
        float[] fArr;
        float[] fArr2;
        int i5;
        int i6;
        SplineSet qVar;
        SplineSet qVar2;
        SplineSet qVar3;
        SplineSet qVar4;
        float[] fArr3;
        float f2;
        int i7;
        double[] dArr;
        float f3;
        int i8;
        VelocityMatrix hVar;
        MotionTelltales motionTelltales = this;
        super.onDraw(canvas);
        getMatrix().invert(motionTelltales.f672o);
        if (motionTelltales.f670m == null) {
            ViewParent parent = getParent();
            if (parent instanceof MotionLayout) {
                motionTelltales.f670m = (MotionLayout) parent;
                return;
            }
            return;
        }
        int width = getWidth();
        int height = getHeight();
        int i9 = 5;
        float[] fArr4 = {0.1f, 0.25f, 0.5f, 0.75f, 0.9f};
        int i10 = 0;
        while (i10 < i9) {
            float f4 = fArr4[i10];
            int i11 = 0;
            while (i11 < i9) {
                float f5 = fArr4[i11];
                MotionLayout motionLayout = motionTelltales.f670m;
                float[] fArr5 = motionTelltales.f671n;
                int i12 = motionTelltales.f673p;
                float f6 = motionLayout.f582t;
                float f7 = motionLayout.f552O;
                if (motionLayout.f580s != null) {
                    float signum = Math.signum(motionLayout.f554Q - f7);
                    float interpolation = motionLayout.f580s.getInterpolation(motionLayout.f552O + 1.0E-5f);
                    float interpolation2 = motionLayout.f580s.getInterpolation(motionLayout.f552O);
                    f6 = (((interpolation - interpolation2) / 1.0E-5f) * signum) / motionLayout.f540C;
                    f7 = interpolation2;
                }
                Interpolator interpolator = motionLayout.f580s;
                if (interpolator instanceof MotionInterpolator) {
                    f6 = ((MotionInterpolator) interpolator).mo2013a();
                }
                float f8 = f6;
                MotionController mVar = motionLayout.f536A.get(motionTelltales);
                if ((i12 & 1) == 0) {
                    int width2 = getWidth();
                    int height2 = getHeight();
                    float a = mVar.m2018a(f7, mVar.f22986u);
                    HashMap<String, SplineSet> hashMap = mVar.f22989x;
                    SplineSet qVar5 = hashMap == null ? null : hashMap.get("translationX");
                    HashMap<String, SplineSet> hashMap2 = mVar.f22989x;
                    fArr = fArr4;
                    if (hashMap2 == null) {
                        i6 = i12;
                        qVar = null;
                    } else {
                        qVar = hashMap2.get("translationY");
                        i6 = i12;
                    }
                    HashMap<String, SplineSet> hashMap3 = mVar.f22989x;
                    i4 = i10;
                    if (hashMap3 == null) {
                        i3 = i11;
                        qVar2 = null;
                    } else {
                        qVar2 = hashMap3.get("rotation");
                        i3 = i11;
                    }
                    HashMap<String, SplineSet> hashMap4 = mVar.f22989x;
                    i2 = height;
                    if (hashMap4 == null) {
                        i = width;
                        qVar3 = null;
                    } else {
                        qVar3 = hashMap4.get("scaleX");
                        i = width;
                    }
                    HashMap<String, SplineSet> hashMap5 = mVar.f22989x;
                    if (hashMap5 == null) {
                        f = f8;
                        qVar4 = null;
                    } else {
                        qVar4 = hashMap5.get("scaleY");
                        f = f8;
                    }
                    HashMap<String, KeyCycleOscillator> hashMap6 = mVar.f22990y;
                    KeyCycleOscillator fVar = hashMap6 == null ? null : hashMap6.get("translationX");
                    HashMap<String, KeyCycleOscillator> hashMap7 = mVar.f22990y;
                    KeyCycleOscillator fVar2 = hashMap7 == null ? null : hashMap7.get("translationY");
                    HashMap<String, KeyCycleOscillator> hashMap8 = mVar.f22990y;
                    KeyCycleOscillator fVar3 = hashMap8 == null ? null : hashMap8.get("rotation");
                    HashMap<String, KeyCycleOscillator> hashMap9 = mVar.f22990y;
                    KeyCycleOscillator fVar4 = hashMap9 == null ? null : hashMap9.get("scaleX");
                    HashMap<String, KeyCycleOscillator> hashMap10 = mVar.f22990y;
                    KeyCycleOscillator fVar5 = hashMap10 == null ? null : hashMap10.get("scaleY");
                    VelocityMatrix hVar2 = new VelocityMatrix();
                    hVar2.f21640e = 0.0f;
                    hVar2.f21639d = 0.0f;
                    hVar2.f21638c = 0.0f;
                    hVar2.f21637b = 0.0f;
                    hVar2.f21636a = 0.0f;
                    hVar2.m2955b(qVar2, a);
                    hVar2.m2952e(qVar5, qVar, a);
                    hVar2.m2953d(qVar3, qVar4, a);
                    if (fVar3 != null) {
                        hVar2.f21640e = fVar3.m2031b(a);
                    }
                    if (fVar != null) {
                        hVar2.f21638c = fVar.m2031b(a);
                    }
                    if (fVar2 != null) {
                        hVar2.f21639d = fVar2.m2031b(a);
                    }
                    hVar2.m2954c(fVar4, fVar5, a);
                    CurveFit bVar = mVar.f22974i;
                    if (bVar != null) {
                        double[] dArr2 = mVar.f22979n;
                        if (dArr2.length > 0) {
                            double d = a;
                            bVar.mo2970c(d, dArr2);
                            mVar.f22974i.mo2967f(d, mVar.f22980o);
                            hVar = hVar2;
                            i8 = i6;
                            fArr3 = fArr5;
                            f3 = f5;
                            mVar.f22969d.m2008h(f5, f4, fArr5, mVar.f22978m, mVar.f22980o, mVar.f22979n);
                        } else {
                            hVar = hVar2;
                            f3 = f5;
                            fArr3 = fArr5;
                            i8 = i6;
                        }
                        hVar.m2956a(f3, f4, width2, height2, fArr3);
                        i7 = i8;
                        f2 = f3;
                    } else if (mVar.f22973h != null) {
                        double a2 = mVar.m2018a(a, mVar.f22986u);
                        mVar.f22973h[0].mo2967f(a2, mVar.f22980o);
                        mVar.f22973h[0].mo2970c(a2, mVar.f22979n);
                        float f9 = mVar.f22986u[0];
                        int i13 = 0;
                        while (true) {
                            dArr = mVar.f22980o;
                            if (i13 >= dArr.length) {
                                break;
                            }
                            dArr[i13] = dArr[i13] * f9;
                            i13++;
                        }
                        i7 = i6;
                        fArr3 = fArr5;
                        f2 = f5;
                        mVar.f22969d.m2008h(f5, f4, fArr5, mVar.f22978m, dArr, mVar.f22979n);
                        hVar2.m2956a(f2, f4, width2, height2, fArr3);
                    } else {
                        MotionPaths oVar = mVar.f22970e;
                        KeyCycleOscillator fVar6 = fVar5;
                        float f10 = oVar.f22997e;
                        MotionPaths oVar2 = mVar.f22969d;
                        KeyCycleOscillator fVar7 = fVar4;
                        float f11 = f10 - oVar2.f22997e;
                        KeyCycleOscillator fVar8 = fVar2;
                        float f12 = oVar.f22998f - oVar2.f22998f;
                        KeyCycleOscillator fVar9 = fVar;
                        fArr5[0] = (((oVar.f22999g - oVar2.f22999g) + f11) * f5) + ((1.0f - f5) * f11);
                        fArr5[1] = (((oVar.f23000h - oVar2.f23000h) + f12) * f4) + ((1.0f - f4) * f12);
                        hVar2.f21640e = 0.0f;
                        hVar2.f21639d = 0.0f;
                        hVar2.f21638c = 0.0f;
                        hVar2.f21637b = 0.0f;
                        hVar2.f21636a = 0.0f;
                        hVar2.m2955b(qVar2, a);
                        hVar2.m2952e(qVar5, qVar, a);
                        hVar2.m2953d(qVar3, qVar4, a);
                        if (fVar3 != null) {
                            hVar2.f21640e = fVar3.m2031b(a);
                        }
                        if (fVar9 != null) {
                            hVar2.f21638c = fVar9.m2031b(a);
                        }
                        if (fVar8 != null) {
                            hVar2.f21639d = fVar8.m2031b(a);
                        }
                        hVar2.m2954c(fVar7, fVar6, a);
                        i5 = i6;
                        fArr2 = fArr5;
                        hVar2.m2956a(f5, f4, width2, height2, fArr5);
                    }
                    i5 = i7;
                    f5 = f2;
                    fArr2 = fArr3;
                } else {
                    i = width;
                    i2 = height;
                    f = f8;
                    fArr = fArr4;
                    i4 = i10;
                    i5 = i12;
                    fArr2 = fArr5;
                    i3 = i11;
                    mVar.m2017b(f7, f5, f4, fArr2);
                }
                if (i5 < 2) {
                    fArr2[0] = fArr2[0] * f;
                    fArr2[1] = fArr2[1] * f;
                }
                motionTelltales = this;
                motionTelltales.f672o.mapVectors(motionTelltales.f671n);
                width = i;
                float f13 = width * f5;
                height = i2;
                float f14 = height * f4;
                float[] fArr6 = motionTelltales.f671n;
                float f15 = fArr6[0];
                float f16 = motionTelltales.f675r;
                float f17 = f14 - (fArr6[1] * f16);
                motionTelltales.f672o.mapVectors(fArr6);
                canvas.drawLine(f13, f14, f13 - (f15 * f16), f17, motionTelltales.f669l);
                i11 = i3 + 1;
                fArr4 = fArr;
                i10 = i4;
                i9 = 5;
            }
            i10++;
            i9 = 5;
        }
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        postInvalidate();
    }

    public void setText(CharSequence charSequence) {
        this.f663f = charSequence.toString();
        requestLayout();
    }

    public MotionTelltales(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f669l = new Paint();
        this.f671n = new float[2];
        this.f672o = new Matrix();
        this.f673p = 0;
        this.f674q = -65281;
        this.f675r = 0.25f;
        m12392a(context, attributeSet);
    }

    public MotionTelltales(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f669l = new Paint();
        this.f671n = new float[2];
        this.f672o = new Matrix();
        this.f673p = 0;
        this.f674q = -65281;
        this.f675r = 0.25f;
        m12392a(context, attributeSet);
    }
}
