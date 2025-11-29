package com.one.cucumber.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.TranslateAnimation;
import android.widget.ScrollView;

/* loaded from: classes4.dex */
public class BombScrollView extends ScrollView {

    /* renamed from: e */
    private View f36951e;

    /* renamed from: a */
    private int f36947a = 0;

    /* renamed from: b */
    private int f36948b = 0;

    /* renamed from: c */
    private int f36949c = 0;

    /* renamed from: d */
    private int f36950d = 0;

    /* renamed from: f */
    private Rect f36952f = new Rect();

    public BombScrollView(Context context) {
        super(context);
    }

    public BombScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public BombScrollView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // android.view.View
    @SuppressLint({"MissingSuperCall"})
    protected void onFinishInflate() {
        if (getChildCount() > 0) {
            this.f36951e = getChildAt(0);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.f36951e == null) {
            return super.dispatchTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f36948b = (int) motionEvent.getY();
            this.f36947a = this.f36948b;
        } else if (action == 1) {
            if (!this.f36952f.isEmpty()) {
                m35603a();
                this.f36951e.layout(this.f36952f.left, this.f36952f.top, this.f36952f.right, this.f36952f.bottom);
            }
            this.f36948b = 0;
            this.f36949c = 0;
            this.f36952f.setEmpty();
        } else if (action == 2) {
            this.f36949c = (int) motionEvent.getY();
            int i = this.f36947a;
            int i2 = this.f36949c;
            this.f36950d = i - i2;
            this.f36947a = i2;
            if (getScrollY() == 0 || this.f36951e.getMeasuredHeight() - getHeight() <= getScrollY()) {
                if (this.f36952f.isEmpty()) {
                    this.f36952f.set(this.f36951e.getLeft(), this.f36951e.getTop(), this.f36951e.getRight(), this.f36951e.getBottom());
                }
                View view = this.f36951e;
                view.layout(view.getLeft(), this.f36951e.getTop() - (this.f36950d / 3), this.f36951e.getRight(), this.f36951e.getBottom() - (this.f36950d / 3));
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: a */
    private void m35603a() {
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, this.f36951e.getTop(), this.f36952f.top);
        translateAnimation.setDuration(100L);
        translateAnimation.setInterpolator(new AccelerateInterpolator());
        this.f36951e.setAnimation(translateAnimation);
    }
}
