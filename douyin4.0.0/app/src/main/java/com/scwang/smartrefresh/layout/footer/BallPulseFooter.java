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
import com.google.android.exoplayer2.extractor.p188ts.PsExtractor;
import com.scwang.smartrefresh.layout.C6668R;
import com.scwang.smartrefresh.layout.constant.SpinnerStyle;
import com.scwang.smartrefresh.layout.internal.InternalAbstract;
import com.scwang.smartrefresh.layout.p317a.RefreshFooter;
import com.scwang.smartrefresh.layout.p317a.RefreshLayout;
import com.scwang.smartrefresh.layout.p319c.C6692b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes2.dex */
public class BallPulseFooter extends InternalAbstract implements RefreshFooter {

    /* renamed from: a */
    public static final int f33458a = 50;

    /* renamed from: b */
    protected boolean f33459b;

    /* renamed from: c */
    protected boolean f33460c;

    /* renamed from: d */
    protected Paint f33461d;

    /* renamed from: e */
    protected int f33462e;

    /* renamed from: f */
    protected int f33463f;

    /* renamed from: g */
    protected float f33464g;

    /* renamed from: h */
    protected float[] f33465h;

    /* renamed from: i */
    protected boolean f33466i;

    /* renamed from: j */
    protected ArrayList<ValueAnimator> f33467j;

    /* renamed from: k */
    protected Map<ValueAnimator, ValueAnimator.AnimatorUpdateListener> f33468k;

    @Override // com.scwang.smartrefresh.layout.p317a.RefreshFooter
    /* renamed from: a */
    public boolean mo5756a(boolean z) {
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
        this.f33462e = -1118482;
        this.f33463f = -1615546;
        this.f33465h = new float[]{1.0f, 1.0f, 1.0f};
        this.f33466i = false;
        this.f33468k = new HashMap();
        setMinimumHeight(C6692b.m5806a(60.0f));
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C6668R.styleable.BallPulseFooter);
        this.f33461d = new Paint();
        this.f33461d.setColor(-1);
        this.f33461d.setStyle(Paint.Style.FILL);
        this.f33461d.setAntiAlias(true);
        this.f33570B = SpinnerStyle.Translate;
        this.f33570B = SpinnerStyle.values()[obtainStyledAttributes.getInt(C6668R.styleable.BallPulseFooter_srlClassicsSpinnerStyle, this.f33570B.ordinal())];
        if (obtainStyledAttributes.hasValue(C6668R.styleable.BallPulseFooter_srlNormalColor)) {
            m5787a(obtainStyledAttributes.getColor(C6668R.styleable.BallPulseFooter_srlNormalColor, 0));
        }
        if (obtainStyledAttributes.hasValue(C6668R.styleable.BallPulseFooter_srlAnimatingColor)) {
            m5785b(obtainStyledAttributes.getColor(C6668R.styleable.BallPulseFooter_srlAnimatingColor, 0));
        }
        obtainStyledAttributes.recycle();
        this.f33464g = C6692b.m5806a(4.0f);
        this.f33467j = new ArrayList<>();
        int[] iArr = {120, PsExtractor.f17129i, 360};
        for (final int i2 = 0; i2 < 3; i2++) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.3f, 1.0f);
            ofFloat.setDuration(750L);
            ofFloat.setRepeatCount(-1);
            ofFloat.setTarget(Integer.valueOf(i2));
            ofFloat.setStartDelay(iArr[i2]);
            this.f33468k.put(ofFloat, new ValueAnimator.AnimatorUpdateListener() { // from class: com.scwang.smartrefresh.layout.footer.BallPulseFooter.1
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    BallPulseFooter.this.f33465h[i2] = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    this.postInvalidate();
                }
            });
            this.f33467j.add(ofFloat);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.f33467j != null) {
            for (int i = 0; i < this.f33467j.size(); i++) {
                this.f33467j.get(i).cancel();
                this.f33467j.get(i).removeAllListeners();
                this.f33467j.get(i).removeAllUpdateListeners();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        int width = getWidth();
        int height = getHeight();
        float f = this.f33464g;
        float min = (Math.min(width, height) - (f * 2.0f)) / 6.0f;
        float f2 = 2.0f * min;
        float f3 = (width / 2) - (f + f2);
        float f4 = height / 2;
        for (int i = 0; i < 3; i++) {
            canvas.save();
            float f5 = i;
            canvas.translate((f2 * f5) + f3 + (this.f33464g * f5), f4);
            float[] fArr = this.f33465h;
            canvas.scale(fArr[i], fArr[i]);
            canvas.drawCircle(0.0f, 0.0f, min, this.f33461d);
            canvas.restore();
        }
        super.dispatchDraw(canvas);
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.p317a.RefreshInternal
    /* renamed from: b */
    public void mo5727b(@NonNull RefreshLayout jVar, int i, int i2) {
        if (!this.f33466i) {
            for (int i3 = 0; i3 < this.f33467j.size(); i3++) {
                ValueAnimator valueAnimator = this.f33467j.get(i3);
                ValueAnimator.AnimatorUpdateListener animatorUpdateListener = this.f33468k.get(valueAnimator);
                if (animatorUpdateListener != null) {
                    valueAnimator.addUpdateListener(animatorUpdateListener);
                }
                valueAnimator.start();
            }
            this.f33466i = true;
            this.f33461d.setColor(this.f33463f);
        }
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.p317a.RefreshInternal
    /* renamed from: a */
    public int mo5732a(@NonNull RefreshLayout jVar, boolean z) {
        ArrayList<ValueAnimator> arrayList = this.f33467j;
        if (arrayList != null && this.f33466i) {
            this.f33466i = false;
            this.f33465h = new float[]{1.0f, 1.0f, 1.0f};
            Iterator<ValueAnimator> it = arrayList.iterator();
            while (it.hasNext()) {
                ValueAnimator next = it.next();
                if (next != null) {
                    next.removeAllUpdateListeners();
                    next.end();
                }
            }
        }
        this.f33461d.setColor(this.f33462e);
        return 0;
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.p317a.RefreshInternal
    @Deprecated
    public void setPrimaryColors(@ColorInt int... iArr) {
        if (!this.f33460c && iArr.length > 1) {
            m5785b(iArr[0]);
            this.f33460c = false;
        }
        if (!this.f33459b) {
            if (iArr.length > 1) {
                m5787a(iArr[1]);
            } else if (iArr.length > 0) {
                m5787a(ColorUtils.m39549a(-1711276033, iArr[0]));
            }
            this.f33459b = false;
        }
    }

    /* renamed from: a */
    public BallPulseFooter m5786a(SpinnerStyle spinnerStyle) {
        this.f33570B = spinnerStyle;
        return this;
    }

    /* renamed from: a */
    public BallPulseFooter m5787a(@ColorInt int i) {
        this.f33462e = i;
        this.f33459b = true;
        if (!this.f33466i) {
            this.f33461d.setColor(i);
        }
        return this;
    }

    /* renamed from: b */
    public BallPulseFooter m5785b(@ColorInt int i) {
        this.f33463f = i;
        this.f33460c = true;
        if (this.f33466i) {
            this.f33461d.setColor(i);
        }
        return this;
    }
}
