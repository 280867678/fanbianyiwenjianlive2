package com.faceunity.beautycontrolview.seekbar.internal.p161b;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.os.SystemClock;
import android.support.annotation.AbstractC0208af;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Interpolator;

/* renamed from: com.faceunity.beautycontrolview.seekbar.internal.b.a */
/* loaded from: classes4.dex */
public class C4719a extends AbstractC4724c implements Animatable {

    /* renamed from: a */
    private static final long f13806a = 16;

    /* renamed from: b */
    private static final int f13807b = 250;

    /* renamed from: c */
    private static final float f13808c = 0.0f;

    /* renamed from: d */
    private static final float f13809d = 1.0f;

    /* renamed from: g */
    private long f13812g;

    /* renamed from: k */
    private float f13816k;

    /* renamed from: l */
    private int f13817l;

    /* renamed from: m */
    private int f13818m;

    /* renamed from: n */
    private int f13819n;

    /* renamed from: o */
    private int f13820o;

    /* renamed from: p */
    private int f13821p;

    /* renamed from: e */
    private float f13810e = 0.0f;

    /* renamed from: h */
    private boolean f13813h = false;

    /* renamed from: i */
    private boolean f13814i = false;

    /* renamed from: j */
    private int f13815j = 250;

    /* renamed from: q */
    private final Runnable f13822q = new Runnable() { // from class: com.faceunity.beautycontrolview.seekbar.internal.b.a.1
        @Override // java.lang.Runnable
        public void run() {
            long uptimeMillis = SystemClock.uptimeMillis();
            long j = uptimeMillis - C4719a.this.f13812g;
            if (j < C4719a.this.f13815j) {
                float interpolation = C4719a.this.f13811f.getInterpolation(((float) j) / C4719a.this.f13815j);
                C4719a aVar = C4719a.this;
                aVar.scheduleSelf(aVar.f13822q, uptimeMillis + 16);
                C4719a.this.m54959a(interpolation);
                return;
            }
            C4719a aVar2 = C4719a.this;
            aVar2.unscheduleSelf(aVar2.f13822q);
            C4719a.this.f13814i = false;
            C4719a.this.m54959a(1.0f);
        }
    };

    /* renamed from: f */
    private Interpolator f13811f = new AccelerateDecelerateInterpolator();

    /* renamed from: a */
    private int m54958a(int i) {
        return (i * 100) >> 8;
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
    }

    public C4719a(@AbstractC0208af ColorStateList colorStateList) {
        super(colorStateList);
        m54956a(colorStateList);
    }

    /* renamed from: a */
    public void m54956a(@AbstractC0208af ColorStateList colorStateList) {
        int defaultColor = colorStateList.getDefaultColor();
        this.f13818m = colorStateList.getColorForState(new int[]{16842910, 16842908}, defaultColor);
        this.f13817l = colorStateList.getColorForState(new int[]{16842910, 16842919}, defaultColor);
        this.f13819n = colorStateList.getColorForState(new int[]{-16842910}, defaultColor);
        this.f13818m = m54957a(130, this.f13818m);
        this.f13817l = m54957a(130, this.f13817l);
        this.f13819n = m54957a(130, this.f13819n);
    }

    /* renamed from: a */
    private static int m54957a(int i, int i2) {
        return Color.argb((Color.alpha(i2) * (i + (i >> 7))) >> 8, Color.red(i2), Color.green(i2), Color.blue(i2));
    }

    @Override // com.faceunity.beautycontrolview.seekbar.internal.p161b.AbstractC4724c
    /* renamed from: a */
    public void mo54922a(Canvas canvas, Paint paint) {
        Rect bounds = getBounds();
        int min = Math.min(bounds.width(), bounds.height());
        float f = this.f13810e;
        int i = this.f13820o;
        int i2 = this.f13821p;
        float f2 = min / 2;
        float f3 = f2 * f;
        if (f > 0.0f) {
            if (i2 != 0) {
                paint.setColor(i2);
                paint.setAlpha(m54958a(Color.alpha(i2)));
                canvas.drawCircle(bounds.centerX(), bounds.centerY(), f2, paint);
            }
            if (i != 0) {
                paint.setColor(i);
                paint.setAlpha(m54928b(Color.alpha(i)));
                canvas.drawCircle(bounds.centerX(), bounds.centerY(), f3, paint);
            }
        }
    }

    @Override // com.faceunity.beautycontrolview.seekbar.internal.p161b.AbstractC4724c, android.graphics.drawable.Drawable
    public boolean setState(int[] iArr) {
        boolean z = false;
        for (int i : getState()) {
            if (i == 16842919) {
                z = true;
            }
        }
        super.setState(iArr);
        boolean z2 = true;
        boolean z3 = false;
        boolean z4 = false;
        for (int i2 : iArr) {
            if (i2 == 16842908) {
                z4 = true;
            } else if (i2 == 16842919) {
                z3 = true;
            } else if (i2 == 16842910) {
                z2 = false;
            }
        }
        if (z2) {
            unscheduleSelf(this.f13822q);
            this.f13820o = this.f13819n;
            this.f13821p = 0;
            this.f13810e = 0.5f;
            invalidateSelf();
        } else if (z3) {
            m54960a();
            int i3 = this.f13817l;
            this.f13821p = i3;
            this.f13820o = i3;
        } else if (z) {
            int i4 = this.f13817l;
            this.f13821p = i4;
            this.f13820o = i4;
            m54952b();
        } else if (z4) {
            this.f13820o = this.f13818m;
            this.f13821p = 0;
            this.f13810e = 1.0f;
            invalidateSelf();
        } else {
            this.f13820o = 0;
            this.f13821p = 0;
            this.f13810e = 0.0f;
            invalidateSelf();
        }
        return true;
    }

    /* renamed from: a */
    public void m54960a() {
        unscheduleSelf(this.f13822q);
        float f = this.f13810e;
        if (f < 1.0f) {
            this.f13813h = false;
            this.f13814i = true;
            this.f13816k = f;
            this.f13815j = (int) ((1.0f - ((this.f13816k - 0.0f) / 1.0f)) * 250.0f);
            this.f13812g = SystemClock.uptimeMillis();
            scheduleSelf(this.f13822q, this.f13812g + 16);
        }
    }

    /* renamed from: b */
    public void m54952b() {
        unscheduleSelf(this.f13822q);
        float f = this.f13810e;
        if (f > 0.0f) {
            this.f13813h = true;
            this.f13814i = true;
            this.f13816k = f;
            this.f13815j = (int) ((1.0f - ((this.f13816k - 1.0f) / (-1.0f))) * 250.0f);
            this.f13812g = SystemClock.uptimeMillis();
            scheduleSelf(this.f13822q, this.f13812g + 16);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m54959a(float f) {
        float f2 = this.f13816k;
        this.f13810e = f2 + (((this.f13813h ? 0.0f : 1.0f) - f2) * f);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f13814i;
    }
}
