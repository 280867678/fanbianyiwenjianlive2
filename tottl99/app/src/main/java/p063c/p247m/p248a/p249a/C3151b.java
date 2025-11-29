package p063c.p247m.p248a.p249a;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;

/* renamed from: c.m.a.a.b */
/* loaded from: classes.dex */
public class C3151b extends AbstractC3150a implements Animatable, ValueAnimator.AnimatorUpdateListener {

    /* renamed from: e */
    protected ValueAnimator f13195e;

    /* renamed from: b */
    protected int f13192b = 0;

    /* renamed from: c */
    protected int f13193c = 0;

    /* renamed from: d */
    protected int f13194d = 0;

    /* renamed from: f */
    protected Path f13196f = new Path();

    public C3151b() {
        ValueAnimator ofInt = ValueAnimator.ofInt(30, 3600);
        this.f13195e = ofInt;
        ofInt.setDuration(10000L);
        this.f13195e.setInterpolator(null);
        this.f13195e.setRepeatCount(-1);
        this.f13195e.setRepeatMode(1);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        int width = bounds.width();
        int height = bounds.height();
        float f = width;
        float max = Math.max(1.0f, f / 22.0f);
        if (this.f13192b != width || this.f13193c != height) {
            this.f13196f.reset();
            float f2 = f - max;
            float f3 = height / 2.0f;
            this.f13196f.addCircle(f2, f3, max, Path.Direction.CW);
            float f4 = f - (5.0f * max);
            this.f13196f.addRect(f4, f3 - max, f2, f3 + max, Path.Direction.CW);
            this.f13196f.addCircle(f4, f3, max, Path.Direction.CW);
            this.f13192b = width;
            this.f13193c = height;
        }
        canvas.save();
        float f5 = f / 2.0f;
        float f6 = height / 2.0f;
        canvas.rotate(this.f13194d, f5, f6);
        for (int i = 0; i < 12; i++) {
            this.f13191a.setAlpha((i + 5) * 17);
            canvas.rotate(30.0f, f5, f6);
            canvas.drawPath(this.f13196f, this.f13191a);
        }
        canvas.restore();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f13195e.isRunning();
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f13194d = (((Integer) valueAnimator.getAnimatedValue()).intValue() / 30) * 30;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        if (!this.f13195e.isRunning()) {
            this.f13195e.addUpdateListener(this);
            this.f13195e.start();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        if (this.f13195e.isRunning()) {
            this.f13195e.removeAllListeners();
            this.f13195e.removeAllUpdateListeners();
            this.f13195e.cancel();
        }
    }
}
