package com.github.ybq.android.spinkit.p186b;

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
import com.github.ybq.android.spinkit.p184a.AbstractC5851b;
import com.github.ybq.android.spinkit.p184a.AbstractC5852c;
import com.github.ybq.android.spinkit.p184a.C5844a;

/* renamed from: com.github.ybq.android.spinkit.b.f */
/* loaded from: classes4.dex */
public abstract class AbstractC5864f extends Drawable implements ValueAnimator.AnimatorUpdateListener, Animatable, Drawable.Callback {

    /* renamed from: B */
    private static final Rect f16916B = new Rect();

    /* renamed from: b */
    public static final Property<AbstractC5864f, Integer> f16917b = new AbstractC5852c<AbstractC5864f>("rotateX") { // from class: com.github.ybq.android.spinkit.b.f.1
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo51326a(AbstractC5864f fVar, int i) {
            fVar.m51363e(i);
        }

        /* renamed from: a */
        public Integer get(AbstractC5864f fVar) {
            return Integer.valueOf(fVar.m51352l());
        }
    };

    /* renamed from: c */
    public static final Property<AbstractC5864f, Integer> f16918c = new AbstractC5852c<AbstractC5864f>("rotate") { // from class: com.github.ybq.android.spinkit.b.f.4
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo51326a(AbstractC5864f fVar, int i) {
            fVar.m51366d(i);
        }

        /* renamed from: a */
        public Integer get(AbstractC5864f fVar) {
            return Integer.valueOf(fVar.m51356h());
        }
    };

    /* renamed from: d */
    public static final Property<AbstractC5864f, Integer> f16919d = new AbstractC5852c<AbstractC5864f>("rotateY") { // from class: com.github.ybq.android.spinkit.b.f.5
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo51326a(AbstractC5864f fVar, int i) {
            fVar.m51360f(i);
        }

        /* renamed from: a */
        public Integer get(AbstractC5864f fVar) {
            return Integer.valueOf(fVar.m51351m());
        }
    };

    /* renamed from: e */
    public static final Property<AbstractC5864f, Integer> f16920e = new AbstractC5852c<AbstractC5864f>("translateX") { // from class: com.github.ybq.android.spinkit.b.f.6
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo51326a(AbstractC5864f fVar, int i) {
            fVar.m51372b(i);
        }

        /* renamed from: a */
        public Integer get(AbstractC5864f fVar) {
            return Integer.valueOf(fVar.m51362f());
        }
    };

    /* renamed from: f */
    public static final Property<AbstractC5864f, Integer> f16921f = new AbstractC5852c<AbstractC5864f>("translateY") { // from class: com.github.ybq.android.spinkit.b.f.7
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo51326a(AbstractC5864f fVar, int i) {
            fVar.m51369c(i);
        }

        /* renamed from: a */
        public Integer get(AbstractC5864f fVar) {
            return Integer.valueOf(fVar.m51359g());
        }
    };

    /* renamed from: g */
    public static final Property<AbstractC5864f, Float> f16922g = new AbstractC5851b<AbstractC5864f>("translateXPercentage") { // from class: com.github.ybq.android.spinkit.b.f.8
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo51321a(AbstractC5864f fVar, float f) {
            fVar.m51376a(f);
        }

        /* renamed from: a */
        public Float get(AbstractC5864f fVar) {
            return Float.valueOf(fVar.m51368d());
        }
    };

    /* renamed from: h */
    public static final Property<AbstractC5864f, Float> f16923h = new AbstractC5851b<AbstractC5864f>("translateYPercentage") { // from class: com.github.ybq.android.spinkit.b.f.9
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo51321a(AbstractC5864f fVar, float f) {
            fVar.m51373b(f);
        }

        /* renamed from: a */
        public Float get(AbstractC5864f fVar) {
            return Float.valueOf(fVar.m51365e());
        }
    };

    /* renamed from: i */
    public static final Property<AbstractC5864f, Float> f16924i = new AbstractC5851b<AbstractC5864f>("scaleX") { // from class: com.github.ybq.android.spinkit.b.f.10
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo51321a(AbstractC5864f fVar, float f) {
            fVar.m51367d(f);
        }

        /* renamed from: a */
        public Float get(AbstractC5864f fVar) {
            return Float.valueOf(fVar.m51354j());
        }
    };

    /* renamed from: j */
    public static final Property<AbstractC5864f, Float> f16925j = new AbstractC5851b<AbstractC5864f>("scaleY") { // from class: com.github.ybq.android.spinkit.b.f.11
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo51321a(AbstractC5864f fVar, float f) {
            fVar.m51364e(f);
        }

        /* renamed from: a */
        public Float get(AbstractC5864f fVar) {
            return Float.valueOf(fVar.m51353k());
        }
    };

    /* renamed from: k */
    public static final Property<AbstractC5864f, Float> f16926k = new AbstractC5851b<AbstractC5864f>("scale") { // from class: com.github.ybq.android.spinkit.b.f.2
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo51321a(AbstractC5864f fVar, float f) {
            fVar.m51370c(f);
        }

        /* renamed from: a */
        public Float get(AbstractC5864f fVar) {
            return Float.valueOf(fVar.m51355i());
        }
    };

    /* renamed from: l */
    public static final Property<AbstractC5864f, Integer> f16927l = new AbstractC5852c<AbstractC5864f>("alpha") { // from class: com.github.ybq.android.spinkit.b.f.3
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo51326a(AbstractC5864f fVar, int i) {
            fVar.setAlpha(i);
        }

        /* renamed from: a */
        public Integer get(AbstractC5864f fVar) {
            return Integer.valueOf(fVar.getAlpha());
        }
    };

    /* renamed from: p */
    private float f16935p;

    /* renamed from: q */
    private float f16936q;

    /* renamed from: r */
    private int f16937r;

    /* renamed from: s */
    private int f16938s;

    /* renamed from: t */
    private int f16939t;

    /* renamed from: u */
    private int f16940u;

    /* renamed from: v */
    private int f16941v;

    /* renamed from: w */
    private int f16942w;

    /* renamed from: x */
    private float f16943x;

    /* renamed from: y */
    private float f16944y;

    /* renamed from: z */
    private ValueAnimator f16945z;

    /* renamed from: m */
    private float f16932m = 1.0f;

    /* renamed from: n */
    private float f16933n = 1.0f;

    /* renamed from: o */
    private float f16934o = 1.0f;

    /* renamed from: A */
    private int f16928A = 255;

    /* renamed from: a */
    protected Rect f16931a = f16916B;

    /* renamed from: C */
    private Camera f16929C = new Camera();

    /* renamed from: D */
    private Matrix f16930D = new Matrix();

    /* renamed from: a */
    public abstract ValueAnimator mo51311a();

    /* renamed from: a */
    public abstract void mo51320a(int i);

    /* renamed from: a_ */
    protected abstract void mo51319a_(Canvas canvas);

    /* renamed from: b */
    public abstract int mo51318b();

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f16928A = i;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f16928A;
    }

    /* renamed from: d */
    public float m51368d() {
        return this.f16943x;
    }

    /* renamed from: a */
    public void m51376a(float f) {
        this.f16943x = f;
    }

    /* renamed from: e */
    public float m51365e() {
        return this.f16944y;
    }

    /* renamed from: b */
    public void m51373b(float f) {
        this.f16944y = f;
    }

    /* renamed from: f */
    public int m51362f() {
        return this.f16940u;
    }

    /* renamed from: b */
    public void m51372b(int i) {
        this.f16940u = i;
    }

    /* renamed from: g */
    public int m51359g() {
        return this.f16941v;
    }

    /* renamed from: c */
    public void m51369c(int i) {
        this.f16941v = i;
    }

    /* renamed from: h */
    public int m51356h() {
        return this.f16942w;
    }

    /* renamed from: d */
    public void m51366d(int i) {
        this.f16942w = i;
    }

    /* renamed from: i */
    public float m51355i() {
        return this.f16932m;
    }

    /* renamed from: c */
    public void m51370c(float f) {
        this.f16932m = f;
        m51367d(f);
        m51364e(f);
    }

    /* renamed from: j */
    public float m51354j() {
        return this.f16933n;
    }

    /* renamed from: d */
    public void m51367d(float f) {
        this.f16933n = f;
    }

    /* renamed from: k */
    public float m51353k() {
        return this.f16934o;
    }

    /* renamed from: e */
    public void m51364e(float f) {
        this.f16934o = f;
    }

    /* renamed from: l */
    public int m51352l() {
        return this.f16938s;
    }

    /* renamed from: e */
    public void m51363e(int i) {
        this.f16938s = i;
    }

    /* renamed from: m */
    public int m51351m() {
        return this.f16939t;
    }

    /* renamed from: f */
    public void m51360f(int i) {
        this.f16939t = i;
    }

    /* renamed from: n */
    public float m51350n() {
        return this.f16935p;
    }

    /* renamed from: f */
    public void m51361f(float f) {
        this.f16935p = f;
    }

    /* renamed from: o */
    public float m51349o() {
        return this.f16936q;
    }

    /* renamed from: g */
    public void m51358g(float f) {
        this.f16936q = f;
    }

    /* renamed from: p */
    public int m51348p() {
        return this.f16937r;
    }

    /* renamed from: g */
    public AbstractC5864f m51357g(int i) {
        this.f16937r = i;
        return this;
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        if (!C5844a.m51420b(this.f16945z)) {
            this.f16945z = m51347q();
            ValueAnimator valueAnimator = this.f16945z;
            if (valueAnimator != null) {
                C5844a.m51424a((Animator) valueAnimator);
                invalidateSelf();
            }
        }
    }

    /* renamed from: q */
    public ValueAnimator m51347q() {
        if (this.f16945z == null) {
            this.f16945z = mo51311a();
        }
        ValueAnimator valueAnimator = this.f16945z;
        if (valueAnimator != null) {
            valueAnimator.addUpdateListener(this);
            this.f16945z.setStartDelay(this.f16937r);
        }
        return this.f16945z;
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        if (C5844a.m51420b(this.f16945z)) {
            this.f16945z.removeAllUpdateListeners();
            this.f16945z.end();
            m51346r();
        }
    }

    /* renamed from: r */
    public void m51346r() {
        this.f16932m = 1.0f;
        this.f16938s = 0;
        this.f16939t = 0;
        this.f16940u = 0;
        this.f16941v = 0;
        this.f16942w = 0;
        this.f16943x = 0.0f;
        this.f16944y = 0.0f;
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return C5844a.m51423a(this.f16945z);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        m51374a(rect);
    }

    /* renamed from: a */
    public void m51374a(Rect rect) {
        m51375a(rect.left, rect.top, rect.right, rect.bottom);
    }

    /* renamed from: a */
    public void m51375a(int i, int i2, int i3, int i4) {
        this.f16931a = new Rect(i, i2, i3, i4);
        m51361f(m51345s().centerX());
        m51358g(m51345s().centerY());
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        invalidateSelf();
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    /* renamed from: s */
    public Rect m51345s() {
        return this.f16931a;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        int f = m51362f();
        if (f == 0) {
            f = (int) (getBounds().width() * m51368d());
        }
        int g = m51359g();
        if (g == 0) {
            g = (int) (getBounds().height() * m51365e());
        }
        canvas.translate(f, g);
        canvas.scale(m51354j(), m51353k(), m51350n(), m51349o());
        canvas.rotate(m51356h(), m51350n(), m51349o());
        if (!(m51352l() == 0 && m51351m() == 0)) {
            this.f16929C.save();
            this.f16929C.rotateX(m51352l());
            this.f16929C.rotateY(m51351m());
            this.f16929C.getMatrix(this.f16930D);
            this.f16930D.preTranslate(-m51350n(), -m51349o());
            this.f16930D.postTranslate(m51350n(), m51349o());
            this.f16929C.restore();
            canvas.concat(this.f16930D);
        }
        mo51319a_(canvas);
    }

    /* renamed from: b */
    public Rect m51371b(Rect rect) {
        int min = Math.min(rect.width(), rect.height());
        int centerX = rect.centerX();
        int centerY = rect.centerY();
        int i = min / 2;
        return new Rect(centerX - i, centerY - i, centerX + i, centerY + i);
    }
}
