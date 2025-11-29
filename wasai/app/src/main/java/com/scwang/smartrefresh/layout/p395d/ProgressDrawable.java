package com.scwang.smartrefresh.layout.p395d;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.view.animation.LinearInterpolator;

/* renamed from: com.scwang.smartrefresh.layout.d.e */
/* loaded from: classes.dex */
public class ProgressDrawable extends PaintDrawable implements ValueAnimator.AnimatorUpdateListener, Animatable {

    /* renamed from: b */
    protected int f17758b = 0;

    /* renamed from: c */
    protected int f17759c = 0;

    /* renamed from: d */
    protected int f17760d = 0;

    /* renamed from: f */
    protected Path f17762f = new Path();

    /* renamed from: e */
    protected ValueAnimator f17761e = ValueAnimator.ofInt(30, 3600);

    public ProgressDrawable() {
        this.f17761e.setDuration(10000L);
        this.f17761e.setInterpolator(new LinearInterpolator());
        this.f17761e.setRepeatCount(-1);
        this.f17761e.setRepeatMode(1);
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f17760d = (((Integer) valueAnimator.getAnimatedValue()).intValue() / 30) * 30;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        int i;
        Rect bounds = getBounds();
        int width = bounds.width();
        int height = bounds.height();
        int max = Math.max(1, width / 20);
        if (!(this.f17758b == width && this.f17759c == height)) {
            this.f17762f.reset();
            float f = width - max;
            float f2 = height / 2;
            float f3 = max;
            this.f17762f.addCircle(f, f2, f3, Path.Direction.CW);
            float f4 = width - (max * 5);
            this.f17762f.addRect(f4, i - max, f, i + max, Path.Direction.CW);
            this.f17762f.addCircle(f4, f2, f3, Path.Direction.CW);
            this.f17758b = width;
            this.f17759c = height;
        }
        canvas.save();
        float f5 = width / 2;
        float f6 = height / 2;
        canvas.rotate(this.f17760d, f5, f6);
        for (int i2 = 0; i2 < 12; i2++) {
            this.f17757a.setAlpha((i2 + 5) * 17);
            canvas.rotate(30.0f, f5, f6);
            canvas.drawPath(this.f17762f, this.f17757a);
        }
        canvas.restore();
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        if (!this.f17761e.isRunning()) {
            this.f17761e.addUpdateListener(this);
            this.f17761e.start();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        if (this.f17761e.isRunning()) {
            this.f17761e.removeAllListeners();
            this.f17761e.removeAllUpdateListeners();
            this.f17761e.cancel();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f17761e.isRunning();
    }
}
