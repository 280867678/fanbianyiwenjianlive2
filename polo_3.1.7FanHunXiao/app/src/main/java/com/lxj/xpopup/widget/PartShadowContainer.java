package com.lxj.xpopup.widget;

import android.content.Context;
import android.graphics.Rect;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import p067e.p273q.p276c.p279d.OnClickOutsideListener;
import p067e.p273q.p276c.p281f.XPopupUtils;

/* loaded from: classes.dex */
public class PartShadowContainer extends FrameLayout {

    /* renamed from: b */
    public boolean f4207b;

    /* renamed from: c */
    public float f4208c;

    /* renamed from: d */
    public float f4209d;

    /* renamed from: e */
    public OnClickOutsideListener f4210e;

    public PartShadowContainer(@NonNull Context context) {
        super(context);
        this.f4207b = true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        OnClickOutsideListener bVar;
        View childAt = getChildAt(0);
        int[] iArr = new int[2];
        childAt.getLocationInWindow(iArr);
        if (!XPopupUtils.m4776a(motionEvent.getRawX(), motionEvent.getRawY(), new Rect(iArr[0], iArr[1], iArr[0] + childAt.getMeasuredWidth(), iArr[1] + childAt.getMeasuredHeight()))) {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.f4208c = motionEvent.getX();
                this.f4209d = motionEvent.getY();
            } else if (action == 1) {
                if (((float) Math.sqrt(Math.pow(motionEvent.getX() - this.f4208c, 2.0d) + Math.pow(motionEvent.getY() - this.f4209d, 2.0d))) < ViewConfiguration.get(getContext()).getScaledTouchSlop() && this.f4207b && (bVar = this.f4210e) != null) {
                    bVar.mo4876a();
                }
                this.f4208c = 0.0f;
                this.f4209d = 0.0f;
            }
        }
        return true;
    }

    public void setOnClickOutsideListener(OnClickOutsideListener bVar) {
        this.f4210e = bVar;
    }

    public PartShadowContainer(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PartShadowContainer(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f4207b = true;
    }
}
