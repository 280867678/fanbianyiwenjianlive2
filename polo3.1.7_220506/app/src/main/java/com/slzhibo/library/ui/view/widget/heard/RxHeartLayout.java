package com.slzhibo.library.ui.view.widget.heard;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import com.slzhibo.library.R$styleable;
import p067e.slzhibo.library.ui.view.widget.heard.animation.RxAbstractPathAnimator;
import p067e.slzhibo.library.ui.view.widget.heard.animation.RxPathAnimator;

/* renamed from: com.slzhibo.library.ui.view.widget.heard.RxHeartLayout */
/* loaded from: classes2.dex */
public class RxHeartLayout extends RelativeLayout {

    /* renamed from: b */
    public RxAbstractPathAnimator f8679b;

    public RxHeartLayout(Context context) {
        super(context);
        m13899a(null, 0);
    }

    /* renamed from: a */
    public final void m13899a(AttributeSet attributeSet, int i) {
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.RxHeartLayout, i, 0);
        this.f8679b = new RxPathAnimator(RxAbstractPathAnimator.C5894a.m2125a(obtainStyledAttributes));
        obtainStyledAttributes.recycle();
    }

    @Override // android.view.View
    public void clearAnimation() {
        for (int i = 0; i < getChildCount(); i++) {
            getChildAt(i).clearAnimation();
        }
        removeAllViews();
    }

    public RxAbstractPathAnimator getAnimator() {
        return this.f8679b;
    }

    public void setAnimator(RxAbstractPathAnimator bVar) {
        clearAnimation();
        this.f8679b = bVar;
    }

    public RxHeartLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m13899a(attributeSet, 0);
    }

    public RxHeartLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m13899a(attributeSet, i);
    }
}
