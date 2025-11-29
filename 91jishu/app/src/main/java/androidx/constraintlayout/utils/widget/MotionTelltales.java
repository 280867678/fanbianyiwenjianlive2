package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.ViewParent;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.C0416f;

/* loaded from: classes.dex */
public class MotionTelltales extends MockView {

    /* renamed from: l */
    private Paint f1861l;

    /* renamed from: m */
    MotionLayout f1862m;

    /* renamed from: n */
    float[] f1863n;

    /* renamed from: o */
    Matrix f1864o;

    /* renamed from: p */
    int f1865p;

    /* renamed from: q */
    int f1866q;

    /* renamed from: r */
    float f1867r;

    public MotionTelltales(Context context) {
        super(context);
        this.f1861l = new Paint();
        this.f1863n = new float[2];
        this.f1864o = new Matrix();
        this.f1865p = 0;
        this.f1866q = -65281;
        this.f1867r = 0.25f;
        m24950a(context, null);
    }

    public MotionTelltales(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1861l = new Paint();
        this.f1863n = new float[2];
        this.f1864o = new Matrix();
        this.f1865p = 0;
        this.f1866q = -65281;
        this.f1867r = 0.25f;
        m24950a(context, attributeSet);
    }

    public MotionTelltales(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f1861l = new Paint();
        this.f1863n = new float[2];
        this.f1864o = new Matrix();
        this.f1865p = 0;
        this.f1866q = -65281;
        this.f1867r = 0.25f;
        m24950a(context, attributeSet);
    }

    /* renamed from: a */
    private void m24950a(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0416f.f2296S6);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == C0416f.f2305T6) {
                    this.f1866q = obtainStyledAttributes.getColor(index, this.f1866q);
                } else if (index == C0416f.f2323V6) {
                    this.f1865p = obtainStyledAttributes.getInt(index, this.f1865p);
                } else if (index == C0416f.f2314U6) {
                    this.f1867r = obtainStyledAttributes.getFloat(index, this.f1867r);
                }
            }
            obtainStyledAttributes.recycle();
        }
        this.f1861l.setColor(this.f1866q);
        this.f1861l.setStrokeWidth(5.0f);
    }

    @Override // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // androidx.constraintlayout.utils.widget.MockView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        getMatrix().invert(this.f1864o);
        if (this.f1862m == null) {
            ViewParent parent = getParent();
            if (!(parent instanceof MotionLayout)) {
                return;
            }
            this.f1862m = (MotionLayout) parent;
            return;
        }
        int width = getWidth();
        int height = getHeight();
        float[] fArr = {0.1f, 0.25f, 0.5f, 0.75f, 0.9f};
        for (int i = 0; i < 5; i++) {
            float f = fArr[i];
            for (int i2 = 0; i2 < 5; i2++) {
                float f2 = fArr[i2];
                this.f1862m.m25340h0(this, f2, f, this.f1863n, this.f1865p);
                this.f1864o.mapVectors(this.f1863n);
                float f3 = width * f2;
                float f4 = height * f;
                float[] fArr2 = this.f1863n;
                float f5 = fArr2[0];
                float f6 = this.f1867r;
                float f7 = f4 - (fArr2[1] * f6);
                this.f1864o.mapVectors(fArr2);
                canvas.drawLine(f3, f4, f3 - (f5 * f6), f7, this.f1861l);
            }
        }
    }

    @Override // android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        postInvalidate();
    }

    public void setText(CharSequence charSequence) {
        this.f1855f = charSequence.toString();
        requestLayout();
    }
}
