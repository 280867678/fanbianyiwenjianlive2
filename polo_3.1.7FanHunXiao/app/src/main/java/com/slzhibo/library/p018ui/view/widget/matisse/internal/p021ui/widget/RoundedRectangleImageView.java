package com.slzhibo.library.p018ui.view.widget.matisse.internal.p021ui.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.support.p004v7.widget.AppCompatImageView;
import android.util.AttributeSet;

/* renamed from: com.slzhibo.library.ui.view.widget.matisse.internal.ui.widget.RoundedRectangleImageView */
/* loaded from: classes2.dex */
public class RoundedRectangleImageView extends AppCompatImageView {

    /* renamed from: b */
    public float f8971b;

    /* renamed from: c */
    public Path f8972c;

    /* renamed from: d */
    public RectF f8973d;

    public RoundedRectangleImageView(Context context) {
        super(context);
        m13722a(context);
    }

    /* renamed from: a */
    public final void m13722a(Context context) {
        this.f8971b = context.getResources().getDisplayMetrics().density * 2.0f;
        this.f8972c = new Path();
        this.f8973d = new RectF();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        canvas.clipPath(this.f8972c);
        super.onDraw(canvas);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.f8973d.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        Path path = this.f8972c;
        RectF rectF = this.f8973d;
        float f = this.f8971b;
        path.addRoundRect(rectF, f, f, Path.Direction.CW);
    }

    public RoundedRectangleImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m13722a(context);
    }

    public RoundedRectangleImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m13722a(context);
    }
}
