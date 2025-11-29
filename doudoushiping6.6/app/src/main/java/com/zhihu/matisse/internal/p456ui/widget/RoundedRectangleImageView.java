package com.zhihu.matisse.internal.p456ui.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.support.p022v7.widget.AppCompatImageView;
import android.util.AttributeSet;

/* renamed from: com.zhihu.matisse.internal.ui.widget.RoundedRectangleImageView */
/* loaded from: classes5.dex */
public class RoundedRectangleImageView extends AppCompatImageView {

    /* renamed from: a */
    private float f55443a;

    /* renamed from: b */
    private Path f55444b;

    /* renamed from: c */
    private RectF f55445c;

    public RoundedRectangleImageView(Context context) {
        super(context);
        m18310a(context);
    }

    public RoundedRectangleImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m18310a(context);
    }

    public RoundedRectangleImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m18310a(context);
    }

    /* renamed from: a */
    private void m18310a(Context context) {
        this.f55443a = context.getResources().getDisplayMetrics().density * 2.0f;
        this.f55444b = new Path();
        this.f55445c = new RectF();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.f55445c.set(0.0f, 0.0f, getWidth(), getHeight());
        Path path = this.f55444b;
        RectF rectF = this.f55445c;
        float f = this.f55443a;
        path.addRoundRect(rectF, f, f, Path.Direction.CW);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        canvas.clipPath(this.f55444b);
        super.onDraw(canvas);
    }
}
