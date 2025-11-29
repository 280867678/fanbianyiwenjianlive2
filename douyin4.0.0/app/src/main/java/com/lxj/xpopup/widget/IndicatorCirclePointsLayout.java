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
import com.lxj.xpopup.C4885R;

/* loaded from: classes2.dex */
public class IndicatorCirclePointsLayout extends FrameLayout {

    /* renamed from: c */
    private Context f28150c;

    /* renamed from: d */
    private float f28151d;

    /* renamed from: e */
    private int f28152e = Color.parseColor("#333333");

    /* renamed from: f */
    private int f28153f = Color.parseColor("#ffffff");

    /* renamed from: g */
    private float f28154g = 0.0f;

    /* renamed from: h */
    private int f28155h = 0;

    /* renamed from: i */
    private CircleView f28156i = null;

    /* renamed from: j */
    private Paint f28157j = new Paint();

    /* renamed from: a */
    int f28148a = 0;

    /* renamed from: b */
    FrameLayout.LayoutParams f28149b = null;

    public IndicatorCirclePointsLayout(@NonNull Context context) {
        super(context);
        m12835a(context, null, 0);
    }

    public IndicatorCirclePointsLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        m12835a(context, attributeSet, 0);
    }

    public IndicatorCirclePointsLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m12835a(context, attributeSet, i);
    }

    public IndicatorCirclePointsLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        m12835a(context, attributeSet, i);
    }

    /* renamed from: a */
    private void m12835a(Context context, AttributeSet attributeSet, int i) {
        this.f28150c = context;
        this.f28151d = m12837a(3.0f);
        this.f28154g = this.f28151d * 2.0f;
        TypedArray obtainStyledAttributes = this.f28150c.obtainStyledAttributes(attributeSet, C4885R.styleable.IndicatorCirclePointsLayout);
        this.f28151d = (int) obtainStyledAttributes.getDimension(C4885R.styleable.IndicatorCirclePointsLayout_common_circle_radius, this.f28151d);
        this.f28152e = obtainStyledAttributes.getColor(C4885R.styleable.IndicatorCirclePointsLayout_common_circle_bg_color, this.f28152e);
        this.f28153f = obtainStyledAttributes.getColor(C4885R.styleable.IndicatorCirclePointsLayout_slide_circle_bg_color, this.f28153f);
        this.f28154g = (int) obtainStyledAttributes.getDimension(C4885R.styleable.IndicatorCirclePointsLayout_divider_distance, this.f28154g);
        obtainStyledAttributes.recycle();
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int i3 = this.f28155h;
        if (i3 == 0) {
            setMeasuredDimension(paddingLeft, paddingTop);
            return;
        }
        float f = this.f28151d;
        setMeasuredDimension((int) (paddingLeft + (i3 * f * 2.0f) + ((i3 - 1) * this.f28154g)), (int) (paddingTop + (f * 2.0f)));
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int paddingLeft = getPaddingLeft();
        FrameLayout.LayoutParams layoutParams = this.f28149b;
        this.f28148a = paddingLeft + (layoutParams == null ? 0 : layoutParams.leftMargin);
        CircleView circleView = this.f28156i;
        int i5 = this.f28148a;
        float f = this.f28151d;
        circleView.layout(i5, 0, (int) (i5 + (f * 2.0f)), (int) (f * 2.0f));
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.f28155h != 0) {
            int paddingLeft = getPaddingLeft();
            this.f28157j.setColor(this.f28152e);
            this.f28157j.setAntiAlias(true);
            for (int i = 0; i < this.f28155h; i++) {
                float f = paddingLeft;
                float f2 = this.f28151d;
                canvas.drawCircle(f + f2, f2, f2, this.f28157j);
                paddingLeft = (int) (f + (this.f28151d * 2.0f) + this.f28154g);
            }
        }
    }

    public void setIndicatorsCount(int i) {
        this.f28155h = i;
        this.f28156i = new CircleView(this.f28150c, (int) this.f28151d, this.f28153f);
        this.f28156i.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        addView(this.f28156i);
        invalidate();
        requestLayout();
    }

    /* renamed from: a */
    private float m12837a(float f) {
        return TypedValue.applyDimension(1, f, this.f28150c.getResources().getDisplayMetrics());
    }

    /* renamed from: a */
    public void m12836a(int i, float f) {
        if (this.f28149b == null) {
            this.f28149b = (FrameLayout.LayoutParams) this.f28156i.getLayoutParams();
        }
        FrameLayout.LayoutParams layoutParams = this.f28149b;
        layoutParams.leftMargin = (int) (((this.f28151d * 2.0f) + this.f28154g) * (i + f));
        this.f28156i.setLayoutParams(layoutParams);
    }
}
