package p067e.p282r.p283a.p284a.p288d;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.support.annotation.NonNull;
import android.support.p001v4.util.TimeUtils;

/* renamed from: e.r.a.a.d.c */
/* loaded from: classes.dex */
public class ProgressDrawable extends PaintDrawable implements Animatable, ValueAnimator.AnimatorUpdateListener {

    /* renamed from: c */
    public int f17400c = 0;

    /* renamed from: d */
    public int f17401d = 0;

    /* renamed from: e */
    public int f17402e = 0;

    /* renamed from: g */
    public Path f17404g = new Path();

    /* renamed from: f */
    public ValueAnimator f17403f = ValueAnimator.ofInt(30, TimeUtils.SECONDS_PER_HOUR);

    public ProgressDrawable() {
        this.f17403f.setDuration(10000L);
        this.f17403f.setInterpolator(null);
        this.f17403f.setRepeatCount(-1);
        this.f17403f.setRepeatMode(1);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        Rect bounds = getBounds();
        int width = bounds.width();
        int height = bounds.height();
        float f = width;
        float max = Math.max(1.0f, f / 22.0f);
        if (!(this.f17400c == width && this.f17401d == height)) {
            this.f17404g.reset();
            float f2 = f - max;
            float f3 = height / 2.0f;
            this.f17404g.addCircle(f2, f3, max, Path.Direction.CW);
            float f4 = f - (5.0f * max);
            this.f17404g.addRect(f4, f3 - max, f2, f3 + max, Path.Direction.CW);
            this.f17404g.addCircle(f4, f3, max, Path.Direction.CW);
            this.f17400c = width;
            this.f17401d = height;
        }
        canvas.save();
        float f5 = f / 2.0f;
        float f6 = height / 2.0f;
        canvas.rotate(this.f17402e, f5, f6);
        for (int i = 0; i < 12; i++) {
            this.f17399b.setAlpha((i + 5) * 17);
            canvas.rotate(30.0f, f5, f6);
            canvas.drawPath(this.f17404g, this.f17399b);
        }
        canvas.restore();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f17403f.isRunning();
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f17402e = (((Integer) valueAnimator.getAnimatedValue()).intValue() / 30) * 30;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        if (!this.f17403f.isRunning()) {
            this.f17403f.addUpdateListener(this);
            this.f17403f.start();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        if (this.f17403f.isRunning()) {
            this.f17403f.removeAllListeners();
            this.f17403f.removeAllUpdateListeners();
            this.f17403f.cancel();
        }
    }
}
