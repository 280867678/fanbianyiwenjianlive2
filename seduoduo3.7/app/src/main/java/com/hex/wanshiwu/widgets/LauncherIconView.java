package com.hex.wanshiwu.widgets;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import androidx.appcompat.widget.AppCompatImageView;
import com.hex.wanshiwu.widgets.ShimmerViewHelper;
import us.ljj.vip01.C5413R;

/* loaded from: classes2.dex */
public class LauncherIconView extends AppCompatImageView implements ShimmerViewBase {

    /* renamed from: c */
    public ShimmerViewHelper f32402c;

    /* renamed from: d */
    public float f32403d;

    /* renamed from: e */
    public int f32404e;

    /* renamed from: f */
    public int f32405f;

    /* renamed from: g */
    public int f32406g;

    /* renamed from: h */
    public float f32407h;

    /* renamed from: i */
    public float f32408i;

    /* renamed from: j */
    public int f32409j;

    /* renamed from: k */
    public float f32410k;

    /* renamed from: l */
    public float f32411l;

    /* renamed from: m */
    public boolean f32412m;

    /* renamed from: n */
    public boolean f32413n;

    /* renamed from: o */
    public long f32414o;

    /* renamed from: p */
    public Paint f32415p;

    /* renamed from: q */
    public Paint f32416q;

    /* renamed from: r */
    public RectF f32417r;

    /* renamed from: s */
    public ValueAnimator f32418s;

    /* renamed from: t */
    public ValueAnimator f32419t;

    public LauncherIconView(Context context) {
        super(context);
        m8784a(context, (AttributeSet) null);
    }

    /* renamed from: d */
    public final void m8772d(Canvas canvas) {
        canvas.drawRect(0.0f, 0.0f, this.f32405f, this.f32404e, this.f32416q);
        this.f32416q.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        canvas.drawCircle(this.f32405f / 2.0f, this.f32404e / 2.0f, this.f32407h + this.f32411l, this.f32416q);
        this.f32416q.setXfermode(null);
    }

    public float getGradientX() {
        return this.f32402c.m8763a();
    }

    public int getMaskColor() {
        return this.f32409j;
    }

    public int getPrimaryColor() {
        return this.f32402c.m8757b();
    }

    public int getProgress() {
        return (int) this.f32403d;
    }

    public float getRadius() {
        return this.f32407h;
    }

    public int getReflectionColor() {
        return this.f32402c.m8755c();
    }

    public int getStrokeWidth() {
        return this.f32406g;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        ShimmerViewHelper shimmerViewHelper = this.f32402c;
        if (shimmerViewHelper != null) {
            shimmerViewHelper.m8754d();
        }
        super.onDraw(canvas);
        int saveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null, 31);
        m8788a();
        if (this.f32403d < 100.0f) {
            m8783a(canvas);
            if (this.f32403d == 0.0f) {
                m8775c(canvas);
            } else {
                m8778b(canvas);
            }
        }
        if (this.f32413n) {
            m8772d(canvas);
        }
        canvas.restoreToCount(saveLayer);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.f32412m) {
            int size = View.MeasureSpec.getSize(i);
            if (size == 0) {
                size = View.MeasureSpec.getSize(i2);
            }
            setMeasuredDimension(size, size);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        ShimmerViewHelper shimmerViewHelper = this.f32402c;
        if (shimmerViewHelper != null) {
            shimmerViewHelper.m8753e();
        }
    }

    public void setAnimationSetupCallback(ShimmerViewHelper.AnimationSetupCallback animationSetupCallback) {
        this.f32402c.m8759a(animationSetupCallback);
    }

    public void setGradientX(float f) {
        this.f32402c.m8762a(f);
    }

    public void setMaskColor(int i) {
        this.f32409j = i;
        this.f32416q.setColor(this.f32409j);
        invalidate();
    }

    public void setPrimaryColor(int i) {
        this.f32402c.m8761a(i);
    }

    public void setProgress(int i) {
        m8785a(i, true);
    }

    public void setRadius(float f) {
        this.f32407h = f;
        this.f32417r = null;
        invalidate();
    }

    public void setReflectionColor(int i) {
        this.f32402c.m8756b(i);
    }

    @Override // com.hex.wanshiwu.widgets.ShimmerViewBase
    public void setShimmering(boolean z) {
        this.f32402c.m8758a(z);
    }

    public void setStrokeWidth(int i) {
        this.f32406g = i;
        this.f32417r = null;
        invalidate();
    }

    /* renamed from: c */
    public final void m8775c(Canvas canvas) {
        this.f32416q.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        canvas.drawCircle(this.f32405f / 2.0f, this.f32404e / 2.0f, this.f32407h, this.f32416q);
        this.f32416q.setXfermode(null);
        canvas.drawCircle(this.f32405f / 2.0f, this.f32404e / 2.0f, this.f32407h - this.f32408i, this.f32416q);
    }

    public LauncherIconView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m8784a(context, attributeSet);
    }

    /* renamed from: b */
    public final void m8778b(Canvas canvas) {
        this.f32416q.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        canvas.drawCircle(this.f32405f / 2.0f, this.f32404e / 2.0f, this.f32407h, this.f32416q);
        this.f32416q.setXfermode(null);
        RectF rectF = this.f32417r;
        float f = this.f32403d;
        canvas.drawArc(rectF, (-90.0f) + (f * 3.6f), 360.0f - (f * 3.6f), true, this.f32416q);
    }

    public LauncherIconView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m8784a(context, attributeSet);
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: a */
    public final void m8784a(Context context, AttributeSet attributeSet) {
        this.f32414o = getContext().getResources().getInteger(17694721);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5413R.styleable.ProgressImageView);
        try {
            this.f32403d = obtainStyledAttributes.getInteger(2, 0);
            this.f32406g = obtainStyledAttributes.getDimensionPixelOffset(4, 8);
            this.f32407h = obtainStyledAttributes.getDimensionPixelOffset(3, 0);
            this.f32412m = obtainStyledAttributes.getBoolean(0, false);
            this.f32409j = obtainStyledAttributes.getColor(1, Color.argb(180, 0, 0, 0));
            this.f32416q = new Paint();
            this.f32416q.setColor(this.f32409j);
            this.f32416q.setAntiAlias(true);
            this.f32415p = new Paint();
            this.f32415p.setColor(-1);
            obtainStyledAttributes.recycle();
            this.f32402c = new ShimmerViewHelper(this, this.f32415p, attributeSet);
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    /* renamed from: d */
    public final void m8773d() {
        ValueAnimator valueAnimator = this.f32419t;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.f32410k);
        ofFloat.setInterpolator(new DecelerateInterpolator());
        ofFloat.setDuration(this.f32414o);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.hex.wanshiwu.widgets.LauncherIconView.4
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                LauncherIconView.this.f32413n = true;
                LauncherIconView.this.f32411l = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                LauncherIconView.this.invalidate();
            }
        });
        ofFloat.addListener(new AnimatorListenerAdapter() { // from class: com.hex.wanshiwu.widgets.LauncherIconView.5
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                super.onAnimationCancel(animator);
                LauncherIconView.this.f32413n = false;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                LauncherIconView.this.f32413n = false;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                super.onAnimationStart(animator);
                LauncherIconView.this.f32413n = true;
            }
        });
        ofFloat.start();
    }

    /* renamed from: a */
    public final void m8788a() {
        int i;
        if (this.f32405f == 0) {
            this.f32405f = getWidth();
        }
        if (this.f32404e == 0) {
            this.f32404e = getHeight();
        }
        int i2 = this.f32405f;
        if (i2 != 0 && (i = this.f32404e) != 0) {
            if (this.f32407h == 0.0f) {
                this.f32407h = Math.min(i2, i) / 4.0f;
            }
            if (this.f32410k == 0.0f) {
                int i3 = this.f32405f;
                int i4 = this.f32404e;
                this.f32410k = (float) (Math.sqrt((i3 * i3) + (i4 * i4)) * 0.5d);
            }
            if (this.f32417r == null) {
                int i5 = this.f32405f;
                float f = this.f32407h;
                int i6 = this.f32406g;
                int i7 = this.f32404e;
                this.f32417r = new RectF(((i5 / 2.0f) - f) + i6, ((i7 / 2.0f) - f) + i6, ((i5 / 2.0f) + f) - i6, ((i7 / 2.0f) + f) - i6);
            }
        }
    }

    /* renamed from: a */
    public final void m8783a(Canvas canvas) {
        canvas.drawRect(0.0f, 0.0f, this.f32405f, this.f32404e, this.f32416q);
    }

    /* renamed from: a */
    public final void m8786a(final int i) {
        ValueAnimator valueAnimator = this.f32418s;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.f32418s = ValueAnimator.ofFloat(0.0f, this.f32406g);
        this.f32418s.setInterpolator(new DecelerateInterpolator());
        this.f32418s.setDuration(getContext().getResources().getInteger(17694720));
        this.f32418s.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.hex.wanshiwu.widgets.LauncherIconView.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                LauncherIconView.this.f32408i = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                LauncherIconView.this.invalidate();
            }
        });
        this.f32418s.addListener(new AnimatorListenerAdapter() { // from class: com.hex.wanshiwu.widgets.LauncherIconView.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                super.onAnimationCancel(animator);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                int i2 = i;
                if (i2 > 0) {
                    LauncherIconView.this.m8787a(0.0f, i2);
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                super.onAnimationStart(animator);
            }
        });
        this.f32418s.start();
    }

    /* renamed from: a */
    public final void m8787a(float f, float f2) {
        ValueAnimator valueAnimator = this.f32419t;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        final boolean z = f > f2;
        this.f32419t = ValueAnimator.ofFloat(f, f2);
        this.f32419t.setInterpolator(new DecelerateInterpolator());
        this.f32419t.setDuration(this.f32414o);
        this.f32419t.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.hex.wanshiwu.widgets.LauncherIconView.3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                LauncherIconView.this.f32403d = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                if (0.0f < LauncherIconView.this.f32403d && LauncherIconView.this.f32403d < 100.0f) {
                    LauncherIconView.this.invalidate();
                } else if (LauncherIconView.this.f32403d == 100.0f && !z) {
                    LauncherIconView.this.m8773d();
                }
            }
        });
        this.f32419t.start();
    }

    /* renamed from: a */
    public void m8785a(int i, boolean z) {
        int min = Math.min(Math.max(i, 0), 100);
        float f = min;
        if (Math.abs(f - this.f32403d) > 5.0f && z) {
            float f2 = this.f32403d;
            if (f2 == 0.0f) {
                m8786a(min);
            } else {
                m8787a(f2, f);
            }
        } else if (min != 100 || !z) {
            this.f32403d = f;
            if (this.f32403d == 0.0f) {
                this.f32408i = 0.0f;
            }
            invalidate();
        } else {
            this.f32403d = 100.0f;
            m8773d();
        }
    }
}
