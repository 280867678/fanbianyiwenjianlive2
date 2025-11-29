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
    Handler f28796a = new Handler();

    /* renamed from: b */
    Runnable f28797b = new Runnable() { // from class: com.niming.framework.widget.DragFloatActionButton.1
        @Override // java.lang.Runnable
        public void run() {
            DragFloatActionButton.this.setAlpha(0.3f);
        }
    };

    /* renamed from: c */
    private int f28798c;

    /* renamed from: d */
    private int f28799d;

    /* renamed from: e */
    private int f28800e;

    /* renamed from: f */
    private int f28801f;

    /* renamed from: g */
    private boolean f28802g;

    /* renamed from: h */
    private ViewGroup f28803h;

    /* renamed from: i */
    private int f28804i;

    /* renamed from: j */
    private int f28805j;

    /* renamed from: k */
    private int f28806k;

    /* renamed from: l */
    private int f28807l;

    public DragFloatActionButton(Context context) {
        super(context);
        m11758a();
    }

    public DragFloatActionButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m11758a();
    }

    public DragFloatActionButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m11758a();
    }

    /* renamed from: a */
    private void m11758a() {
        this.f28804i = ConvertUtils.m29091a(40.0f);
        this.f28805j = ConvertUtils.m29091a(20.0f);
        this.f28806k = ConvertUtils.m29091a(15.0f);
        this.f28807l = ConvertUtils.m29091a(15.0f);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int rawX = (int) motionEvent.getRawX();
        int rawY = (int) motionEvent.getRawY();
        switch (motionEvent.getAction() & 255) {
            case 0:
                setAlpha(0.9f);
                setPressed(true);
                this.f28802g = false;
                getParent().requestDisallowInterceptTouchEvent(true);
                this.f28800e = rawX;
                this.f28801f = rawY;
                if (getParent() != null) {
                    this.f28803h = (ViewGroup) getParent();
                    this.f28798c = this.f28803h.getHeight();
                    this.f28799d = this.f28803h.getWidth();
                    Log.i("aa", "isDrag=" + this.f28802g + "getX=" + getX() + ";getY=" + getY() + ";parentWidth=" + this.f28799d + ";parentHeight=" + this.f28798c);
                    break;
                }
                break;
            case 1:
                if (m11756b()) {
                    m11755c();
                    break;
                } else {
                    setPressed(false);
                    m11757a(rawX, rawY);
                    break;
                }
            case 2:
                if (this.f28798c > 0.2d && this.f28799d > 0.2d) {
                    this.f28802g = true;
                    setAlpha(0.9f);
                    int i = rawX - this.f28800e;
                    int i2 = rawY - this.f28801f;
                    if (((int) Math.sqrt((i * i) + (i2 * i2))) != 0) {
                        float x = getX() + i;
                        float y = getY() + i2;
                        if (x < 0.0f) {
                            x = 0.0f;
                        } else if (x > this.f28799d - getWidth()) {
                            x = this.f28799d - getWidth();
                        }
                        if (y < 0.0f) {
                            y = 0.0f;
                        } else {
                            int i3 = this.f28798c;
                            if (getHeight() + y > i3) {
                                y = i3 - getHeight();
                            }
                        }
                        setX(x);
                        setY(y);
                        this.f28800e = rawX;
                        this.f28801f = rawY;
                        Log.i("aa", "isDrag=" + this.f28802g + "getX=" + getX() + ";getY=" + getY() + ";parentWidth=" + this.f28799d + ";parentHeight=" + this.f28798c);
                        break;
                    } else {
                        this.f28802g = false;
                        break;
                    }
                } else {
                    this.f28802g = false;
                    break;
                }
                break;
        }
        return !m11756b() || super.onTouchEvent(motionEvent);
    }

    /* renamed from: b */
    private boolean m11756b() {
        return !this.f28802g && (getX() == ((float) this.f28806k) || getX() == ((float) ((this.f28799d - getWidth()) - this.f28807l)));
    }

    /* renamed from: a */
    private void m11757a(int i, int i2) {
        if (i2 >= this.f28798c / 2) {
            int height = getHeight() + i2;
            int i3 = this.f28798c;
            if (height > i3) {
                i2 = (i3 - getHeight()) - this.f28805j;
            }
        } else {
            int i4 = this.f28804i;
            if (i2 < i4) {
                i2 = i4;
            }
        }
        if (i >= this.f28799d / 2) {
            animate().setInterpolator(new DecelerateInterpolator()).setDuration(500L).xBy(((this.f28799d - getWidth()) - getX()) - this.f28807l).y(i2).start();
            m11755c();
            return;
        }
        animate().setInterpolator(new DecelerateInterpolator()).setDuration(500L).x(this.f28806k).y(i2).start();
        m11755c();
    }

    /* renamed from: c */
    private void m11755c() {
        this.f28796a.removeCallbacks(this.f28797b);
        this.f28796a.postDelayed(this.f28797b, AdaptiveTrackSelection.f19676f);
    }
}
