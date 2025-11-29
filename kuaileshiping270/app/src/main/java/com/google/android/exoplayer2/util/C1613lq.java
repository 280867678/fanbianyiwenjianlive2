package com.google.android.exoplayer2.util;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import androidx.annotation.NonNull;
import androidx.core.util.TimeUtils;

/* renamed from: com.google.android.exoplayer2.util.lq */
/* loaded from: classes3.dex */
public class C1613lq extends AbstractC1578kq implements Animatable, ValueAnimator.AnimatorUpdateListener {
    public ValueAnimator OooO0oo;
    public int OooO0o0 = 0;
    public int OooO0o = 0;
    public int OooO0oO = 0;
    public Path OooO = new Path();

    public C1613lq() {
        ValueAnimator ofInt = ValueAnimator.ofInt(30, TimeUtils.SECONDS_PER_HOUR);
        this.OooO0oo = ofInt;
        ofInt.setDuration(10000L);
        this.OooO0oo.setInterpolator(null);
        this.OooO0oo.setRepeatCount(-1);
        this.OooO0oo.setRepeatMode(1);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        Rect bounds = getBounds();
        int width = bounds.width();
        int height = bounds.height();
        float f = width;
        float max = Math.max(1.0f, f / 22.0f);
        if (!(this.OooO0o0 == width && this.OooO0o == height)) {
            this.OooO.reset();
            float f2 = f - max;
            float f3 = height / 2.0f;
            this.OooO.addCircle(f2, f3, max, Path.Direction.CW);
            float f4 = f - (5.0f * max);
            this.OooO.addRect(f4, f3 - max, f2, f3 + max, Path.Direction.CW);
            this.OooO.addCircle(f4, f3, max, Path.Direction.CW);
            this.OooO0o0 = width;
            this.OooO0o = height;
        }
        canvas.save();
        float f5 = f / 2.0f;
        float f6 = height / 2.0f;
        canvas.rotate(this.OooO0oO, f5, f6);
        for (int i = 0; i < 12; i++) {
            this.OooO0Oo.setAlpha((i + 5) * 17);
            canvas.rotate(30.0f, f5, f6);
            canvas.drawPath(this.OooO, this.OooO0Oo);
        }
        canvas.restore();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.OooO0oo.isRunning();
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.OooO0oO = (((Integer) valueAnimator.getAnimatedValue()).intValue() / 30) * 30;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        if (!this.OooO0oo.isRunning()) {
            this.OooO0oo.addUpdateListener(this);
            this.OooO0oo.start();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        if (this.OooO0oo.isRunning()) {
            this.OooO0oo.removeAllListeners();
            this.OooO0oo.removeAllUpdateListeners();
            this.OooO0oo.cancel();
        }
    }
}
