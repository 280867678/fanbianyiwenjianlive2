package com.gg.ssp.ui.widget.xpopup.impl;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.support.annotation.NonNull;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.gg.ssp.ui.widget.xpopup.a;
import com.gg.ssp.ui.widget.xpopup.a.e;
import com.gg.ssp.ui.widget.xpopup.a.l;
import com.gg.ssp.ui.widget.xpopup.core.CenterPopupView;
import com.gg.ssp.ui.widget.xpopup.d.d;

public class FullScreenPopupView extends CenterPopupView {
    Paint h = new Paint();
    Rect i;

    /* access modifiers changed from: protected */
    @Override // com.gg.ssp.ui.widget.xpopup.core.BasePopupView, com.gg.ssp.ui.widget.xpopup.core.CenterPopupView
    public int getMaxWidth() {
        return 0;
    }

    public FullScreenPopupView(@NonNull Context context) {
        super(context);
    }

    /* access modifiers changed from: protected */
    @Override // com.gg.ssp.ui.widget.xpopup.core.BasePopupView, com.gg.ssp.ui.widget.xpopup.core.CenterPopupView
    public void i() {
        super.i();
        this.a.e = false;
    }

    @Override // com.gg.ssp.ui.widget.xpopup.core.BasePopupView, com.gg.ssp.ui.widget.xpopup.d.a.e
    public void a(boolean z) {
        if (!z) {
            c();
            getPopupContentView().setPadding(0, 0, 0, 0);
            return;
        }
        b(true);
    }

    /* access modifiers changed from: protected */
    @Override // com.gg.ssp.ui.widget.xpopup.core.BasePopupView
    public void b(boolean z) {
        int rotation = ((WindowManager) getContext().getSystemService("window")).getDefaultDisplay().getRotation();
        View popupContentView = getPopupContentView();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) popupContentView.getLayoutParams();
        layoutParams.gravity = 48;
        popupContentView.setLayoutParams(layoutParams);
        int b = (z || d.c(getContext())) ? d.b() : 0;
        if (rotation == 0) {
            popupContentView.setPadding(popupContentView.getPaddingLeft(), popupContentView.getPaddingTop(), popupContentView.getPaddingRight(), b);
        } else if (rotation == 1 || rotation == 3) {
            popupContentView.setPadding(popupContentView.getPaddingLeft(), popupContentView.getPaddingTop(), popupContentView.getPaddingRight(), 0);
        }
    }

    /* access modifiers changed from: protected */
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.a.q.booleanValue()) {
            this.h.setColor(a.a);
            this.i = new Rect(0, 0, d.a(getContext()), d.a());
            canvas.drawRect(this.i, this.h);
        }
    }

    /* access modifiers changed from: protected */
    @Override // com.gg.ssp.ui.widget.xpopup.core.BasePopupView, com.gg.ssp.ui.widget.xpopup.core.CenterPopupView
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.h = null;
    }

    /* access modifiers changed from: protected */
    @Override // com.gg.ssp.ui.widget.xpopup.core.BasePopupView, com.gg.ssp.ui.widget.xpopup.core.CenterPopupView
    public e getPopupAnimator() {
        return new l(getPopupContentView(), com.gg.ssp.ui.widget.xpopup.b.a.TranslateFromBottom);
    }
}
