package com.github.ybq.android.spinkit.sprite;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.graphics.Camera;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.util.Property;
import com.github.ybq.android.spinkit.animation.AnimationUtils;
import com.github.ybq.android.spinkit.animation.FloatProperty;
import com.github.ybq.android.spinkit.animation.IntProperty;

/* loaded from: classes.dex */
public abstract class Sprite extends Drawable implements ValueAnimator.AnimatorUpdateListener, Animatable, Drawable.Callback {

    /* renamed from: a */
    public static final Rect f13264a = new Rect();

    /* renamed from: b */
    public static final Property<Sprite, Integer> f13265b = new IntProperty<Sprite>("rotateX") { // from class: com.github.ybq.android.spinkit.sprite.Sprite.1
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo31203a(Sprite sprite, int i) {
            sprite.m31236d(i);
        }

        /* renamed from: a */
        public Integer get(Sprite sprite) {
            return Integer.valueOf(sprite.m31232f());
        }
    };

    /* renamed from: c */
    public static final Property<Sprite, Integer> f13266c = new IntProperty<Sprite>("rotate") { // from class: com.github.ybq.android.spinkit.sprite.Sprite.2
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo31203a(Sprite sprite, int i) {
            sprite.m31239c(i);
        }

        /* renamed from: a */
        public Integer get(Sprite sprite) {
            return Integer.valueOf(sprite.m31235e());
        }
    };

    /* renamed from: d */
    public static final Property<Sprite, Integer> f13267d = new IntProperty<Sprite>("rotateY") { // from class: com.github.ybq.android.spinkit.sprite.Sprite.3
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo31203a(Sprite sprite, int i) {
            sprite.m31233e(i);
        }

        /* renamed from: a */
        public Integer get(Sprite sprite) {
            return Integer.valueOf(sprite.m31229g());
        }
    };

    /* renamed from: e */
    public static final Property<Sprite, Integer> f13268e = new IntProperty<Sprite>("translateX") { // from class: com.github.ybq.android.spinkit.sprite.Sprite.4
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo31203a(Sprite sprite, int i) {
            sprite.m31230f(i);
        }

        /* renamed from: a */
        public Integer get(Sprite sprite) {
            return Integer.valueOf(sprite.m31223k());
        }
    };

    /* renamed from: f */
    public static final Property<Sprite, Integer> f13269f = new IntProperty<Sprite>("translateY") { // from class: com.github.ybq.android.spinkit.sprite.Sprite.5
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo31203a(Sprite sprite, int i) {
            sprite.m31227g(i);
        }

        /* renamed from: a */
        public Integer get(Sprite sprite) {
            return Integer.valueOf(sprite.m31221m());
        }
    };

    /* renamed from: g */
    public static final Property<Sprite, Float> f13270g = new FloatProperty<Sprite>("translateXPercentage") { // from class: com.github.ybq.android.spinkit.sprite.Sprite.6
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo31194a(Sprite sprite, float f) {
            sprite.m31231f(f);
        }

        /* renamed from: a */
        public Float get(Sprite sprite) {
            return Float.valueOf(sprite.m31222l());
        }
    };

    /* renamed from: h */
    public static final Property<Sprite, Float> f13271h = new FloatProperty<Sprite>("translateYPercentage") { // from class: com.github.ybq.android.spinkit.sprite.Sprite.7
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo31194a(Sprite sprite, float f) {
            sprite.m31228g(f);
        }

        /* renamed from: a */
        public Float get(Sprite sprite) {
            return Float.valueOf(sprite.m31220n());
        }
    };

    /* renamed from: i */
    public static final Property<Sprite, Float> f13272i = new FloatProperty<Sprite>("scaleX") { // from class: com.github.ybq.android.spinkit.sprite.Sprite.8
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo31194a(Sprite sprite, float f) {
            sprite.m31237d(f);
        }

        /* renamed from: a */
        public Float get(Sprite sprite) {
            return Float.valueOf(sprite.m31225i());
        }
    };

    /* renamed from: j */
    public static final Property<Sprite, Float> f13273j = new FloatProperty<Sprite>("scaleY") { // from class: com.github.ybq.android.spinkit.sprite.Sprite.9
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo31194a(Sprite sprite, float f) {
            sprite.m31234e(f);
        }

        /* renamed from: a */
        public Float get(Sprite sprite) {
            return Float.valueOf(sprite.m31224j());
        }
    };

    /* renamed from: k */
    public static final Property<Sprite, Float> f13274k = new FloatProperty<Sprite>("scale") { // from class: com.github.ybq.android.spinkit.sprite.Sprite.10
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo31194a(Sprite sprite, float f) {
            sprite.m31240c(f);
        }

        /* renamed from: a */
        public Float get(Sprite sprite) {
            return Float.valueOf(sprite.m31226h());
        }
    };

    /* renamed from: l */
    public static final Property<Sprite, Integer> f13275l = new IntProperty<Sprite>("alpha") { // from class: com.github.ybq.android.spinkit.sprite.Sprite.11
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo31203a(Sprite sprite, int i) {
            sprite.setAlpha(i);
        }

        /* renamed from: a */
        public Integer get(Sprite sprite) {
            return Integer.valueOf(sprite.getAlpha());
        }
    };

    /* renamed from: p */
    public float f13283p;

    /* renamed from: q */
    public float f13284q;

    /* renamed from: r */
    public int f13285r;

    /* renamed from: s */
    public int f13286s;

    /* renamed from: t */
    public int f13287t;

    /* renamed from: u */
    public int f13288u;

    /* renamed from: v */
    public int f13289v;

    /* renamed from: w */
    public int f13290w;

    /* renamed from: x */
    public float f13291x;

    /* renamed from: y */
    public float f13292y;

    /* renamed from: z */
    public ValueAnimator f13293z;

    /* renamed from: m */
    public float f13280m = 1.0f;

    /* renamed from: n */
    public float f13281n = 1.0f;

    /* renamed from: o */
    public float f13282o = 1.0f;

    /* renamed from: A */
    public int f13276A = 255;

    /* renamed from: B */
    public Rect f13277B = f13264a;

    /* renamed from: C */
    public Camera f13278C = new Camera();

    /* renamed from: D */
    public Matrix f13279D = new Matrix();

    /* renamed from: a */
    public abstract int mo31193a();

    /* renamed from: a */
    public void m31248a(float f) {
        this.f13283p = f;
    }

    /* renamed from: a */
    public abstract void mo31192a(Canvas canvas);

    /* renamed from: b */
    public void m31243b(float f) {
        this.f13284q = f;
    }

    /* renamed from: b */
    public abstract void mo31191b(int i);

    /* renamed from: c */
    public void m31239c(int i) {
        this.f13290w = i;
    }

    /* renamed from: d */
    public void m31237d(float f) {
        this.f13281n = f;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        int k = m31223k();
        if (k == 0) {
            k = (int) (getBounds().width() * m31222l());
        }
        int m = m31221m();
        if (m == 0) {
            m = (int) (getBounds().height() * m31220n());
        }
        canvas.translate(k, m);
        canvas.scale(m31225i(), m31224j(), m31241c(), m31238d());
        canvas.rotate(m31235e(), m31241c(), m31238d());
        if (!(m31232f() == 0 && m31229g() == 0)) {
            this.f13278C.save();
            this.f13278C.rotateX(m31232f());
            this.f13278C.rotateY(m31229g());
            this.f13278C.getMatrix(this.f13279D);
            this.f13279D.preTranslate(-m31241c(), -m31238d());
            this.f13279D.postTranslate(m31241c(), m31238d());
            this.f13278C.restore();
            canvas.concat(this.f13279D);
        }
        mo31192a(canvas);
    }

    /* renamed from: e */
    public int m31235e() {
        return this.f13290w;
    }

    /* renamed from: f */
    public void m31231f(float f) {
        this.f13291x = f;
    }

    /* renamed from: g */
    public void m31228g(float f) {
        this.f13292y = f;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f13276A;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    /* renamed from: h */
    public float m31226h() {
        return this.f13280m;
    }

    /* renamed from: i */
    public float m31225i() {
        return this.f13281n;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return AnimationUtils.m31281a(this.f13293z);
    }

    /* renamed from: j */
    public float m31224j() {
        return this.f13282o;
    }

    /* renamed from: k */
    public int m31223k() {
        return this.f13288u;
    }

    /* renamed from: l */
    public float m31222l() {
        return this.f13291x;
    }

    /* renamed from: m */
    public int m31221m() {
        return this.f13289v;
    }

    /* renamed from: n */
    public float m31220n() {
        return this.f13292y;
    }

    /* renamed from: o */
    public ValueAnimator m31219o() {
        if (this.f13293z == null) {
            this.f13293z = mo31184p();
        }
        ValueAnimator valueAnimator = this.f13293z;
        if (valueAnimator != null) {
            valueAnimator.addUpdateListener(this);
            this.f13293z.setStartDelay(this.f13285r);
        }
        return this.f13293z;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        m31242b(rect);
    }

    /* renamed from: p */
    public abstract ValueAnimator mo31184p();

    /* renamed from: q */
    public void m31218q() {
        this.f13280m = 1.0f;
        this.f13286s = 0;
        this.f13287t = 0;
        this.f13288u = 0;
        this.f13289v = 0;
        this.f13290w = 0;
        this.f13291x = 0.0f;
        this.f13292y = 0.0f;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f13276A = i;
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        if (!AnimationUtils.m31279b(this.f13293z)) {
            this.f13293z = m31219o();
            ValueAnimator valueAnimator = this.f13293z;
            if (valueAnimator != null) {
                AnimationUtils.m31282a((Animator) valueAnimator);
                invalidateSelf();
            }
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        if (AnimationUtils.m31279b(this.f13293z)) {
            this.f13293z.removeAllUpdateListeners();
            this.f13293z.end();
            m31218q();
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
    }

    /* renamed from: a */
    public Sprite m31247a(int i) {
        this.f13285r = i;
        return this;
    }

    /* renamed from: b */
    public void m31242b(Rect rect) {
        m31246a(rect.left, rect.top, rect.right, rect.bottom);
    }

    /* renamed from: c */
    public void m31240c(float f) {
        this.f13280m = f;
        m31237d(f);
        m31234e(f);
    }

    /* renamed from: d */
    public void m31236d(int i) {
        this.f13286s = i;
    }

    /* renamed from: e */
    public void m31234e(float f) {
        this.f13282o = f;
    }

    /* renamed from: f */
    public void m31230f(int i) {
        this.f13288u = i;
    }

    /* renamed from: g */
    public void m31227g(int i) {
        this.f13289v = i;
    }

    /* renamed from: a */
    public void m31246a(int i, int i2, int i3, int i4) {
        this.f13277B = new Rect(i, i2, i3, i4);
        m31248a(m31244b().centerX());
        m31243b(m31244b().centerY());
    }

    /* renamed from: b */
    public Rect m31244b() {
        return this.f13277B;
    }

    /* renamed from: d */
    public float m31238d() {
        return this.f13284q;
    }

    /* renamed from: e */
    public void m31233e(int i) {
        this.f13287t = i;
    }

    /* renamed from: f */
    public int m31232f() {
        return this.f13286s;
    }

    /* renamed from: g */
    public int m31229g() {
        return this.f13287t;
    }

    /* renamed from: c */
    public float m31241c() {
        return this.f13283p;
    }

    /* renamed from: a */
    public Rect m31245a(Rect rect) {
        int min = Math.min(rect.width(), rect.height());
        int centerX = rect.centerX();
        int centerY = rect.centerY();
        int i = min / 2;
        return new Rect(centerX - i, centerY - i, centerX + i, centerY + i);
    }
}
