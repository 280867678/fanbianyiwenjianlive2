package com.slzhibo.library.ui.view.sticker.view;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.slzhibo.library.ui.view.sticker.core.IMGMode;
import p067e.slzhibo.library.ui.view.sticker.core.IMGImage;
import p067e.slzhibo.library.ui.view.sticker.core.IMGPath;
import p067e.slzhibo.library.ui.view.sticker.core.anim.IMGHomingAnimator;
import p067e.slzhibo.library.ui.view.sticker.core.homing.IMGHoming;
import p067e.slzhibo.library.ui.view.sticker.core.sticker.IMGSticker;
import p067e.slzhibo.library.ui.view.sticker.core.sticker.IMGStickerPortrait;

/* renamed from: com.slzhibo.library.ui.view.sticker.view.IMGView */
/* loaded from: classes2.dex */
public class IMGView extends FrameLayout implements Runnable, ScaleGestureDetector.OnScaleGestureListener, ValueAnimator.AnimatorUpdateListener, IMGStickerPortrait.AbstractC5789a, Animator.AnimatorListener {

    /* renamed from: b */
    public IMGImage f8077b;

    /* renamed from: c */
    public IMGHomingAnimator f8078c;

    /* renamed from: d */
    public C2836a f8079d;

    /* renamed from: e */
    public int f8080e;

    /* renamed from: f */
    public Paint f8081f;

    /* renamed from: g */
    public Paint f8082g;

    /* renamed from: com.slzhibo.library.ui.view.sticker.view.IMGView$a */
    /* loaded from: classes2.dex */
    public static class C2836a extends IMGPath {
        public C2836a() {
        }

        public /* synthetic */ C2836a(p067e.slzhibo.library.ui.view.sticker.view.IMGView aVar) {
            this();
        }
    }

    public IMGView(Context context) {
        this(context, null, 0);
    }

    /* renamed from: a */
    public final void m14397a(Context context) {
        this.f8079d.m2891a(this.f8077b.m2925b());
    }

    /* renamed from: b */
    public final void m14392b() {
        invalidate();
        m14389d();
        m14393a(this.f8077b.m2916c(getScrollX(), getScrollY()), this.f8077b.m2923b(getScrollX(), getScrollY()));
    }

    /* renamed from: c */
    public boolean m14390c() {
        Log.d("IMGView", "onSteady: isHoming=" + m14399a());
        if (m14399a()) {
            return false;
        }
        this.f8077b.m2907e(getScrollX(), getScrollY());
        m14392b();
        return true;
    }

    /* renamed from: d */
    public final void m14389d() {
        IMGHomingAnimator aVar = this.f8078c;
        if (aVar != null) {
            aVar.cancel();
        }
    }

    public IMGMode getMode() {
        return this.f8077b.m2925b();
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        this.f8077b.m2926a(this.f8078c.m2886a());
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        if (this.f8077b.m2932a(getScrollX(), getScrollY(), this.f8078c.m2886a())) {
            m14394a(this.f8077b.m2934a(getScrollX(), getScrollY()));
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        this.f8077b.m2919b(this.f8078c.m2886a());
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f8077b.m2935a(valueAnimator.getAnimatedFraction());
        m14394a((IMGHoming) valueAnimator.getAnimatedValue());
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this);
        this.f8077b.m2894n();
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p343i.p344b.p348h.IMGStickerPortrait.AbstractC5789a
    public <V extends View & IMGSticker> void onDismiss(V v) {
        this.f8077b.m2914c(v);
        invalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        m14396a(canvas);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 0) {
            return m14395a(motionEvent) || super.onInterceptTouchEvent(motionEvent);
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            this.f8077b.m2900h(i3 - i, i4 - i2);
        }
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        if (this.f8080e <= 1) {
            return false;
        }
        this.f8077b.m2933a(scaleGestureDetector.getScaleFactor(), getScrollX() + scaleGestureDetector.getFocusX(), getScrollY() + scaleGestureDetector.getFocusY());
        invalidate();
        return true;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        if (this.f8080e <= 1) {
            return false;
        }
        this.f8077b.m2896l();
        return true;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
        this.f8077b.m2895m();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            removeCallbacks(this);
        } else if (actionMasked == 1 || actionMasked == 3) {
            postDelayed(this, 1200L);
        }
        return m14391b(motionEvent);
    }

    @Override // java.lang.Runnable
    public void run() {
        if (!m14390c()) {
            postDelayed(this, 500L);
        }
    }

    public void setImageBitmap(Bitmap bitmap) {
        this.f8077b.m2931a(bitmap);
        invalidate();
    }

    public void setMode(IMGMode iMGMode) {
        this.f8077b.m2925b();
        this.f8077b.m2928a(iMGMode);
        this.f8079d.m2891a(iMGMode);
        m14392b();
    }

    public void setPenColor(int i) {
        this.f8079d.m2892a(i);
    }

    public IMGView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: a */
    public boolean m14399a() {
        IMGHomingAnimator aVar = this.f8078c;
        return aVar != null && aVar.isRunning();
    }

    public IMGView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        IMGMode iMGMode = IMGMode.NONE;
        this.f8077b = new IMGImage();
        this.f8079d = new C2836a(null);
        this.f8080e = 0;
        this.f8081f = new Paint(1);
        this.f8082g = new Paint(1);
        this.f8081f.setStyle(Paint.Style.STROKE);
        this.f8081f.setStrokeWidth(20.0f);
        this.f8081f.setColor(-65536);
        this.f8081f.setPathEffect(new CornerPathEffect(20.0f));
        this.f8081f.setStrokeCap(Paint.Cap.ROUND);
        this.f8081f.setStrokeJoin(Paint.Join.ROUND);
        this.f8082g.setStyle(Paint.Style.STROKE);
        this.f8082g.setStrokeWidth(72.0f);
        this.f8082g.setColor(-16777216);
        this.f8082g.setPathEffect(new CornerPathEffect(72.0f));
        this.f8082g.setStrokeCap(Paint.Cap.ROUND);
        this.f8082g.setStrokeJoin(Paint.Join.ROUND);
        m14397a(context);
    }

    /* renamed from: a */
    public final void m14393a(IMGHoming aVar, IMGHoming aVar2) {
        if (this.f8078c == null) {
            this.f8078c = new IMGHomingAnimator();
            this.f8078c.addUpdateListener(this);
            this.f8078c.addListener(this);
        }
        this.f8078c.m2885a(aVar, aVar2);
        this.f8078c.start();
    }

    /* renamed from: b */
    public boolean m14391b(MotionEvent motionEvent) {
        if (m14399a()) {
            return false;
        }
        this.f8080e = motionEvent.getPointerCount();
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f8077b.m2904f(motionEvent.getX(), motionEvent.getY());
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f8077b.m2902g(getScrollX(), getScrollY());
            m14392b();
        }
        return true;
    }

    /* renamed from: a */
    public final void m14396a(Canvas canvas) {
        canvas.save();
        RectF a = this.f8077b.m2936a();
        canvas.rotate(this.f8077b.m2918c(), a.centerX(), a.centerY());
        if (this.f8077b.m2903g()) {
            this.f8077b.m2915c(canvas);
        }
        this.f8077b.m2930a(canvas);
        canvas.restore();
        if (!this.f8077b.m2903g()) {
            this.f8077b.m2921b(canvas);
            this.f8077b.m2915c(canvas);
        }
        if (this.f8077b.m2925b() == IMGMode.CLIP) {
            canvas.save();
            canvas.translate(getScrollX(), getScrollY());
            this.f8077b.m2929a(canvas, getScrollX(), getScrollY());
            canvas.restore();
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p343i.p344b.p348h.IMGStickerPortrait.AbstractC5789a
    /* renamed from: b */
    public <V extends View & IMGSticker> boolean mo2857b(V v) {
        IMGImage aVar = this.f8077b;
        if (aVar != null) {
            aVar.m2909d(v);
        }
        ((IMGStickerPortrait) v).mo2859a(this);
        ViewParent parent = v.getParent();
        if (parent == null) {
            return true;
        }
        ((ViewGroup) parent).removeView(v);
        return true;
    }

    /* renamed from: a */
    public boolean m14395a(MotionEvent motionEvent) {
        if (!m14399a()) {
            return this.f8077b.m2925b() == IMGMode.CLIP;
        }
        m14389d();
        return true;
    }

    /* renamed from: a */
    public final void m14394a(IMGHoming aVar) {
        this.f8077b.m2911d(aVar.f19041c);
        this.f8077b.m2917c(aVar.f19042d);
        if (!m14398a(Math.round(aVar.f19039a), Math.round(aVar.f19040b))) {
            invalidate();
        }
    }

    /* renamed from: a */
    public final boolean m14398a(int i, int i2) {
        if (getScrollX() == i && getScrollY() == i2) {
            return false;
        }
        scrollTo(i, i2);
        return true;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p343i.p344b.p348h.IMGStickerPortrait.AbstractC5789a
    /* renamed from: a */
    public <V extends View & IMGSticker> void mo2858a(V v) {
        this.f8077b.m2906e(v);
        invalidate();
    }
}
