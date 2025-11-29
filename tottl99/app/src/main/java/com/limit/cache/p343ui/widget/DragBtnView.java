package com.limit.cache.p343ui.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.view.animation.BounceInterpolator;
import androidx.appcompat.widget.AppCompatButton;
import com.limit.cache.R$styleable;

/* renamed from: com.limit.cache.ui.widget.DragBtnView */
/* loaded from: classes.dex */
public class DragBtnView extends AppCompatButton {

    /* renamed from: c */
    private float f22373c;

    /* renamed from: d */
    private float f22374d;

    /* renamed from: e */
    private boolean f22375e;

    /* renamed from: f */
    private int f22376f;

    /* renamed from: g */
    private int f22377g;

    /* renamed from: h */
    private int f22378h;

    /* renamed from: i */
    private boolean f22379i;

    /* renamed from: j */
    private boolean f22380j;

    public DragBtnView(Context context) {
        this(context, null);
    }

    public DragBtnView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DragBtnView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f22375e = false;
        this.f22376f = 0;
        this.f22377g = 0;
        this.f22378h = 0;
        setClickable(true);
        m26666a(context, attributeSet);
    }

    /* renamed from: a */
    private void m26666a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.f20438Z);
        this.f22379i = obtainStyledAttributes.getBoolean(0, true);
        this.f22380j = obtainStyledAttributes.getBoolean(1, true);
        obtainStyledAttributes.recycle();
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        super.dispatchTouchEvent(motionEvent);
        return true;
    }

    @Override // android.widget.TextView, android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        if (this.f22380j) {
            float rawX = motionEvent.getRawX();
            float rawY = motionEvent.getRawY();
            int action = motionEvent.getAction();
            if (action != 0) {
                float f = 0.0f;
                if (action != 1) {
                    if (action == 2 && rawX >= 0.0f && rawX <= this.f22376f) {
                        if (rawY >= this.f22378h && rawY <= this.f22377g + i) {
                            float f2 = rawX - this.f22373c;
                            float f3 = rawY - this.f22374d;
                            if (!this.f22375e) {
                                this.f22375e = Math.sqrt((double) ((f2 * f2) + (f3 * f3))) >= 2.0d;
                            }
                            float x = getX() + f2;
                            float y = getY() + f3;
                            float width = this.f22376f - getWidth();
                            float height = this.f22377g - getHeight();
                            float min = x < 0.0f ? 0.0f : Math.min(x, width);
                            if (y >= 0.0f) {
                                f = Math.min(y, height);
                            }
                            setX(min);
                            setY(f);
                            this.f22373c = rawX;
                            this.f22374d = rawY;
                        }
                    }
                } else if (this.f22379i && this.f22375e) {
                    if (this.f22373c <= this.f22376f / 2) {
                        animate().setInterpolator(new BounceInterpolator()).setDuration(500L).x(0.0f).start();
                    } else {
                        animate().setInterpolator(new BounceInterpolator()).setDuration(500L).x(this.f22376f - getWidth()).start();
                        requestLayout();
                    }
                }
            } else {
                this.f22375e = false;
                this.f22373c = rawX;
                this.f22374d = rawY;
                ViewGroup viewGroup = (ViewGroup) getParent();
                if (viewGroup != null) {
                    int[] iArr = new int[2];
                    viewGroup.getLocationInWindow(iArr);
                    this.f22377g = viewGroup.getMeasuredHeight();
                    this.f22376f = viewGroup.getMeasuredWidth();
                    this.f22378h = iArr[1];
                }
            }
        }
        return this.f22375e || super.onTouchEvent(motionEvent);
    }
}
