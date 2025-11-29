package com.lxj.xpopup.impl;

import android.content.Context;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroup.MarginLayoutParams;
import android.widget.FrameLayout.LayoutParams;
import androidx.annotation.NonNull;
import com.lxj.xpopup.animator.PopupAnimator;
import com.lxj.xpopup.animator.TranslateAnimator;
import com.lxj.xpopup.core.AttachPopupView;
import com.lxj.xpopup.core.FullScreenDialog;
import com.lxj.xpopup.enums.PopupAnimation;
import com.lxj.xpopup.enums.PopupPosition;
import com.lxj.xpopup.interfaces.OnClickOutsideListener;
import com.lxj.xpopup.util.XPopupUtils;

public abstract class PartShadowPopupView extends AttachPopupView {
    protected void applyBg() {
    }

    public PartShadowPopupView(@NonNull Context context) {
        super(context);
    }

    protected void initPopupContent() {
        super.initPopupContent();
        int i = this.popupInfo.offsetY;
        if (i == 0) {
            i = this.defaultOffsetY;
        }
        this.defaultOffsetY = i;
        i = this.popupInfo.offsetX;
        if (i == 0) {
            i = this.defaultOffsetX;
        }
        this.defaultOffsetX = i;
        if (this.popupInfo.hasShadowBg.booleanValue()) {
            this.shadowBgAnimator.targetView = getPopupContentView();
        }
    }

    public void onNavigationBarChange(boolean z) {
        super.onNavigationBarChange(z);
        if (!z) {
            LayoutParams layoutParams = (LayoutParams) getPopupContentView().getLayoutParams();
            layoutParams.height = XPopupUtils.getWindowHeight(getContext());
            getPopupContentView().setLayoutParams(layoutParams);
        }
    }

    protected void doAttach() {
        if (this.popupInfo.getAtView() != null) {
            MarginLayoutParams marginLayoutParams = (MarginLayoutParams) getPopupContentView().getLayoutParams();
            marginLayoutParams.width = getMeasuredWidth();
            if (this.popupInfo.isCenterHorizontal && getPopupImplView() != null) {
                getPopupImplView().setTranslationX((((float) XPopupUtils.getWindowWidth(getContext())) / 2.0f) - (((float) getPopupContentView().getMeasuredWidth()) / 2.0f));
            }
            int[] iArr = new int[2];
            this.popupInfo.getAtView().getLocationOnScreen(iArr);
            Rect rect = new Rect(iArr[0], iArr[1], iArr[0] + this.popupInfo.getAtView().getMeasuredWidth(), iArr[1] + this.popupInfo.getAtView().getMeasuredHeight());
            View childAt;
            LayoutParams layoutParams;
            if ((rect.top + (rect.height() / 2) > getMeasuredHeight() / 2 || this.popupInfo.popupPosition == PopupPosition.Top) && this.popupInfo.popupPosition != PopupPosition.Bottom) {
                marginLayoutParams.height = rect.top;
                this.isShowUp = true;
                childAt = ((ViewGroup) getPopupContentView()).getChildAt(0);
                layoutParams = (LayoutParams) childAt.getLayoutParams();
                layoutParams.gravity = 80;
                if (getMaxHeight() != 0) {
                    layoutParams.height = Math.min(childAt.getMeasuredHeight(), getMaxHeight());
                }
                childAt.setLayoutParams(layoutParams);
            } else {
                int measuredHeight = getMeasuredHeight();
                int i = rect.bottom;
                marginLayoutParams.height = measuredHeight - i;
                this.isShowUp = false;
                marginLayoutParams.topMargin = i;
                childAt = ((ViewGroup) getPopupContentView()).getChildAt(0);
                layoutParams = (LayoutParams) childAt.getLayoutParams();
                layoutParams.gravity = 48;
                if (getMaxHeight() != 0) {
                    layoutParams.height = Math.min(childAt.getMeasuredHeight(), getMaxHeight());
                }
                childAt.setLayoutParams(layoutParams);
            }
            getPopupContentView().setLayoutParams(marginLayoutParams);
            this.attachPopupContainer.setOnLongClickListener(new PartShadowPopupView$1(this));
            this.attachPopupContainer.setOnClickOutsideListener(new OnClickOutsideListener() {
                public void onClickOutside() {
                    if (PartShadowPopupView.this.popupInfo.isDismissOnTouchOutside.booleanValue()) {
                        PartShadowPopupView.this.dismiss();
                    }
                }
            });
            return;
        }
        throw new IllegalArgumentException("atView must not be null for PartShadowPopupView！");
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.popupInfo.isDismissOnTouchOutside.booleanValue()) {
            dismiss();
        }
        FullScreenDialog fullScreenDialog = this.dialog;
        if (fullScreenDialog != null && this.popupInfo.isClickThrough) {
            fullScreenDialog.passClick(motionEvent);
        }
        return this.popupInfo.isClickThrough;
    }

    protected PopupAnimator getPopupAnimator() {
        return new TranslateAnimator(getPopupImplView(), this.isShowUp ? PopupAnimation.TranslateFromBottom : PopupAnimation.TranslateFromTop);
    }
}
