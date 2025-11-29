package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.ViewParent;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.C0220R;

/* loaded from: classes.dex */
public class MotionTelltales extends MockView {

    /* renamed from: l */
    public Paint f2623l;

    /* renamed from: m */
    public MotionLayout f2624m;

    /* renamed from: n */
    public float[] f2625n;

    /* renamed from: o */
    public Matrix f2626o;

    /* renamed from: p */
    public int f2627p;

    /* renamed from: q */
    public int f2628q;

    /* renamed from: r */
    public float f2629r;

    public MotionTelltales(Context context) {
        super(context);
        this.f2623l = new Paint();
        this.f2625n = new float[2];
        this.f2626o = new Matrix();
        this.f2627p = 0;
        this.f2628q = -65281;
        this.f2629r = 0.25f;
        m40557a(context, null);
    }

    /* renamed from: a */
    private void m40557a(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0220R.styleable.MotionTelltales);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == C0220R.styleable.MotionTelltales_telltales_tailColor) {
                    this.f2628q = obtainStyledAttributes.getColor(index, this.f2628q);
                } else if (index == C0220R.styleable.MotionTelltales_telltales_velocityMode) {
                    this.f2627p = obtainStyledAttributes.getInt(index, this.f2627p);
                } else if (index == C0220R.styleable.MotionTelltales_telltales_tailScale) {
                    this.f2629r = obtainStyledAttributes.getFloat(index, this.f2629r);
                }
            }
        }
        this.f2623l.setColor(this.f2628q);
        this.f2623l.setStrokeWidth(5.0f);
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // androidx.constraintlayout.utils.widget.MockView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        getMatrix().invert(this.f2626o);
        if (this.f2624m == null) {
            ViewParent parent = getParent();
            if (parent instanceof MotionLayout) {
                this.f2624m = (MotionLayout) parent;
                return;
            }
            return;
        }
        int width = getWidth();
        int height = getHeight();
        float[] fArr = {0.1f, 0.25f, 0.5f, 0.75f, 0.9f};
        for (float f : fArr) {
            for (float f2 : fArr) {
                this.f2624m.m41165a(this, f2, f, this.f2625n, this.f2627p);
                this.f2626o.mapVectors(this.f2625n);
                float f3 = width * f2;
                float f4 = height * f;
                float[] fArr2 = this.f2625n;
                float f5 = fArr2[0];
                float f6 = this.f2629r;
                float f7 = f4 - (fArr2[1] * f6);
                this.f2626o.mapVectors(fArr2);
                canvas.drawLine(f3, f4, f3 - (f5 * f6), f7, this.f2623l);
            }
        }
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        postInvalidate();
    }

    public void setText(CharSequence charSequence) {
        this.f2617f = charSequence.toString();
        requestLayout();
    }

    public MotionTelltales(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2623l = new Paint();
        this.f2625n = new float[2];
        this.f2626o = new Matrix();
        this.f2627p = 0;
        this.f2628q = -65281;
        this.f2629r = 0.25f;
        m40557a(context, attributeSet);
    }

    public MotionTelltales(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f2623l = new Paint();
        this.f2625n = new float[2];
        this.f2626o = new Matrix();
        this.f2627p = 0;
        this.f2628q = -65281;
        this.f2629r = 0.25f;
        m40557a(context, attributeSet);
    }
}
