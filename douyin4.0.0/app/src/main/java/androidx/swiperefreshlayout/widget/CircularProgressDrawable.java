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
import androidx.core.p032h.Preconditions;
import androidx.core.view.ViewCompat;
import androidx.p040e.p041a.p042a.FastOutSlowInInterpolator;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public class CircularProgressDrawable extends Drawable implements Animatable {

    /* renamed from: a */
    public static final int f8380a = 0;

    /* renamed from: b */
    public static final int f8381b = 1;

    /* renamed from: g */
    private static final float f8384g = 11.0f;

    /* renamed from: h */
    private static final float f8385h = 3.0f;

    /* renamed from: i */
    private static final int f8386i = 12;

    /* renamed from: j */
    private static final int f8387j = 6;

    /* renamed from: k */
    private static final float f8388k = 7.5f;

    /* renamed from: l */
    private static final float f8389l = 2.5f;

    /* renamed from: m */
    private static final int f8390m = 10;

    /* renamed from: n */
    private static final int f8391n = 5;

    /* renamed from: p */
    private static final float f8393p = 0.75f;

    /* renamed from: q */
    private static final float f8394q = 0.5f;

    /* renamed from: r */
    private static final int f8395r = 1332;

    /* renamed from: s */
    private static final float f8396s = 216.0f;

    /* renamed from: v */
    private static final float f8397v = 0.8f;

    /* renamed from: w */
    private static final float f8398w = 0.01f;

    /* renamed from: x */
    private static final float f8399x = 0.20999998f;

    /* renamed from: c */
    float f8400c;

    /* renamed from: d */
    boolean f8401d;

    /* renamed from: t */
    private final C1110a f8402t = new C1110a();

    /* renamed from: u */
    private float f8403u;

    /* renamed from: y */
    private Resources f8404y;

    /* renamed from: z */
    private Animator f8405z;

    /* renamed from: e */
    private static final Interpolator f8382e = new LinearInterpolator();

    /* renamed from: f */
    private static final Interpolator f8383f = new FastOutSlowInInterpolator();

    /* renamed from: o */
    private static final int[] f8392o = {ViewCompat.f5179s};

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* loaded from: classes.dex */
    public @interface ProgressDrawableSize {
    }

    /* renamed from: a */
    private int m35805a(float f, int i, int i2) {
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
        this.f8404y = ((Context) Preconditions.m39339a(context)).getResources();
        this.f8402t.m35769a(f8392o);
        m35808a(f8389l);
        m35779n();
    }

    /* renamed from: a */
    private void m35806a(float f, float f2, float f3, float f4) {
        C1110a aVar = this.f8402t;
        float f5 = this.f8404y.getDisplayMetrics().density;
        aVar.m35777a(f2 * f5);
        aVar.m35758e(f * f5);
        aVar.m35763c(0);
        aVar.m35776a(f3 * f5, f4 * f5);
    }

    /* renamed from: a */
    public void m35802a(int i) {
        if (i == 0) {
            m35806a(f8384g, 3.0f, 12.0f, 6.0f);
        } else {
            m35806a(f8388k, f8389l, 10.0f, 5.0f);
        }
        invalidateSelf();
    }

    /* renamed from: a */
    public float m35809a() {
        return this.f8402t.m35752j();
    }

    /* renamed from: a */
    public void m35808a(float f) {
        this.f8402t.m35777a(f);
        invalidateSelf();
    }

    /* renamed from: b */
    public float m35798b() {
        return this.f8402t.m35745q();
    }

    /* renamed from: b */
    public void m35797b(float f) {
        this.f8402t.m35758e(f);
        invalidateSelf();
    }

    /* renamed from: a */
    public void m35801a(@NonNull Paint.Cap cap) {
        this.f8402t.m35771a(cap);
        invalidateSelf();
    }

    @NonNull
    /* renamed from: c */
    public Paint.Cap m35793c() {
        return this.f8402t.m35778a();
    }

    /* renamed from: d */
    public float m35791d() {
        return this.f8402t.m35768b();
    }

    /* renamed from: e */
    public float m35789e() {
        return this.f8402t.m35765c();
    }

    /* renamed from: a */
    public void m35807a(float f, float f2) {
        this.f8402t.m35776a(f, f2);
        invalidateSelf();
    }

    /* renamed from: f */
    public boolean m35787f() {
        return this.f8402t.m35744r();
    }

    /* renamed from: a */
    public void m35800a(boolean z) {
        this.f8402t.m35770a(z);
        invalidateSelf();
    }

    /* renamed from: g */
    public float m35786g() {
        return this.f8402t.m35743s();
    }

    /* renamed from: c */
    public void m35792c(float f) {
        this.f8402t.m35756f(f);
        invalidateSelf();
    }

    /* renamed from: h */
    public float m35785h() {
        return this.f8402t.m35751k();
    }

    /* renamed from: i */
    public float m35784i() {
        return this.f8402t.m35747o();
    }

    /* renamed from: b */
    public void m35796b(float f, float f2) {
        this.f8402t.m35767b(f);
        this.f8402t.m35764c(f2);
        invalidateSelf();
    }

    /* renamed from: j */
    public float m35783j() {
        return this.f8402t.m35746p();
    }

    /* renamed from: d */
    public void m35790d(float f) {
        this.f8402t.m35761d(f);
        invalidateSelf();
    }

    /* renamed from: k */
    public int m35782k() {
        return this.f8402t.m35759e();
    }

    /* renamed from: b */
    public void m35794b(int i) {
        this.f8402t.m35766b(i);
        invalidateSelf();
    }

    @NonNull
    /* renamed from: l */
    public int[] m35781l() {
        return this.f8402t.m35762d();
    }

    /* renamed from: a */
    public void m35799a(@NonNull int... iArr) {
        this.f8402t.m35769a(iArr);
        this.f8402t.m35763c(0);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        canvas.save();
        canvas.rotate(this.f8403u, bounds.exactCenterX(), bounds.exactCenterY());
        this.f8402t.m35773a(canvas, bounds);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f8402t.m35760d(i);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f8402t.m35753i();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f8402t.m35772a(colorFilter);
        invalidateSelf();
    }

    /* renamed from: e */
    private void m35788e(float f) {
        this.f8403u = f;
    }

    /* renamed from: m */
    private float m35780m() {
        return this.f8403u;
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f8405z.isRunning();
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        this.f8405z.cancel();
        this.f8402t.m35741u();
        if (this.f8402t.m35747o() != this.f8402t.m35751k()) {
            this.f8401d = true;
            this.f8405z.setDuration(666L);
            this.f8405z.start();
            return;
        }
        this.f8402t.m35763c(0);
        this.f8402t.m35740v();
        this.f8405z.setDuration(1332L);
        this.f8405z.start();
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.f8405z.cancel();
        m35788e(0.0f);
        this.f8402t.m35770a(false);
        this.f8402t.m35763c(0);
        this.f8402t.m35740v();
        invalidateSelf();
    }

    /* renamed from: a */
    void m35804a(float f, C1110a aVar) {
        if (f > 0.75f) {
            aVar.m35775a(m35805a((f - 0.75f) / 0.25f, aVar.m35748n(), aVar.m35757f()));
        } else {
            aVar.m35775a(aVar.m35748n());
        }
    }

    /* renamed from: b */
    private void m35795b(float f, C1110a aVar) {
        m35804a(f, aVar);
        aVar.m35767b(aVar.m35750l() + (((aVar.m35749m() - f8398w) - aVar.m35750l()) * f));
        aVar.m35764c(aVar.m35749m());
        aVar.m35761d(aVar.m35742t() + ((((float) (Math.floor(aVar.m35742t() / f8397v) + 1.0d)) - aVar.m35742t()) * f));
    }

    /* renamed from: a */
    void m35803a(float f, C1110a aVar, boolean z) {
        float f2;
        float f3;
        if (this.f8401d) {
            m35795b(f, aVar);
        } else if (f != 1.0f || z) {
            float t = aVar.m35742t();
            if (f < 0.5f) {
                float l = aVar.m35750l();
                f2 = (f8383f.getInterpolation(f / 0.5f) * 0.79f) + f8398w + l;
                f3 = l;
            } else {
                f2 = aVar.m35750l() + 0.79f;
                f3 = f2 - (((1.0f - f8383f.getInterpolation((f - 0.5f) / 0.5f)) * 0.79f) + f8398w);
            }
            float f4 = (f + this.f8400c) * f8396s;
            aVar.m35767b(f3);
            aVar.m35764c(f2);
            aVar.m35761d(t + (f8399x * f));
            m35788e(f4);
        }
    }

    /* renamed from: n */
    private void m35779n() {
        final C1110a aVar = this.f8402t;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: androidx.swiperefreshlayout.widget.CircularProgressDrawable.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                CircularProgressDrawable.this.m35804a(floatValue, aVar);
                CircularProgressDrawable.this.m35803a(floatValue, aVar, false);
                CircularProgressDrawable.this.invalidateSelf();
            }
        });
        ofFloat.setRepeatCount(-1);
        ofFloat.setRepeatMode(1);
        ofFloat.setInterpolator(f8382e);
        ofFloat.addListener(new Animator.AnimatorListener() { // from class: androidx.swiperefreshlayout.widget.CircularProgressDrawable.2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                CircularProgressDrawable.this.f8400c = 0.0f;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
                CircularProgressDrawable.this.m35803a(1.0f, aVar, true);
                aVar.m35741u();
                aVar.m35754h();
                if (CircularProgressDrawable.this.f8401d) {
                    CircularProgressDrawable.this.f8401d = false;
                    animator.cancel();
                    animator.setDuration(1332L);
                    animator.start();
                    aVar.m35770a(false);
                    return;
                }
                CircularProgressDrawable.this.f8400c += 1.0f;
            }
        });
        this.f8405z = ofFloat;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.swiperefreshlayout.widget.CircularProgressDrawable$a */
    /* loaded from: classes.dex */
    public static class C1110a {

        /* renamed from: i */
        int[] f8418i;

        /* renamed from: j */
        int f8419j;

        /* renamed from: k */
        float f8420k;

        /* renamed from: l */
        float f8421l;

        /* renamed from: m */
        float f8422m;

        /* renamed from: n */
        boolean f8423n;

        /* renamed from: o */
        Path f8424o;

        /* renamed from: q */
        float f8426q;

        /* renamed from: r */
        int f8427r;

        /* renamed from: s */
        int f8428s;

        /* renamed from: u */
        int f8430u;

        /* renamed from: a */
        final RectF f8410a = new RectF();

        /* renamed from: b */
        final Paint f8411b = new Paint();

        /* renamed from: c */
        final Paint f8412c = new Paint();

        /* renamed from: d */
        final Paint f8413d = new Paint();

        /* renamed from: e */
        float f8414e = 0.0f;

        /* renamed from: f */
        float f8415f = 0.0f;

        /* renamed from: g */
        float f8416g = 0.0f;

        /* renamed from: h */
        float f8417h = 5.0f;

        /* renamed from: p */
        float f8425p = 1.0f;

        /* renamed from: t */
        int f8429t = 255;

        C1110a() {
            this.f8411b.setStrokeCap(Paint.Cap.SQUARE);
            this.f8411b.setAntiAlias(true);
            this.f8411b.setStyle(Paint.Style.STROKE);
            this.f8412c.setStyle(Paint.Style.FILL);
            this.f8412c.setAntiAlias(true);
            this.f8413d.setColor(0);
        }

        /* renamed from: a */
        void m35776a(float f, float f2) {
            this.f8427r = (int) f;
            this.f8428s = (int) f2;
        }

        /* renamed from: a */
        void m35771a(Paint.Cap cap) {
            this.f8411b.setStrokeCap(cap);
        }

        /* renamed from: a */
        Paint.Cap m35778a() {
            return this.f8411b.getStrokeCap();
        }

        /* renamed from: b */
        float m35768b() {
            return this.f8427r;
        }

        /* renamed from: c */
        float m35765c() {
            return this.f8428s;
        }

        /* renamed from: a */
        void m35773a(Canvas canvas, Rect rect) {
            RectF rectF = this.f8410a;
            float f = this.f8426q;
            float f2 = (this.f8417h / 2.0f) + f;
            if (f <= 0.0f) {
                f2 = (Math.min(rect.width(), rect.height()) / 2.0f) - Math.max((this.f8427r * this.f8425p) / 2.0f, this.f8417h / 2.0f);
            }
            rectF.set(rect.centerX() - f2, rect.centerY() - f2, rect.centerX() + f2, rect.centerY() + f2);
            float f3 = this.f8414e;
            float f4 = this.f8416g;
            float f5 = (f3 + f4) * 360.0f;
            float f6 = ((this.f8415f + f4) * 360.0f) - f5;
            this.f8411b.setColor(this.f8430u);
            this.f8411b.setAlpha(this.f8429t);
            float f7 = this.f8417h / 2.0f;
            rectF.inset(f7, f7);
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, this.f8413d);
            float f8 = -f7;
            rectF.inset(f8, f8);
            canvas.drawArc(rectF, f5, f6, false, this.f8411b);
            m35774a(canvas, f5, f6, rectF);
        }

        /* renamed from: a */
        void m35774a(Canvas canvas, float f, float f2, RectF rectF) {
            if (this.f8423n) {
                Path path = this.f8424o;
                if (path == null) {
                    this.f8424o = new Path();
                    this.f8424o.setFillType(Path.FillType.EVEN_ODD);
                } else {
                    path.reset();
                }
                this.f8424o.moveTo(0.0f, 0.0f);
                this.f8424o.lineTo(this.f8427r * this.f8425p, 0.0f);
                Path path2 = this.f8424o;
                float f3 = this.f8425p;
                path2.lineTo((this.f8427r * f3) / 2.0f, this.f8428s * f3);
                this.f8424o.offset(((Math.min(rectF.width(), rectF.height()) / 2.0f) + rectF.centerX()) - ((this.f8427r * this.f8425p) / 2.0f), rectF.centerY() + (this.f8417h / 2.0f));
                this.f8424o.close();
                this.f8412c.setColor(this.f8430u);
                this.f8412c.setAlpha(this.f8429t);
                canvas.save();
                canvas.rotate(f + f2, rectF.centerX(), rectF.centerY());
                canvas.drawPath(this.f8424o, this.f8412c);
                canvas.restore();
            }
        }

        /* renamed from: a */
        void m35769a(@NonNull int[] iArr) {
            this.f8418i = iArr;
            m35763c(0);
        }

        /* renamed from: d */
        int[] m35762d() {
            return this.f8418i;
        }

        /* renamed from: a */
        void m35775a(int i) {
            this.f8430u = i;
        }

        /* renamed from: b */
        void m35766b(int i) {
            this.f8413d.setColor(i);
        }

        /* renamed from: e */
        int m35759e() {
            return this.f8413d.getColor();
        }

        /* renamed from: c */
        void m35763c(int i) {
            this.f8419j = i;
            this.f8430u = this.f8418i[this.f8419j];
        }

        /* renamed from: f */
        int m35757f() {
            return this.f8418i[m35755g()];
        }

        /* renamed from: g */
        int m35755g() {
            return (this.f8419j + 1) % this.f8418i.length;
        }

        /* renamed from: h */
        void m35754h() {
            m35763c(m35755g());
        }

        /* renamed from: a */
        void m35772a(ColorFilter colorFilter) {
            this.f8411b.setColorFilter(colorFilter);
        }

        /* renamed from: d */
        void m35760d(int i) {
            this.f8429t = i;
        }

        /* renamed from: i */
        int m35753i() {
            return this.f8429t;
        }

        /* renamed from: a */
        void m35777a(float f) {
            this.f8417h = f;
            this.f8411b.setStrokeWidth(f);
        }

        /* renamed from: j */
        float m35752j() {
            return this.f8417h;
        }

        /* renamed from: b */
        void m35767b(float f) {
            this.f8414e = f;
        }

        /* renamed from: k */
        float m35751k() {
            return this.f8414e;
        }

        /* renamed from: l */
        float m35750l() {
            return this.f8420k;
        }

        /* renamed from: m */
        float m35749m() {
            return this.f8421l;
        }

        /* renamed from: n */
        int m35748n() {
            return this.f8418i[this.f8419j];
        }

        /* renamed from: c */
        void m35764c(float f) {
            this.f8415f = f;
        }

        /* renamed from: o */
        float m35747o() {
            return this.f8415f;
        }

        /* renamed from: d */
        void m35761d(float f) {
            this.f8416g = f;
        }

        /* renamed from: p */
        float m35746p() {
            return this.f8416g;
        }

        /* renamed from: e */
        void m35758e(float f) {
            this.f8426q = f;
        }

        /* renamed from: q */
        float m35745q() {
            return this.f8426q;
        }

        /* renamed from: a */
        void m35770a(boolean z) {
            if (this.f8423n != z) {
                this.f8423n = z;
            }
        }

        /* renamed from: r */
        boolean m35744r() {
            return this.f8423n;
        }

        /* renamed from: f */
        void m35756f(float f) {
            if (f != this.f8425p) {
                this.f8425p = f;
            }
        }

        /* renamed from: s */
        float m35743s() {
            return this.f8425p;
        }

        /* renamed from: t */
        float m35742t() {
            return this.f8422m;
        }

        /* renamed from: u */
        void m35741u() {
            this.f8420k = this.f8414e;
            this.f8421l = this.f8415f;
            this.f8422m = this.f8416g;
        }

        /* renamed from: v */
        void m35740v() {
            this.f8420k = 0.0f;
            this.f8421l = 0.0f;
            this.f8422m = 0.0f;
            m35767b(0.0f);
            m35764c(0.0f);
            m35761d(0.0f);
        }
    }
}
