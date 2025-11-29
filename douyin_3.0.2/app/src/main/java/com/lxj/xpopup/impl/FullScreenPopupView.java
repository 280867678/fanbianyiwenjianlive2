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
import com.lxj.xpopup.p251a.PopupAnimator;
import com.lxj.xpopup.p251a.TranslateAnimator;
import com.lxj.xpopup.p253c.XPopupUtils;

/* loaded from: classes2.dex */
public class FullScreenPopupView extends CenterPopupView {

    /* renamed from: d */
    Paint f25857d = new Paint();

    /* renamed from: e */
    Rect f25858e;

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
    public void mo10540a() {
        super.mo10540a();
        this.f25667k.f25787e = false;
    }

    @Override // com.lxj.xpopup.core.BasePopupView, com.lxj.xpopup.p253c.p254a.OnNavigationBarListener
    /* renamed from: a */
    public void mo10539a(boolean z) {
        if (!z) {
            m10662e();
            getPopupContentView().setPadding(0, 0, 0, 0);
            return;
        }
        mo10548b(true);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: b */
    protected void mo10548b(boolean z) {
        int rotation = ((WindowManager) getContext().getSystemService("window")).getDefaultDisplay().getRotation();
        View popupContentView = getPopupContentView();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) popupContentView.getLayoutParams();
        layoutParams.gravity = 48;
        popupContentView.setLayoutParams(layoutParams);
        int b = (z || XPopupUtils.m10674c(getContext())) ? XPopupUtils.m10678b() : 0;
        if (rotation == 0) {
            popupContentView.setPadding(popupContentView.getPaddingLeft(), popupContentView.getPaddingTop(), popupContentView.getPaddingRight(), b);
        } else if (rotation == 1 || rotation == 3) {
            popupContentView.setPadding(popupContentView.getPaddingLeft(), popupContentView.getPaddingTop(), popupContentView.getPaddingRight(), 0);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.f25667k.f25800r.booleanValue()) {
            this.f25857d.setColor(XPopup.f25603a);
            this.f25858e = new Rect(0, 0, XPopupUtils.m10691a(getContext()), XPopupUtils.m10695a());
            canvas.drawRect(this.f25858e, this.f25857d);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f25857d = null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public PopupAnimator getPopupAnimator() {
        return new TranslateAnimator(getPopupContentView(), PopupAnimation.TranslateFromBottom);
    }
}
