package com.qq.ssw.widgets;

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
import tencent.p236gq.C2213b;
import tencent.p236gq.ShimmerViewHelper;
import tencent.p314jb.C2640a;

/* renamed from: com.qq.ssw.widgets.LauncherIconView */
/* loaded from: classes.dex */
public class LauncherIconView extends AppCompatImageView {

    /* renamed from: u */
    public static final /* synthetic */ int f3186u = 0;

    /* renamed from: c */
    public ShimmerViewHelper f3187c;

    /* renamed from: d */
    public float f3188d;

    /* renamed from: e */
    public int f3189e;

    /* renamed from: f */
    public int f3190f;

    /* renamed from: g */
    public int f3191g;

    /* renamed from: h */
    public float f3192h;

    /* renamed from: i */
    public float f3193i;

    /* renamed from: j */
    public int f3194j;

    /* renamed from: k */
    public float f3195k;

    /* renamed from: l */
    public float f3196l;

    /* renamed from: m */
    public boolean f3197m;

    /* renamed from: n */
    public boolean f3198n;

    /* renamed from: o */
    public long f3199o;

    /* renamed from: p */
    public Paint f3200p;

    /* renamed from: q */
    public Paint f3201q;

    /* renamed from: r */
    public RectF f3202r;

    /* renamed from: s */
    public ValueAnimator f3203s;

    /* renamed from: t */
    public ValueAnimator f3204t;

    /* renamed from: com.qq.ssw.widgets.LauncherIconView$a */
    /* loaded from: classes.dex */
    public class C0543a implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        public final /* synthetic */ boolean f3205a;

        public C0543a(boolean z) {
            this.f3205a = z;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            LauncherIconView.this.f3188d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            LauncherIconView launcherIconView = LauncherIconView.this;
            float f = launcherIconView.f3188d;
            if (0.0f < f && f < 100.0f) {
                launcherIconView.invalidate();
            } else if (f == 100.0f && !this.f3205a) {
                launcherIconView.m11350e();
            }
        }
    }

    /* renamed from: com.qq.ssw.widgets.LauncherIconView$b */
    /* loaded from: classes.dex */
    public class C0544b implements ValueAnimator.AnimatorUpdateListener {
        public C0544b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            LauncherIconView launcherIconView = LauncherIconView.this;
            launcherIconView.f3198n = true;
            launcherIconView.f3196l = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            LauncherIconView.this.invalidate();
        }
    }

    /* renamed from: com.qq.ssw.widgets.LauncherIconView$c */
    /* loaded from: classes.dex */
    public class C0545c extends AnimatorListenerAdapter {
        public C0545c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            super.onAnimationCancel(animator);
            LauncherIconView.this.f3198n = false;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            LauncherIconView.this.f3198n = false;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            LauncherIconView.this.f3198n = true;
        }
    }

    public LauncherIconView(Context context) {
        super(context);
        m11352c(context, null);
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: c */
    public final void m11352c(Context context, AttributeSet attributeSet) {
        this.f3199o = getContext().getResources().getInteger(17694721);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2640a.f11762c);
        try {
            this.f3188d = obtainStyledAttributes.getInteger(2, 0);
            this.f3191g = obtainStyledAttributes.getDimensionPixelOffset(4, 8);
            this.f3192h = obtainStyledAttributes.getDimensionPixelOffset(3, 0);
            this.f3197m = obtainStyledAttributes.getBoolean(0, false);
            this.f3194j = obtainStyledAttributes.getColor(1, Color.argb(180, 0, 0, 0));
            Paint paint = new Paint();
            this.f3201q = paint;
            paint.setColor(this.f3194j);
            this.f3201q.setAntiAlias(true);
            Paint paint2 = new Paint();
            this.f3200p = paint2;
            paint2.setColor(-1);
            obtainStyledAttributes.recycle();
            this.f3187c = new ShimmerViewHelper(this, this.f3200p, attributeSet);
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    /* renamed from: d */
    public void m11351d(int i, boolean z) {
        int min = Math.min(Math.max(i, 0), 100);
        float f = min;
        if (Math.abs(f - this.f3188d) > 5.0f && z) {
            float f2 = this.f3188d;
            if (f2 == 0.0f) {
                ValueAnimator valueAnimator = this.f3203s;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.f3191g);
                this.f3203s = ofFloat;
                ofFloat.setInterpolator(new DecelerateInterpolator());
                this.f3203s.setDuration(getContext().getResources().getInteger(17694720));
                this.f3203s.addUpdateListener(new tencent.p236gq.LauncherIconView(this));
                this.f3203s.addListener(new C2213b(this, min));
                this.f3203s.start();
                return;
            }
            m11349f(f2, f);
        } else if (min != 100 || !z) {
            this.f3188d = f;
            if (f == 0.0f) {
                this.f3193i = 0.0f;
            }
            invalidate();
        } else {
            this.f3188d = 100.0f;
            m11350e();
        }
    }

    /* renamed from: e */
    public final void m11350e() {
        ValueAnimator valueAnimator = this.f3204t;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.f3195k);
        ofFloat.setInterpolator(new DecelerateInterpolator());
        ofFloat.setDuration(this.f3199o);
        ofFloat.addUpdateListener(new C0544b());
        ofFloat.addListener(new C0545c());
        ofFloat.start();
    }

    /* renamed from: f */
    public final void m11349f(float f, float f2) {
        ValueAnimator valueAnimator = this.f3204t;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        boolean z = f > f2;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, f2);
        this.f3204t = ofFloat;
        ofFloat.setInterpolator(new DecelerateInterpolator());
        this.f3204t.setDuration(this.f3199o);
        this.f3204t.addUpdateListener(new C0543a(z));
        this.f3204t.start();
    }

    public float getGradientX() {
        return this.f3187c.f10000c;
    }

    public int getMaskColor() {
        return this.f3194j;
    }

    public int getPrimaryColor() {
        return this.f3187c.f10003f;
    }

    public int getProgress() {
        return (int) this.f3188d;
    }

    public float getRadius() {
        return this.f3192h;
    }

    public int getReflectionColor() {
        return this.f3187c.f10004g;
    }

    public int getStrokeWidth() {
        return this.f3191g;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        int i;
        int i2;
        ShimmerViewHelper cVar = this.f3187c;
        if (cVar != null) {
            if (cVar.f10005h) {
                if (cVar.f9999b.getShader() == null) {
                    cVar.f9999b.setShader(cVar.f10001d);
                }
                cVar.f10002e.setTranslate(cVar.f10000c * 2.0f, 0.0f);
                cVar.f10001d.setLocalMatrix(cVar.f10002e);
            } else {
                cVar.f9999b.setShader(null);
            }
        }
        super.onDraw(canvas);
        int saveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null, 31);
        if (this.f3190f == 0) {
            this.f3190f = getWidth();
        }
        if (this.f3189e == 0) {
            this.f3189e = getHeight();
        }
        if (!(this.f3190f == 0 || (i2 = this.f3189e) == 0)) {
            if (this.f3192h == 0.0f) {
                this.f3192h = Math.min(i, i2) / 4.0f;
            }
            if (this.f3195k == 0.0f) {
                int i3 = this.f3190f;
                int i4 = this.f3189e;
                this.f3195k = (float) (Math.sqrt((i4 * i4) + (i3 * i3)) * 0.5d);
            }
            if (this.f3202r == null) {
                float f = this.f3190f / 2.0f;
                float f2 = this.f3192h;
                float f3 = this.f3191g;
                float f4 = this.f3189e / 2.0f;
                this.f3202r = new RectF((f - f2) + f3, (f4 - f2) + f3, (f + f2) - f3, (f4 + f2) - f3);
            }
        }
        if (this.f3188d < 100.0f) {
            canvas.drawRect(0.0f, 0.0f, this.f3190f, this.f3189e, this.f3201q);
            if (this.f3188d == 0.0f) {
                this.f3201q.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                canvas.drawCircle(this.f3190f / 2.0f, this.f3189e / 2.0f, this.f3192h, this.f3201q);
                this.f3201q.setXfermode(null);
                canvas.drawCircle(this.f3190f / 2.0f, this.f3189e / 2.0f, this.f3192h - this.f3193i, this.f3201q);
            } else {
                this.f3201q.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                canvas.drawCircle(this.f3190f / 2.0f, this.f3189e / 2.0f, this.f3192h, this.f3201q);
                this.f3201q.setXfermode(null);
                RectF rectF = this.f3202r;
                float f5 = this.f3188d * 3.6f;
                canvas.drawArc(rectF, f5 - 90.0f, 360.0f - f5, true, this.f3201q);
            }
        }
        if (this.f3198n) {
            canvas.drawRect(0.0f, 0.0f, this.f3190f, this.f3189e, this.f3201q);
            this.f3201q.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
            canvas.drawCircle(this.f3190f / 2.0f, this.f3189e / 2.0f, this.f3192h + this.f3196l, this.f3201q);
            this.f3201q.setXfermode(null);
        }
        canvas.restoreToCount(saveLayer);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.f3197m) {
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
        ShimmerViewHelper cVar = this.f3187c;
        if (cVar != null) {
            cVar.m8392a();
            if (!cVar.f10006i) {
                cVar.f10006i = true;
                ShimmerViewHelper.AbstractC2214a aVar = cVar.f10007j;
                if (aVar != null) {
                    aVar.m8391a(cVar.f9998a);
                }
            }
        }
    }

    public void setAnimationSetupCallback(ShimmerViewHelper.AbstractC2214a aVar) {
        this.f3187c.f10007j = aVar;
    }

    public void setGradientX(float f) {
        ShimmerViewHelper cVar = this.f3187c;
        cVar.f10000c = f;
        cVar.f9998a.invalidate();
    }

    public void setMaskColor(int i) {
        this.f3194j = i;
        this.f3201q.setColor(i);
        invalidate();
    }

    public void setPrimaryColor(int i) {
        ShimmerViewHelper cVar = this.f3187c;
        cVar.f10003f = i;
        if (cVar.f10006i) {
            cVar.m8392a();
        }
    }

    public void setProgress(int i) {
        m11351d(i, true);
    }

    public void setRadius(float f) {
        this.f3192h = f;
        this.f3202r = null;
        invalidate();
    }

    public void setReflectionColor(int i) {
        ShimmerViewHelper cVar = this.f3187c;
        cVar.f10004g = i;
        if (cVar.f10006i) {
            cVar.m8392a();
        }
    }

    public void setShimmering(boolean z) {
        this.f3187c.f10005h = z;
    }

    public void setStrokeWidth(int i) {
        this.f3191g = i;
        this.f3202r = null;
        invalidate();
    }

    public LauncherIconView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m11352c(context, attributeSet);
    }

    public LauncherIconView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m11352c(context, attributeSet);
    }
}
