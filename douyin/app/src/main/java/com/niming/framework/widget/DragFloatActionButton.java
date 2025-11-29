package com.niming.framework.widget;

import android.content.Context;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import com.blankj.utilcode.util.t;

/* loaded from: classes2.dex */
public class DragFloatActionButton extends ImageView {
    private int o0;
    private int p0;
    Handler q0 = new Handler();
    Runnable r0 = new a();
    private int s0;
    private int t0;
    private boolean u0;
    private ViewGroup v0;
    private int w0;
    private int x0;
    private int y0;
    private int z0;

    /* loaded from: classes2.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            DragFloatActionButton.this.setAlpha(0.3f);
        }
    }

    public DragFloatActionButton(Context context) {
        super(context);
        a();
    }

    private void a() {
        this.w0 = t.a(40.0f);
        this.x0 = t.a(20.0f);
        this.y0 = t.a(15.0f);
        this.z0 = t.a(15.0f);
    }

    private boolean b() {
        return !this.u0 && (getX() == ((float) this.y0) || getX() == ((float) ((this.p0 - getWidth()) - this.z0)));
    }

    private void c() {
        this.q0.removeCallbacks(this.r0);
        this.q0.postDelayed(this.r0, com.google.android.exoplayer2.trackselection.a.x);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int rawX = (int) motionEvent.getRawX();
        int rawY = (int) motionEvent.getRawY();
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            setAlpha(0.9f);
            setPressed(true);
            this.u0 = false;
            getParent().requestDisallowInterceptTouchEvent(true);
            this.s0 = rawX;
            this.t0 = rawY;
            if (getParent() != null) {
                this.v0 = (ViewGroup) getParent();
                this.o0 = this.v0.getHeight();
                this.p0 = this.v0.getWidth();
                Log.i("aa", "isDrag=" + this.u0 + "getX=" + getX() + ";getY=" + getY() + ";parentWidth=" + this.p0 + ";parentHeight=" + this.o0);
            }
        } else if (action != 1) {
            if (action == 2) {
                if (this.o0 <= 0.2d || this.p0 <= 0.2d) {
                    this.u0 = false;
                } else {
                    this.u0 = true;
                    setAlpha(0.9f);
                    int i = rawX - this.s0;
                    int i2 = rawY - this.t0;
                    if (((int) Math.sqrt((i * i) + (i2 * i2))) == 0) {
                        this.u0 = false;
                    } else {
                        float x = getX() + i;
                        float y = getY() + i2;
                        if (x < 0.0f) {
                            x = 0.0f;
                        } else if (x > this.p0 - getWidth()) {
                            x = this.p0 - getWidth();
                        }
                        if (y < 0.0f) {
                            y = 0.0f;
                        } else {
                            int i3 = this.o0;
                            if (getHeight() + y > i3) {
                                y = i3 - getHeight();
                            }
                        }
                        setX(x);
                        setY(y);
                        this.s0 = rawX;
                        this.t0 = rawY;
                        Log.i("aa", "isDrag=" + this.u0 + "getX=" + getX() + ";getY=" + getY() + ";parentWidth=" + this.p0 + ";parentHeight=" + this.o0);
                    }
                }
            }
        } else if (!b()) {
            setPressed(false);
            a(rawX, rawY);
        } else {
            c();
        }
        return !b() || super.onTouchEvent(motionEvent);
    }

    public DragFloatActionButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }

    private void a(int i, int i2) {
        if (i2 >= this.o0 / 2) {
            int height = getHeight() + i2;
            int i3 = this.o0;
            if (height > i3) {
                i2 = (i3 - getHeight()) - this.x0;
            }
        } else {
            int i4 = this.w0;
            if (i2 < i4) {
                i2 = i4;
            }
        }
        if (i >= this.p0 / 2) {
            animate().setInterpolator(new DecelerateInterpolator()).setDuration(500L).xBy(((this.p0 - getWidth()) - getX()) - this.z0).y(i2).start();
            c();
            return;
        }
        animate().setInterpolator(new DecelerateInterpolator()).setDuration(500L).x(this.y0).y(i2).start();
        c();
    }

    public DragFloatActionButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a();
    }
}
