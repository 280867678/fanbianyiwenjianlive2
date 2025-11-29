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
import androidx.core.util.Preconditions;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import com.tencent.smtt.sdk.WebView;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public class CircularProgressDrawable extends Drawable implements Animatable {

    /* renamed from: a */
    public static final Interpolator f5841a = new LinearInterpolator();

    /* renamed from: b */
    public static final Interpolator f5842b = new FastOutSlowInInterpolator();

    /* renamed from: c */
    public static final int[] f5843c = {WebView.NIGHT_MODE_COLOR};

    /* renamed from: d */
    public final Ring f5844d = new Ring();

    /* renamed from: e */
    public float f5845e;

    /* renamed from: f */
    public Resources f5846f;

    /* renamed from: g */
    public Animator f5847g;

    /* renamed from: h */
    public float f5848h;

    /* renamed from: i */
    public boolean f5849i;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface ProgressDrawableSize {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class Ring {

        /* renamed from: i */
        public int[] f5860i;

        /* renamed from: j */
        public int f5861j;

        /* renamed from: k */
        public float f5862k;

        /* renamed from: l */
        public float f5863l;

        /* renamed from: m */
        public float f5864m;

        /* renamed from: n */
        public boolean f5865n;

        /* renamed from: o */
        public Path f5866o;

        /* renamed from: q */
        public float f5868q;

        /* renamed from: r */
        public int f5869r;

        /* renamed from: s */
        public int f5870s;

        /* renamed from: u */
        public int f5872u;

        /* renamed from: a */
        public final RectF f5852a = new RectF();

        /* renamed from: b */
        public final Paint f5853b = new Paint();

        /* renamed from: c */
        public final Paint f5854c = new Paint();

        /* renamed from: d */
        public final Paint f5855d = new Paint();

        /* renamed from: e */
        public float f5856e = 0.0f;

        /* renamed from: f */
        public float f5857f = 0.0f;

        /* renamed from: g */
        public float f5858g = 0.0f;

        /* renamed from: h */
        public float f5859h = 5.0f;

        /* renamed from: p */
        public float f5867p = 1.0f;

        /* renamed from: t */
        public int f5871t = 255;

        public Ring() {
            this.f5853b.setStrokeCap(Paint.Cap.SQUARE);
            this.f5853b.setAntiAlias(true);
            this.f5853b.setStyle(Paint.Style.STROKE);
            this.f5854c.setStyle(Paint.Style.FILL);
            this.f5854c.setAntiAlias(true);
            this.f5855d.setColor(0);
        }

        /* renamed from: a */
        public void m36704a(float f, float f2) {
            this.f5869r = (int) f;
            this.f5870s = (int) f2;
        }

        /* renamed from: b */
        public void m36695b(int i) {
            this.f5872u = i;
        }

        /* renamed from: c */
        public void m36692c(int i) {
            this.f5861j = i;
            this.f5872u = this.f5860i[this.f5861j];
        }

        /* renamed from: d */
        public int m36691d() {
            return (this.f5861j + 1) % this.f5860i.length;
        }

        /* renamed from: e */
        public void m36688e(float f) {
            this.f5856e = f;
        }

        /* renamed from: f */
        public void m36686f(float f) {
            this.f5859h = f;
            this.f5853b.setStrokeWidth(f);
        }

        /* renamed from: g */
        public float m36685g() {
            return this.f5863l;
        }

        /* renamed from: h */
        public float m36684h() {
            return this.f5864m;
        }

        /* renamed from: i */
        public float m36683i() {
            return this.f5862k;
        }

        /* renamed from: j */
        public void m36682j() {
            m36692c(m36691d());
        }

        /* renamed from: k */
        public void m36681k() {
            this.f5862k = 0.0f;
            this.f5863l = 0.0f;
            this.f5864m = 0.0f;
            m36688e(0.0f);
            m36693c(0.0f);
            m36690d(0.0f);
        }

        /* renamed from: l */
        public void m36680l() {
            this.f5862k = this.f5856e;
            this.f5863l = this.f5857f;
            this.f5864m = this.f5858g;
        }

        /* renamed from: b */
        public float m36697b() {
            return this.f5857f;
        }

        /* renamed from: d */
        public void m36690d(float f) {
            this.f5858g = f;
        }

        /* renamed from: e */
        public float m36689e() {
            return this.f5856e;
        }

        /* renamed from: a */
        public void m36701a(Canvas canvas, Rect rect) {
            RectF rectF = this.f5852a;
            float f = this.f5868q;
            float f2 = (this.f5859h / 2.0f) + f;
            if (f <= 0.0f) {
                f2 = (Math.min(rect.width(), rect.height()) / 2.0f) - Math.max((this.f5869r * this.f5867p) / 2.0f, this.f5859h / 2.0f);
            }
            rectF.set(rect.centerX() - f2, rect.centerY() - f2, rect.centerX() + f2, rect.centerY() + f2);
            float f3 = this.f5856e;
            float f4 = this.f5858g;
            float f5 = (f3 + f4) * 360.0f;
            float f6 = ((this.f5857f + f4) * 360.0f) - f5;
            this.f5853b.setColor(this.f5872u);
            this.f5853b.setAlpha(this.f5871t);
            float f7 = this.f5859h / 2.0f;
            rectF.inset(f7, f7);
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, this.f5855d);
            float f8 = -f7;
            rectF.inset(f8, f8);
            canvas.drawArc(rectF, f5, f6, false, this.f5853b);
            m36702a(canvas, f5, f6, rectF);
        }

        /* renamed from: b */
        public void m36696b(float f) {
            this.f5868q = f;
        }

        /* renamed from: c */
        public int m36694c() {
            return this.f5860i[m36691d()];
        }

        /* renamed from: f */
        public int m36687f() {
            return this.f5860i[this.f5861j];
        }

        /* renamed from: c */
        public void m36693c(float f) {
            this.f5857f = f;
        }

        /* renamed from: a */
        public void m36702a(Canvas canvas, float f, float f2, RectF rectF) {
            if (this.f5865n) {
                Path path = this.f5866o;
                if (path == null) {
                    this.f5866o = new Path();
                    this.f5866o.setFillType(Path.FillType.EVEN_ODD);
                } else {
                    path.reset();
                }
                this.f5866o.moveTo(0.0f, 0.0f);
                this.f5866o.lineTo(this.f5869r * this.f5867p, 0.0f);
                Path path2 = this.f5866o;
                float f3 = this.f5867p;
                path2.lineTo((this.f5869r * f3) / 2.0f, this.f5870s * f3);
                this.f5866o.offset(((Math.min(rectF.width(), rectF.height()) / 2.0f) + rectF.centerX()) - ((this.f5869r * this.f5867p) / 2.0f), rectF.centerY() + (this.f5859h / 2.0f));
                this.f5866o.close();
                this.f5854c.setColor(this.f5872u);
                this.f5854c.setAlpha(this.f5871t);
                canvas.save();
                canvas.rotate(f + f2, rectF.centerX(), rectF.centerY());
                canvas.drawPath(this.f5866o, this.f5854c);
                canvas.restore();
            }
        }

        /* renamed from: a */
        public void m36698a(@NonNull int[] iArr) {
            this.f5860i = iArr;
            m36692c(0);
        }

        /* renamed from: a */
        public void m36700a(ColorFilter colorFilter) {
            this.f5853b.setColorFilter(colorFilter);
        }

        /* renamed from: a */
        public void m36703a(int i) {
            this.f5871t = i;
        }

        /* renamed from: a */
        public int m36706a() {
            return this.f5871t;
        }

        /* renamed from: a */
        public void m36699a(boolean z) {
            if (this.f5865n != z) {
                this.f5865n = z;
            }
        }

        /* renamed from: a */
        public void m36705a(float f) {
            if (f != this.f5867p) {
                this.f5867p = f;
            }
        }
    }

    public CircularProgressDrawable(@NonNull Context context) {
        Preconditions.m39784a(context);
        this.f5846f = context.getResources();
        this.f5844d.m36698a(f5843c);
        m36707d(2.5f);
        m36720a();
    }

    /* renamed from: a */
    public final int m36716a(float f, int i, int i2) {
        int i3 = (i >> 24) & 255;
        int i4 = (i >> 16) & 255;
        int i5 = (i >> 8) & 255;
        int i6 = i & 255;
        return ((i3 + ((int) ((((i2 >> 24) & 255) - i3) * f))) << 24) | ((i4 + ((int) ((((i2 >> 16) & 255) - i4) * f))) << 16) | ((i5 + ((int) ((((i2 >> 8) & 255) - i5) * f))) << 8) | (i6 + ((int) (f * ((i2 & 255) - i6))));
    }

    /* renamed from: a */
    public final void m36717a(float f, float f2, float f3, float f4) {
        Ring ring = this.f5844d;
        float f5 = this.f5846f.getDisplayMetrics().density;
        ring.m36686f(f2 * f5);
        ring.m36696b(f * f5);
        ring.m36692c(0);
        ring.m36704a(f3 * f5, f4 * f5);
    }

    /* renamed from: b */
    public void m36710b(float f) {
        this.f5844d.m36690d(f);
        invalidateSelf();
    }

    /* renamed from: c */
    public final void m36708c(float f) {
        this.f5845e = f;
    }

    /* renamed from: d */
    public void m36707d(float f) {
        this.f5844d.m36686f(f);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        canvas.save();
        canvas.rotate(this.f5845e, bounds.exactCenterX(), bounds.exactCenterY());
        this.f5844d.m36701a(canvas, bounds);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f5844d.m36706a();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f5847g.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f5844d.m36703a(i);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f5844d.m36700a(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        this.f5847g.cancel();
        this.f5844d.m36680l();
        if (this.f5844d.m36697b() != this.f5844d.m36689e()) {
            this.f5849i = true;
            this.f5847g.setDuration(666L);
            this.f5847g.start();
            return;
        }
        this.f5844d.m36692c(0);
        this.f5844d.m36681k();
        this.f5847g.setDuration(1332L);
        this.f5847g.start();
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.f5847g.cancel();
        m36708c(0.0f);
        this.f5844d.m36699a(false);
        this.f5844d.m36692c(0);
        this.f5844d.m36681k();
        invalidateSelf();
    }

    /* renamed from: b */
    public void m36709b(float f, Ring ring) {
        if (f > 0.75f) {
            ring.m36695b(m36716a((f - 0.75f) / 0.25f, ring.m36687f(), ring.m36694c()));
        } else {
            ring.m36695b(ring.m36687f());
        }
    }

    /* renamed from: a */
    public void m36713a(int i) {
        if (i == 0) {
            m36717a(11.0f, 3.0f, 12.0f, 6.0f);
        } else {
            m36717a(7.5f, 2.5f, 10.0f, 5.0f);
        }
        invalidateSelf();
    }

    /* renamed from: a */
    public void m36712a(boolean z) {
        this.f5844d.m36699a(z);
        invalidateSelf();
    }

    /* renamed from: a */
    public void m36719a(float f) {
        this.f5844d.m36705a(f);
        invalidateSelf();
    }

    /* renamed from: a */
    public void m36718a(float f, float f2) {
        this.f5844d.m36688e(f);
        this.f5844d.m36693c(f2);
        invalidateSelf();
    }

    /* renamed from: a */
    public void m36711a(@NonNull int... iArr) {
        this.f5844d.m36698a(iArr);
        this.f5844d.m36692c(0);
        invalidateSelf();
    }

    /* renamed from: a */
    public final void m36715a(float f, Ring ring) {
        m36709b(f, ring);
        ring.m36688e(ring.m36683i() + (((ring.m36685g() - 0.01f) - ring.m36683i()) * f));
        ring.m36693c(ring.m36685g());
        ring.m36690d(ring.m36684h() + ((((float) (Math.floor(ring.m36684h() / 0.8f) + 1.0d)) - ring.m36684h()) * f));
    }

    /* renamed from: a */
    public void m36714a(float f, Ring ring, boolean z) {
        float f2;
        float f3;
        if (this.f5849i) {
            m36715a(f, ring);
        } else if (f != 1.0f || z) {
            float h = ring.m36684h();
            if (f < 0.5f) {
                float i = ring.m36683i();
                f2 = (f5842b.getInterpolation(f / 0.5f) * 0.79f) + 0.01f + i;
                f3 = i;
            } else {
                f2 = ring.m36683i() + 0.79f;
                f3 = f2 - (((1.0f - f5842b.getInterpolation((f - 0.5f) / 0.5f)) * 0.79f) + 0.01f);
            }
            ring.m36688e(f3);
            ring.m36693c(f2);
            ring.m36690d(h + (0.20999998f * f));
            m36708c((f + this.f5848h) * 216.0f);
        }
    }

    /* renamed from: a */
    public final void m36720a() {
        final Ring ring = this.f5844d;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: androidx.swiperefreshlayout.widget.CircularProgressDrawable.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                CircularProgressDrawable.this.m36709b(floatValue, ring);
                CircularProgressDrawable.this.m36714a(floatValue, ring, false);
                CircularProgressDrawable.this.invalidateSelf();
            }
        });
        ofFloat.setRepeatCount(-1);
        ofFloat.setRepeatMode(1);
        ofFloat.setInterpolator(f5841a);
        ofFloat.addListener(new Animator.AnimatorListener() { // from class: androidx.swiperefreshlayout.widget.CircularProgressDrawable.2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
                CircularProgressDrawable.this.m36714a(1.0f, ring, true);
                ring.m36680l();
                ring.m36682j();
                CircularProgressDrawable circularProgressDrawable = CircularProgressDrawable.this;
                if (circularProgressDrawable.f5849i) {
                    circularProgressDrawable.f5849i = false;
                    animator.cancel();
                    animator.setDuration(1332L);
                    animator.start();
                    ring.m36699a(false);
                    return;
                }
                circularProgressDrawable.f5848h += 1.0f;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                CircularProgressDrawable.this.f5848h = 0.0f;
            }
        });
        this.f5847g = ofFloat;
    }
}
