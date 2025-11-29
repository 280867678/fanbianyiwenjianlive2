package com.scwang.smart.drawable;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import androidx.annotation.NonNull;

/* loaded from: classes2.dex */
public class ProgressDrawable extends PaintDrawable implements Animatable, ValueAnimator.AnimatorUpdateListener {

    /* renamed from: b */
    public int f32591b = 0;

    /* renamed from: c */
    public int f32592c = 0;

    /* renamed from: d */
    public int f32593d = 0;

    /* renamed from: f */
    public Path f32595f = new Path();

    /* renamed from: e */
    public ValueAnimator f32594e = ValueAnimator.ofInt(30, 3600);

    public ProgressDrawable() {
        this.f32594e.setDuration(10000L);
        this.f32594e.setInterpolator(null);
        this.f32594e.setRepeatCount(-1);
        this.f32594e.setRepeatMode(1);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        Rect bounds = getBounds();
        int width = bounds.width();
        int height = bounds.height();
        float f = width;
        float max = Math.max(1.0f, f / 22.0f);
        if (!(this.f32591b == width && this.f32592c == height)) {
            this.f32595f.reset();
            float f2 = f - max;
            float f3 = height / 2.0f;
            this.f32595f.addCircle(f2, f3, max, Path.Direction.CW);
            float f4 = f - (5.0f * max);
            this.f32595f.addRect(f4, f3 - max, f2, f3 + max, Path.Direction.CW);
            this.f32595f.addCircle(f4, f3, max, Path.Direction.CW);
            this.f32591b = width;
            this.f32592c = height;
        }
        canvas.save();
        float f5 = f / 2.0f;
        float f6 = height / 2.0f;
        canvas.rotate(this.f32593d, f5, f6);
        for (int i = 0; i < 12; i++) {
            this.f32590a.setAlpha((i + 5) * 17);
            canvas.rotate(30.0f, f5, f6);
            canvas.drawPath(this.f32595f, this.f32590a);
        }
        canvas.restore();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f32594e.isRunning();
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f32593d = (((Integer) valueAnimator.getAnimatedValue()).intValue() / 30) * 30;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        if (!this.f32594e.isRunning()) {
            this.f32594e.addUpdateListener(this);
            this.f32594e.start();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        if (this.f32594e.isRunning()) {
            this.f32594e.removeAllListeners();
            this.f32594e.removeAllUpdateListeners();
            this.f32594e.cancel();
        }
    }
}
