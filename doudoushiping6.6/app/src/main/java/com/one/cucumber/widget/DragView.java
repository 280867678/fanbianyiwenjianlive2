package com.one.cucumber.widget;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.os.Handler;
import android.os.Message;
import android.support.annotation.AbstractC0209ag;
import android.support.p022v7.widget.AppCompatImageView;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.one.cucumber.utils.C10638as;

/* loaded from: classes4.dex */
public class DragView extends AppCompatImageView implements Handler.Callback {

    /* renamed from: i */
    private static final int f37170i = 1;

    /* renamed from: n */
    private static final float f37171n = 18.0f;

    /* renamed from: o */
    private static final float f37172o = 0.3f;

    /* renamed from: p */
    private static final int f37173p = 110;

    /* renamed from: c */
    private int f37176c;

    /* renamed from: d */
    private int f37177d;

    /* renamed from: e */
    private int f37178e;

    /* renamed from: f */
    private int f37179f;

    /* renamed from: g */
    private float f37180g;

    /* renamed from: h */
    private float f37181h;

    /* renamed from: k */
    private ValueAnimator f37183k;

    /* renamed from: l */
    private float f37184l;

    /* renamed from: m */
    private float f37185m;

    /* renamed from: a */
    int f37174a = 0;

    /* renamed from: b */
    int f37175b = 0;

    /* renamed from: j */
    private Handler f37182j = new Handler(this);

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what == 1) {
            ObjectAnimator.ofFloat(this, "alpha", 1.0f, f37172o).setDuration(110L).start();
        }
        return true;
    }

    public DragView(Context context) {
        super(context);
        m35454a(context);
    }

    public DragView(Context context, @AbstractC0209ag AttributeSet attributeSet) {
        super(context, attributeSet);
        m35454a(context);
    }

    /* renamed from: a */
    private void m35454a(Context context) {
        this.f37178e = C10638as.m36537a(context);
        this.f37179f = C10638as.m36532b(context);
        this.f37183k = new ValueAnimator();
        this.f37183k.setDuration(250L);
        this.f37183k.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.one.cucumber.widget.DragView.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                DragView.this.setY(((Float) valueAnimator.getAnimatedValue()).floatValue());
            }
        });
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.f37176c = getWidth();
        this.f37177d = getHeight();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        int i2;
        int action = motionEvent.getAction();
        if (action != 0) {
            float f = 0.0f;
            if (action != 1) {
                if (action == 2) {
                    setAlpha(1.0f);
                    float rawX = (motionEvent.getRawX() - this.f37180g) - this.f37174a;
                    float rawY = (motionEvent.getRawY() - this.f37181h) - this.f37175b;
                    if (rawX < 0.0f) {
                        rawX = 0.0f;
                    } else {
                        int i3 = this.f37176c;
                        int i4 = this.f37178e;
                        if (i3 + rawX > i4) {
                            rawX = i4 - i3;
                        }
                    }
                    if (rawY >= 0.0f) {
                        f = ((float) this.f37177d) + rawY > ((float) this.f37179f) ? i2 - i : rawY;
                    }
                    setX(rawX);
                    setY(f);
                    invalidate();
                    return true;
                } else if (action != 3) {
                    return super.onTouchEvent(motionEvent);
                }
            }
            if (getY() + (this.f37177d / 2.0f) < this.f37179f / 2) {
                this.f37183k.setFloatValues(getY(), 0.0f);
                this.f37183k.start();
            } else {
                this.f37183k.setFloatValues(getY(), this.f37179f - getMeasuredHeight());
                this.f37183k.start();
            }
            this.f37182j.sendEmptyMessageDelayed(1, 1000L);
            this.f37180g = 0.0f;
            this.f37181h = 0.0f;
            float rawX2 = motionEvent.getRawX();
            float rawY2 = motionEvent.getRawY();
            if (Math.abs(rawX2 - this.f37184l) < f37171n && Math.abs(rawY2 - this.f37185m) < f37171n) {
                performClick();
            }
            return true;
        }
        setAlpha(1.0f);
        clearAnimation();
        this.f37182j.removeMessages(1);
        this.f37180g = motionEvent.getX();
        this.f37181h = motionEvent.getY();
        this.f37184l = motionEvent.getRawX();
        this.f37185m = motionEvent.getRawY();
        return true;
    }
}
