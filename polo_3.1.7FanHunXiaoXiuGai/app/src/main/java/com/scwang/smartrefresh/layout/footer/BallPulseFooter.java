package com.scwang.smartrefresh.layout.footer;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.support.annotation.ColorInt;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.p001v4.graphics.ColorUtils;
import android.util.AttributeSet;
import android.view.animation.AccelerateDecelerateInterpolator;
import com.scwang.smartrefresh.layout.R$styleable;
import com.scwang.smartrefresh.layout.internal.InternalAbstract;
import p067e.p282r.p283a.p284a.p285a.RefreshFooter;
import p067e.p282r.p283a.p284a.p285a.RefreshLayout;
import p067e.p282r.p283a.p284a.p286b.SpinnerStyle;
import p067e.p282r.p283a.p284a.p290f.SmartUtil;

/* loaded from: classes.dex */
public class BallPulseFooter extends InternalAbstract implements RefreshFooter {

    /* renamed from: e */
    public boolean f4404e;

    /* renamed from: f */
    public boolean f4405f;

    /* renamed from: g */
    public Paint f4406g;

    /* renamed from: h */
    public int f4407h;

    /* renamed from: i */
    public int f4408i;

    /* renamed from: j */
    public float f4409j;

    /* renamed from: k */
    public long f4410k;

    /* renamed from: l */
    public boolean f4411l;

    /* renamed from: m */
    public TimeInterpolator f4412m;

    public BallPulseFooter(Context context) {
        this(context, null);
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, p067e.p282r.p283a.p284a.p285a.RefreshInternal
    /* renamed from: a */
    public void mo4747a(@NonNull RefreshLayout jVar, int i, int i2) {
        if (!this.f4411l) {
            invalidate();
            this.f4411l = true;
            this.f4410k = System.currentTimeMillis();
            this.f4406g.setColor(this.f4408i);
        }
    }

    /* renamed from: b */
    public BallPulseFooter m18511b(@ColorInt int i) {
        this.f4407h = i;
        this.f4404e = true;
        if (!this.f4411l) {
            this.f4406g.setColor(i);
        }
        return this;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        int width = getWidth();
        int height = getHeight();
        float f = this.f4409j;
        float min = (Math.min(width, height) - (f * 2.0f)) / 6.0f;
        float f2 = min * 2.0f;
        float f3 = (width / 2.0f) - (f + f2);
        float f4 = height / 2.0f;
        long currentTimeMillis = System.currentTimeMillis();
        int i = 0;
        while (i < 3) {
            int i2 = i + 1;
            long j = (currentTimeMillis - this.f4410k) - (i2 * 120);
            float interpolation = this.f4412m.getInterpolation(j > 0 ? ((float) (j % 750)) / 750.0f : 0.0f);
            canvas.save();
            float f5 = i;
            canvas.translate((f2 * f5) + f3 + (this.f4409j * f5), f4);
            if (interpolation < 0.5d) {
                float f6 = 1.0f - ((interpolation * 2.0f) * 0.7f);
                canvas.scale(f6, f6);
            } else {
                float f7 = ((interpolation * 2.0f) * 0.7f) - 0.4f;
                canvas.scale(f7, f7);
            }
            canvas.drawCircle(0.0f, 0.0f, min, this.f4406g);
            canvas.restore();
            i = i2;
        }
        super.dispatchDraw(canvas);
        if (this.f4411l) {
            invalidate();
        }
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, p067e.p282r.p283a.p284a.p285a.RefreshInternal
    @Deprecated
    public void setPrimaryColors(@ColorInt int... iArr) {
        if (!this.f4405f && iArr.length > 1) {
            m18513a(iArr[0]);
            this.f4405f = false;
        }
        if (!this.f4404e) {
            if (iArr.length > 1) {
                m18511b(iArr[1]);
            } else if (iArr.length > 0) {
                m18511b(ColorUtils.compositeColors(-1711276033, iArr[0]));
            }
            this.f4404e = false;
        }
    }

    public BallPulseFooter(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f4407h = -1118482;
        this.f4408i = -1615546;
        this.f4410k = 0L;
        this.f4411l = false;
        this.f4412m = new AccelerateDecelerateInterpolator();
        setMinimumHeight(SmartUtil.m4718a(60.0f));
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.BallPulseFooter);
        this.f4406g = new Paint();
        this.f4406g.setColor(-1);
        this.f4406g.setStyle(Paint.Style.FILL);
        this.f4406g.setAntiAlias(true);
        this.f4494c = SpinnerStyle.f17375d;
        this.f4494c = SpinnerStyle.f17380i[obtainStyledAttributes.getInt(R$styleable.BallPulseFooter_srlClassicsSpinnerStyle, this.f4494c.f17381a)];
        if (obtainStyledAttributes.hasValue(R$styleable.BallPulseFooter_srlNormalColor)) {
            m18511b(obtainStyledAttributes.getColor(R$styleable.BallPulseFooter_srlNormalColor, 0));
        }
        if (obtainStyledAttributes.hasValue(R$styleable.BallPulseFooter_srlAnimatingColor)) {
            m18513a(obtainStyledAttributes.getColor(R$styleable.BallPulseFooter_srlAnimatingColor, 0));
        }
        obtainStyledAttributes.recycle();
        this.f4409j = SmartUtil.m4718a(4.0f);
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, p067e.p282r.p283a.p284a.p285a.RefreshInternal
    /* renamed from: a */
    public int mo4746a(@NonNull RefreshLayout jVar, boolean z) {
        this.f4411l = false;
        this.f4410k = 0L;
        this.f4406g.setColor(this.f4407h);
        return 0;
    }

    /* renamed from: a */
    public BallPulseFooter m18512a(SpinnerStyle bVar) {
        this.f4494c = bVar;
        return this;
    }

    /* renamed from: a */
    public BallPulseFooter m18513a(@ColorInt int i) {
        this.f4408i = i;
        this.f4405f = true;
        if (this.f4411l) {
            this.f4406g.setColor(i);
        }
        return this;
    }
}
