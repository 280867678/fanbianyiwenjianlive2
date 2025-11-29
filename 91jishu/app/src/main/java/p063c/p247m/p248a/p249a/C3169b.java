package p063c.p247m.p248a.p249a;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;

/* renamed from: c.m.a.a.b */
/* loaded from: classes.dex */
public class C3169b extends AbstractC3168a implements Animatable, ValueAnimator.AnimatorUpdateListener {

    /* renamed from: e */
    protected ValueAnimator f13201e;

    /* renamed from: b */
    protected int f13198b = 0;

    /* renamed from: c */
    protected int f13199c = 0;

    /* renamed from: d */
    protected int f13200d = 0;

    /* renamed from: f */
    protected Path f13202f = new Path();

    public C3169b() {
        ValueAnimator ofInt = ValueAnimator.ofInt(30, 3600);
        this.f13201e = ofInt;
        ofInt.setDuration(10000L);
        this.f13201e.setInterpolator(null);
        this.f13201e.setRepeatCount(-1);
        this.f13201e.setRepeatMode(1);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        int width = bounds.width();
        int height = bounds.height();
        float f = width;
        float max = Math.max(1.0f, f / 22.0f);
        if (this.f13198b != width || this.f13199c != height) {
            this.f13202f.reset();
            float f2 = f - max;
            float f3 = height / 2.0f;
            this.f13202f.addCircle(f2, f3, max, Path.Direction.CW);
            float f4 = f - (5.0f * max);
            this.f13202f.addRect(f4, f3 - max, f2, f3 + max, Path.Direction.CW);
            this.f13202f.addCircle(f4, f3, max, Path.Direction.CW);
            this.f13198b = width;
            this.f13199c = height;
        }
        canvas.save();
        float f5 = f / 2.0f;
        float f6 = height / 2.0f;
        canvas.rotate(this.f13200d, f5, f6);
        for (int i = 0; i < 12; i++) {
            this.f13197a.setAlpha((i + 5) * 17);
            canvas.rotate(30.0f, f5, f6);
            canvas.drawPath(this.f13202f, this.f13197a);
        }
        canvas.restore();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f13201e.isRunning();
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f13200d = (((Integer) valueAnimator.getAnimatedValue()).intValue() / 30) * 30;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        if (!this.f13201e.isRunning()) {
            this.f13201e.addUpdateListener(this);
            this.f13201e.start();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        if (this.f13201e.isRunning()) {
            this.f13201e.removeAllListeners();
            this.f13201e.removeAllUpdateListeners();
            this.f13201e.cancel();
        }
    }
}
