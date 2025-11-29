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
import com.lxj.xpopup.C4496R;

/* loaded from: classes2.dex */
public class IndicatorCirclePointsLayout extends FrameLayout {

    /* renamed from: c */
    private Context f25966c;

    /* renamed from: d */
    private float f25967d;

    /* renamed from: e */
    private int f25968e = Color.parseColor("#333333");

    /* renamed from: f */
    private int f25969f = Color.parseColor("#ffffff");

    /* renamed from: g */
    private float f25970g = 0.0f;

    /* renamed from: h */
    private int f25971h = 0;

    /* renamed from: i */
    private CircleView f25972i = null;

    /* renamed from: j */
    private Paint f25973j = new Paint();

    /* renamed from: a */
    int f25964a = 0;

    /* renamed from: b */
    FrameLayout.LayoutParams f25965b = null;

    public IndicatorCirclePointsLayout(@NonNull Context context) {
        super(context);
        m10422a(context, null, 0);
    }

    public IndicatorCirclePointsLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        m10422a(context, attributeSet, 0);
    }

    public IndicatorCirclePointsLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m10422a(context, attributeSet, i);
    }

    public IndicatorCirclePointsLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        m10422a(context, attributeSet, i);
    }

    /* renamed from: a */
    private void m10422a(Context context, AttributeSet attributeSet, int i) {
        this.f25966c = context;
        this.f25967d = m10424a(3.0f);
        this.f25970g = this.f25967d * 2.0f;
        TypedArray obtainStyledAttributes = this.f25966c.obtainStyledAttributes(attributeSet, C4496R.styleable.IndicatorCirclePointsLayout);
        this.f25967d = (int) obtainStyledAttributes.getDimension(C4496R.styleable.IndicatorCirclePointsLayout_common_circle_radius, this.f25967d);
        this.f25968e = obtainStyledAttributes.getColor(C4496R.styleable.IndicatorCirclePointsLayout_common_circle_bg_color, this.f25968e);
        this.f25969f = obtainStyledAttributes.getColor(C4496R.styleable.IndicatorCirclePointsLayout_slide_circle_bg_color, this.f25969f);
        this.f25970g = (int) obtainStyledAttributes.getDimension(C4496R.styleable.IndicatorCirclePointsLayout_divider_distance, this.f25970g);
        obtainStyledAttributes.recycle();
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int i3 = this.f25971h;
        if (i3 == 0) {
            setMeasuredDimension(paddingLeft, paddingTop);
            return;
        }
        float f = this.f25967d;
        setMeasuredDimension((int) (paddingLeft + (i3 * f * 2.0f) + ((i3 - 1) * this.f25970g)), (int) (paddingTop + (f * 2.0f)));
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int paddingLeft = getPaddingLeft();
        FrameLayout.LayoutParams layoutParams = this.f25965b;
        this.f25964a = paddingLeft + (layoutParams == null ? 0 : layoutParams.leftMargin);
        CircleView circleView = this.f25972i;
        int i5 = this.f25964a;
        float f = this.f25967d;
        circleView.layout(i5, 0, (int) (i5 + (f * 2.0f)), (int) (f * 2.0f));
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.f25971h != 0) {
            int paddingLeft = getPaddingLeft();
            this.f25973j.setColor(this.f25968e);
            this.f25973j.setAntiAlias(true);
            for (int i = 0; i < this.f25971h; i++) {
                float f = paddingLeft;
                float f2 = this.f25967d;
                canvas.drawCircle(f + f2, f2, f2, this.f25973j);
                paddingLeft = (int) (f + (this.f25967d * 2.0f) + this.f25970g);
            }
        }
    }

    public void setIndicatorsCount(int i) {
        this.f25971h = i;
        this.f25972i = new CircleView(this.f25966c, (int) this.f25967d, this.f25969f);
        this.f25972i.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        addView(this.f25972i);
        invalidate();
        requestLayout();
    }

    /* renamed from: a */
    private float m10424a(float f) {
        return TypedValue.applyDimension(1, f, this.f25966c.getResources().getDisplayMetrics());
    }

    /* renamed from: a */
    public void m10423a(int i, float f) {
        if (this.f25965b == null) {
            this.f25965b = (FrameLayout.LayoutParams) this.f25972i.getLayoutParams();
        }
        FrameLayout.LayoutParams layoutParams = this.f25965b;
        layoutParams.leftMargin = (int) (((this.f25967d * 2.0f) + this.f25970g) * (i + f));
        this.f25972i.setLayoutParams(layoutParams);
    }
}
