package com.lxj.xpopup.core;

import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import androidx.annotation.NonNull;
import com.lxj.xpopup.enums.PopupAnimation;
import com.lxj.xpopup.enums.PopupPosition;
import com.lxj.xpopup.p251a.PopupAnimator;
import com.lxj.xpopup.p251a.ScrollScaleAnimator;
import com.lxj.xpopup.p253c.XPopupUtils;

/* loaded from: classes2.dex */
public class HorizontalAttachPopupView extends AttachPopupView {
    public HorizontalAttachPopupView(@NonNull Context context) {
        super(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.AttachPopupView, com.lxj.xpopup.core.BasePopupView
    /* renamed from: a */
    public void mo10540a() {
        super.mo10540a();
        this.f25644a = this.f25667k.f25802t == 0 ? XPopupUtils.m10690a(getContext(), 0.0f) : this.f25667k.f25802t;
        this.f25645b = this.f25667k.f25801s == 0 ? XPopupUtils.m10690a(getContext(), 4.0f) : this.f25667k.f25801s;
        if (!this.f25667k.f25787e.booleanValue() && Build.VERSION.SDK_INT < 21 && getPopupBackground() == null) {
            this.f25645b -= this.f25649f;
            this.f25644a -= this.f25649f;
        }
    }

    @Override // com.lxj.xpopup.core.AttachPopupView
    /* renamed from: b */
    protected void mo10538b() {
        float f;
        float f2;
        int measuredWidth = getPopupContentView().getMeasuredWidth();
        int measuredHeight = getPopupContentView().getMeasuredHeight();
        boolean z = true;
        if (this.f25667k.f25792j != null) {
            if (this.f25667k.f25792j.x <= XPopupUtils.m10691a(getContext()) / 2) {
                z = false;
            }
            this.f25648e = z;
            f = m10646v() ? (this.f25667k.f25792j.x - measuredWidth) - this.f25645b : this.f25645b + this.f25667k.f25792j.x;
            f2 = (this.f25667k.f25792j.y - (measuredHeight * 0.5f)) + this.f25644a;
        } else {
            int[] iArr = new int[2];
            this.f25667k.m10578a().getLocationOnScreen(iArr);
            Rect rect = new Rect(iArr[0], iArr[1], iArr[0] + this.f25667k.m10578a().getMeasuredWidth(), iArr[1] + this.f25667k.m10578a().getMeasuredHeight());
            if ((rect.left + rect.right) / 2 <= XPopupUtils.m10691a(getContext()) / 2) {
                z = false;
            }
            this.f25648e = z;
            f = m10646v() ? (rect.left - measuredWidth) + this.f25645b : rect.right + this.f25645b;
            f2 = rect.top + ((rect.height() - measuredHeight) / 2) + this.f25644a;
        }
        getPopupContentView().setTranslationX(f);
        getPopupContentView().setTranslationY(f2);
    }

    /* renamed from: v */
    private boolean m10646v() {
        return (this.f25648e || this.f25667k.f25799q == PopupPosition.Left) && this.f25667k.f25799q != PopupPosition.Right;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.AttachPopupView, com.lxj.xpopup.core.BasePopupView
    public PopupAnimator getPopupAnimator() {
        ScrollScaleAnimator dVar;
        if (m10646v()) {
            dVar = new ScrollScaleAnimator(getPopupContentView(), PopupAnimation.ScrollAlphaFromRight);
        } else {
            dVar = new ScrollScaleAnimator(getPopupContentView(), PopupAnimation.ScrollAlphaFromLeft);
        }
        dVar.f25574c = true;
        return dVar;
    }
}
