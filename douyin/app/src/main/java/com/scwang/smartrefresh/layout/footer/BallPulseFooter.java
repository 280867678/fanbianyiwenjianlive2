package com.scwang.smartrefresh.layout.footer;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.AttrRes;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.graphics.d;
import com.google.android.exoplayer2.extractor.ts.p;
import com.scwang.smartrefresh.layout.R;
import com.scwang.smartrefresh.layout.b.f;
import com.scwang.smartrefresh.layout.b.j;
import com.scwang.smartrefresh.layout.constant.SpinnerStyle;
import com.scwang.smartrefresh.layout.d.b;
import com.scwang.smartrefresh.layout.internal.InternalAbstract;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes2.dex */
public class BallPulseFooter extends InternalAbstract implements f {
    public static final int B0 = 50;
    protected Map<ValueAnimator, ValueAnimator.AnimatorUpdateListener> A0;
    protected boolean r0;
    protected boolean s0;
    protected Paint t0;
    protected int u0;
    protected int v0;
    protected float w0;
    protected float[] x0;
    protected boolean y0;
    protected ArrayList<ValueAnimator> z0;

    /* loaded from: classes2.dex */
    class a implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ int o0;
        final /* synthetic */ View p0;

        a(int i, View view) {
            this.o0 = i;
            this.p0 = view;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            BallPulseFooter.this.x0[this.o0] = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            this.p0.postInvalidate();
        }
    }

    public BallPulseFooter(@NonNull Context context) {
        this(context, null);
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.b.h
    public void a(@NonNull j jVar, int i, int i2) {
        if (!this.y0) {
            for (int i3 = 0; i3 < this.z0.size(); i3++) {
                ValueAnimator valueAnimator = this.z0.get(i3);
                ValueAnimator.AnimatorUpdateListener animatorUpdateListener = this.A0.get(valueAnimator);
                if (animatorUpdateListener != null) {
                    valueAnimator.addUpdateListener(animatorUpdateListener);
                }
                valueAnimator.start();
            }
            this.y0 = true;
            this.t0.setColor(this.v0);
        }
    }

    @Override // com.scwang.smartrefresh.layout.b.f
    public boolean a(boolean z) {
        return false;
    }

    public BallPulseFooter b(@ColorInt int i) {
        this.u0 = i;
        this.r0 = true;
        if (!this.y0) {
            this.t0.setColor(i);
        }
        return this;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        int width = getWidth();
        int height = getHeight();
        float f = this.w0;
        float min = (Math.min(width, height) - (f * 2.0f)) / 6.0f;
        float f2 = 2.0f * min;
        float f3 = (width / 2) - (f + f2);
        float f4 = height / 2;
        for (int i = 0; i < 3; i++) {
            canvas.save();
            float f5 = i;
            canvas.translate((f2 * f5) + f3 + (this.w0 * f5), f4);
            float[] fArr = this.x0;
            canvas.scale(fArr[i], fArr[i]);
            canvas.drawCircle(0.0f, 0.0f, min, this.t0);
            canvas.restore();
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.z0 != null) {
            for (int i = 0; i < this.z0.size(); i++) {
                this.z0.get(i).cancel();
                this.z0.get(i).removeAllListeners();
                this.z0.get(i).removeAllUpdateListeners();
            }
        }
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.b.h
    @Deprecated
    public void setPrimaryColors(@ColorInt int... iArr) {
        if (!this.s0 && iArr.length > 1) {
            a(iArr[0]);
            this.s0 = false;
        }
        if (!this.r0) {
            if (iArr.length > 1) {
                b(iArr[1]);
            } else if (iArr.length > 0) {
                b(d.c(-1711276033, iArr[0]));
            }
            this.r0 = false;
        }
    }

    public BallPulseFooter(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BallPulseFooter(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i) {
        super(context, attributeSet, i);
        this.u0 = -1118482;
        this.v0 = -1615546;
        this.x0 = new float[]{1.0f, 1.0f, 1.0f};
        this.y0 = false;
        this.A0 = new HashMap();
        setMinimumHeight(b.b(60.0f));
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.BallPulseFooter);
        this.t0 = new Paint();
        this.t0.setColor(-1);
        this.t0.setStyle(Paint.Style.FILL);
        this.t0.setAntiAlias(true);
        this.p0 = SpinnerStyle.Translate;
        this.p0 = SpinnerStyle.values()[obtainStyledAttributes.getInt(R.styleable.BallPulseFooter_srlClassicsSpinnerStyle, this.p0.ordinal())];
        if (obtainStyledAttributes.hasValue(R.styleable.BallPulseFooter_srlNormalColor)) {
            b(obtainStyledAttributes.getColor(R.styleable.BallPulseFooter_srlNormalColor, 0));
        }
        if (obtainStyledAttributes.hasValue(R.styleable.BallPulseFooter_srlAnimatingColor)) {
            a(obtainStyledAttributes.getColor(R.styleable.BallPulseFooter_srlAnimatingColor, 0));
        }
        obtainStyledAttributes.recycle();
        this.w0 = b.b(4.0f);
        this.z0 = new ArrayList<>();
        int[] iArr = {120, p.x, 360};
        for (int i2 = 0; i2 < 3; i2++) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.3f, 1.0f);
            ofFloat.setDuration(750L);
            ofFloat.setRepeatCount(-1);
            ofFloat.setTarget(Integer.valueOf(i2));
            ofFloat.setStartDelay(iArr[i2]);
            this.A0.put(ofFloat, new a(i2, this));
            this.z0.add(ofFloat);
        }
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.b.h
    public int a(@NonNull j jVar, boolean z) {
        ArrayList<ValueAnimator> arrayList = this.z0;
        if (arrayList != null && this.y0) {
            this.y0 = false;
            this.x0 = new float[]{1.0f, 1.0f, 1.0f};
            Iterator<ValueAnimator> it = arrayList.iterator();
            while (it.hasNext()) {
                ValueAnimator next = it.next();
                if (next != null) {
                    next.removeAllUpdateListeners();
                    next.end();
                }
            }
        }
        this.t0.setColor(this.u0);
        return 0;
    }

    public BallPulseFooter a(SpinnerStyle spinnerStyle) {
        this.p0 = spinnerStyle;
        return this;
    }

    public BallPulseFooter a(@ColorInt int i) {
        this.v0 = i;
        this.s0 = true;
        if (this.y0) {
            this.t0.setColor(i);
        }
        return this;
    }
}
