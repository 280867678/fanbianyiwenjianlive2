package com.slzhibo.library.p018ui.view.sticker.view;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.RadioButton;
import com.slzhibo.library.R$styleable;

/* renamed from: com.slzhibo.library.ui.view.sticker.view.IMGColorRadio */
/* loaded from: classes2.dex */
public class IMGColorRadio extends RadioButton implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: b */
    public int f8056b;

    /* renamed from: c */
    public int f8057c;

    /* renamed from: d */
    public float f8058d;

    /* renamed from: e */
    public ValueAnimator f8059e;

    /* renamed from: f */
    public Paint f8060f;

    public IMGColorRadio(Context context) {
        this(context, null, 0);
    }

    private ValueAnimator getAnimator() {
        if (this.f8059e == null) {
            this.f8059e = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.f8059e.addUpdateListener(this);
            this.f8059e.setDuration(200L);
            this.f8059e.setInterpolator(new AccelerateDecelerateInterpolator());
        }
        return this.f8059e;
    }

    /* renamed from: a */
    public final void m14405a(Context context, AttributeSet attributeSet, int i) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.IMGColorRadio);
        this.f8056b = obtainStyledAttributes.getColor(R$styleable.IMGColorRadio_image_color, -1);
        this.f8057c = obtainStyledAttributes.getColor(R$styleable.IMGColorRadio_image_stroke_color, -1);
        obtainStyledAttributes.recycle();
        setButtonDrawable((Drawable) null);
        this.f8060f.setColor(this.f8056b);
        this.f8060f.setStrokeWidth(5.0f);
    }

    /* renamed from: b */
    public final float m14404b(float f) {
        return f * ((this.f8058d * 0.29999995f) + 0.6f);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        float min = Math.min(width, height);
        canvas.save();
        this.f8060f.setColor(this.f8056b);
        this.f8060f.setStyle(Paint.Style.FILL);
        canvas.drawCircle(width, height, m14406a(min), this.f8060f);
        this.f8060f.setColor(this.f8057c);
        this.f8060f.setStyle(Paint.Style.STROKE);
        canvas.drawCircle(width, height, m14404b(min), this.f8060f);
        canvas.restore();
    }

    public int getColor() {
        return this.f8056b;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f8058d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        invalidate();
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z) {
        boolean z2 = z != isChecked();
        super.setChecked(z);
        if (z2) {
            ValueAnimator animator = getAnimator();
            if (z) {
                animator.start();
            } else {
                animator.reverse();
            }
        }
    }

    public void setColor(int i) {
        this.f8056b = i;
        this.f8060f.setColor(this.f8056b);
    }

    public IMGColorRadio(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f8056b = -1;
        this.f8057c = -1;
        this.f8058d = 0.0f;
        this.f8060f = new Paint(1);
        m14405a(context, attributeSet, 0);
    }

    public IMGColorRadio(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f8056b = -1;
        this.f8057c = -1;
        this.f8058d = 0.0f;
        this.f8060f = new Paint(1);
        m14405a(context, attributeSet, i);
    }

    /* renamed from: a */
    public final float m14406a(float f) {
        return f * ((this.f8058d * 0.120000005f) + 0.6f);
    }
}
