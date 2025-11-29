package com.slzhibo.library.p018ui.view.widget.progress;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.PathInterpolator;
import android.widget.LinearLayout;
import com.slzhibo.library.R$drawable;

/* renamed from: com.slzhibo.library.ui.view.widget.progress.AnimButtonLayout */
/* loaded from: classes2.dex */
public class AnimButtonLayout extends LinearLayout {

    /* renamed from: b */
    public AnimDownloadProgressButton f9172b;

    /* renamed from: c */
    public Drawable f9173c;

    /* renamed from: d */
    public TimeInterpolator f9174d;

    /* renamed from: e */
    public ValueAnimator f9175e;

    /* renamed from: f */
    public ValueAnimator f9176f;

    /* renamed from: g */
    public float f9177g;

    /* renamed from: h */
    public float f9178h;

    /* renamed from: i */
    public float f9179i;

    /* renamed from: j */
    public int f9180j;

    /* renamed from: k */
    public int f9181k;

    /* renamed from: l */
    public float f9182l = 1.0f;

    /* renamed from: com.slzhibo.library.ui.view.widget.progress.AnimButtonLayout$a */
    /* loaded from: classes2.dex */
    public class C2966a implements ValueAnimator.AnimatorUpdateListener {
        public C2966a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            AnimButtonLayout.this.f9182l = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            AnimButtonLayout.this.invalidate();
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.progress.AnimButtonLayout$b */
    /* loaded from: classes2.dex */
    public class C2967b implements ValueAnimator.AnimatorUpdateListener {
        public C2967b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            AnimButtonLayout.this.f9182l = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            AnimButtonLayout.this.invalidate();
        }
    }

    public AnimButtonLayout(Context context) {
        super(context);
        this.f9172b = new AnimDownloadProgressButton(context);
        this.f9172b.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        addView(this.f9172b);
        m13465a(context, (AttributeSet) null);
    }

    /* renamed from: b */
    public final void m13460b(MotionEvent motionEvent) {
        m13461b();
        this.f9176f.start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        canvas.save();
        float f = this.f9182l;
        canvas.scale(f, f, this.f9178h, this.f9179i);
        Log.w("tan", this.f9182l + "");
        m13464a(canvas);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (!isEnabled() || !isClickable()) {
            return false;
        }
        if (action == 0) {
            m13463a(motionEvent);
            Log.w("tan", "action down");
        } else if (action == 1) {
            m13460b(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public float getButtonRadius() {
        return this.f9172b.getButtonRadius();
    }

    public int getMaxProgress() {
        return this.f9172b.getMaxProgress();
    }

    public int getMinProgress() {
        return this.f9172b.getMinProgress();
    }

    public float getProgress() {
        return this.f9172b.getProgress();
    }

    public int getState() {
        return this.f9172b.getState();
    }

    public int getTextColor() {
        return this.f9172b.getTextColor();
    }

    public int getTextCoverColor() {
        return this.f9172b.getTextCoverColor();
    }

    public float getTextSize() {
        return this.f9172b.getTextSize();
    }

    @Override // android.view.View
    public void invalidate() {
        super.invalidate();
        this.f9172b.invalidate();
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        Log.w("tan", "onsize change");
        this.f9180j = i;
        this.f9181k = i2;
        this.f9178h = this.f9180j / 2;
        this.f9179i = this.f9181k / 2;
        Drawable drawable = this.f9173c;
        if (drawable != null) {
            drawable.setColorFilter(-7829368, PorterDuff.Mode.SRC_IN);
            this.f9173c.setBounds(0, 0, this.f9180j, this.f9181k);
            if (getParent() instanceof ViewGroup) {
                ((ViewGroup) getParent()).setClipChildren(false);
            }
        }
    }

    public void setButtonRadius(float f) {
        this.f9172b.setButtonRadius(f);
    }

    public void setCurrentText(CharSequence charSequence) {
        this.f9172b.setCurrentText(charSequence);
    }

    public void setMaxProgress(int i) {
        this.f9172b.setMaxProgress(i);
    }

    public void setMinProgress(int i) {
        this.f9172b.setMinProgress(i);
    }

    public void setProgress(float f) {
        this.f9172b.setProgress(f);
    }

    public void setProgressText(String str, float f) {
        this.f9172b.setProgressText(str, f);
    }

    public void setState(int i) {
        this.f9172b.setState(i);
    }

    public void setTextColor(int i) {
        this.f9172b.setTextColor(i);
    }

    public void setTextCoverColor(int i) {
        this.f9172b.setTextCoverColor(i);
    }

    public void setTextSize(float f) {
        this.f9172b.setTextSize(f);
    }

    /* renamed from: a */
    public final void m13465a(Context context, AttributeSet attributeSet) {
        if (Build.VERSION.SDK_INT >= 21) {
            this.f9174d = new PathInterpolator(0.33f, 0.0f, 0.33f, 1.0f);
        } else {
            this.f9174d = new AccelerateDecelerateInterpolator();
        }
        this.f9173c = getResources().getDrawable(R$drawable.gradient_layout_shadow);
        this.f9177g = getResources().getDisplayMetrics().density;
    }

    /* renamed from: b */
    public final void m13461b() {
        this.f9176f = ValueAnimator.ofFloat(0.95f, 1.0f);
        this.f9176f.addUpdateListener(new C2967b());
        this.f9176f.setInterpolator(this.f9174d);
        this.f9176f.setDuration(352L);
    }

    /* renamed from: a */
    public final void m13464a(Canvas canvas) {
        if (this.f9173c != null) {
            canvas.save();
            float f = 1.0f - ((1.0f - this.f9182l) * 6.0f);
            canvas.scale(f, f, this.f9178h, this.f9179i);
            int i = this.f9181k;
            canvas.translate(0.0f, ((this.f9182l - 1.0f) * i * 6.0f) + (i * 0.4f) + this.f9177g);
            this.f9173c.draw(canvas);
            canvas.restore();
        }
    }

    public AnimButtonLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m13465a(context, attributeSet);
        this.f9172b = new AnimDownloadProgressButton(context, attributeSet);
        this.f9172b.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        addView(this.f9172b);
    }

    /* renamed from: a */
    public final void m13463a(MotionEvent motionEvent) {
        m13466a();
        this.f9175e.start();
    }

    /* renamed from: a */
    public final void m13466a() {
        this.f9175e = ValueAnimator.ofFloat(1.0f, 0.95f);
        this.f9175e.addUpdateListener(new C2966a());
        this.f9175e.setInterpolator(this.f9174d);
        this.f9175e.setDuration(128L);
    }
}
