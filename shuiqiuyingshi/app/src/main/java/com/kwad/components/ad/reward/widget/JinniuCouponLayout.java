package com.kwad.components.ad.reward.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.kwad.sdk.R;

/* loaded from: classes6.dex */
public class JinniuCouponLayout extends LinearLayout {

    /* renamed from: a  reason: collision with root package name */
    private Paint f2283a = new Paint();

    /* renamed from: b  reason: collision with root package name */
    private float f2284b = 4.0f;
    private float c = 10.0f;
    private Rect d = new Rect();
    private RectF e = new RectF();
    private RectF f = new RectF();
    private RectF g = new RectF();
    private RectF h = new RectF();
    private Path i = new Path();
    private int j = Color.parseColor("#FFFE3666");
    private int k = Color.parseColor("#FFFD7200");

    public JinniuCouponLayout(Context context) {
        super(context);
        a(context, null, 0);
    }

    public JinniuCouponLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context, attributeSet, 0);
    }

    public JinniuCouponLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a(context, attributeSet, i);
    }

    public JinniuCouponLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        a(context, attributeSet, i);
    }

    private void a(Context context, AttributeSet attributeSet, int i) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ksad_JinniuCouponLayout, i, 0);
        this.c = obtainStyledAttributes.getDimension(R.styleable.ksad_JinniuCouponLayout_ksad_outerRadius, 4.0f);
        this.f2284b = obtainStyledAttributes.getDimension(R.styleable.ksad_JinniuCouponLayout_ksad_verticalRadius, 10.0f);
        obtainStyledAttributes.recycle();
        this.f2283a.setAntiAlias(true);
    }

    private void a(Path path, RectF rectF, RectF rectF2, RectF rectF3) {
        path.reset();
        path.moveTo(this.e.left, this.e.top + this.c);
        this.h.set(rectF);
        RectF rectF4 = this.h;
        rectF4.bottom = rectF4.top + (this.c * 2.0f);
        RectF rectF5 = this.h;
        rectF5.right = rectF5.left + (this.c * 2.0f);
        path.arcTo(this.h, 180.0f, 90.0f);
        path.lineTo(rectF2.left, rectF2.top);
        path.arcTo(rectF2, -180.0f, -180.0f);
        path.lineTo(rectF.width() - this.c, rectF.top);
        this.h.set(rectF);
        RectF rectF6 = this.h;
        rectF6.left = rectF6.right - (this.c * 2.0f);
        RectF rectF7 = this.h;
        rectF7.bottom = rectF7.top + (this.c * 2.0f);
        path.arcTo(this.h, 270.0f, 90.0f);
        this.h.set(rectF);
        RectF rectF8 = this.h;
        rectF8.left = rectF8.right - (this.c * 2.0f);
        RectF rectF9 = this.h;
        rectF9.top = rectF9.bottom - (this.c * 2.0f);
        path.arcTo(this.h, 0.0f, 90.0f);
        path.lineTo(rectF3.right, rectF3.bottom);
        path.arcTo(rectF3, 0.0f, -180.0f);
        path.lineTo(rectF.left + this.c, rectF.bottom);
        this.h.set(rectF);
        RectF rectF10 = this.h;
        rectF10.right = rectF10.left + (this.c * 2.0f);
        RectF rectF11 = this.h;
        rectF11.top = rectF11.bottom - (this.c * 2.0f);
        path.arcTo(this.h, 90.0f, 90.0f);
    }

    private void setGradientPaint(RectF rectF) {
        this.f2283a.setShader(new LinearGradient(rectF.left, rectF.top, rectF.right, rectF.bottom, this.j, this.k, Shader.TileMode.CLAMP));
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        this.d.setEmpty();
        getDrawingRect(this.d);
        this.e.set(this.d);
        if (getChildCount() > 1) {
            View childAt = getChildAt(0);
            RectF rectF = this.f;
            if (rectF == null) {
                this.f = new RectF();
            } else {
                rectF.setEmpty();
            }
            RectF rectF2 = this.g;
            if (rectF2 == null) {
                this.g = new RectF();
            } else {
                rectF2.setEmpty();
            }
            float measuredWidth = this.d.left + childAt.getMeasuredWidth();
            RectF rectF3 = this.f;
            float f = this.f2284b;
            rectF3.set(measuredWidth, this.d.top - f, (f * 2.0f) + measuredWidth, this.d.top + this.f2284b);
            this.g.set(this.f.left, this.d.bottom - this.f2284b, this.f.right, this.d.bottom + this.f2284b);
            a(this.i, this.e, this.f, this.g);
            setGradientPaint(this.e);
            canvas.drawPath(this.i, this.f2283a);
        }
        super.dispatchDraw(canvas);
    }
}
