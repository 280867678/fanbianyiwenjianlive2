package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.ViewParent;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.C0416R;

/* loaded from: classes.dex */
public class MotionTelltales extends MockView {

    /* renamed from: h */
    private static final String f3424h = "MotionTelltales";

    /* renamed from: b */
    MotionLayout f3425b;

    /* renamed from: c */
    float[] f3426c;

    /* renamed from: d */
    Matrix f3427d;

    /* renamed from: e */
    int f3428e;

    /* renamed from: f */
    int f3429f;

    /* renamed from: g */
    float f3430g;

    /* renamed from: i */
    private Paint f3431i;

    public MotionTelltales(Context context) {
        super(context);
        this.f3431i = new Paint();
        this.f3426c = new float[2];
        this.f3427d = new Matrix();
        this.f3428e = 0;
        this.f3429f = -65281;
        this.f3430g = 0.25f;
        m40731a(context, null);
    }

    public MotionTelltales(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3431i = new Paint();
        this.f3426c = new float[2];
        this.f3427d = new Matrix();
        this.f3428e = 0;
        this.f3429f = -65281;
        this.f3430g = 0.25f;
        m40731a(context, attributeSet);
    }

    public MotionTelltales(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f3431i = new Paint();
        this.f3426c = new float[2];
        this.f3427d = new Matrix();
        this.f3428e = 0;
        this.f3429f = -65281;
        this.f3430g = 0.25f;
        m40731a(context, attributeSet);
    }

    /* renamed from: a */
    private void m40731a(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0416R.styleable.MotionTelltales);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == C0416R.styleable.MotionTelltales_telltales_tailColor) {
                    this.f3429f = obtainStyledAttributes.getColor(index, this.f3429f);
                } else if (index == C0416R.styleable.MotionTelltales_telltales_velocityMode) {
                    this.f3428e = obtainStyledAttributes.getInt(index, this.f3428e);
                } else if (index == C0416R.styleable.MotionTelltales_telltales_tailScale) {
                    this.f3430g = obtainStyledAttributes.getFloat(index, this.f3430g);
                }
            }
            obtainStyledAttributes.recycle();
        }
        this.f3431i.setColor(this.f3429f);
        this.f3431i.setStrokeWidth(5.0f);
    }

    @Override // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    public void setText(CharSequence charSequence) {
        this.f3413a = charSequence.toString();
        requestLayout();
    }

    @Override // android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        postInvalidate();
    }

    @Override // androidx.constraintlayout.utils.widget.MockView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        getMatrix().invert(this.f3427d);
        if (this.f3425b == null) {
            ViewParent parent = getParent();
            if (parent instanceof MotionLayout) {
                this.f3425b = (MotionLayout) parent;
                return;
            }
            return;
        }
        int width = getWidth();
        int height = getHeight();
        float[] fArr = {0.1f, 0.25f, 0.5f, 0.75f, 0.9f};
        for (float f : fArr) {
            for (float f2 : fArr) {
                this.f3425b.m42010a(this, f2, f, this.f3426c, this.f3428e);
                this.f3427d.mapVectors(this.f3426c);
                float f3 = width * f2;
                float f4 = height * f;
                float[] fArr2 = this.f3426c;
                float f5 = fArr2[0];
                float f6 = this.f3430g;
                float f7 = f4 - (fArr2[1] * f6);
                this.f3427d.mapVectors(fArr2);
                canvas.drawLine(f3, f4, f3 - (f5 * f6), f7, this.f3431i);
            }
        }
    }
}
