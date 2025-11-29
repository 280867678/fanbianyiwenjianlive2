package com.lxj.xpopup.impl;

import android.animation.ArgbEvaluator;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout.LayoutParams;
import androidx.annotation.NonNull;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.animator.PopupAnimator;
import com.lxj.xpopup.animator.TranslateAnimator;
import com.lxj.xpopup.core.CenterPopupView;
import com.lxj.xpopup.enums.PopupAnimation;
import com.lxj.xpopup.util.XPopupUtils;

public class FullScreenPopupView extends CenterPopupView {
    public ArgbEvaluator argbEvaluator = new ArgbEvaluator();
    int currColor = null;
    Paint paint = new Paint();
    Rect shadowRect;

    protected int getMaxWidth() {
        return 0;
    }

    public FullScreenPopupView(@NonNull Context context) {
        super(context);
    }

    protected void initPopupContent() {
        super.initPopupContent();
        this.popupInfo.hasShadowBg = Boolean.valueOf(false);
    }

    public void onNavigationBarChange(boolean z) {
        if (z) {
            applySize(true);
            return;
        }
        applyFull();
        getPopupContentView().setPadding(0, 0, 0, 0);
    }

    protected void applySize(boolean z) {
        int rotation = ((WindowManager) getContext().getSystemService("window")).getDefaultDisplay().getRotation();
        View popupContentView = getPopupContentView();
        LayoutParams layoutParams = (LayoutParams) popupContentView.getLayoutParams();
        layoutParams.gravity = 48;
        popupContentView.setLayoutParams(layoutParams);
        if (z || XPopupUtils.isNavBarVisible(this.dialog.getWindow())) {
            XPopupUtils.getNavBarHeight();
        }
        if (rotation == 0) {
            popupContentView.setPadding(popupContentView.getPaddingLeft(), popupContentView.getPaddingTop(), popupContentView.getPaddingRight(), 0);
        } else if (rotation == 1 || rotation == 3) {
            popupContentView.setPadding(popupContentView.getPaddingLeft(), popupContentView.getPaddingTop(), popupContentView.getPaddingRight(), 0);
        }
    }

    protected void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.popupInfo.hasStatusBarShadow.booleanValue()) {
            this.paint.setColor(this.currColor);
            this.shadowRect = new Rect(0, 0, XPopupUtils.getWindowWidth(getContext()), XPopupUtils.getStatusBarHeight());
            canvas.drawRect(this.shadowRect, this.paint);
        }
    }

    protected void doShowAnimation() {
        super.doShowAnimation();
        doStatusBarColorTransform(true);
    }

    protected void doDismissAnimation() {
        super.doDismissAnimation();
        doStatusBarColorTransform(false);
    }

    public void doStatusBarColorTransform(boolean z) {
        if (this.popupInfo.hasStatusBarShadow.booleanValue()) {
            TypeEvaluator typeEvaluator = this.argbEvaluator;
            Object[] objArr = new Object[2];
            int i = 0;
            objArr[0] = Integer.valueOf(z ? 0 : XPopup.statusBarShadowColor);
            if (z) {
                i = XPopup.statusBarShadowColor;
            }
            objArr[1] = Integer.valueOf(i);
            z = ValueAnimator.ofObject(typeEvaluator, objArr);
            z.addUpdateListener(new FullScreenPopupView$1(this));
            z.setDuration((long) XPopup.getAnimationDuration()).start();
        }
    }

    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.paint = null;
    }

    protected PopupAnimator getPopupAnimator() {
        return new TranslateAnimator(getPopupContentView(), PopupAnimation.TranslateFromBottom);
    }
}
