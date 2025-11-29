package com.scwang.smartrefresh.layout.footer;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import androidx.annotation.AttrRes;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.graphics.ColorUtils;
import com.google.android.exoplayer2.extractor.p168ts.PsExtractor;
import com.scwang.smartrefresh.layout.C5598R;
import com.scwang.smartrefresh.layout.constant.SpinnerStyle;
import com.scwang.smartrefresh.layout.internal.InternalAbstract;
import com.scwang.smartrefresh.layout.p288a.RefreshFooter;
import com.scwang.smartrefresh.layout.p288a.RefreshLayout;
import com.scwang.smartrefresh.layout.p290c.DensityUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes2.dex */
public class BallPulseFooter extends InternalAbstract implements RefreshFooter {

    /* renamed from: a */
    public static final int f29825a = 50;

    /* renamed from: b */
    protected boolean f29826b;

    /* renamed from: c */
    protected boolean f29827c;

    /* renamed from: d */
    protected Paint f29828d;

    /* renamed from: e */
    protected int f29829e;

    /* renamed from: f */
    protected int f29830f;

    /* renamed from: g */
    protected float f29831g;

    /* renamed from: h */
    protected float[] f29832h;

    /* renamed from: i */
    protected boolean f29833i;

    /* renamed from: j */
    protected ArrayList<ValueAnimator> f29834j;

    /* renamed from: k */
    protected Map<ValueAnimator, ValueAnimator.AnimatorUpdateListener> f29835k;

    @Override // com.scwang.smartrefresh.layout.p288a.RefreshFooter
    /* renamed from: a */
    public boolean mo5835a(boolean z) {
        return false;
    }

    public BallPulseFooter(@NonNull Context context) {
        this(context, null);
    }

    public BallPulseFooter(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BallPulseFooter(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i) {
        super(context, attributeSet, i);
        this.f29829e = -1118482;
        this.f29830f = -1615546;
        this.f29832h = new float[]{1.0f, 1.0f, 1.0f};
        this.f29833i = false;
        this.f29835k = new HashMap();
        setMinimumHeight(DensityUtil.m5885a(60.0f));
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5598R.styleable.BallPulseFooter);
        this.f29828d = new Paint();
        this.f29828d.setColor(-1);
        this.f29828d.setStyle(Paint.Style.FILL);
        this.f29828d.setAntiAlias(true);
        this.f29937B = SpinnerStyle.Translate;
        this.f29937B = SpinnerStyle.values()[obtainStyledAttributes.getInt(C5598R.styleable.BallPulseFooter_srlClassicsSpinnerStyle, this.f29937B.ordinal())];
        if (obtainStyledAttributes.hasValue(C5598R.styleable.BallPulseFooter_srlNormalColor)) {
            m5866a(obtainStyledAttributes.getColor(C5598R.styleable.BallPulseFooter_srlNormalColor, 0));
        }
        if (obtainStyledAttributes.hasValue(C5598R.styleable.BallPulseFooter_srlAnimatingColor)) {
            m5864b(obtainStyledAttributes.getColor(C5598R.styleable.BallPulseFooter_srlAnimatingColor, 0));
        }
        obtainStyledAttributes.recycle();
        this.f29831g = DensityUtil.m5885a(4.0f);
        this.f29834j = new ArrayList<>();
        int[] iArr = {120, PsExtractor.f15103i, 360};
        for (final int i2 = 0; i2 < 3; i2++) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.3f, 1.0f);
            ofFloat.setDuration(750L);
            ofFloat.setRepeatCount(-1);
            ofFloat.setTarget(Integer.valueOf(i2));
            ofFloat.setStartDelay(iArr[i2]);
            this.f29835k.put(ofFloat, new ValueAnimator.AnimatorUpdateListener() { // from class: com.scwang.smartrefresh.layout.footer.BallPulseFooter.1
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    BallPulseFooter.this.f29832h[i2] = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    this.postInvalidate();
                }
            });
            this.f29834j.add(ofFloat);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.f29834j != null) {
            for (int i = 0; i < this.f29834j.size(); i++) {
                this.f29834j.get(i).cancel();
                this.f29834j.get(i).removeAllListeners();
                this.f29834j.get(i).removeAllUpdateListeners();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        int width = getWidth();
        int height = getHeight();
        float f = this.f29831g;
        float min = (Math.min(width, height) - (f * 2.0f)) / 6.0f;
        float f2 = 2.0f * min;
        float f3 = (width / 2) - (f + f2);
        float f4 = height / 2;
        for (int i = 0; i < 3; i++) {
            canvas.save();
            float f5 = i;
            canvas.translate((f2 * f5) + f3 + (this.f29831g * f5), f4);
            float[] fArr = this.f29832h;
            canvas.scale(fArr[i], fArr[i]);
            canvas.drawCircle(0.0f, 0.0f, min, this.f29828d);
            canvas.restore();
        }
        super.dispatchDraw(canvas);
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.p288a.RefreshInternal
    /* renamed from: b */
    public void mo5806b(@NonNull RefreshLayout jVar, int i, int i2) {
        if (!this.f29833i) {
            for (int i3 = 0; i3 < this.f29834j.size(); i3++) {
                ValueAnimator valueAnimator = this.f29834j.get(i3);
                ValueAnimator.AnimatorUpdateListener animatorUpdateListener = this.f29835k.get(valueAnimator);
                if (animatorUpdateListener != null) {
                    valueAnimator.addUpdateListener(animatorUpdateListener);
                }
                valueAnimator.start();
            }
            this.f29833i = true;
            this.f29828d.setColor(this.f29830f);
        }
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.p288a.RefreshInternal
    /* renamed from: a */
    public int mo5811a(@NonNull RefreshLayout jVar, boolean z) {
        ArrayList<ValueAnimator> arrayList = this.f29834j;
        if (arrayList != null && this.f29833i) {
            this.f29833i = false;
            this.f29832h = new float[]{1.0f, 1.0f, 1.0f};
            Iterator<ValueAnimator> it = arrayList.iterator();
            while (it.hasNext()) {
                ValueAnimator next = it.next();
                if (next != null) {
                    next.removeAllUpdateListeners();
                    next.end();
                }
            }
        }
        this.f29828d.setColor(this.f29829e);
        return 0;
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.p288a.RefreshInternal
    @Deprecated
    public void setPrimaryColors(@ColorInt int... iArr) {
        if (!this.f29827c && iArr.length > 1) {
            m5864b(iArr[0]);
            this.f29827c = false;
        }
        if (!this.f29826b) {
            if (iArr.length > 1) {
                m5866a(iArr[1]);
            } else if (iArr.length > 0) {
                m5866a(ColorUtils.m35763a(-1711276033, iArr[0]));
            }
            this.f29826b = false;
        }
    }

    /* renamed from: a */
    public BallPulseFooter m5865a(SpinnerStyle spinnerStyle) {
        this.f29937B = spinnerStyle;
        return this;
    }

    /* renamed from: a */
    public BallPulseFooter m5866a(@ColorInt int i) {
        this.f29829e = i;
        this.f29826b = true;
        if (!this.f29833i) {
            this.f29828d.setColor(i);
        }
        return this;
    }

    /* renamed from: b */
    public BallPulseFooter m5864b(@ColorInt int i) {
        this.f29830f = i;
        this.f29827c = true;
        if (this.f29833i) {
            this.f29828d.setColor(i);
        }
        return this;
    }
}
