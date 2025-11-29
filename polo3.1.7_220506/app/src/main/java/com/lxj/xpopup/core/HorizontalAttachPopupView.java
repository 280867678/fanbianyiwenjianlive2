package com.lxj.xpopup.core;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Build;
import android.support.annotation.NonNull;
import com.lxj.xpopup.enums.PopupAnimation;
import com.lxj.xpopup.enums.PopupPosition;
import p067e.p273q.p276c.p277b.PopupAnimator;
import p067e.p273q.p276c.p277b.ScrollScaleAnimator;
import p067e.p273q.p276c.p278c.PopupInfo;
import p067e.p273q.p276c.p281f.XPopupUtils;

/* loaded from: classes.dex */
public class HorizontalAttachPopupView extends AttachPopupView {
    public HorizontalAttachPopupView(@NonNull Context context) {
        super(context);
    }

    @Override // com.lxj.xpopup.core.AttachPopupView, com.lxj.xpopup.core.BasePopupView
    public PopupAnimator getPopupAnimator() {
        ScrollScaleAnimator dVar;
        if (m18618s()) {
            dVar = new ScrollScaleAnimator(getPopupContentView(), PopupAnimation.ScrollAlphaFromRight);
        } else {
            dVar = new ScrollScaleAnimator(getPopupContentView(), PopupAnimation.ScrollAlphaFromLeft);
        }
        dVar.f17230i = true;
        return dVar;
    }

    @Override // com.lxj.xpopup.core.AttachPopupView, com.lxj.xpopup.core.BasePopupView
    /* renamed from: k */
    public void mo18592k() {
        super.mo18592k();
        int i = this.f4068b.f17268s;
        if (i == 0) {
            i = XPopupUtils.m4772a(getContext(), 0.0f);
        }
        this.f4053o = i;
        int i2 = this.f4068b.f17267r;
        if (i2 == 0) {
            i2 = XPopupUtils.m4772a(getContext(), 4.0f);
        }
        this.f4054p = i2;
        if (!this.f4068b.f17254e.booleanValue() && Build.VERSION.SDK_INT < 21 && getPopupBackground() == null) {
            int i3 = this.f4054p;
            int i4 = this.f4058t;
            this.f4054p = i3 - i4;
            this.f4053o -= i4;
        }
    }

    @Override // com.lxj.xpopup.core.AttachPopupView
    /* renamed from: q */
    public void mo18591q() {
        float f;
        float f2;
        int measuredWidth = getPopupContentView().getMeasuredWidth();
        int measuredHeight = getPopupContentView().getMeasuredHeight();
        PopupInfo aVar = this.f4068b;
        PointF pointF = aVar.f17258i;
        boolean z = true;
        if (pointF != null) {
            if (pointF.x <= XPopupUtils.m4754c(getContext()) / 2) {
                z = false;
            }
            this.f4057s = z;
            f2 = m18618s() ? (this.f4068b.f17258i.x - measuredWidth) - this.f4054p : this.f4054p + this.f4068b.f17258i.x;
            f = (this.f4068b.f17258i.y - (measuredHeight * 0.5f)) + this.f4053o;
        } else {
            int[] iArr = new int[2];
            aVar.m4877a().getLocationOnScreen(iArr);
            Rect rect = new Rect(iArr[0], iArr[1], iArr[0] + this.f4068b.m4877a().getMeasuredWidth(), iArr[1] + this.f4068b.m4877a().getMeasuredHeight());
            if ((rect.left + rect.right) / 2 <= XPopupUtils.m4754c(getContext()) / 2) {
                z = false;
            }
            this.f4057s = z;
            f2 = m18618s() ? (rect.left - measuredWidth) - this.f4054p : rect.right + this.f4054p;
            f = rect.top + ((rect.height() - measuredHeight) / 2) + this.f4053o;
        }
        getPopupContentView().setTranslationX(f2);
        getPopupContentView().setTranslationY(f);
    }

    /* renamed from: s */
    public final boolean m18618s() {
        return (this.f4057s || this.f4068b.f17265p == PopupPosition.Left) && this.f4068b.f17265p != PopupPosition.Right;
    }
}
