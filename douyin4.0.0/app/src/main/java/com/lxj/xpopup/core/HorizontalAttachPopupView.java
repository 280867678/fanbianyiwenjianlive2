package com.lxj.xpopup.core;

import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import androidx.annotation.NonNull;
import com.lxj.xpopup.enums.PopupAnimation;
import com.lxj.xpopup.enums.PopupPosition;
import com.lxj.xpopup.p275a.PopupAnimator;
import com.lxj.xpopup.p275a.ScrollScaleAnimator;
import com.lxj.xpopup.p277c.XPopupUtils;

/* loaded from: classes2.dex */
public class HorizontalAttachPopupView extends AttachPopupView {
    public HorizontalAttachPopupView(@NonNull Context context) {
        super(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.AttachPopupView, com.lxj.xpopup.core.BasePopupView
    /* renamed from: a */
    public void mo6314a() {
        super.mo6314a();
        this.f27828a = this.f27851k.f27986t == 0 ? XPopupUtils.m13092a(getContext(), 0.0f) : this.f27851k.f27986t;
        this.f27829b = this.f27851k.f27985s == 0 ? XPopupUtils.m13092a(getContext(), 4.0f) : this.f27851k.f27985s;
        if (!this.f27851k.f27971e.booleanValue() && Build.VERSION.SDK_INT < 21 && getPopupBackground() == null) {
            this.f27829b -= this.f27833f;
            this.f27828a -= this.f27833f;
        }
    }

    @Override // com.lxj.xpopup.core.AttachPopupView
    /* renamed from: b */
    protected void mo12951b() {
        float f;
        float f2;
        int measuredWidth = getPopupContentView().getMeasuredWidth();
        int measuredHeight = getPopupContentView().getMeasuredHeight();
        boolean z = true;
        if (this.f27851k.f27976j != null) {
            if (this.f27851k.f27976j.x <= XPopupUtils.m13093a(getContext()) / 2) {
                z = false;
            }
            this.f27832e = z;
            f = m13049v() ? (this.f27851k.f27976j.x - measuredWidth) - this.f27829b : this.f27829b + this.f27851k.f27976j.x;
            f2 = (this.f27851k.f27976j.y - (measuredHeight * 0.5f)) + this.f27828a;
        } else {
            int[] iArr = new int[2];
            this.f27851k.m12990a().getLocationOnScreen(iArr);
            Rect rect = new Rect(iArr[0], iArr[1], iArr[0] + this.f27851k.m12990a().getMeasuredWidth(), iArr[1] + this.f27851k.m12990a().getMeasuredHeight());
            if ((rect.left + rect.right) / 2 <= XPopupUtils.m13093a(getContext()) / 2) {
                z = false;
            }
            this.f27832e = z;
            f = m13049v() ? (rect.left - measuredWidth) + this.f27829b : rect.right + this.f27829b;
            f2 = rect.top + ((rect.height() - measuredHeight) / 2) + this.f27828a;
        }
        getPopupContentView().setTranslationX(f);
        getPopupContentView().setTranslationY(f2);
    }

    /* renamed from: v */
    private boolean m13049v() {
        return (this.f27832e || this.f27851k.f27983q == PopupPosition.Left) && this.f27851k.f27983q != PopupPosition.Right;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.AttachPopupView, com.lxj.xpopup.core.BasePopupView
    public PopupAnimator getPopupAnimator() {
        ScrollScaleAnimator dVar;
        if (m13049v()) {
            dVar = new ScrollScaleAnimator(getPopupContentView(), PopupAnimation.ScrollAlphaFromRight);
        } else {
            dVar = new ScrollScaleAnimator(getPopupContentView(), PopupAnimation.ScrollAlphaFromLeft);
        }
        dVar.f27758c = true;
        return dVar;
    }
}
