package com.scwang.smart.refresh.header.material;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.Transformation;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import com.tencent.smtt.sdk.WebView;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class MaterialProgressDrawable extends Drawable implements Animatable {

    /* renamed from: a */
    public static final Interpolator f32670a = new LinearInterpolator();

    /* renamed from: b */
    public static final Interpolator f32671b = new FastOutSlowInInterpolator();

    /* renamed from: c */
    public static final int[] f32672c = {WebView.NIGHT_MODE_COLOR};

    /* renamed from: d */
    public final List<Animation> f32673d = new ArrayList();

    /* renamed from: e */
    public final Ring f32674e = new Ring();

    /* renamed from: f */
    public float f32675f;

    /* renamed from: g */
    public View f32676g;

    /* renamed from: h */
    public Animation f32677h;

    /* renamed from: i */
    public float f32678i;

    /* renamed from: j */
    public float f32679j;

    /* renamed from: k */
    public float f32680k;

    /* renamed from: l */
    public boolean f32681l;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes2.dex */
    public @interface ProgressDrawableSize {
    }

    public MaterialProgressDrawable(View view) {
        this.f32676g = view;
        m8565a(f32672c);
        m8569a(1);
        m8574a();
    }

    /* renamed from: a */
    public final int m8571a(float f, int i, int i2) {
        int i3 = (i >> 24) & 255;
        int i4 = (i >> 16) & 255;
        int i5 = (i >> 8) & 255;
        int i6 = i & 255;
        return ((i3 + ((int) ((((i2 >> 24) & 255) - i3) * f))) << 24) | ((i4 + ((int) ((((i2 >> 16) & 255) - i4) * f))) << 16) | ((i5 + ((int) ((((i2 >> 8) & 255) - i5) * f))) << 8) | (i6 + ((int) (f * ((i2 & 255) - i6))));
    }

    /* renamed from: a */
    public final void m8568a(int i, int i2, float f, float f2, float f3, float f4) {
        float f5 = Resources.getSystem().getDisplayMetrics().density;
        this.f32679j = i * f5;
        this.f32680k = i2 * f5;
        this.f32674e.m8560a(0);
        float f6 = f2 * f5;
        this.f32674e.f32685b.setStrokeWidth(f6);
        Ring ring = this.f32674e;
        ring.f32690g = f6;
        ring.f32700q = f * f5;
        ring.f32701r = (int) (f3 * f5);
        ring.f32702s = (int) (f4 * f5);
        ring.m8559a((int) this.f32679j, (int) this.f32680k);
        invalidateSelf();
    }

    /* renamed from: b */
    public void m8564b(float f) {
        this.f32674e.f32689f = f;
        invalidateSelf();
    }

    /* renamed from: c */
    public void m8562c(float f) {
        this.f32675f = f;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        Rect bounds = getBounds();
        int save = canvas.save();
        canvas.rotate(this.f32675f, bounds.exactCenterX(), bounds.exactCenterY());
        this.f32674e.m8557a(canvas, bounds);
        canvas.restoreToCount(save);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) this.f32680k;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return (int) this.f32679j;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        List<Animation> list = this.f32673d;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Animation animation = list.get(i);
            if (animation.hasStarted() && !animation.hasEnded()) {
                return true;
            }
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f32674e.f32685b.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        this.f32677h.reset();
        this.f32674e.m8552f();
        Ring ring = this.f32674e;
        if (ring.f32688e != ring.f32687d) {
            this.f32681l = true;
            this.f32677h.setDuration(666L);
            this.f32676g.startAnimation(this.f32677h);
            return;
        }
        ring.m8560a(0);
        this.f32674e.m8553e();
        this.f32677h.setDuration(1332L);
        this.f32676g.startAnimation(this.f32677h);
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.f32676g.clearAnimation();
        this.f32674e.m8560a(0);
        this.f32674e.m8553e();
        m8566a(false);
        m8562c(0.0f);
    }

    /* renamed from: b */
    public void m8563b(float f, Ring ring) {
        if (f > 0.75f) {
            ring.f32703t = m8571a((f - 0.75f) / 0.25f, ring.m8555c(), ring.m8561a());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class Ring {

        /* renamed from: a */
        public final RectF f32684a = new RectF();

        /* renamed from: b */
        public final Paint f32685b = new Paint();

        /* renamed from: c */
        public final Paint f32686c = new Paint();

        /* renamed from: d */
        public float f32687d = 0.0f;

        /* renamed from: e */
        public float f32688e = 0.0f;

        /* renamed from: f */
        public float f32689f = 0.0f;

        /* renamed from: g */
        public float f32690g = 5.0f;

        /* renamed from: h */
        public float f32691h = 2.5f;

        /* renamed from: i */
        public int[] f32692i;

        /* renamed from: j */
        public int f32693j;

        /* renamed from: k */
        public float f32694k;

        /* renamed from: l */
        public float f32695l;

        /* renamed from: m */
        public float f32696m;

        /* renamed from: n */
        public boolean f32697n;

        /* renamed from: o */
        public Path f32698o;

        /* renamed from: p */
        public float f32699p;

        /* renamed from: q */
        public double f32700q;

        /* renamed from: r */
        public int f32701r;

        /* renamed from: s */
        public int f32702s;

        /* renamed from: t */
        public int f32703t;

        public Ring() {
            this.f32685b.setStrokeCap(Paint.Cap.SQUARE);
            this.f32685b.setAntiAlias(true);
            this.f32685b.setStyle(Paint.Style.STROKE);
            this.f32686c.setStyle(Paint.Style.FILL);
            this.f32686c.setAntiAlias(true);
        }

        /* renamed from: a */
        public void m8557a(Canvas canvas, Rect rect) {
            RectF rectF = this.f32684a;
            rectF.set(rect);
            float f = this.f32691h;
            rectF.inset(f, f);
            float f2 = this.f32687d;
            float f3 = this.f32689f;
            float f4 = (f2 + f3) * 360.0f;
            float f5 = ((this.f32688e + f3) * 360.0f) - f4;
            if (f5 != 0.0f) {
                this.f32685b.setColor(this.f32703t);
                canvas.drawArc(rectF, f4, f5, false, this.f32685b);
            }
            m8558a(canvas, f4, f5, rect);
        }

        /* renamed from: b */
        public final int m8556b() {
            return (this.f32693j + 1) % this.f32692i.length;
        }

        /* renamed from: c */
        public int m8555c() {
            return this.f32692i[this.f32693j];
        }

        /* renamed from: d */
        public void m8554d() {
            m8560a(m8556b());
        }

        /* renamed from: e */
        public void m8553e() {
            this.f32694k = 0.0f;
            this.f32695l = 0.0f;
            this.f32696m = 0.0f;
            this.f32687d = 0.0f;
            this.f32688e = 0.0f;
            this.f32689f = 0.0f;
        }

        /* renamed from: f */
        public void m8552f() {
            this.f32694k = this.f32687d;
            this.f32695l = this.f32688e;
            this.f32696m = this.f32689f;
        }

        /* renamed from: a */
        public final void m8558a(Canvas canvas, float f, float f2, Rect rect) {
            if (this.f32697n) {
                Path path = this.f32698o;
                if (path == null) {
                    this.f32698o = new Path();
                    this.f32698o.setFillType(Path.FillType.EVEN_ODD);
                } else {
                    path.reset();
                }
                float f3 = (((int) this.f32691h) / 2) * this.f32699p;
                float sin = (float) ((this.f32700q * Math.sin(0.0d)) + rect.exactCenterY());
                this.f32698o.moveTo(0.0f, 0.0f);
                this.f32698o.lineTo(this.f32701r * this.f32699p, 0.0f);
                Path path2 = this.f32698o;
                float f4 = this.f32699p;
                path2.lineTo((this.f32701r * f4) / 2.0f, this.f32702s * f4);
                this.f32698o.offset(((float) ((this.f32700q * Math.cos(0.0d)) + rect.exactCenterX())) - f3, sin);
                this.f32698o.close();
                this.f32686c.setColor(this.f32703t);
                canvas.rotate((f + f2) - 5.0f, rect.exactCenterX(), rect.exactCenterY());
                canvas.drawPath(this.f32698o, this.f32686c);
            }
        }

        /* renamed from: a */
        public void m8560a(int i) {
            this.f32693j = i;
            this.f32703t = this.f32692i[this.f32693j];
        }

        /* renamed from: a */
        public int m8561a() {
            return this.f32692i[m8556b()];
        }

        /* renamed from: a */
        public void m8559a(int i, int i2) {
            float min = Math.min(i, i2);
            double d = this.f32700q;
            this.f32691h = (float) ((d <= 0.0d || min < 0.0f) ? Math.ceil(this.f32690g / 2.0f) : (min / 2.0f) - d);
        }
    }

    /* renamed from: a */
    public void m8569a(int i) {
        if (i == 0) {
            m8568a(56, 56, 12.5f, 3.0f, 12.0f, 6.0f);
        } else {
            m8568a(40, 40, 8.75f, 2.5f, 10.0f, 5.0f);
        }
    }

    /* renamed from: a */
    public void m8566a(boolean z) {
        Ring ring = this.f32674e;
        if (ring.f32697n != z) {
            ring.f32697n = z;
            invalidateSelf();
        }
    }

    /* renamed from: a */
    public void m8573a(float f) {
        Ring ring = this.f32674e;
        if (ring.f32699p != f) {
            ring.f32699p = f;
            invalidateSelf();
        }
    }

    /* renamed from: a */
    public void m8572a(float f, float f2) {
        Ring ring = this.f32674e;
        ring.f32687d = f;
        ring.f32688e = f2;
        invalidateSelf();
    }

    /* renamed from: a */
    public void m8565a(@ColorInt int... iArr) {
        Ring ring = this.f32674e;
        ring.f32692i = iArr;
        ring.m8560a(0);
    }

    /* renamed from: a */
    public float m8567a(Ring ring) {
        return (float) Math.toRadians(ring.f32690g / (ring.f32700q * 6.283185307179586d));
    }

    /* renamed from: a */
    public void m8570a(float f, Ring ring) {
        m8563b(f, ring);
        float a = m8567a(ring);
        float f2 = ring.f32694k;
        float f3 = ring.f32695l;
        m8572a(f2 + (((f3 - a) - f2) * f), f3);
        float f4 = ring.f32696m;
        m8564b(f4 + ((((float) (Math.floor(ring.f32696m / 0.8f) + 1.0d)) - f4) * f));
    }

    /* renamed from: a */
    public final void m8574a() {
        final Ring ring = this.f32674e;
        Animation animation = new Animation() { // from class: com.scwang.smart.refresh.header.material.MaterialProgressDrawable.1
            @Override // android.view.animation.Animation
            public void applyTransformation(float f, Transformation transformation) {
                MaterialProgressDrawable materialProgressDrawable = MaterialProgressDrawable.this;
                if (materialProgressDrawable.f32681l) {
                    materialProgressDrawable.m8570a(f, ring);
                    return;
                }
                float a = materialProgressDrawable.m8567a(ring);
                Ring ring2 = ring;
                float f2 = ring2.f32695l;
                float f3 = ring2.f32694k;
                float f4 = ring2.f32696m;
                MaterialProgressDrawable.this.m8563b(f, ring2);
                if (f <= 0.5f) {
                    ring.f32687d = f3 + ((0.8f - a) * MaterialProgressDrawable.f32671b.getInterpolation(f / 0.5f));
                }
                if (f > 0.5f) {
                    ring.f32688e = f2 + ((0.8f - a) * MaterialProgressDrawable.f32671b.getInterpolation((f - 0.5f) / 0.5f));
                }
                MaterialProgressDrawable.this.m8564b(f4 + (0.25f * f));
                MaterialProgressDrawable materialProgressDrawable2 = MaterialProgressDrawable.this;
                materialProgressDrawable2.m8562c((f * 216.0f) + ((materialProgressDrawable2.f32678i / 5.0f) * 1080.0f));
            }
        };
        animation.setRepeatCount(-1);
        animation.setRepeatMode(1);
        animation.setInterpolator(f32670a);
        animation.setAnimationListener(new Animation.AnimationListener() { // from class: com.scwang.smart.refresh.header.material.MaterialProgressDrawable.2
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation2) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation2) {
                ring.m8552f();
                ring.m8554d();
                Ring ring2 = ring;
                ring2.f32687d = ring2.f32688e;
                MaterialProgressDrawable materialProgressDrawable = MaterialProgressDrawable.this;
                if (materialProgressDrawable.f32681l) {
                    materialProgressDrawable.f32681l = false;
                    animation2.setDuration(1332L);
                    MaterialProgressDrawable.this.m8566a(false);
                    return;
                }
                materialProgressDrawable.f32678i = (materialProgressDrawable.f32678i + 1.0f) % 5.0f;
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation2) {
                MaterialProgressDrawable.this.f32678i = 0.0f;
            }
        });
        this.f32677h = animation;
    }
}
