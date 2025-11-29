package com.scwang.smartrefresh.layout.internal;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.view.animation.LinearInterpolator;
import androidx.annotation.NonNull;
import androidx.work.WorkRequest;
import com.blankj.utilcode.constant.CacheConstants;

/* renamed from: com.scwang.smartrefresh.layout.internal.c */
/* loaded from: classes2.dex */
public class ProgressDrawable extends PaintDrawable implements ValueAnimator.AnimatorUpdateListener, Animatable {

    /* renamed from: b */
    protected int f29960b = 0;

    /* renamed from: c */
    protected int f29961c = 0;

    /* renamed from: d */
    protected int f29962d = 0;

    /* renamed from: f */
    protected Path f29964f = new Path();

    /* renamed from: e */
    protected ValueAnimator f29963e = ValueAnimator.ofInt(30, CacheConstants.f10734c);

    public ProgressDrawable() {
        this.f29963e.setDuration(WorkRequest.f8541e);
        this.f29963e.setInterpolator(new LinearInterpolator());
        this.f29963e.setRepeatCount(-1);
        this.f29963e.setRepeatMode(1);
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f29962d = (((Integer) valueAnimator.getAnimatedValue()).intValue() / 30) * 30;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        int i;
        Rect bounds = getBounds();
        int width = bounds.width();
        int height = bounds.height();
        int max = Math.max(1, width / 20);
        if (!(this.f29960b == width && this.f29961c == height)) {
            this.f29964f.reset();
            float f = width - max;
            float f2 = height / 2;
            float f3 = max;
            this.f29964f.addCircle(f, f2, f3, Path.Direction.CW);
            float f4 = width - (max * 5);
            this.f29964f.addRect(f4, i - max, f, i + max, Path.Direction.CW);
            this.f29964f.addCircle(f4, f2, f3, Path.Direction.CW);
            this.f29960b = width;
            this.f29961c = height;
        }
        canvas.save();
        float f5 = width / 2;
        float f6 = height / 2;
        canvas.rotate(this.f29962d, f5, f6);
        for (int i2 = 0; i2 < 12; i2++) {
            this.f29959a.setAlpha((i2 + 5) * 17);
            canvas.rotate(30.0f, f5, f6);
            canvas.drawPath(this.f29964f, this.f29959a);
        }
        canvas.restore();
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        if (!this.f29963e.isRunning()) {
            this.f29963e.addUpdateListener(this);
            this.f29963e.start();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        if (this.f29963e.isRunning()) {
            this.f29963e.removeAllListeners();
            this.f29963e.removeAllUpdateListeners();
            this.f29963e.cancel();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f29963e.isRunning();
    }
}
