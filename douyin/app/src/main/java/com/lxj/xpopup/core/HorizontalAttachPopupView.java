package com.lxj.xpopup.core;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Build;
import androidx.annotation.NonNull;
import com.lxj.xpopup.c.b;
import com.lxj.xpopup.c.d;
import com.lxj.xpopup.e.c;
import com.lxj.xpopup.enums.PopupAnimation;
import com.lxj.xpopup.enums.PopupPosition;

/* loaded from: classes2.dex */
public class HorizontalAttachPopupView extends AttachPopupView {
    public HorizontalAttachPopupView(@NonNull Context context) {
        super(context);
    }

    private boolean w() {
        return (this.G0 || this.o0.q == PopupPosition.Left) && this.o0.q != PopupPosition.Right;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.AttachPopupView, com.lxj.xpopup.core.BasePopupView
    public b getPopupAnimator() {
        d dVar;
        if (w()) {
            dVar = new d(getPopupContentView(), PopupAnimation.ScrollAlphaFromRight);
        } else {
            dVar = new d(getPopupContentView(), PopupAnimation.ScrollAlphaFromLeft);
        }
        dVar.i = true;
        return dVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.AttachPopupView, com.lxj.xpopup.core.BasePopupView
    public void l() {
        super.l();
        int i = this.o0.t;
        if (i == 0) {
            i = c.a(getContext(), 0.0f);
        }
        this.C0 = i;
        int i2 = this.o0.s;
        if (i2 == 0) {
            i2 = c.a(getContext(), 4.0f);
        }
        this.D0 = i2;
        if (!this.o0.e.booleanValue() && Build.VERSION.SDK_INT < 21 && getPopupBackground() == null) {
            int i3 = this.D0;
            int i4 = this.H0;
            this.D0 = i3 - i4;
            this.C0 -= i4;
        }
    }

    @Override // com.lxj.xpopup.core.AttachPopupView
    protected void u() {
        float f;
        float f2;
        int measuredWidth = getPopupContentView().getMeasuredWidth();
        int measuredHeight = getPopupContentView().getMeasuredHeight();
        a aVar = this.o0;
        PointF pointF = aVar.j;
        boolean z = true;
        if (pointF != null) {
            if (pointF.x <= c.b(getContext()) / 2) {
                z = false;
            }
            this.G0 = z;
            f2 = w() ? (this.o0.j.x - measuredWidth) - this.D0 : this.D0 + this.o0.j.x;
            f = (this.o0.j.y - (measuredHeight * 0.5f)) + this.C0;
        } else {
            int[] iArr = new int[2];
            aVar.a().getLocationOnScreen(iArr);
            Rect rect = new Rect(iArr[0], iArr[1], iArr[0] + this.o0.a().getMeasuredWidth(), iArr[1] + this.o0.a().getMeasuredHeight());
            if ((rect.left + rect.right) / 2 <= c.b(getContext()) / 2) {
                z = false;
            }
            this.G0 = z;
            f2 = w() ? (rect.left - measuredWidth) + this.D0 : rect.right + this.D0;
            f = rect.top + ((rect.height() - measuredHeight) / 2) + this.C0;
        }
        getPopupContentView().setTranslationX(f2);
        getPopupContentView().setTranslationY(f);
    }
}
