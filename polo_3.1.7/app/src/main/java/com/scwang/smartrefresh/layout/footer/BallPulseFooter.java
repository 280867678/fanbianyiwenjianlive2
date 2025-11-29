package com.scwang.smartrefresh.layout.footer;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.support.annotation.ColorInt;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.v4.graphics.ColorUtils;
import android.util.AttributeSet;
import android.view.animation.AccelerateDecelerateInterpolator;
import com.scwang.smartrefresh.layout.R$styleable;
import com.scwang.smartrefresh.layout.internal.InternalAbstract;
import e.r.a.a.a.f;
import e.r.a.a.a.j;
import e.r.a.a.f.b;

/* loaded from: classes.dex */
public class BallPulseFooter extends InternalAbstract implements f {

    /* renamed from: e  reason: collision with root package name */
    public boolean f3004e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f3005f;

    /* renamed from: g  reason: collision with root package name */
    public Paint f3006g;

    /* renamed from: h  reason: collision with root package name */
    public int f3007h;

    /* renamed from: i  reason: collision with root package name */
    public int f3008i;
    public float j;
    public long k;
    public boolean l;
    public TimeInterpolator m;

    public BallPulseFooter(Context context) {
        this(context, null);
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, e.r.a.a.a.h
    public void a(@NonNull j jVar, int i2, int i3) {
        if (!this.l) {
            invalidate();
            this.l = true;
            this.k = System.currentTimeMillis();
            this.f3006g.setColor(this.f3008i);
        }
    }

    public BallPulseFooter b(@ColorInt int i2) {
        this.f3007h = i2;
        this.f3004e = true;
        if (!this.l) {
            this.f3006g.setColor(i2);
        }
        return this;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        int width = getWidth();
        int height = getHeight();
        float f2 = this.j;
        float min = (Math.min(width, height) - (f2 * 2.0f)) / 6.0f;
        float f3 = min * 2.0f;
        float f4 = (width / 2.0f) - (f2 + f3);
        float f5 = height / 2.0f;
        long currentTimeMillis = System.currentTimeMillis();
        int i2 = 0;
        while (i2 < 3) {
            int i3 = i2 + 1;
            long j = (currentTimeMillis - this.k) - (i3 * 120);
            float interpolation = this.m.getInterpolation(j > 0 ? ((float) (j % 750)) / 750.0f : 0.0f);
            canvas.save();
            float f6 = i2;
            canvas.translate((f3 * f6) + f4 + (this.j * f6), f5);
            if (interpolation < 0.5d) {
                float f7 = 1.0f - ((interpolation * 2.0f) * 0.7f);
                canvas.scale(f7, f7);
            } else {
                float f8 = ((interpolation * 2.0f) * 0.7f) - 0.4f;
                canvas.scale(f8, f8);
            }
            canvas.drawCircle(0.0f, 0.0f, min, this.f3006g);
            canvas.restore();
            i2 = i3;
        }
        super.dispatchDraw(canvas);
        if (this.l) {
            invalidate();
        }
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, e.r.a.a.a.h
    @Deprecated
    public void setPrimaryColors(@ColorInt int... iArr) {
        if (!this.f3005f && iArr.length > 1) {
            a(iArr[0]);
            this.f3005f = false;
        }
        if (!this.f3004e) {
            if (iArr.length > 1) {
                b(iArr[1]);
            } else if (iArr.length > 0) {
                b(ColorUtils.compositeColors(-1711276033, iArr[0]));
            }
            this.f3004e = false;
        }
    }

    public BallPulseFooter(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f3007h = -1118482;
        this.f3008i = -1615546;
        this.k = 0L;
        this.l = false;
        this.m = new AccelerateDecelerateInterpolator();
        setMinimumHeight(b.a(60.0f));
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.BallPulseFooter);
        this.f3006g = new Paint();
        this.f3006g.setColor(-1);
        this.f3006g.setStyle(Paint.Style.FILL);
        this.f3006g.setAntiAlias(true);
        this.f3028c = e.r.a.a.b.b.f11621d;
        this.f3028c = e.r.a.a.b.b.f11626i[obtainStyledAttributes.getInt(R$styleable.BallPulseFooter_srlClassicsSpinnerStyle, this.f3028c.f11627a)];
        if (obtainStyledAttributes.hasValue(R$styleable.BallPulseFooter_srlNormalColor)) {
            b(obtainStyledAttributes.getColor(R$styleable.BallPulseFooter_srlNormalColor, 0));
        }
        if (obtainStyledAttributes.hasValue(R$styleable.BallPulseFooter_srlAnimatingColor)) {
            a(obtainStyledAttributes.getColor(R$styleable.BallPulseFooter_srlAnimatingColor, 0));
        }
        obtainStyledAttributes.recycle();
        this.j = b.a(4.0f);
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, e.r.a.a.a.h
    public int a(@NonNull j jVar, boolean z) {
        this.l = false;
        this.k = 0L;
        this.f3006g.setColor(this.f3007h);
        return 0;
    }

    public BallPulseFooter a(e.r.a.a.b.b bVar) {
        this.f3028c = bVar;
        return this;
    }

    public BallPulseFooter a(@ColorInt int i2) {
        this.f3008i = i2;
        this.f3005f = true;
        if (this.l) {
            this.f3006g.setColor(i2);
        }
        return this;
    }
}
