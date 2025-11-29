package com.limit.cache.p342ui.widget;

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
    private float f24525c;

    /* renamed from: d */
    private float f24526d;

    /* renamed from: e */
    private boolean f24527e;

    /* renamed from: f */
    private int f24528f;

    /* renamed from: g */
    private int f24529g;

    /* renamed from: h */
    private int f24530h;

    /* renamed from: i */
    private boolean f24531i;

    /* renamed from: j */
    private boolean f24532j;

    public DragBtnView(Context context) {
        this(context, null);
    }

    public DragBtnView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DragBtnView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f24527e = false;
        this.f24528f = 0;
        this.f24529g = 0;
        this.f24530h = 0;
        setClickable(true);
        m5277a(context, attributeSet);
    }

    /* renamed from: a */
    private void m5277a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.f22573Z);
        this.f24531i = obtainStyledAttributes.getBoolean(0, true);
        this.f24532j = obtainStyledAttributes.getBoolean(1, true);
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
        if (this.f24532j) {
            float rawX = motionEvent.getRawX();
            float rawY = motionEvent.getRawY();
            int action = motionEvent.getAction();
            if (action != 0) {
                float f = 0.0f;
                if (action != 1) {
                    if (action == 2 && rawX >= 0.0f && rawX <= this.f24528f) {
                        if (rawY >= this.f24530h && rawY <= this.f24529g + i) {
                            float f2 = rawX - this.f24525c;
                            float f3 = rawY - this.f24526d;
                            if (!this.f24527e) {
                                this.f24527e = Math.sqrt((double) ((f2 * f2) + (f3 * f3))) >= 2.0d;
                            }
                            float x = getX() + f2;
                            float y = getY() + f3;
                            float width = this.f24528f - getWidth();
                            float height = this.f24529g - getHeight();
                            float min = x < 0.0f ? 0.0f : Math.min(x, width);
                            if (y >= 0.0f) {
                                f = Math.min(y, height);
                            }
                            setX(min);
                            setY(f);
                            this.f24525c = rawX;
                            this.f24526d = rawY;
                        }
                    }
                } else if (this.f24531i && this.f24527e) {
                    if (this.f24525c <= this.f24528f / 2) {
                        animate().setInterpolator(new BounceInterpolator()).setDuration(500L).x(0.0f).start();
                    } else {
                        animate().setInterpolator(new BounceInterpolator()).setDuration(500L).x(this.f24528f - getWidth()).start();
                        requestLayout();
                    }
                }
            } else {
                this.f24527e = false;
                this.f24525c = rawX;
                this.f24526d = rawY;
                ViewGroup viewGroup = (ViewGroup) getParent();
                if (viewGroup != null) {
                    int[] iArr = new int[2];
                    viewGroup.getLocationInWindow(iArr);
                    this.f24529g = viewGroup.getMeasuredHeight();
                    this.f24528f = viewGroup.getMeasuredWidth();
                    this.f24530h = iArr[1];
                }
            }
        }
        return this.f24527e || super.onTouchEvent(motionEvent);
    }
}
