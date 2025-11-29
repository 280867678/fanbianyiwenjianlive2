package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.ViewParent;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.R;

/* loaded from: classes.dex */
public class MotionTelltales extends MockView {
    private static final String G0 = "MotionTelltales";
    MotionLayout A0;
    float[] B0;
    Matrix C0;
    int D0;
    int E0;
    float F0;
    private Paint z0;

    public MotionTelltales(Context context) {
        super(context);
        this.z0 = new Paint();
        this.B0 = new float[2];
        this.C0 = new Matrix();
        this.D0 = 0;
        this.E0 = -65281;
        this.F0 = 0.25f;
        a(context, null);
    }

    private void a(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.MotionTelltales);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == R.styleable.MotionTelltales_telltales_tailColor) {
                    this.E0 = obtainStyledAttributes.getColor(index, this.E0);
                } else if (index == R.styleable.MotionTelltales_telltales_velocityMode) {
                    this.D0 = obtainStyledAttributes.getInt(index, this.D0);
                } else if (index == R.styleable.MotionTelltales_telltales_tailScale) {
                    this.F0 = obtainStyledAttributes.getFloat(index, this.F0);
                }
            }
            obtainStyledAttributes.recycle();
        }
        this.z0.setColor(this.E0);
        this.z0.setStrokeWidth(5.0f);
    }

    @Override // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // androidx.constraintlayout.utils.widget.MockView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        getMatrix().invert(this.C0);
        if (this.A0 == null) {
            ViewParent parent = getParent();
            if (parent instanceof MotionLayout) {
                this.A0 = (MotionLayout) parent;
                return;
            }
            return;
        }
        int width = getWidth();
        int height = getHeight();
        float[] fArr = {0.1f, 0.25f, 0.5f, 0.75f, 0.9f};
        for (float f : fArr) {
            for (float f2 : fArr) {
                this.A0.a(this, f2, f, this.B0, this.D0);
                this.C0.mapVectors(this.B0);
                float f3 = width * f2;
                float f4 = height * f;
                float[] fArr2 = this.B0;
                float f5 = fArr2[0];
                float f6 = this.F0;
                float f7 = f4 - (fArr2[1] * f6);
                this.C0.mapVectors(fArr2);
                canvas.drawLine(f3, f4, f3 - (f5 * f6), f7, this.z0);
            }
        }
    }

    @Override // android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        postInvalidate();
    }

    public void setText(CharSequence charSequence) {
        this.t0 = charSequence.toString();
        requestLayout();
    }

    public MotionTelltales(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.z0 = new Paint();
        this.B0 = new float[2];
        this.C0 = new Matrix();
        this.D0 = 0;
        this.E0 = -65281;
        this.F0 = 0.25f;
        a(context, attributeSet);
    }

    public MotionTelltales(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.z0 = new Paint();
        this.B0 = new float[2];
        this.C0 = new Matrix();
        this.D0 = 0;
        this.E0 = -65281;
        this.F0 = 0.25f;
        a(context, attributeSet);
    }
}
