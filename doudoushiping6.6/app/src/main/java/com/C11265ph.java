package com;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;

/* compiled from: ۢۖۢۖۢۢۢۖۢۢۢۢۖۖۢۢۢۖۖۖۖۖۢۖۢۖۢۖۖۢ */
/* renamed from: com.ph */
/* loaded from: classes6.dex */
public class C11265ph extends Drawable implements Animatable {

    /* renamed from: g */
    public static final Interpolator f38544g = new LinearInterpolator();

    /* renamed from: h */
    public static final Interpolator f38545h = new C11392qY();

    /* renamed from: i */
    public static final int[] f38546i = {-16777216};

    /* renamed from: a */
    public final C11264pg f38547a;

    /* renamed from: b */
    public float f38548b;

    /* renamed from: c */
    public Resources f38549c;

    /* renamed from: d */
    public Animator f38550d;

    /* renamed from: e */
    public float f38551e;

    /* renamed from: f */
    public boolean f38552f;

    public C11265ph(Context context) {
        if (context != null) {
            this.f38549c = context.getResources();
            C11264pg pgVar = new C11264pg();
            this.f38547a = pgVar;
            pgVar.f38531i = f38546i;
            pgVar.m34081a(0);
            C11264pg pgVar2 = this.f38547a;
            pgVar2.f38530h = 2.5f;
            pgVar2.f38524b.setStrokeWidth(2.5f);
            invalidateSelf();
            C11264pg pgVar3 = this.f38547a;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addUpdateListener(new C8518nE(this, pgVar3));
            ofFloat.setRepeatCount(-1);
            ofFloat.setRepeatMode(1);
            ofFloat.setInterpolator(f38544g);
            ofFloat.addListener(new C11142oo(this, pgVar3));
            this.f38550d = ofFloat;
            return;
        }
        throw null;
    }

    /* renamed from: a */
    public void m34077a(float f, C11264pg pgVar, boolean z) {
        float f2;
        float f3;
        if (this.f38552f) {
            m34078a(f, pgVar);
            float floor = (float) (Math.floor(pgVar.f38535m / 0.8f) + 1.0d);
            float f4 = pgVar.f38533k;
            float f5 = pgVar.f38534l;
            pgVar.f38527e = (((f5 - 0.01f) - f4) * f) + f4;
            pgVar.f38528f = f5;
            float f6 = pgVar.f38535m;
            pgVar.f38529g = ((floor - f6) * f) + f6;
        } else if (f != 1.0f || z) {
            float f7 = pgVar.f38535m;
            if (f < 0.5f) {
                f2 = pgVar.f38533k;
                f3 = (f38545h.getInterpolation(f / 0.5f) * 0.79f) + 0.01f + f2;
            } else {
                float f8 = pgVar.f38533k + 0.79f;
                f2 = f8 - (((1.0f - f38545h.getInterpolation((f - 0.5f) / 0.5f)) * 0.79f) + 0.01f);
                f3 = f8;
            }
            pgVar.f38527e = f2;
            pgVar.f38528f = f3;
            pgVar.f38529g = (0.20999998f * f) + f7;
            this.f38548b = (f + this.f38551e) * 216.0f;
        }
    }

    /* renamed from: a */
    public void m34076a(int i) {
        float f;
        float f2;
        float f3;
        float f4;
        if (i == 0) {
            f = 11.0f;
            f4 = 3.0f;
            f3 = 12.0f;
            f2 = 6.0f;
        } else {
            f = 7.5f;
            f4 = 2.5f;
            f3 = 10.0f;
            f2 = 5.0f;
        }
        m34079a(f, f4, f3, f2);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        canvas.save();
        canvas.rotate(this.f38548b, bounds.exactCenterX(), bounds.exactCenterY());
        C11264pg pgVar = this.f38547a;
        RectF rectF = pgVar.f38523a;
        float f = pgVar.f38539q;
        float f2 = (pgVar.f38530h / 2.0f) + f;
        if (f <= 0.0f) {
            f2 = (Math.min(bounds.width(), bounds.height()) / 2.0f) - Math.max((pgVar.f38540r * pgVar.f38538p) / 2.0f, pgVar.f38530h / 2.0f);
        }
        rectF.set(bounds.centerX() - f2, bounds.centerY() - f2, bounds.centerX() + f2, bounds.centerY() + f2);
        float f3 = pgVar.f38527e;
        float f4 = pgVar.f38529g;
        float f5 = (f3 + f4) * 360.0f;
        float f6 = ((pgVar.f38528f + f4) * 360.0f) - f5;
        pgVar.f38524b.setColor(pgVar.f38543u);
        pgVar.f38524b.setAlpha(pgVar.f38542t);
        float f7 = pgVar.f38530h / 2.0f;
        rectF.inset(f7, f7);
        canvas.drawCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, pgVar.f38526d);
        float f8 = -f7;
        rectF.inset(f8, f8);
        canvas.drawArc(rectF, f5, f6, false, pgVar.f38524b);
        if (pgVar.f38536n) {
            Path path = pgVar.f38537o;
            if (path == null) {
                Path path2 = new Path();
                pgVar.f38537o = path2;
                path2.setFillType(Path.FillType.EVEN_ODD);
            } else {
                path.reset();
            }
            pgVar.f38537o.moveTo(0.0f, 0.0f);
            pgVar.f38537o.lineTo(pgVar.f38540r * pgVar.f38538p, 0.0f);
            Path path3 = pgVar.f38537o;
            float f9 = pgVar.f38538p;
            path3.lineTo((pgVar.f38540r * f9) / 2.0f, pgVar.f38541s * f9);
            pgVar.f38537o.offset((rectF.centerX() + (Math.min(rectF.width(), rectF.height()) / 2.0f)) - ((pgVar.f38540r * pgVar.f38538p) / 2.0f), (pgVar.f38530h / 2.0f) + rectF.centerY());
            pgVar.f38537o.close();
            pgVar.f38525c.setColor(pgVar.f38543u);
            pgVar.f38525c.setAlpha(pgVar.f38542t);
            canvas.save();
            canvas.rotate(f5 + f6, rectF.centerX(), rectF.centerY());
            canvas.drawPath(pgVar.f38537o, pgVar.f38525c);
            canvas.restore();
        }
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f38547a.f38542t;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f38550d.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f38547a.f38542t = i;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f38547a.f38524b.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        long j;
        Animator animator;
        this.f38550d.cancel();
        C11264pg pgVar = this.f38547a;
        float f = pgVar.f38527e;
        pgVar.f38533k = f;
        float f2 = pgVar.f38528f;
        pgVar.f38534l = f2;
        pgVar.f38535m = pgVar.f38529g;
        if (f2 != f) {
            this.f38552f = true;
            animator = this.f38550d;
            j = 666;
        } else {
            pgVar.m34081a(0);
            C11264pg pgVar2 = this.f38547a;
            pgVar2.f38533k = 0.0f;
            pgVar2.f38534l = 0.0f;
            pgVar2.f38535m = 0.0f;
            pgVar2.f38527e = 0.0f;
            pgVar2.f38528f = 0.0f;
            pgVar2.f38529g = 0.0f;
            animator = this.f38550d;
            j = 1332;
        }
        animator.setDuration(j);
        this.f38550d.start();
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.f38550d.cancel();
        this.f38548b = 0.0f;
        this.f38547a.m34080a(false);
        this.f38547a.m34081a(0);
        C11264pg pgVar = this.f38547a;
        pgVar.f38533k = 0.0f;
        pgVar.f38534l = 0.0f;
        pgVar.f38535m = 0.0f;
        pgVar.f38527e = 0.0f;
        pgVar.f38528f = 0.0f;
        pgVar.f38529g = 0.0f;
        invalidateSelf();
    }

    /* renamed from: a */
    public final void m34079a(float f, float f2, float f3, float f4) {
        C11264pg pgVar = this.f38547a;
        float f5 = this.f38549c.getDisplayMetrics().density;
        float f6 = f2 * f5;
        pgVar.f38530h = f6;
        pgVar.f38524b.setStrokeWidth(f6);
        pgVar.f38539q = f * f5;
        pgVar.m34081a(0);
        pgVar.f38540r = (int) (f3 * f5);
        pgVar.f38541s = (int) (f4 * f5);
    }

    /* renamed from: a */
    public void m34078a(float f, C11264pg pgVar) {
        int i;
        if (f > 0.75f) {
            float f2 = (f - 0.75f) / 0.25f;
            int[] iArr = pgVar.f38531i;
            int i2 = pgVar.f38532j;
            int i3 = iArr[i2];
            int i4 = iArr[(i2 + 1) % iArr.length];
            int i5 = (i3 >> 24) & 255;
            int i6 = (i3 >> 16) & 255;
            int i7 = (i3 >> 8) & 255;
            int i8 = i3 & 255;
            i = ((i5 + ((int) ((((i4 >> 24) & 255) - i5) * f2))) << 24) | ((i6 + ((int) ((((i4 >> 16) & 255) - i6) * f2))) << 16) | ((i7 + ((int) ((((i4 >> 8) & 255) - i7) * f2))) << 8) | (i8 + ((int) (f2 * ((i4 & 255) - i8))));
        } else {
            i = pgVar.f38531i[pgVar.f38532j];
        }
        pgVar.f38543u = i;
    }
}
