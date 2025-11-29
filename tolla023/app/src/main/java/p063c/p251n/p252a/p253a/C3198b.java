package p063c.p251n.p252a.p253a;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;

/* renamed from: c.n.a.a.b */
/* loaded from: classes.dex */
public class C3198b extends AbstractC3197a implements Animatable, ValueAnimator.AnimatorUpdateListener {

    /* renamed from: e */
    protected ValueAnimator f13256e;

    /* renamed from: b */
    protected int f13253b = 0;

    /* renamed from: c */
    protected int f13254c = 0;

    /* renamed from: d */
    protected int f13255d = 0;

    /* renamed from: f */
    protected Path f13257f = new Path();

    public C3198b() {
        ValueAnimator ofInt = ValueAnimator.ofInt(30, 3600);
        this.f13256e = ofInt;
        ofInt.setDuration(10000L);
        this.f13256e.setInterpolator(null);
        this.f13256e.setRepeatCount(-1);
        this.f13256e.setRepeatMode(1);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        int width = bounds.width();
        int height = bounds.height();
        float f = width;
        float max = Math.max(1.0f, f / 22.0f);
        if (this.f13253b != width || this.f13254c != height) {
            this.f13257f.reset();
            float f2 = f - max;
            float f3 = height / 2.0f;
            this.f13257f.addCircle(f2, f3, max, Path.Direction.CW);
            float f4 = f - (5.0f * max);
            this.f13257f.addRect(f4, f3 - max, f2, f3 + max, Path.Direction.CW);
            this.f13257f.addCircle(f4, f3, max, Path.Direction.CW);
            this.f13253b = width;
            this.f13254c = height;
        }
        canvas.save();
        float f5 = f / 2.0f;
        float f6 = height / 2.0f;
        canvas.rotate(this.f13255d, f5, f6);
        for (int i = 0; i < 12; i++) {
            this.f13252a.setAlpha((i + 5) * 17);
            canvas.rotate(30.0f, f5, f6);
            canvas.drawPath(this.f13257f, this.f13252a);
        }
        canvas.restore();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f13256e.isRunning();
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f13255d = (((Integer) valueAnimator.getAnimatedValue()).intValue() / 30) * 30;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        if (!this.f13256e.isRunning()) {
            this.f13256e.addUpdateListener(this);
            this.f13256e.start();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        if (this.f13256e.isRunning()) {
            this.f13256e.removeAllListeners();
            this.f13256e.removeAllUpdateListeners();
            this.f13256e.cancel();
        }
    }
}
