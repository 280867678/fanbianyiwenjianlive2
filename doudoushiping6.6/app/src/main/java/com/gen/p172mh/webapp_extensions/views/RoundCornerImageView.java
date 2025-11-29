package com.gen.p172mh.webapp_extensions.views;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.support.p022v7.widget.AppCompatImageView;
import android.util.AttributeSet;
import android.util.TypedValue;

/* renamed from: com.gen.mh.webapp_extensions.views.RoundCornerImageView */
/* loaded from: classes4.dex */
public class RoundCornerImageView extends AppCompatImageView {

    /* renamed from: a */
    private float f16043a = 36.0f;

    /* renamed from: b */
    private Path f16044b = new Path();

    /* renamed from: c */
    private RectF f16045c = new RectF();

    public RoundCornerImageView(Context context) {
        super(context);
    }

    public RoundCornerImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public RoundCornerImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    /* renamed from: a */
    public RoundCornerImageView m52017a(float f) {
        this.f16043a = m52016a(f, getResources());
        postInvalidate();
        return this;
    }

    /* renamed from: a */
    public RoundCornerImageView m52015a(int i) {
        this.f16043a = i;
        postInvalidate();
        return this;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        this.f16045c.set(0.0f, 0.0f, getWidth(), getHeight());
        this.f16044b.reset();
        Path path = this.f16044b;
        RectF rectF = this.f16045c;
        float f = this.f16043a;
        path.addRoundRect(rectF, f, f, Path.Direction.CW);
        canvas.clipPath(this.f16044b);
        super.onDraw(canvas);
    }

    /* renamed from: a */
    private float m52016a(float f, Resources resources) {
        return TypedValue.applyDimension(1, f, resources.getDisplayMetrics());
    }
}
