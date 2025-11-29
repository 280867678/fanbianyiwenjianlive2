package com.niming.framework.widget;

import android.content.Context;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import com.blankj.utilcode.util.ConvertUtils;
import com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection;

/* loaded from: classes2.dex */
public class DragFloatActionButton extends ImageView {

    /* renamed from: a */
    Handler f26586a = new Handler();

    /* renamed from: b */
    Runnable f26587b = new Runnable() { // from class: com.niming.framework.widget.DragFloatActionButton.1
        @Override // java.lang.Runnable
        public void run() {
            DragFloatActionButton.this.setAlpha(0.3f);
        }
    };

    /* renamed from: c */
    private int f26588c;

    /* renamed from: d */
    private int f26589d;

    /* renamed from: e */
    private int f26590e;

    /* renamed from: f */
    private int f26591f;

    /* renamed from: g */
    private boolean f26592g;

    /* renamed from: h */
    private ViewGroup f26593h;

    /* renamed from: i */
    private int f26594i;

    /* renamed from: j */
    private int f26595j;

    /* renamed from: k */
    private int f26596k;

    /* renamed from: l */
    private int f26597l;

    public DragFloatActionButton(Context context) {
        super(context);
        m9378a();
    }

    public DragFloatActionButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m9378a();
    }

    public DragFloatActionButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m9378a();
    }

    /* renamed from: a */
    private void m9378a() {
        this.f26594i = ConvertUtils.m26054a(40.0f);
        this.f26595j = ConvertUtils.m26054a(20.0f);
        this.f26596k = ConvertUtils.m26054a(15.0f);
        this.f26597l = ConvertUtils.m26054a(15.0f);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int rawX = (int) motionEvent.getRawX();
        int rawY = (int) motionEvent.getRawY();
        switch (motionEvent.getAction() & 255) {
            case 0:
                setAlpha(0.9f);
                setPressed(true);
                this.f26592g = false;
                getParent().requestDisallowInterceptTouchEvent(true);
                this.f26590e = rawX;
                this.f26591f = rawY;
                if (getParent() != null) {
                    this.f26593h = (ViewGroup) getParent();
                    this.f26588c = this.f26593h.getHeight();
                    this.f26589d = this.f26593h.getWidth();
                    Log.i("aa", "isDrag=" + this.f26592g + "getX=" + getX() + ";getY=" + getY() + ";parentWidth=" + this.f26589d + ";parentHeight=" + this.f26588c);
                    break;
                }
                break;
            case 1:
                if (m9376b()) {
                    m9375c();
                    break;
                } else {
                    setPressed(false);
                    m9377a(rawX, rawY);
                    break;
                }
            case 2:
                if (this.f26588c > 0.2d && this.f26589d > 0.2d) {
                    this.f26592g = true;
                    setAlpha(0.9f);
                    int i = rawX - this.f26590e;
                    int i2 = rawY - this.f26591f;
                    if (((int) Math.sqrt((i * i) + (i2 * i2))) != 0) {
                        float x = getX() + i;
                        float y = getY() + i2;
                        if (x < 0.0f) {
                            x = 0.0f;
                        } else if (x > this.f26589d - getWidth()) {
                            x = this.f26589d - getWidth();
                        }
                        if (y < 0.0f) {
                            y = 0.0f;
                        } else {
                            int i3 = this.f26588c;
                            if (getHeight() + y > i3) {
                                y = i3 - getHeight();
                            }
                        }
                        setX(x);
                        setY(y);
                        this.f26590e = rawX;
                        this.f26591f = rawY;
                        Log.i("aa", "isDrag=" + this.f26592g + "getX=" + getX() + ";getY=" + getY() + ";parentWidth=" + this.f26589d + ";parentHeight=" + this.f26588c);
                        break;
                    } else {
                        this.f26592g = false;
                        break;
                    }
                } else {
                    this.f26592g = false;
                    break;
                }
                break;
        }
        return !m9376b() || super.onTouchEvent(motionEvent);
    }

    /* renamed from: b */
    private boolean m9376b() {
        return !this.f26592g && (getX() == ((float) this.f26596k) || getX() == ((float) ((this.f26589d - getWidth()) - this.f26597l)));
    }

    /* renamed from: a */
    private void m9377a(int i, int i2) {
        if (i2 >= this.f26588c / 2) {
            int height = getHeight() + i2;
            int i3 = this.f26588c;
            if (height > i3) {
                i2 = (i3 - getHeight()) - this.f26595j;
            }
        } else {
            int i4 = this.f26594i;
            if (i2 < i4) {
                i2 = i4;
            }
        }
        if (i >= this.f26589d / 2) {
            animate().setInterpolator(new DecelerateInterpolator()).setDuration(500L).xBy(((this.f26589d - getWidth()) - getX()) - this.f26597l).y(i2).start();
            m9375c();
            return;
        }
        animate().setInterpolator(new DecelerateInterpolator()).setDuration(500L).x(this.f26596k).y(i2).start();
        m9375c();
    }

    /* renamed from: c */
    private void m9375c() {
        this.f26586a.removeCallbacks(this.f26587b);
        this.f26586a.postDelayed(this.f26587b, AdaptiveTrackSelection.f17650f);
    }
}
