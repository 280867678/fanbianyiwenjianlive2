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
    protected int f33593b = 0;

    /* renamed from: c */
    protected int f33594c = 0;

    /* renamed from: d */
    protected int f33595d = 0;

    /* renamed from: f */
    protected Path f33597f = new Path();

    /* renamed from: e */
    protected ValueAnimator f33596e = ValueAnimator.ofInt(30, CacheConstants.f12259c);

    public ProgressDrawable() {
        this.f33596e.setDuration(WorkRequest.f10064e);
        this.f33596e.setInterpolator(new LinearInterpolator());
        this.f33596e.setRepeatCount(-1);
        this.f33596e.setRepeatMode(1);
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f33595d = (((Integer) valueAnimator.getAnimatedValue()).intValue() / 30) * 30;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        int i;
        Rect bounds = getBounds();
        int width = bounds.width();
        int height = bounds.height();
        int max = Math.max(1, width / 20);
        if (!(this.f33593b == width && this.f33594c == height)) {
            this.f33597f.reset();
            float f = width - max;
            float f2 = height / 2;
            float f3 = max;
            this.f33597f.addCircle(f, f2, f3, Path.Direction.CW);
            float f4 = width - (max * 5);
            this.f33597f.addRect(f4, i - max, f, i + max, Path.Direction.CW);
            this.f33597f.addCircle(f4, f2, f3, Path.Direction.CW);
            this.f33593b = width;
            this.f33594c = height;
        }
        canvas.save();
        float f5 = width / 2;
        float f6 = height / 2;
        canvas.rotate(this.f33595d, f5, f6);
        for (int i2 = 0; i2 < 12; i2++) {
            this.f33592a.setAlpha((i2 + 5) * 17);
            canvas.rotate(30.0f, f5, f6);
            canvas.drawPath(this.f33597f, this.f33592a);
        }
        canvas.restore();
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        if (!this.f33596e.isRunning()) {
            this.f33596e.addUpdateListener(this);
            this.f33596e.start();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        if (this.f33596e.isRunning()) {
            this.f33596e.removeAllListeners();
            this.f33596e.removeAllUpdateListeners();
            this.f33596e.cancel();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f33596e.isRunning();
    }
}
