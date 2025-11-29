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
import com.lxj.xpopup.p276b.OnClickOutsideListener;
import com.lxj.xpopup.p277c.XPopupUtils;

/* loaded from: classes2.dex */
public class PartShadowContainer extends FrameLayout {

    /* renamed from: a */
    public boolean f28172a;

    /* renamed from: b */
    private float f28173b;

    /* renamed from: c */
    private float f28174c;

    /* renamed from: d */
    private OnClickOutsideListener f28175d;

    public PartShadowContainer(@NonNull Context context) {
        super(context);
        this.f28172a = true;
    }

    public PartShadowContainer(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PartShadowContainer(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f28172a = true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        OnClickOutsideListener bVar;
        View childAt = getChildAt(0);
        int[] iArr = new int[2];
        childAt.getLocationInWindow(iArr);
        if (!XPopupUtils.m13096a(motionEvent.getRawX(), motionEvent.getRawY(), new Rect(iArr[0], iArr[1], iArr[0] + childAt.getMeasuredWidth(), iArr[1] + childAt.getMeasuredHeight()))) {
            switch (motionEvent.getAction()) {
                case 0:
                    this.f28173b = motionEvent.getX();
                    this.f28174c = motionEvent.getY();
                    break;
                case 1:
                    if (((float) Math.sqrt(Math.pow(motionEvent.getX() - this.f28173b, 2.0d) + Math.pow(motionEvent.getY() - this.f28174c, 2.0d))) < ViewConfiguration.get(getContext()).getScaledTouchSlop() && this.f28172a && (bVar = this.f28175d) != null) {
                        bVar.mo12950a();
                    }
                    this.f28173b = 0.0f;
                    this.f28174c = 0.0f;
                    break;
            }
        }
        return true;
    }

    public void setOnClickOutsideListener(OnClickOutsideListener bVar) {
        this.f28175d = bVar;
    }
}
