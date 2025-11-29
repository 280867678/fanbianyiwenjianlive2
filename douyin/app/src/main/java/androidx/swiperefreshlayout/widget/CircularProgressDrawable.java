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
import androidx.core.i.i;
import androidx.core.view.ViewCompat;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public class CircularProgressDrawable extends Drawable implements Animatable {
    private static final int A0 = 6;
    public static final int B0 = 1;
    private static final float C0 = 7.5f;
    private static final float D0 = 2.5f;
    private static final int E0 = 10;
    private static final int F0 = 5;
    private static final float H0 = 0.75f;
    private static final float I0 = 0.5f;
    private static final int J0 = 1332;
    private static final float K0 = 216.0f;
    private static final float L0 = 0.8f;
    private static final float M0 = 0.01f;
    private static final float N0 = 0.20999998f;
    public static final int w0 = 0;
    private static final float x0 = 11.0f;
    private static final float y0 = 3.0f;
    private static final int z0 = 12;
    private final c o0 = new c();
    private float p0;
    private Resources q0;
    private Animator r0;
    float s0;
    boolean t0;
    private static final Interpolator u0 = new LinearInterpolator();
    private static final Interpolator v0 = new b.g.b.a.b();
    private static final int[] G0 = {ViewCompat.t};

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* loaded from: classes.dex */
    public @interface ProgressDrawableSize {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ c o0;

        a(c cVar) {
            this.o0 = cVar;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            CircularProgressDrawable.this.a(floatValue, this.o0);
            CircularProgressDrawable.this.a(floatValue, this.o0, false);
            CircularProgressDrawable.this.invalidateSelf();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b implements Animator.AnimatorListener {
        final /* synthetic */ c o0;

        b(c cVar) {
            this.o0 = cVar;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            CircularProgressDrawable.this.a(1.0f, this.o0, true);
            this.o0.v();
            this.o0.t();
            CircularProgressDrawable circularProgressDrawable = CircularProgressDrawable.this;
            if (circularProgressDrawable.t0) {
                circularProgressDrawable.t0 = false;
                animator.cancel();
                animator.setDuration(1332L);
                animator.start();
                this.o0.a(false);
                return;
            }
            circularProgressDrawable.s0 += 1.0f;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            CircularProgressDrawable.this.s0 = 0.0f;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class c {
        int[] i;
        int j;
        float k;
        float l;
        float m;
        boolean n;
        Path o;
        float q;
        int r;
        int s;
        int u;

        /* renamed from: a  reason: collision with root package name */
        final RectF f1951a = new RectF();

        /* renamed from: b  reason: collision with root package name */
        final Paint f1952b = new Paint();

        /* renamed from: c  reason: collision with root package name */
        final Paint f1953c = new Paint();

        /* renamed from: d  reason: collision with root package name */
        final Paint f1954d = new Paint();
        float e = 0.0f;
        float f = 0.0f;
        float g = 0.0f;
        float h = 5.0f;
        float p = 1.0f;
        int t = 255;

        c() {
            this.f1952b.setStrokeCap(Paint.Cap.SQUARE);
            this.f1952b.setAntiAlias(true);
            this.f1952b.setStyle(Paint.Style.STROKE);
            this.f1953c.setStyle(Paint.Style.FILL);
            this.f1953c.setAntiAlias(true);
            this.f1954d.setColor(0);
        }

        void a(float f, float f2) {
            this.r = (int) f;
            this.s = (int) f2;
        }

        float b() {
            return this.s;
        }

        void c(int i) {
            this.u = i;
        }

        float d() {
            return this.r;
        }

        int e() {
            return this.f1954d.getColor();
        }

        void f(float f) {
            this.h = f;
            this.f1952b.setStrokeWidth(f);
        }

        int[] g() {
            return this.i;
        }

        float h() {
            return this.f;
        }

        int i() {
            return this.i[j()];
        }

        int j() {
            return (this.j + 1) % this.i.length;
        }

        float k() {
            return this.g;
        }

        boolean l() {
            return this.n;
        }

        float m() {
            return this.e;
        }

        int n() {
            return this.i[this.j];
        }

        float o() {
            return this.l;
        }

        float p() {
            return this.m;
        }

        float q() {
            return this.k;
        }

        Paint.Cap r() {
            return this.f1952b.getStrokeCap();
        }

        float s() {
            return this.h;
        }

        void t() {
            d(j());
        }

        void u() {
            this.k = 0.0f;
            this.l = 0.0f;
            this.m = 0.0f;
            e(0.0f);
            c(0.0f);
            d(0.0f);
        }

        void v() {
            this.k = this.e;
            this.l = this.f;
            this.m = this.g;
        }

        void b(int i) {
            this.f1954d.setColor(i);
        }

        void c(float f) {
            this.f = f;
        }

        void d(int i) {
            this.j = i;
            this.u = this.i[this.j];
        }

        void e(float f) {
            this.e = f;
        }

        void a(Paint.Cap cap) {
            this.f1952b.setStrokeCap(cap);
        }

        void b(float f) {
            this.q = f;
        }

        float c() {
            return this.p;
        }

        float f() {
            return this.q;
        }

        void a(Canvas canvas, Rect rect) {
            RectF rectF = this.f1951a;
            float f = this.q;
            float f2 = (this.h / 2.0f) + f;
            if (f <= 0.0f) {
                f2 = (Math.min(rect.width(), rect.height()) / 2.0f) - Math.max((this.r * this.p) / 2.0f, this.h / 2.0f);
            }
            rectF.set(rect.centerX() - f2, rect.centerY() - f2, rect.centerX() + f2, rect.centerY() + f2);
            float f3 = this.e;
            float f4 = this.g;
            float f5 = (f3 + f4) * 360.0f;
            float f6 = ((this.f + f4) * 360.0f) - f5;
            this.f1952b.setColor(this.u);
            this.f1952b.setAlpha(this.t);
            float f7 = this.h / 2.0f;
            rectF.inset(f7, f7);
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, this.f1954d);
            float f8 = -f7;
            rectF.inset(f8, f8);
            canvas.drawArc(rectF, f5, f6, false, this.f1952b);
            a(canvas, f5, f6, rectF);
        }

        void d(float f) {
            this.g = f;
        }

        void a(Canvas canvas, float f, float f2, RectF rectF) {
            if (this.n) {
                Path path = this.o;
                if (path == null) {
                    this.o = new Path();
                    this.o.setFillType(Path.FillType.EVEN_ODD);
                } else {
                    path.reset();
                }
                this.o.moveTo(0.0f, 0.0f);
                this.o.lineTo(this.r * this.p, 0.0f);
                Path path2 = this.o;
                float f3 = this.p;
                path2.lineTo((this.r * f3) / 2.0f, this.s * f3);
                this.o.offset(((Math.min(rectF.width(), rectF.height()) / 2.0f) + rectF.centerX()) - ((this.r * this.p) / 2.0f), rectF.centerY() + (this.h / 2.0f));
                this.o.close();
                this.f1953c.setColor(this.u);
                this.f1953c.setAlpha(this.t);
                canvas.save();
                canvas.rotate(f + f2, rectF.centerX(), rectF.centerY());
                canvas.drawPath(this.o, this.f1953c);
                canvas.restore();
            }
        }

        void a(@NonNull int[] iArr) {
            this.i = iArr;
            d(0);
        }

        void a(ColorFilter colorFilter) {
            this.f1952b.setColorFilter(colorFilter);
        }

        void a(int i) {
            this.t = i;
        }

        int a() {
            return this.t;
        }

        void a(boolean z) {
            if (this.n != z) {
                this.n = z;
            }
        }

        void a(float f) {
            if (f != this.p) {
                this.p = f;
            }
        }
    }

    public CircularProgressDrawable(@NonNull Context context) {
        this.q0 = ((Context) i.a(context)).getResources();
        this.o0.a(G0);
        d(D0);
        o();
    }

    private int a(float f, int i, int i2) {
        int i3 = (i >> 24) & 255;
        int i4 = (i >> 16) & 255;
        int i5 = (i >> 8) & 255;
        int i6 = i & 255;
        return ((i3 + ((int) ((((i2 >> 24) & 255) - i3) * f))) << 24) | ((i4 + ((int) ((((i2 >> 16) & 255) - i4) * f))) << 16) | ((i5 + ((int) ((((i2 >> 8) & 255) - i5) * f))) << 8) | (i6 + ((int) (f * ((i2 & 255) - i6))));
    }

    private void a(float f, float f2, float f3, float f4) {
        c cVar = this.o0;
        float f5 = this.q0.getDisplayMetrics().density;
        cVar.f(f2 * f5);
        cVar.b(f * f5);
        cVar.d(0);
        cVar.a(f3 * f5, f4 * f5);
    }

    private float n() {
        return this.p0;
    }

    private void o() {
        c cVar = this.o0;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new a(cVar));
        ofFloat.setRepeatCount(-1);
        ofFloat.setRepeatMode(1);
        ofFloat.setInterpolator(u0);
        ofFloat.addListener(new b(cVar));
        this.r0 = ofFloat;
    }

    public void b(int i) {
        if (i == 0) {
            a(x0, 3.0f, 12.0f, 6.0f);
        } else {
            a(C0, D0, 10.0f, 5.0f);
        }
        invalidateSelf();
    }

    public float c() {
        return this.o0.b();
    }

    public void d(float f) {
        this.o0.f(f);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        canvas.save();
        canvas.rotate(this.p0, bounds.exactCenterX(), bounds.exactCenterY());
        this.o0.a(canvas, bounds);
        canvas.restore();
    }

    public float e() {
        return this.o0.d();
    }

    public int f() {
        return this.o0.e();
    }

    public float g() {
        return this.o0.f();
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.o0.a();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @NonNull
    public int[] h() {
        return this.o0.g();
    }

    public float i() {
        return this.o0.h();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.r0.isRunning();
    }

    public float j() {
        return this.o0.k();
    }

    public float k() {
        return this.o0.m();
    }

    @NonNull
    public Paint.Cap l() {
        return this.o0.r();
    }

    public float m() {
        return this.o0.s();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.o0.a(i);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.o0.a(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        this.r0.cancel();
        this.o0.v();
        if (this.o0.h() != this.o0.m()) {
            this.t0 = true;
            this.r0.setDuration(666L);
            this.r0.start();
            return;
        }
        this.o0.d(0);
        this.o0.u();
        this.r0.setDuration(1332L);
        this.r0.start();
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.r0.cancel();
        e(0.0f);
        this.o0.a(false);
        this.o0.d(0);
        this.o0.u();
        invalidateSelf();
    }

    private void e(float f) {
        this.p0 = f;
    }

    public void c(float f) {
        this.o0.d(f);
        invalidateSelf();
    }

    public float d() {
        return this.o0.c();
    }

    public void b(float f) {
        this.o0.b(f);
        invalidateSelf();
    }

    public boolean b() {
        return this.o0.l();
    }

    public void b(float f, float f2) {
        this.o0.e(f);
        this.o0.c(f2);
        invalidateSelf();
    }

    public void a(@NonNull Paint.Cap cap) {
        this.o0.a(cap);
        invalidateSelf();
    }

    private void b(float f, c cVar) {
        a(f, cVar);
        cVar.e(cVar.q() + (((cVar.o() - M0) - cVar.q()) * f));
        cVar.c(cVar.o());
        cVar.d(cVar.p() + ((((float) (Math.floor(cVar.p() / L0) + 1.0d)) - cVar.p()) * f));
    }

    public void a(float f, float f2) {
        this.o0.a(f, f2);
        invalidateSelf();
    }

    public void a(boolean z) {
        this.o0.a(z);
        invalidateSelf();
    }

    public void a(float f) {
        this.o0.a(f);
        invalidateSelf();
    }

    public void a(int i) {
        this.o0.b(i);
        invalidateSelf();
    }

    public void a(@NonNull int... iArr) {
        this.o0.a(iArr);
        this.o0.d(0);
        invalidateSelf();
    }

    void a(float f, c cVar) {
        if (f > 0.75f) {
            cVar.c(a((f - 0.75f) / 0.25f, cVar.n(), cVar.i()));
        } else {
            cVar.c(cVar.n());
        }
    }

    void a(float f, c cVar, boolean z) {
        float f2;
        float f3;
        if (this.t0) {
            b(f, cVar);
        } else if (f != 1.0f || z) {
            float p = cVar.p();
            if (f < 0.5f) {
                float q = cVar.q();
                f2 = (v0.getInterpolation(f / 0.5f) * 0.79f) + M0 + q;
                f3 = q;
            } else {
                f2 = cVar.q() + 0.79f;
                f3 = f2 - (((1.0f - v0.getInterpolation((f - 0.5f) / 0.5f)) * 0.79f) + M0);
            }
            float f4 = (f + this.s0) * K0;
            cVar.e(f3);
            cVar.c(f2);
            cVar.d(p + (N0 * f));
            e(f4);
        }
    }
}
