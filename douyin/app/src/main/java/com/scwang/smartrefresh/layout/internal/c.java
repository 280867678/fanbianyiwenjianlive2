package com.scwang.smartrefresh.layout.internal;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.view.animation.LinearInterpolator;
import androidx.annotation.NonNull;
import androidx.work.s;
import com.blankj.utilcode.constant.a;

/* compiled from: ProgressDrawable.java */
/* loaded from: classes2.dex */
public class c extends b implements Animatable, ValueAnimator.AnimatorUpdateListener {
    protected int p0 = 0;
    protected int q0 = 0;
    protected int r0 = 0;
    protected Path t0 = new Path();
    protected ValueAnimator s0 = ValueAnimator.ofInt(30, a.f3447c);

    public c() {
        this.s0.setDuration(s.f);
        this.s0.setInterpolator(new LinearInterpolator());
        this.s0.setRepeatCount(-1);
        this.s0.setRepeatMode(1);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        int i;
        Rect bounds = getBounds();
        int width = bounds.width();
        int height = bounds.height();
        int max = Math.max(1, width / 20);
        if (!(this.p0 == width && this.q0 == height)) {
            this.t0.reset();
            float f = width - max;
            float f2 = height / 2;
            float f3 = max;
            this.t0.addCircle(f, f2, f3, Path.Direction.CW);
            float f4 = width - (max * 5);
            this.t0.addRect(f4, i - max, f, i + max, Path.Direction.CW);
            this.t0.addCircle(f4, f2, f3, Path.Direction.CW);
            this.p0 = width;
            this.q0 = height;
        }
        canvas.save();
        float f5 = width / 2;
        float f6 = height / 2;
        canvas.rotate(this.r0, f5, f6);
        for (int i2 = 0; i2 < 12; i2++) {
            this.o0.setAlpha((i2 + 5) * 17);
            canvas.rotate(30.0f, f5, f6);
            canvas.drawPath(this.t0, this.o0);
        }
        canvas.restore();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.s0.isRunning();
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.r0 = (((Integer) valueAnimator.getAnimatedValue()).intValue() / 30) * 30;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        if (!this.s0.isRunning()) {
            this.s0.addUpdateListener(this);
            this.s0.start();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        if (this.s0.isRunning()) {
            this.s0.removeAllListeners();
            this.s0.removeAllUpdateListeners();
            this.s0.cancel();
        }
    }
}
