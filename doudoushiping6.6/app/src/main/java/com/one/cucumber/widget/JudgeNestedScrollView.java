package com.one.cucumber.widget;

import android.content.Context;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.p019v4.widget.NestedScrollView;
import android.util.AttributeSet;
import android.view.MotionEvent;

/* loaded from: classes4.dex */
public class JudgeNestedScrollView extends NestedScrollView {

    /* renamed from: a */
    private boolean f37386a = true;

    /* renamed from: b */
    private float f37387b;

    /* renamed from: c */
    private float f37388c;

    /* renamed from: d */
    private float f37389d;

    /* renamed from: e */
    private float f37390e;

    public JudgeNestedScrollView(@AbstractC0208af Context context) {
        super(context);
    }

    public JudgeNestedScrollView(@AbstractC0208af Context context, @AbstractC0209ag AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public JudgeNestedScrollView(@AbstractC0208af Context context, @AbstractC0209ag AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // android.support.p019v4.widget.NestedScrollView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f37388c = 0.0f;
            this.f37387b = 0.0f;
            this.f37389d = motionEvent.getX();
            this.f37390e = motionEvent.getY();
        } else if (action == 2) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            this.f37387b += Math.abs(x - this.f37389d);
            this.f37388c += Math.abs(y - this.f37390e);
            this.f37389d = x;
            this.f37390e = y;
            if (this.f37387b > this.f37388c) {
                return false;
            }
            return this.f37386a;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    public void setNeedScroll(boolean z) {
        this.f37386a = z;
    }
}
