package com.scwang.smartrefresh.layout.footer;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.support.p025v4.graphics.ColorUtils;
import android.util.AttributeSet;
import com.amap.api.maps.utils.SpatialRelationUtil;
import com.autonavi.amap.mapcore.tools.GlMapUtil;
import com.scwang.smartrefresh.layout.C3788a;
import com.scwang.smartrefresh.layout.p392a.RefreshFooter;
import com.scwang.smartrefresh.layout.p392a.RefreshLayout;
import com.scwang.smartrefresh.layout.p393b.SpinnerStyle;
import com.scwang.smartrefresh.layout.p395d.InternalAbstract;
import com.scwang.smartrefresh.layout.p397f.DensityUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: com.scwang.smartrefresh.layout.footer.a */
/* loaded from: classes.dex */
public class BallPulseFooter extends InternalAbstract implements RefreshFooter {

    /* renamed from: a */
    protected boolean f17779a;

    /* renamed from: b */
    protected boolean f17780b;

    /* renamed from: c */
    protected Paint f17781c;

    /* renamed from: d */
    protected int f17782d;

    /* renamed from: e */
    protected int f17783e;

    /* renamed from: f */
    protected float f17784f;

    /* renamed from: g */
    protected float[] f17785g;

    /* renamed from: h */
    protected boolean f17786h;

    /* renamed from: i */
    protected ArrayList<ValueAnimator> f17787i;

    /* renamed from: j */
    protected Map<ValueAnimator, ValueAnimator.AnimatorUpdateListener> f17788j;

    @Override // com.scwang.smartrefresh.layout.p392a.RefreshFooter
    /* renamed from: a */
    public boolean mo6472a(boolean z) {
        return false;
    }

    public BallPulseFooter(Context context) {
        this(context, null);
    }

    public BallPulseFooter(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BallPulseFooter(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f17782d = -1118482;
        this.f17783e = -1615546;
        this.f17785g = new float[]{1.0f, 1.0f, 1.0f};
        this.f17786h = false;
        this.f17788j = new HashMap();
        setMinimumHeight(DensityUtil.m6490a(60.0f));
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C3788a.C3790b.BallPulseFooter);
        this.f17781c = new Paint();
        this.f17781c.setColor(-1);
        this.f17781c.setStyle(Paint.Style.FILL);
        this.f17781c.setAntiAlias(true);
        this.f17742w = SpinnerStyle.Translate;
        this.f17742w = SpinnerStyle.values()[obtainStyledAttributes.getInt(C3788a.C3790b.BallPulseFooter_srlClassicsSpinnerStyle, this.f17742w.ordinal())];
        if (obtainStyledAttributes.hasValue(C3788a.C3790b.BallPulseFooter_srlNormalColor)) {
            m6473a(obtainStyledAttributes.getColor(C3788a.C3790b.BallPulseFooter_srlNormalColor, 0));
        }
        if (obtainStyledAttributes.hasValue(C3788a.C3790b.BallPulseFooter_srlAnimatingColor)) {
            m6471b(obtainStyledAttributes.getColor(C3788a.C3790b.BallPulseFooter_srlAnimatingColor, 0));
        }
        obtainStyledAttributes.recycle();
        this.f17784f = DensityUtil.m6490a(4.0f);
        this.f17787i = new ArrayList<>();
        int[] iArr = {120, GlMapUtil.DEVICE_DISPLAY_DPI_MEDIAN, SpatialRelationUtil.A_CIRCLE_DEGREE};
        for (final int i2 = 0; i2 < 3; i2++) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.3f, 1.0f);
            ofFloat.setDuration(750L);
            ofFloat.setRepeatCount(-1);
            ofFloat.setTarget(Integer.valueOf(i2));
            ofFloat.setStartDelay(iArr[i2]);
            this.f17788j.put(ofFloat, new ValueAnimator.AnimatorUpdateListener() { // from class: com.scwang.smartrefresh.layout.footer.a.1
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    BallPulseFooter.this.f17785g[i2] = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    this.postInvalidate();
                }
            });
            this.f17787i.add(ofFloat);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.f17787i != null) {
            for (int i = 0; i < this.f17787i.size(); i++) {
                this.f17787i.get(i).cancel();
                this.f17787i.get(i).removeAllListeners();
                this.f17787i.get(i).removeAllUpdateListeners();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        int width = getWidth();
        int height = getHeight();
        float f = this.f17784f;
        float min = (Math.min(width, height) - (f * 2.0f)) / 6.0f;
        float f2 = 2.0f * min;
        float f3 = (width / 2) - (f + f2);
        float f4 = height / 2;
        for (int i = 0; i < 3; i++) {
            canvas.save();
            float f5 = i;
            canvas.translate((f2 * f5) + f3 + (this.f17784f * f5), f4);
            float[] fArr = this.f17785g;
            canvas.scale(fArr[i], fArr[i]);
            canvas.drawCircle(0.0f, 0.0f, min, this.f17781c);
            canvas.restore();
        }
        super.dispatchDraw(canvas);
    }

    @Override // com.scwang.smartrefresh.layout.p395d.InternalAbstract, com.scwang.smartrefresh.layout.p392a.RefreshInternal
    /* renamed from: b */
    public void mo6470b(RefreshLayout iVar, int i, int i2) {
        if (!this.f17786h) {
            for (int i3 = 0; i3 < this.f17787i.size(); i3++) {
                ValueAnimator valueAnimator = this.f17787i.get(i3);
                ValueAnimator.AnimatorUpdateListener animatorUpdateListener = this.f17788j.get(valueAnimator);
                if (animatorUpdateListener != null) {
                    valueAnimator.addUpdateListener(animatorUpdateListener);
                }
                valueAnimator.start();
            }
            this.f17786h = true;
            this.f17781c.setColor(this.f17783e);
        }
    }

    @Override // com.scwang.smartrefresh.layout.p395d.InternalAbstract, com.scwang.smartrefresh.layout.p392a.RefreshInternal
    /* renamed from: a */
    public int mo6459a(RefreshLayout iVar, boolean z) {
        ArrayList<ValueAnimator> arrayList = this.f17787i;
        if (arrayList != null && this.f17786h) {
            this.f17786h = false;
            this.f17785g = new float[]{1.0f, 1.0f, 1.0f};
            Iterator<ValueAnimator> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ValueAnimator next = it2.next();
                if (next != null) {
                    next.removeAllUpdateListeners();
                    next.end();
                }
            }
        }
        this.f17781c.setColor(this.f17782d);
        return 0;
    }

    @Override // com.scwang.smartrefresh.layout.p395d.InternalAbstract, com.scwang.smartrefresh.layout.p392a.RefreshInternal
    @Deprecated
    public void setPrimaryColors(int... iArr) {
        if (!this.f17780b && iArr.length > 1) {
            m6471b(iArr[0]);
            this.f17780b = false;
        }
        if (!this.f17779a) {
            if (iArr.length > 1) {
                m6473a(iArr[1]);
            } else if (iArr.length > 0) {
                m6473a(ColorUtils.m24234a(-1711276033, iArr[0]));
            }
            this.f17779a = false;
        }
    }

    /* renamed from: a */
    public BallPulseFooter m6473a(int i) {
        this.f17782d = i;
        this.f17779a = true;
        if (!this.f17786h) {
            this.f17781c.setColor(i);
        }
        return this;
    }

    /* renamed from: b */
    public BallPulseFooter m6471b(int i) {
        this.f17783e = i;
        this.f17780b = true;
        if (this.f17786h) {
            this.f17781c.setColor(i);
        }
        return this;
    }
}
