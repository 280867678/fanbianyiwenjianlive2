package androidx.swiperefreshlayout.widget;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.core.p029h.Preconditions;
import androidx.core.view.ViewCompat;
import androidx.p037e.p038a.p039a.FastOutSlowInInterpolator;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public class CircularProgressDrawable extends Drawable implements Animatable {

    /* renamed from: a */
    public static final int f6994a = 0;

    /* renamed from: b */
    public static final int f6995b = 1;

    /* renamed from: g */
    private static final float f6998g = 11.0f;

    /* renamed from: h */
    private static final float f6999h = 3.0f;

    /* renamed from: i */
    private static final int f7000i = 12;

    /* renamed from: j */
    private static final int f7001j = 6;

    /* renamed from: k */
    private static final float f7002k = 7.5f;

    /* renamed from: l */
    private static final float f7003l = 2.5f;

    /* renamed from: m */
    private static final int f7004m = 10;

    /* renamed from: n */
    private static final int f7005n = 5;

    /* renamed from: p */
    private static final float f7007p = 0.75f;

    /* renamed from: q */
    private static final float f7008q = 0.5f;

    /* renamed from: r */
    private static final int f7009r = 1332;

    /* renamed from: s */
    private static final float f7010s = 216.0f;

    /* renamed from: v */
    private static final float f7011v = 0.8f;

    /* renamed from: w */
    private static final float f7012w = 0.01f;

    /* renamed from: x */
    private static final float f7013x = 0.20999998f;

    /* renamed from: c */
    float f7014c;

    /* renamed from: d */
    boolean f7015d;

    /* renamed from: t */
    private final C0949a f7016t = new C0949a();

    /* renamed from: u */
    private float f7017u;

    /* renamed from: y */
    private Resources f7018y;

    /* renamed from: z */
    private Animator f7019z;

    /* renamed from: e */
    private static final Interpolator f6996e = new LinearInterpolator();

    /* renamed from: f */
    private static final Interpolator f6997f = new FastOutSlowInInterpolator();

    /* renamed from: o */
    private static final int[] f7006o = {ViewCompat.f3799s};

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* loaded from: classes.dex */
    public @interface ProgressDrawableSize {
    }

    /* renamed from: a */
    private int m31819a(float f, int i, int i2) {
        int i3 = (i >> 24) & 255;
        int i4 = (i >> 16) & 255;
        int i5 = (i >> 8) & 255;
        int i6 = i & 255;
        return ((i3 + ((int) ((((i2 >> 24) & 255) - i3) * f))) << 24) | ((i4 + ((int) ((((i2 >> 16) & 255) - i4) * f))) << 16) | ((i5 + ((int) ((((i2 >> 8) & 255) - i5) * f))) << 8) | (i6 + ((int) (f * ((i2 & 255) - i6))));
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public CircularProgressDrawable(@NonNull Context context) {
        this.f7018y = ((Context) Preconditions.m35564a(context)).getResources();
        this.f7016t.m31783a(f7006o);
        m31822a(f7003l);
        m31793n();
    }

    /* renamed from: a */
    private void m31820a(float f, float f2, float f3, float f4) {
        C0949a aVar = this.f7016t;
        float f5 = this.f7018y.getDisplayMetrics().density;
        aVar.m31791a(f2 * f5);
        aVar.m31772e(f * f5);
        aVar.m31777c(0);
        aVar.m31790a(f3 * f5, f4 * f5);
    }

    /* renamed from: a */
    public void m31816a(int i) {
        if (i == 0) {
            m31820a(f6998g, 3.0f, 12.0f, 6.0f);
        } else {
            m31820a(f7002k, f7003l, 10.0f, 5.0f);
        }
        invalidateSelf();
    }

    /* renamed from: a */
    public float m31823a() {
        return this.f7016t.m31766j();
    }

    /* renamed from: a */
    public void m31822a(float f) {
        this.f7016t.m31791a(f);
        invalidateSelf();
    }

    /* renamed from: b */
    public float m31812b() {
        return this.f7016t.m31759q();
    }

    /* renamed from: b */
    public void m31811b(float f) {
        this.f7016t.m31772e(f);
        invalidateSelf();
    }

    /* renamed from: a */
    public void m31815a(@NonNull Paint.Cap cap) {
        this.f7016t.m31785a(cap);
        invalidateSelf();
    }

    @NonNull
    /* renamed from: c */
    public Paint.Cap m31807c() {
        return this.f7016t.m31792a();
    }

    /* renamed from: d */
    public float m31805d() {
        return this.f7016t.m31782b();
    }

    /* renamed from: e */
    public float m31803e() {
        return this.f7016t.m31779c();
    }

    /* renamed from: a */
    public void m31821a(float f, float f2) {
        this.f7016t.m31790a(f, f2);
        invalidateSelf();
    }

    /* renamed from: f */
    public boolean m31801f() {
        return this.f7016t.m31758r();
    }

    /* renamed from: a */
    public void m31814a(boolean z) {
        this.f7016t.m31784a(z);
        invalidateSelf();
    }

    /* renamed from: g */
    public float m31800g() {
        return this.f7016t.m31757s();
    }

    /* renamed from: c */
    public void m31806c(float f) {
        this.f7016t.m31770f(f);
        invalidateSelf();
    }

    /* renamed from: h */
    public float m31799h() {
        return this.f7016t.m31765k();
    }

    /* renamed from: i */
    public float m31798i() {
        return this.f7016t.m31761o();
    }

    /* renamed from: b */
    public void m31810b(float f, float f2) {
        this.f7016t.m31781b(f);
        this.f7016t.m31778c(f2);
        invalidateSelf();
    }

    /* renamed from: j */
    public float m31797j() {
        return this.f7016t.m31760p();
    }

    /* renamed from: d */
    public void m31804d(float f) {
        this.f7016t.m31775d(f);
        invalidateSelf();
    }

    /* renamed from: k */
    public int m31796k() {
        return this.f7016t.m31773e();
    }

    /* renamed from: b */
    public void m31808b(int i) {
        this.f7016t.m31780b(i);
        invalidateSelf();
    }

    @NonNull
    /* renamed from: l */
    public int[] m31795l() {
        return this.f7016t.m31776d();
    }

    /* renamed from: a */
    public void m31813a(@NonNull int... iArr) {
        this.f7016t.m31783a(iArr);
        this.f7016t.m31777c(0);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        canvas.save();
        canvas.rotate(this.f7017u, bounds.exactCenterX(), bounds.exactCenterY());
        this.f7016t.m31787a(canvas, bounds);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f7016t.m31774d(i);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f7016t.m31767i();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f7016t.m31786a(colorFilter);
        invalidateSelf();
    }

    /* renamed from: e */
    private void m31802e(float f) {
        this.f7017u = f;
    }

    /* renamed from: m */
    private float m31794m() {
        return this.f7017u;
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f7019z.isRunning();
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        this.f7019z.cancel();
        this.f7016t.m31755u();
        if (this.f7016t.m31761o() != this.f7016t.m31765k()) {
            this.f7015d = true;
            this.f7019z.setDuration(666L);
            this.f7019z.start();
            return;
        }
        this.f7016t.m31777c(0);
        this.f7016t.m31754v();
        this.f7019z.setDuration(1332L);
        this.f7019z.start();
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.f7019z.cancel();
        m31802e(0.0f);
        this.f7016t.m31784a(false);
        this.f7016t.m31777c(0);
        this.f7016t.m31754v();
        invalidateSelf();
    }

    /* renamed from: a */
    void m31818a(float f, C0949a aVar) {
        if (f > 0.75f) {
            aVar.m31789a(m31819a((f - 0.75f) / 0.25f, aVar.m31762n(), aVar.m31771f()));
        } else {
            aVar.m31789a(aVar.m31762n());
        }
    }

    /* renamed from: b */
    private void m31809b(float f, C0949a aVar) {
        m31818a(f, aVar);
        aVar.m31781b(aVar.m31764l() + (((aVar.m31763m() - f7012w) - aVar.m31764l()) * f));
        aVar.m31778c(aVar.m31763m());
        aVar.m31775d(aVar.m31756t() + ((((float) (Math.floor(aVar.m31756t() / f7011v) + 1.0d)) - aVar.m31756t()) * f));
    }

    /* renamed from: a */
    void m31817a(float f, C0949a aVar, boolean z) {
        float f2;
        float f3;
        if (this.f7015d) {
            m31809b(f, aVar);
        } else if (f != 1.0f || z) {
            float t = aVar.m31756t();
            if (f < 0.5f) {
                float l = aVar.m31764l();
                f2 = (f6997f.getInterpolation(f / 0.5f) * 0.79f) + f7012w + l;
                f3 = l;
            } else {
                f2 = aVar.m31764l() + 0.79f;
                f3 = f2 - (((1.0f - f6997f.getInterpolation((f - 0.5f) / 0.5f)) * 0.79f) + f7012w);
            }
            float f4 = (f + this.f7014c) * f7010s;
            aVar.m31781b(f3);
            aVar.m31778c(f2);
            aVar.m31775d(t + (f7013x * f));
            m31802e(f4);
        }
    }

    /* renamed from: n */
    private void m31793n() {
        final C0949a aVar = this.f7016t;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: androidx.swiperefreshlayout.widget.CircularProgressDrawable.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                CircularProgressDrawable.this.m31818a(floatValue, aVar);
                CircularProgressDrawable.this.m31817a(floatValue, aVar, false);
                CircularProgressDrawable.this.invalidateSelf();
            }
        });
        ofFloat.setRepeatCount(-1);
        ofFloat.setRepeatMode(1);
        ofFloat.setInterpolator(f6996e);
        ofFloat.addListener(new Animator.AnimatorListener() { // from class: androidx.swiperefreshlayout.widget.CircularProgressDrawable.2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                CircularProgressDrawable.this.f7014c = 0.0f;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
                CircularProgressDrawable.this.m31817a(1.0f, aVar, true);
                aVar.m31755u();
                aVar.m31768h();
                if (CircularProgressDrawable.this.f7015d) {
                    CircularProgressDrawable.this.f7015d = false;
                    animator.cancel();
                    animator.setDuration(1332L);
                    animator.start();
                    aVar.m31784a(false);
                    return;
                }
                CircularProgressDrawable.this.f7014c += 1.0f;
            }
        });
        this.f7019z = ofFloat;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.swiperefreshlayout.widget.CircularProgressDrawable$a */
    /* loaded from: classes.dex */
    public static class C0949a {

        /* renamed from: i */
        int[] f7032i;

        /* renamed from: j */
        int f7033j;

        /* renamed from: k */
        float f7034k;

        /* renamed from: l */
        float f7035l;

        /* renamed from: m */
        float f7036m;

        /* renamed from: n */
        boolean f7037n;

        /* renamed from: o */
        Path f7038o;

        /* renamed from: q */
        float f7040q;

        /* renamed from: r */
        int f7041r;

        /* renamed from: s */
        int f7042s;

        /* renamed from: u */
        int f7044u;

        /* renamed from: a */
        final RectF f7024a = new RectF();

        /* renamed from: b */
        final Paint f7025b = new Paint();

        /* renamed from: c */
        final Paint f7026c = new Paint();

        /* renamed from: d */
        final Paint f7027d = new Paint();

        /* renamed from: e */
        float f7028e = 0.0f;

        /* renamed from: f */
        float f7029f = 0.0f;

        /* renamed from: g */
        float f7030g = 0.0f;

        /* renamed from: h */
        float f7031h = 5.0f;

        /* renamed from: p */
        float f7039p = 1.0f;

        /* renamed from: t */
        int f7043t = 255;

        C0949a() {
            this.f7025b.setStrokeCap(Paint.Cap.SQUARE);
            this.f7025b.setAntiAlias(true);
            this.f7025b.setStyle(Paint.Style.STROKE);
            this.f7026c.setStyle(Paint.Style.FILL);
            this.f7026c.setAntiAlias(true);
            this.f7027d.setColor(0);
        }

        /* renamed from: a */
        void m31790a(float f, float f2) {
            this.f7041r = (int) f;
            this.f7042s = (int) f2;
        }

        /* renamed from: a */
        void m31785a(Paint.Cap cap) {
            this.f7025b.setStrokeCap(cap);
        }

        /* renamed from: a */
        Paint.Cap m31792a() {
            return this.f7025b.getStrokeCap();
        }

        /* renamed from: b */
        float m31782b() {
            return this.f7041r;
        }

        /* renamed from: c */
        float m31779c() {
            return this.f7042s;
        }

        /* renamed from: a */
        void m31787a(Canvas canvas, Rect rect) {
            RectF rectF = this.f7024a;
            float f = this.f7040q;
            float f2 = (this.f7031h / 2.0f) + f;
            if (f <= 0.0f) {
                f2 = (Math.min(rect.width(), rect.height()) / 2.0f) - Math.max((this.f7041r * this.f7039p) / 2.0f, this.f7031h / 2.0f);
            }
            rectF.set(rect.centerX() - f2, rect.centerY() - f2, rect.centerX() + f2, rect.centerY() + f2);
            float f3 = this.f7028e;
            float f4 = this.f7030g;
            float f5 = (f3 + f4) * 360.0f;
            float f6 = ((this.f7029f + f4) * 360.0f) - f5;
            this.f7025b.setColor(this.f7044u);
            this.f7025b.setAlpha(this.f7043t);
            float f7 = this.f7031h / 2.0f;
            rectF.inset(f7, f7);
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, this.f7027d);
            float f8 = -f7;
            rectF.inset(f8, f8);
            canvas.drawArc(rectF, f5, f6, false, this.f7025b);
            m31788a(canvas, f5, f6, rectF);
        }

        /* renamed from: a */
        void m31788a(Canvas canvas, float f, float f2, RectF rectF) {
            if (this.f7037n) {
                Path path = this.f7038o;
                if (path == null) {
                    this.f7038o = new Path();
                    this.f7038o.setFillType(Path.FillType.EVEN_ODD);
                } else {
                    path.reset();
                }
                this.f7038o.moveTo(0.0f, 0.0f);
                this.f7038o.lineTo(this.f7041r * this.f7039p, 0.0f);
                Path path2 = this.f7038o;
                float f3 = this.f7039p;
                path2.lineTo((this.f7041r * f3) / 2.0f, this.f7042s * f3);
                this.f7038o.offset(((Math.min(rectF.width(), rectF.height()) / 2.0f) + rectF.centerX()) - ((this.f7041r * this.f7039p) / 2.0f), rectF.centerY() + (this.f7031h / 2.0f));
                this.f7038o.close();
                this.f7026c.setColor(this.f7044u);
                this.f7026c.setAlpha(this.f7043t);
                canvas.save();
                canvas.rotate(f + f2, rectF.centerX(), rectF.centerY());
                canvas.drawPath(this.f7038o, this.f7026c);
                canvas.restore();
            }
        }

        /* renamed from: a */
        void m31783a(@NonNull int[] iArr) {
            this.f7032i = iArr;
            m31777c(0);
        }

        /* renamed from: d */
        int[] m31776d() {
            return this.f7032i;
        }

        /* renamed from: a */
        void m31789a(int i) {
            this.f7044u = i;
        }

        /* renamed from: b */
        void m31780b(int i) {
            this.f7027d.setColor(i);
        }

        /* renamed from: e */
        int m31773e() {
            return this.f7027d.getColor();
        }

        /* renamed from: c */
        void m31777c(int i) {
            this.f7033j = i;
            this.f7044u = this.f7032i[this.f7033j];
        }

        /* renamed from: f */
        int m31771f() {
            return this.f7032i[m31769g()];
        }

        /* renamed from: g */
        int m31769g() {
            return (this.f7033j + 1) % this.f7032i.length;
        }

        /* renamed from: h */
        void m31768h() {
            m31777c(m31769g());
        }

        /* renamed from: a */
        void m31786a(ColorFilter colorFilter) {
            this.f7025b.setColorFilter(colorFilter);
        }

        /* renamed from: d */
        void m31774d(int i) {
            this.f7043t = i;
        }

        /* renamed from: i */
        int m31767i() {
            return this.f7043t;
        }

        /* renamed from: a */
        void m31791a(float f) {
            this.f7031h = f;
            this.f7025b.setStrokeWidth(f);
        }

        /* renamed from: j */
        float m31766j() {
            return this.f7031h;
        }

        /* renamed from: b */
        void m31781b(float f) {
            this.f7028e = f;
        }

        /* renamed from: k */
        float m31765k() {
            return this.f7028e;
        }

        /* renamed from: l */
        float m31764l() {
            return this.f7034k;
        }

        /* renamed from: m */
        float m31763m() {
            return this.f7035l;
        }

        /* renamed from: n */
        int m31762n() {
            return this.f7032i[this.f7033j];
        }

        /* renamed from: c */
        void m31778c(float f) {
            this.f7029f = f;
        }

        /* renamed from: o */
        float m31761o() {
            return this.f7029f;
        }

        /* renamed from: d */
        void m31775d(float f) {
            this.f7030g = f;
        }

        /* renamed from: p */
        float m31760p() {
            return this.f7030g;
        }

        /* renamed from: e */
        void m31772e(float f) {
            this.f7040q = f;
        }

        /* renamed from: q */
        float m31759q() {
            return this.f7040q;
        }

        /* renamed from: a */
        void m31784a(boolean z) {
            if (this.f7037n != z) {
                this.f7037n = z;
            }
        }

        /* renamed from: r */
        boolean m31758r() {
            return this.f7037n;
        }

        /* renamed from: f */
        void m31770f(float f) {
            if (f != this.f7039p) {
                this.f7039p = f;
            }
        }

        /* renamed from: s */
        float m31757s() {
            return this.f7039p;
        }

        /* renamed from: t */
        float m31756t() {
            return this.f7036m;
        }

        /* renamed from: u */
        void m31755u() {
            this.f7034k = this.f7028e;
            this.f7035l = this.f7029f;
            this.f7036m = this.f7030g;
        }

        /* renamed from: v */
        void m31754v() {
            this.f7034k = 0.0f;
            this.f7035l = 0.0f;
            this.f7036m = 0.0f;
            m31781b(0.0f);
            m31778c(0.0f);
            m31775d(0.0f);
        }
    }
}
