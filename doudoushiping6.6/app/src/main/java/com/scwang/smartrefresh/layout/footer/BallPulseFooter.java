package com.scwang.smartrefresh.layout.footer;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0237k;
import android.support.p019v4.graphics.ColorUtils;
import android.util.AttributeSet;
import android.view.animation.AccelerateDecelerateInterpolator;
import com.scwang.smartrefresh.layout.C11503R;
import com.scwang.smartrefresh.layout.constant.C11549b;
import com.scwang.smartrefresh.layout.internal.InternalAbstract;
import com.scwang.smartrefresh.layout.p316a.AbstractC11532f;
import com.scwang.smartrefresh.layout.p316a.AbstractC11536j;
import com.scwang.smartrefresh.layout.p318c.animationInterpolatorC11547b;

/* loaded from: classes4.dex */
public class BallPulseFooter extends InternalAbstract implements AbstractC11532f {

    /* renamed from: a */
    protected boolean f39527a;

    /* renamed from: b */
    protected boolean f39528b;

    /* renamed from: c */
    protected Paint f39529c;

    /* renamed from: d */
    protected int f39530d;

    /* renamed from: e */
    protected int f39531e;

    /* renamed from: f */
    protected float f39532f;

    /* renamed from: g */
    protected long f39533g;

    /* renamed from: h */
    protected boolean f39534h;

    /* renamed from: i */
    protected TimeInterpolator f39535i;

    public BallPulseFooter(Context context) {
        this(context, null);
    }

    public BallPulseFooter(Context context, @AbstractC0209ag AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f39530d = -1118482;
        this.f39531e = -1615546;
        this.f39533g = 0L;
        this.f39534h = false;
        this.f39535i = new AccelerateDecelerateInterpolator();
        setMinimumHeight(animationInterpolatorC11547b.m33316a(60.0f));
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C11503R.styleable.BallPulseFooter);
        this.f39529c = new Paint();
        this.f39529c.setColor(-1);
        this.f39529c.setStyle(Paint.Style.FILL);
        this.f39529c.setAntiAlias(true);
        this.f39635C = C11549b.f39518a;
        this.f39635C = C11549b.f39523f[obtainStyledAttributes.getInt(C11503R.styleable.BallPulseFooter_srlClassicsSpinnerStyle, this.f39635C.f39524g)];
        if (obtainStyledAttributes.hasValue(C11503R.styleable.BallPulseFooter_srlNormalColor)) {
            m33301a(obtainStyledAttributes.getColor(C11503R.styleable.BallPulseFooter_srlNormalColor, 0));
        }
        if (obtainStyledAttributes.hasValue(C11503R.styleable.BallPulseFooter_srlAnimatingColor)) {
            m33299b(obtainStyledAttributes.getColor(C11503R.styleable.BallPulseFooter_srlAnimatingColor, 0));
        }
        obtainStyledAttributes.recycle();
        this.f39532f = animationInterpolatorC11547b.m33316a(4.0f);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        int width = getWidth();
        int height = getHeight();
        float f = this.f39532f;
        float min = (Math.min(width, height) - (f * 2.0f)) / 6.0f;
        float f2 = min * 2.0f;
        float f3 = (width / 2.0f) - (f + f2);
        float f4 = height / 2.0f;
        long currentTimeMillis = System.currentTimeMillis();
        int i = 0;
        while (i < 3) {
            int i2 = i + 1;
            long j = (currentTimeMillis - this.f39533g) - (i2 * 120);
            float interpolation = this.f39535i.getInterpolation(j > 0 ? ((float) (j % 750)) / 750.0f : 0.0f);
            canvas.save();
            float f5 = i;
            canvas.translate((f2 * f5) + f3 + (this.f39532f * f5), f4);
            if (interpolation < 0.5d) {
                float f6 = 1.0f - ((interpolation * 2.0f) * 0.7f);
                canvas.scale(f6, f6);
            } else {
                float f7 = ((interpolation * 2.0f) * 0.7f) - 0.4f;
                canvas.scale(f7, f7);
            }
            canvas.drawCircle(0.0f, 0.0f, min, this.f39529c);
            canvas.restore();
            i = i2;
        }
        super.dispatchDraw(canvas);
        if (this.f39534h) {
            invalidate();
        }
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.p316a.AbstractC11534h
    /* renamed from: b */
    public void mo33241b(@AbstractC0208af AbstractC11536j jVar, int i, int i2) {
        if (!this.f39534h) {
            invalidate();
            this.f39534h = true;
            this.f39533g = System.currentTimeMillis();
            this.f39529c.setColor(this.f39531e);
        }
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.p316a.AbstractC11534h
    /* renamed from: a */
    public int mo33246a(@AbstractC0208af AbstractC11536j jVar, boolean z) {
        this.f39534h = false;
        this.f39533g = 0L;
        this.f39529c.setColor(this.f39530d);
        return 0;
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.p316a.AbstractC11534h
    @Deprecated
    public void setPrimaryColors(@AbstractC0237k int... iArr) {
        if (!this.f39528b && iArr.length > 1) {
            m33299b(iArr[0]);
            this.f39528b = false;
        }
        if (!this.f39527a) {
            if (iArr.length > 1) {
                m33301a(iArr[1]);
            } else if (iArr.length > 0) {
                m33301a(ColorUtils.compositeColors(-1711276033, iArr[0]));
            }
            this.f39527a = false;
        }
    }

    /* renamed from: a */
    public BallPulseFooter m33300a(C11549b bVar) {
        this.f39635C = bVar;
        return this;
    }

    /* renamed from: a */
    public BallPulseFooter m33301a(@AbstractC0237k int i) {
        this.f39530d = i;
        this.f39527a = true;
        if (!this.f39534h) {
            this.f39529c.setColor(i);
        }
        return this;
    }

    /* renamed from: b */
    public BallPulseFooter m33299b(@AbstractC0237k int i) {
        this.f39531e = i;
        this.f39528b = true;
        if (this.f39534h) {
            this.f39529c.setColor(i);
        }
        return this;
    }
}
