package com.limit.cache.p348ui.widget;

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
    private float f25271c;

    /* renamed from: d */
    private float f25272d;

    /* renamed from: e */
    private boolean f25273e;

    /* renamed from: f */
    private int f25274f;

    /* renamed from: g */
    private int f25275g;

    /* renamed from: h */
    private int f25276h;

    /* renamed from: i */
    private boolean f25277i;

    /* renamed from: j */
    private boolean f25278j;

    public DragBtnView(Context context) {
        this(context, null);
    }

    public DragBtnView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DragBtnView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f25273e = false;
        this.f25274f = 0;
        this.f25275g = 0;
        this.f25276h = 0;
        setClickable(true);
        m5407a(context, attributeSet);
    }

    /* renamed from: a */
    private void m5407a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.f22767a0);
        this.f25277i = obtainStyledAttributes.getBoolean(0, true);
        this.f25278j = obtainStyledAttributes.getBoolean(1, true);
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
        if (this.f25278j) {
            float rawX = motionEvent.getRawX();
            float rawY = motionEvent.getRawY();
            int action = motionEvent.getAction();
            if (action != 0) {
                float f = 0.0f;
                if (action != 1) {
                    if (action == 2 && rawX >= 0.0f && rawX <= this.f25274f) {
                        if (rawY >= this.f25276h && rawY <= this.f25275g + i) {
                            float f2 = rawX - this.f25271c;
                            float f3 = rawY - this.f25272d;
                            if (!this.f25273e) {
                                this.f25273e = Math.sqrt((double) ((f2 * f2) + (f3 * f3))) >= 2.0d;
                            }
                            float x = getX() + f2;
                            float y = getY() + f3;
                            float width = this.f25274f - getWidth();
                            float height = this.f25275g - getHeight();
                            float min = x < 0.0f ? 0.0f : Math.min(x, width);
                            if (y >= 0.0f) {
                                f = Math.min(y, height);
                            }
                            setX(min);
                            setY(f);
                            this.f25271c = rawX;
                            this.f25272d = rawY;
                        }
                    }
                } else if (this.f25277i && this.f25273e) {
                    if (this.f25271c <= this.f25274f / 2) {
                        animate().setInterpolator(new BounceInterpolator()).setDuration(500L).x(0.0f).start();
                    } else {
                        animate().setInterpolator(new BounceInterpolator()).setDuration(500L).x(this.f25274f - getWidth()).start();
                        requestLayout();
                    }
                }
            } else {
                this.f25273e = false;
                this.f25271c = rawX;
                this.f25272d = rawY;
                ViewGroup viewGroup = (ViewGroup) getParent();
                if (viewGroup != null) {
                    int[] iArr = new int[2];
                    viewGroup.getLocationInWindow(iArr);
                    this.f25275g = viewGroup.getMeasuredHeight();
                    this.f25274f = viewGroup.getMeasuredWidth();
                    this.f25276h = iArr[1];
                }
            }
        }
        return this.f25273e || super.onTouchEvent(motionEvent);
    }
}
