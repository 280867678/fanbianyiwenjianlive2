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
import e.q.c.d.b;
import e.q.c.f.c;

/* loaded from: classes.dex */
public class PartShadowContainer extends FrameLayout {

    /* renamed from: b  reason: collision with root package name */
    public boolean f2915b;

    /* renamed from: c  reason: collision with root package name */
    public float f2916c;

    /* renamed from: d  reason: collision with root package name */
    public float f2917d;

    /* renamed from: e  reason: collision with root package name */
    public b f2918e;

    public PartShadowContainer(@NonNull Context context) {
        super(context);
        this.f2915b = true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        b bVar;
        View childAt = getChildAt(0);
        int[] iArr = new int[2];
        childAt.getLocationInWindow(iArr);
        if (!c.a(motionEvent.getRawX(), motionEvent.getRawY(), new Rect(iArr[0], iArr[1], iArr[0] + childAt.getMeasuredWidth(), iArr[1] + childAt.getMeasuredHeight()))) {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.f2916c = motionEvent.getX();
                this.f2917d = motionEvent.getY();
            } else if (action == 1) {
                if (((float) Math.sqrt(Math.pow(motionEvent.getX() - this.f2916c, 2.0d) + Math.pow(motionEvent.getY() - this.f2917d, 2.0d))) < ViewConfiguration.get(getContext()).getScaledTouchSlop() && this.f2915b && (bVar = this.f2918e) != null) {
                    bVar.a();
                }
                this.f2916c = 0.0f;
                this.f2917d = 0.0f;
            }
        }
        return true;
    }

    public void setOnClickOutsideListener(b bVar) {
        this.f2918e = bVar;
    }

    public PartShadowContainer(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PartShadowContainer(@NonNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f2915b = true;
    }
}
