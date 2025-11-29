package com.lxj.xpopup.impl;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.core.CenterPopupView;
import com.lxj.xpopup.enums.PopupAnimation;
import com.lxj.xpopup.p275a.PopupAnimator;
import com.lxj.xpopup.p275a.TranslateAnimator;
import com.lxj.xpopup.p277c.XPopupUtils;

/* loaded from: classes2.dex */
public class FullScreenPopupView extends CenterPopupView {

    /* renamed from: d */
    Paint f28041d = new Paint();

    /* renamed from: e */
    Rect f28042e;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getMaxWidth() {
        return 0;
    }

    public FullScreenPopupView(@NonNull Context context) {
        super(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    /* renamed from: a */
    public void mo6314a() {
        super.mo6314a();
        this.f27851k.f27971e = false;
    }

    @Override // com.lxj.xpopup.core.BasePopupView, com.lxj.xpopup.p277c.p278a.OnNavigationBarListener
    /* renamed from: a */
    public void mo12952a(boolean z) {
        if (!z) {
            m13064e();
            getPopupContentView().setPadding(0, 0, 0, 0);
            return;
        }
        mo12960b(true);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: b */
    protected void mo12960b(boolean z) {
        int rotation = ((WindowManager) getContext().getSystemService("window")).getDefaultDisplay().getRotation();
        View popupContentView = getPopupContentView();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) popupContentView.getLayoutParams();
        layoutParams.gravity = 48;
        popupContentView.setLayoutParams(layoutParams);
        int b = (z || XPopupUtils.m13076c(getContext())) ? XPopupUtils.m13080b() : 0;
        if (rotation == 0) {
            popupContentView.setPadding(popupContentView.getPaddingLeft(), popupContentView.getPaddingTop(), popupContentView.getPaddingRight(), b);
        } else if (rotation == 1 || rotation == 3) {
            popupContentView.setPadding(popupContentView.getPaddingLeft(), popupContentView.getPaddingTop(), popupContentView.getPaddingRight(), 0);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.f27851k.f27984r.booleanValue()) {
            this.f28041d.setColor(XPopup.f27787a);
            this.f28042e = new Rect(0, 0, XPopupUtils.m13093a(getContext()), XPopupUtils.m13097a());
            canvas.drawRect(this.f28042e, this.f28041d);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f28041d = null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public PopupAnimator getPopupAnimator() {
        return new TranslateAnimator(getPopupContentView(), PopupAnimation.TranslateFromBottom);
    }
}
