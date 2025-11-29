package com.lxj.xpopup.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.lxj.xpopup.R;

/* loaded from: classes2.dex */
public class IndicatorCirclePointsLayout extends FrameLayout {
    private Context o0;
    private float p0;
    private int q0 = Color.parseColor("#333333");
    private int r0 = Color.parseColor("#ffffff");
    private float s0 = 0.0f;
    private int t0 = 0;
    private CircleView u0 = null;
    private Paint v0 = new Paint();
    int w0 = 0;
    FrameLayout.LayoutParams x0 = null;

    public IndicatorCirclePointsLayout(@NonNull Context context) {
        super(context);
        a(context, null, 0);
    }

    private void a(Context context, AttributeSet attributeSet, int i) {
        this.o0 = context;
        this.p0 = a(3.0f);
        this.s0 = this.p0 * 2.0f;
        TypedArray obtainStyledAttributes = this.o0.obtainStyledAttributes(attributeSet, R.styleable.IndicatorCirclePointsLayout);
        this.p0 = (int) obtainStyledAttributes.getDimension(R.styleable.IndicatorCirclePointsLayout_common_circle_radius, this.p0);
        this.q0 = obtainStyledAttributes.getColor(R.styleable.IndicatorCirclePointsLayout_common_circle_bg_color, this.q0);
        this.r0 = obtainStyledAttributes.getColor(R.styleable.IndicatorCirclePointsLayout_slide_circle_bg_color, this.r0);
        this.s0 = (int) obtainStyledAttributes.getDimension(R.styleable.IndicatorCirclePointsLayout_divider_distance, this.s0);
        obtainStyledAttributes.recycle();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.t0 != 0) {
            int paddingLeft = getPaddingLeft();
            this.v0.setColor(this.q0);
            this.v0.setAntiAlias(true);
            for (int i = 0; i < this.t0; i++) {
                float f = paddingLeft;
                float f2 = this.p0;
                canvas.drawCircle(f + f2, f2, f2, this.v0);
                paddingLeft = (int) (f + (this.p0 * 2.0f) + this.s0);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int paddingLeft = getPaddingLeft();
        FrameLayout.LayoutParams layoutParams = this.x0;
        this.w0 = paddingLeft + (layoutParams == null ? 0 : layoutParams.leftMargin);
        CircleView circleView = this.u0;
        int i5 = this.w0;
        float f = this.p0;
        circleView.layout(i5, 0, (int) (i5 + (f * 2.0f)), (int) (f * 2.0f));
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int i3 = this.t0;
        if (i3 == 0) {
            setMeasuredDimension(paddingLeft, paddingTop);
            return;
        }
        float f = this.p0;
        setMeasuredDimension((int) (paddingLeft + (i3 * f * 2.0f) + ((i3 - 1) * this.s0)), (int) (paddingTop + (f * 2.0f)));
    }

    public void setIndicatorsCount(int i) {
        this.t0 = i;
        this.u0 = new CircleView(this.o0, (int) this.p0, this.r0);
        this.u0.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        addView(this.u0);
        invalidate();
        requestLayout();
    }

    private float a(float f) {
        return TypedValue.applyDimension(1, f, this.o0.getResources().getDisplayMetrics());
    }

    public IndicatorCirclePointsLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context, attributeSet, 0);
    }

    public void a(int i, float f) {
        if (this.x0 == null) {
            this.x0 = (FrameLayout.LayoutParams) this.u0.getLayoutParams();
        }
        FrameLayout.LayoutParams layoutParams = this.x0;
        layoutParams.leftMargin = (int) (((this.p0 * 2.0f) + this.s0) * (i + f));
        this.u0.setLayoutParams(layoutParams);
    }

    public IndicatorCirclePointsLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a(context, attributeSet, i);
    }

    public IndicatorCirclePointsLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        a(context, attributeSet, i);
    }
}
