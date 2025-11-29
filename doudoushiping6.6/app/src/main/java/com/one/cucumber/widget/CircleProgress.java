package com.one.cucumber.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0237k;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import com.one.cucumber.C8607R;

/* loaded from: classes4.dex */
public class CircleProgress extends View {

    /* renamed from: a */
    private static final String f36967a = "CircleProgress";

    /* renamed from: b */
    private static final long f36968b = 400;

    /* renamed from: c */
    private final Paint f36969c;

    /* renamed from: d */
    private final Paint f36970d;

    /* renamed from: e */
    private boolean f36971e;

    /* renamed from: f */
    private float f36972f;

    /* renamed from: g */
    private int f36973g;

    /* renamed from: h */
    private int f36974h;

    /* renamed from: i */
    private int f36975i;

    /* renamed from: j */
    private final RectF f36976j;

    /* renamed from: k */
    private ValueAnimator f36977k;

    public CircleProgress(Context context) {
        this(context, null, 0);
    }

    public CircleProgress(Context context, @AbstractC0209ag AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CircleProgress(Context context, @AbstractC0209ag AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f36969c = new Paint(1);
        this.f36970d = new Paint(1);
        this.f36971e = true;
        this.f36972f = 0.0f;
        this.f36973g = 0;
        this.f36974h = -16711936;
        this.f36975i = -1;
        this.f36976j = new RectF();
        float applyDimension = TypedValue.applyDimension(2, 12.0f, getResources().getDisplayMetrics());
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C8607R.styleable.CircleProgress);
            this.f36974h = obtainStyledAttributes.getColor(C8607R.styleable.CircleProgress_progressCircleColor, this.f36974h);
            this.f36975i = obtainStyledAttributes.getColor(C8607R.styleable.CircleProgress_circleColor, this.f36975i);
            this.f36972f = obtainStyledAttributes.getDimension(C8607R.styleable.CircleProgress_circleWidth, 0.0f);
            this.f36969c.setStrokeWidth(this.f36972f);
            this.f36970d.setColor(obtainStyledAttributes.getColor(C8607R.styleable.CircleProgress_textColor, this.f36975i));
            this.f36970d.setTextSize(obtainStyledAttributes.getDimension(C8607R.styleable.CircleProgress_textSize, applyDimension));
            this.f36971e = obtainStyledAttributes.getBoolean(C8607R.styleable.CircleProgress_showProgressText, this.f36971e);
            obtainStyledAttributes.recycle();
        } else {
            this.f36970d.setColor(this.f36975i);
            this.f36970d.setTextSize(applyDimension);
        }
        this.f36969c.setStyle(Paint.Style.STROKE);
        this.f36970d.setTextAlign(Paint.Align.CENTER);
        if (isInEditMode()) {
            this.f36973g = 30;
        }
    }

    @Override // android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int width = getWidth();
        int height = getHeight();
        if (width > 0 && height > 0) {
            float min = Math.min((width - getPaddingStart()) - getPaddingEnd(), (height - getPaddingTop()) - getPaddingBottom());
            float paddingEnd = ((width - getPaddingEnd()) + getPaddingStart()) / 2.0f;
            float paddingBottom = ((height - getPaddingBottom()) + getPaddingTop()) / 2.0f;
            if (this.f36972f <= 0.0f) {
                this.f36972f = 0.05f * min;
                this.f36969c.setStrokeWidth(this.f36972f);
            }
            float f = (min - this.f36972f) / 2.0f;
            this.f36976j.set(paddingEnd - f, paddingBottom - f, paddingEnd + f, paddingBottom + f);
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        try {
            int i = this.f36973g;
            this.f36969c.setColor(this.f36975i);
            canvas.drawCircle(this.f36976j.centerX(), this.f36976j.centerY(), this.f36976j.width() / 2.0f, this.f36969c);
            if (i > 0) {
                this.f36969c.setColor(this.f36974h);
                canvas.drawArc(this.f36976j, -90.0f, i * 3.6f, false, this.f36969c);
            }
            if (this.f36971e) {
                Paint.FontMetrics fontMetrics = this.f36970d.getFontMetrics();
                canvas.drawText(i + "%", this.f36976j.centerX(), this.f36976j.centerY() - ((fontMetrics.top + fontMetrics.bottom) / 2.0f), this.f36970d);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public void m35589a(boolean z) {
        this.f36971e = z;
        invalidate();
    }

    public void setTextSize(float f) {
        this.f36970d.setTextSize(f);
        invalidate();
    }

    public void setTextColor(@AbstractC0237k int i) {
        this.f36970d.setColor(i);
        invalidate();
    }

    public int getProgress() {
        return this.f36973g;
    }

    public void setProgress(int i) {
        m35594a();
        int a = m35593a(i);
        if (a != this.f36973g) {
            this.f36973g = a;
            postInvalidate();
        }
    }

    public void setProgressSmoothly(int i) {
        setProgressSmoothly(0, i, 0L);
    }

    public void setProgressSmoothly(int i, int i2, long j) {
        if (i == i2) {
            setProgress(i);
            return;
        }
        int a = m35593a(i);
        int a2 = m35593a(i2);
        if (j <= 0) {
            j = (Math.abs(a2 - a) * f36968b) / 100;
        }
        if (j < 50) {
            setProgress(a2);
        } else {
            m35592a(a, a2, j);
        }
    }

    public void setProgressColor(@AbstractC0237k int i) {
        this.f36974h = i;
        invalidate();
    }

    public void setCircleColor(@AbstractC0237k int i) {
        this.f36975i = i;
        invalidate();
    }

    public void setCircleWidth(float f) {
        if (!this.f36976j.isEmpty()) {
            float f2 = (-this.f36972f) / 2.0f;
            this.f36976j.inset(f2, f2);
            float f3 = f / 2.0f;
            this.f36976j.inset(f3, f3);
        }
        this.f36972f = f;
        this.f36969c.setStrokeWidth(this.f36972f);
        invalidate();
    }

    /* renamed from: a */
    private int m35593a(int i) {
        return Math.min(100, Math.max(i, 0));
    }

    /* renamed from: a */
    private void m35594a() {
        ValueAnimator valueAnimator = this.f36977k;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f36977k = null;
        }
    }

    /* renamed from: a */
    private void m35592a(int i, int i2, long j) {
        m35594a();
        this.f36977k = ValueAnimator.ofInt(i, i2);
        this.f36977k.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.one.cucumber.widget.-$$Lambda$CircleProgress$_lm0d_rWp4uhRQ41LrfPAVDUzJs
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                CircleProgress.this.m35591a(valueAnimator);
            }
        });
        this.f36977k.addListener(new AnimatorListenerAdapter() { // from class: com.one.cucumber.widget.CircleProgress.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                CircleProgress.this.f36977k = null;
            }
        });
        this.f36977k.setDuration(j);
        this.f36977k.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m35591a(ValueAnimator valueAnimator) {
        int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        if (this.f36973g != intValue) {
            this.f36973g = intValue;
            postInvalidate();
        }
    }
}
