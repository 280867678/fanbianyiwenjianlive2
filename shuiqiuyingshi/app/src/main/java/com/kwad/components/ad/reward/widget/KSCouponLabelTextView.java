package com.kwad.components.ad.reward.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.TextView;
import com.kwad.components.core.widget.e;
import com.kwad.components.core.widget.f;
import com.kwad.sdk.R;

/* loaded from: classes6.dex */
public class KSCouponLabelTextView extends TextView implements e {

    /* renamed from: a  reason: collision with root package name */
    private float f2285a;

    /* renamed from: b  reason: collision with root package name */
    private float f2286b;
    private int c;
    private float d;
    private Path k;
    private Path l;
    private final Paint e = new Paint();
    private final Rect f = new Rect();
    private final RectF g = new RectF();
    private final RectF h = new RectF();
    private final RectF i = new RectF();
    private final Path j = new Path();
    private final RectF m = new RectF();
    private boolean n = true;

    public KSCouponLabelTextView(Context context) {
        super(context);
        a(context, null, 0);
    }

    public KSCouponLabelTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context, attributeSet, 0);
    }

    public KSCouponLabelTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a(context, attributeSet, i);
    }

    private void a() {
        this.e.setColor(this.c);
        this.e.setStrokeWidth(this.f2286b);
        this.e.setStyle(Paint.Style.STROKE);
        this.e.setAntiAlias(true);
    }

    private void a(Context context, AttributeSet attributeSet, int i) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ksad_KSCouponLabelTextView, i, 0);
        int color = context.getResources().getColor(R.color.ksad_reward_main_color);
        this.f2285a = obtainStyledAttributes.getDimension(R.styleable.ksad_KSCouponLabelTextView_ksad_labelRadius, 8.0f);
        this.f2286b = obtainStyledAttributes.getDimension(R.styleable.ksad_KSCouponLabelTextView_ksad_strokeSize, 2.0f);
        this.c = obtainStyledAttributes.getColor(R.styleable.ksad_KSCouponLabelTextView_ksad_strokeColor, color);
        this.d = obtainStyledAttributes.getDimension(R.styleable.ksad_KSCouponLabelTextView_ksad_sideRadius, 16.0f);
        obtainStyledAttributes.recycle();
        a();
    }

    private void a(Path path, Path path2, Path path3, RectF rectF, RectF rectF2, RectF rectF3) {
        path.reset();
        float f = this.f2285a;
        path.addRoundRect(rectF, f, f, Path.Direction.CW);
        path2.addArc(rectF2, 90.0f, -180.0f);
        path3.addArc(rectF3, 90.0f, 180.0f);
        path.op(this.k, Path.Op.DIFFERENCE);
        path.op(this.l, Path.Op.DIFFERENCE);
    }

    private void a(Path path, RectF rectF, RectF rectF2, RectF rectF3) {
        path.reset();
        path.moveTo(rectF.left, rectF.top + this.f2285a);
        this.m.set(rectF);
        RectF rectF4 = this.m;
        rectF4.bottom = rectF4.top + (this.f2285a * 2.0f);
        RectF rectF5 = this.m;
        rectF5.right = rectF5.left + (this.f2285a * 2.0f);
        path.arcTo(this.m, 180.0f, 90.0f);
        path.lineTo(rectF.width() - this.f2285a, rectF.top);
        this.m.set(rectF);
        RectF rectF6 = this.m;
        rectF6.left = rectF6.right - (this.f2285a * 2.0f);
        RectF rectF7 = this.m;
        rectF7.bottom = rectF7.top + (this.f2285a * 2.0f);
        path.arcTo(this.m, 270.0f, 90.0f);
        path.lineTo(rectF.right, rectF3.top);
        path.arcTo(rectF3, 270.0f, -180.0f);
        path.lineTo(rectF.right, rectF.bottom - this.f2285a);
        this.m.set(rectF);
        RectF rectF8 = this.m;
        rectF8.left = rectF8.right - (this.f2285a * 2.0f);
        RectF rectF9 = this.m;
        rectF9.top = rectF9.bottom - (this.f2285a * 2.0f);
        path.arcTo(this.m, 0.0f, 90.0f);
        path.lineTo(rectF.left + this.f2285a, rectF.bottom);
        this.m.set(rectF);
        RectF rectF10 = this.m;
        rectF10.right = rectF10.left + (this.f2285a * 2.0f);
        RectF rectF11 = this.m;
        rectF11.top = rectF11.bottom - (this.f2285a * 2.0f);
        path.arcTo(this.m, 90.0f, 90.0f);
        path.lineTo(rectF.left, rectF2.bottom);
        path.arcTo(rectF2, 90.0f, -180.0f);
        path.close();
    }

    private void a(RectF rectF, RectF rectF2) {
        rectF2.set(rectF);
        rectF2.left -= this.d;
        rectF2.right = rectF2.left + (this.d * 2.0f);
        rectF2.top += (rectF.height() - (this.d * 2.0f)) / 2.0f;
        rectF2.bottom = rectF2.top + (this.d * 2.0f);
    }

    private void b(RectF rectF, RectF rectF2) {
        rectF2.set(rectF);
        rectF2.right += this.d;
        rectF2.left = rectF2.right - (this.d * 2.0f);
        rectF2.top += (rectF.height() - (this.d * 2.0f)) / 2.0f;
        rectF2.bottom = rectF2.top + (this.d * 2.0f);
    }

    @Override // com.kwad.components.core.widget.e
    public final void a(f fVar) {
        int color = getResources().getColor(R.color.ksad_reward_main_color);
        this.c = color;
        setTextColor(color);
        a();
        invalidate();
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.f.setEmpty();
        getDrawingRect(this.f);
        float f = this.f2286b / 2.0f;
        this.g.set(this.f);
        this.g.left += f;
        this.g.top += f;
        this.g.right -= f;
        this.g.bottom -= f;
        a(this.g, this.h);
        b(this.g, this.i);
        if (Build.VERSION.SDK_INT >= 19) {
            Path path = this.k;
            if (path == null) {
                this.k = new Path();
            } else {
                path.reset();
            }
            Path path2 = this.l;
            if (path2 == null) {
                this.l = new Path();
            } else {
                path2.reset();
            }
            a(this.j, this.k, this.l, this.g, this.h, this.i);
        } else {
            a(this.j, this.g, this.h, this.i);
        }
        canvas.drawPath(this.j, this.e);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.n) {
            if (((float) (getPaddingLeft() + getPaddingRight())) + getPaint().measureText(getText().toString()) <= ((float) getMeasuredWidth())) {
                return;
            }
            setVisibility(8);
        }
    }
}
