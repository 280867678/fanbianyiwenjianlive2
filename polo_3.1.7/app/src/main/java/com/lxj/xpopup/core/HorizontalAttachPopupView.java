package com.lxj.xpopup.core;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Build;
import android.support.annotation.NonNull;
import com.lxj.xpopup.enums.PopupAnimation;
import com.lxj.xpopup.enums.PopupPosition;
import e.q.c.b.b;
import e.q.c.b.d;
import e.q.c.c.a;
import e.q.c.f.c;

/* loaded from: classes.dex */
public class HorizontalAttachPopupView extends AttachPopupView {
    public HorizontalAttachPopupView(@NonNull Context context) {
        super(context);
    }

    @Override // com.lxj.xpopup.core.AttachPopupView, com.lxj.xpopup.core.BasePopupView
    public b getPopupAnimator() {
        d dVar;
        if (s()) {
            dVar = new d(getPopupContentView(), PopupAnimation.ScrollAlphaFromRight);
        } else {
            dVar = new d(getPopupContentView(), PopupAnimation.ScrollAlphaFromLeft);
        }
        dVar.f11533i = true;
        return dVar;
    }

    @Override // com.lxj.xpopup.core.AttachPopupView, com.lxj.xpopup.core.BasePopupView
    public void k() {
        super.k();
        int i2 = this.f2849b.s;
        if (i2 == 0) {
            i2 = c.a(getContext(), 0.0f);
        }
        this.o = i2;
        int i3 = this.f2849b.r;
        if (i3 == 0) {
            i3 = c.a(getContext(), 4.0f);
        }
        this.p = i3;
        if (!this.f2849b.f11557e.booleanValue() && Build.VERSION.SDK_INT < 21 && getPopupBackground() == null) {
            int i4 = this.p;
            int i5 = this.t;
            this.p = i4 - i5;
            this.o -= i5;
        }
    }

    @Override // com.lxj.xpopup.core.AttachPopupView
    public void q() {
        float f2;
        float f3;
        int measuredWidth = getPopupContentView().getMeasuredWidth();
        int measuredHeight = getPopupContentView().getMeasuredHeight();
        a aVar = this.f2849b;
        PointF pointF = aVar.f11561i;
        boolean z = true;
        if (pointF != null) {
            if (pointF.x <= c.c(getContext()) / 2) {
                z = false;
            }
            this.s = z;
            f3 = s() ? (this.f2849b.f11561i.x - measuredWidth) - this.p : this.p + this.f2849b.f11561i.x;
            f2 = (this.f2849b.f11561i.y - (measuredHeight * 0.5f)) + this.o;
        } else {
            int[] iArr = new int[2];
            aVar.a().getLocationOnScreen(iArr);
            Rect rect = new Rect(iArr[0], iArr[1], iArr[0] + this.f2849b.a().getMeasuredWidth(), iArr[1] + this.f2849b.a().getMeasuredHeight());
            if ((rect.left + rect.right) / 2 <= c.c(getContext()) / 2) {
                z = false;
            }
            this.s = z;
            f3 = s() ? (rect.left - measuredWidth) - this.p : rect.right + this.p;
            f2 = rect.top + ((rect.height() - measuredHeight) / 2) + this.o;
        }
        getPopupContentView().setTranslationX(f3);
        getPopupContentView().setTranslationY(f2);
    }

    public final boolean s() {
        return (this.s || this.f2849b.p == PopupPosition.Left) && this.f2849b.p != PopupPosition.Right;
    }
}
