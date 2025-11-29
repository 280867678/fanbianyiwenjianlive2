package tencent.p298iq;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;

/* renamed from: tencent.iq.b */
/* loaded from: classes.dex */
public class ProgressDrawable extends PaintDrawable implements Animatable, ValueAnimator.AnimatorUpdateListener {

    /* renamed from: e */
    public ValueAnimator f10970e;

    /* renamed from: b */
    public int f10967b = 0;

    /* renamed from: c */
    public int f10968c = 0;

    /* renamed from: d */
    public int f10969d = 0;

    /* renamed from: f */
    public Path f10971f = new Path();

    public ProgressDrawable() {
        ValueAnimator ofInt = ValueAnimator.ofInt(30, 3600);
        this.f10970e = ofInt;
        ofInt.setDuration(10000L);
        this.f10970e.setInterpolator(null);
        this.f10970e.setRepeatCount(-1);
        this.f10970e.setRepeatMode(1);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        int width = bounds.width();
        int height = bounds.height();
        float f = width;
        float max = Math.max(1.0f, f / 22.0f);
        if (!(this.f10967b == width && this.f10968c == height)) {
            this.f10971f.reset();
            float f2 = f - max;
            float f3 = height / 2.0f;
            this.f10971f.addCircle(f2, f3, max, Path.Direction.CW);
            float f4 = f - (5.0f * max);
            this.f10971f.addRect(f4, f3 - max, f2, f3 + max, Path.Direction.CW);
            this.f10971f.addCircle(f4, f3, max, Path.Direction.CW);
            this.f10967b = width;
            this.f10968c = height;
        }
        canvas.save();
        float f5 = f / 2.0f;
        float f6 = height / 2.0f;
        canvas.rotate(this.f10969d, f5, f6);
        for (int i = 0; i < 12; i++) {
            this.f10966a.setAlpha((i + 5) * 17);
            canvas.rotate(30.0f, f5, f6);
            canvas.drawPath(this.f10971f, this.f10966a);
        }
        canvas.restore();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f10970e.isRunning();
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f10969d = (((Integer) valueAnimator.getAnimatedValue()).intValue() / 30) * 30;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        if (!this.f10970e.isRunning()) {
            this.f10970e.addUpdateListener(this);
            this.f10970e.start();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        if (this.f10970e.isRunning()) {
            this.f10970e.removeAllListeners();
            this.f10970e.removeAllUpdateListeners();
            this.f10970e.cancel();
        }
    }
}
