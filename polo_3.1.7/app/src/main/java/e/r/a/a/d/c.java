package e.r.a.a.d;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.support.annotation.NonNull;
import android.support.v4.util.TimeUtils;

/* compiled from: ProgressDrawable.java */
/* loaded from: classes.dex */
public class c extends b implements Animatable, ValueAnimator.AnimatorUpdateListener {

    /* renamed from: c  reason: collision with root package name */
    public int f11645c = 0;

    /* renamed from: d  reason: collision with root package name */
    public int f11646d = 0;

    /* renamed from: e  reason: collision with root package name */
    public int f11647e = 0;

    /* renamed from: g  reason: collision with root package name */
    public Path f11649g = new Path();

    /* renamed from: f  reason: collision with root package name */
    public ValueAnimator f11648f = ValueAnimator.ofInt(30, TimeUtils.SECONDS_PER_HOUR);

    public c() {
        this.f11648f.setDuration(10000L);
        this.f11648f.setInterpolator(null);
        this.f11648f.setRepeatCount(-1);
        this.f11648f.setRepeatMode(1);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        Rect bounds = getBounds();
        int width = bounds.width();
        int height = bounds.height();
        float f2 = width;
        float max = Math.max(1.0f, f2 / 22.0f);
        if (!(this.f11645c == width && this.f11646d == height)) {
            this.f11649g.reset();
            float f3 = f2 - max;
            float f4 = height / 2.0f;
            this.f11649g.addCircle(f3, f4, max, Path.Direction.CW);
            float f5 = f2 - (5.0f * max);
            this.f11649g.addRect(f5, f4 - max, f3, f4 + max, Path.Direction.CW);
            this.f11649g.addCircle(f5, f4, max, Path.Direction.CW);
            this.f11645c = width;
            this.f11646d = height;
        }
        canvas.save();
        float f6 = f2 / 2.0f;
        float f7 = height / 2.0f;
        canvas.rotate(this.f11647e, f6, f7);
        for (int i2 = 0; i2 < 12; i2++) {
            this.f11644b.setAlpha((i2 + 5) * 17);
            canvas.rotate(30.0f, f6, f7);
            canvas.drawPath(this.f11649g, this.f11644b);
        }
        canvas.restore();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f11648f.isRunning();
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f11647e = (((Integer) valueAnimator.getAnimatedValue()).intValue() / 30) * 30;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        if (!this.f11648f.isRunning()) {
            this.f11648f.addUpdateListener(this);
            this.f11648f.start();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        if (this.f11648f.isRunning()) {
            this.f11648f.removeAllListeners();
            this.f11648f.removeAllUpdateListeners();
            this.f11648f.cancel();
        }
    }
}
