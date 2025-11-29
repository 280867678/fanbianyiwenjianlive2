package com.lxj.xpopup.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.lxj.xpopup.p252b.OnClickOutsideListener;
import com.lxj.xpopup.p253c.XPopupUtils;

/* loaded from: classes2.dex */
public class PartShadowContainer extends FrameLayout {

    /* renamed from: a */
    public boolean f25988a;

    /* renamed from: b */
    private float f25989b;

    /* renamed from: c */
    private float f25990c;

    /* renamed from: d */
    private OnClickOutsideListener f25991d;

    public PartShadowContainer(@NonNull Context context) {
        super(context);
        this.f25988a = true;
    }

    public PartShadowContainer(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PartShadowContainer(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f25988a = true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        OnClickOutsideListener bVar;
        View childAt = getChildAt(0);
        int[] iArr = new int[2];
        childAt.getLocationInWindow(iArr);
        if (!XPopupUtils.m10694a(motionEvent.getRawX(), motionEvent.getRawY(), new Rect(iArr[0], iArr[1], iArr[0] + childAt.getMeasuredWidth(), iArr[1] + childAt.getMeasuredHeight()))) {
            switch (motionEvent.getAction()) {
                case 0:
                    this.f25989b = motionEvent.getX();
                    this.f25990c = motionEvent.getY();
                    break;
                case 1:
                    if (((float) Math.sqrt(Math.pow(motionEvent.getX() - this.f25989b, 2.0d) + Math.pow(motionEvent.getY() - this.f25990c, 2.0d))) < ViewConfiguration.get(getContext()).getScaledTouchSlop() && this.f25988a && (bVar = this.f25991d) != null) {
                        bVar.mo10537a();
                    }
                    this.f25989b = 0.0f;
                    this.f25990c = 0.0f;
                    break;
            }
        }
        return true;
    }

    public void setOnClickOutsideListener(OnClickOutsideListener bVar) {
        this.f25991d = bVar;
    }
}
