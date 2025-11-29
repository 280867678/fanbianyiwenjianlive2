package com.scwang.smartrefresh.layout.internal;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.support.annotation.AbstractC0208af;

/* renamed from: com.scwang.smartrefresh.layout.internal.c */
/* loaded from: classes4.dex */
public class C11559c extends AbstractC11558b implements ValueAnimator.AnimatorUpdateListener, Animatable {

    /* renamed from: b */
    protected int f39657b = 0;

    /* renamed from: c */
    protected int f39658c = 0;

    /* renamed from: d */
    protected int f39659d = 0;

    /* renamed from: f */
    protected Path f39661f = new Path();

    /* renamed from: e */
    protected ValueAnimator f39660e = ValueAnimator.ofInt(30, 3600);

    public C11559c() {
        this.f39660e.setDuration(10000L);
        this.f39660e.setInterpolator(null);
        this.f39660e.setRepeatCount(-1);
        this.f39660e.setRepeatMode(1);
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f39659d = (((Integer) valueAnimator.getAnimatedValue()).intValue() / 30) * 30;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@AbstractC0208af Canvas canvas) {
        Rect bounds = getBounds();
        int width = bounds.width();
        int height = bounds.height();
        float f = width;
        float max = Math.max(1.0f, f / 22.0f);
        if (!(this.f39657b == width && this.f39658c == height)) {
            this.f39661f.reset();
            float f2 = f - max;
            float f3 = height / 2.0f;
            this.f39661f.addCircle(f2, f3, max, Path.Direction.CW);
            float f4 = f - (5.0f * max);
            this.f39661f.addRect(f4, f3 - max, f2, f3 + max, Path.Direction.CW);
            this.f39661f.addCircle(f4, f3, max, Path.Direction.CW);
            this.f39657b = width;
            this.f39658c = height;
        }
        canvas.save();
        float f5 = f / 2.0f;
        float f6 = height / 2.0f;
        canvas.rotate(this.f39659d, f5, f6);
        for (int i = 0; i < 12; i++) {
            this.f39656a.setAlpha((i + 5) * 17);
            canvas.rotate(30.0f, f5, f6);
            canvas.drawPath(this.f39661f, this.f39656a);
        }
        canvas.restore();
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        if (!this.f39660e.isRunning()) {
            this.f39660e.addUpdateListener(this);
            this.f39660e.start();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        if (this.f39660e.isRunning()) {
            this.f39660e.removeAllListeners();
            this.f39660e.removeAllUpdateListeners();
            this.f39660e.cancel();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f39660e.isRunning();
    }
}
