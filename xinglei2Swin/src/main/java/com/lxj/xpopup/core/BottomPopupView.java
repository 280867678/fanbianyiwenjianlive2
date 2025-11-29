package com.lxj.xpopup.core;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.lxj.xpopup.R;
import com.lxj.xpopup.animator.PopupAnimator;
import com.lxj.xpopup.animator.TranslateAnimator;
import com.lxj.xpopup.enums.PopupAnimation;
import com.lxj.xpopup.enums.PopupStatus;
import com.lxj.xpopup.util.KeyboardUtils;
import com.lxj.xpopup.util.XPopupUtils;
import com.lxj.xpopup.widget.SmartDragLayout;
import com.lxj.xpopup.widget.SmartDragLayout$OnCloseListener;

public class BottomPopupView extends BasePopupView {
    protected SmartDragLayout bottomPopupContainer;

    protected int getImplLayoutId() {
        return 0;
    }

    public BottomPopupView(@NonNull Context context) {
        super(context);
    }

    protected int getPopupLayoutId() {
        return R.layout._xpopup_bottom_popup_view;
    }

    protected void initPopupContent() {
        super.initPopupContent();
        this.bottomPopupContainer = (SmartDragLayout) findViewById(R.id.bottomPopupContainer);
        this.bottomPopupContainer.addView(LayoutInflater.from(getContext()).inflate(getImplLayoutId(), this.bottomPopupContainer, false));
        this.bottomPopupContainer.enableDrag(this.popupInfo.enableDrag.booleanValue());
        this.bottomPopupContainer.dismissOnTouchOutside(this.popupInfo.isDismissOnTouchOutside.booleanValue());
        this.bottomPopupContainer.hasShadowBg(this.popupInfo.hasShadowBg.booleanValue());
        this.bottomPopupContainer.isThreeDrag(this.popupInfo.isThreeDrag);
        getPopupImplView().setTranslationX((float) this.popupInfo.offsetX);
        getPopupImplView().setTranslationY((float) this.popupInfo.offsetY);
        XPopupUtils.applyPopupSize((ViewGroup) getPopupContentView(), getMaxWidth(), getMaxHeight());
        this.bottomPopupContainer.setOnCloseListener(new SmartDragLayout$OnCloseListener() {
            public void onClose() {
                BottomPopupView.this.doAfterDismiss();
            }

            public void onOpen() {
                super.doAfterShow();
            }
        });
        this.bottomPopupContainer.setOnClickListener(new BottomPopupView$2(this));
    }

    protected void doAfterShow() {
        if (!this.popupInfo.enableDrag.booleanValue()) {
            super.doAfterShow();
        }
    }

    public void doShowAnimation() {
        if (this.popupInfo.enableDrag.booleanValue()) {
            this.bottomPopupContainer.open();
        } else {
            super.doShowAnimation();
        }
    }

    public void doDismissAnimation() {
        if (this.popupInfo.enableDrag.booleanValue()) {
            this.bottomPopupContainer.close();
        } else {
            super.doDismissAnimation();
        }
    }

    public int getAnimationDuration() {
        return this.popupInfo.enableDrag.booleanValue() ? 0 : super.getAnimationDuration();
    }

    protected PopupAnimator getPopupAnimator() {
        return this.popupInfo.enableDrag.booleanValue() ? null : new TranslateAnimator(getPopupContentView(), PopupAnimation.TranslateFromBottom);
    }

    public void dismiss() {
        if (this.popupInfo.enableDrag.booleanValue()) {
            PopupStatus popupStatus = this.popupStatus;
            PopupStatus popupStatus2 = PopupStatus.Dismissing;
            if (popupStatus != popupStatus2) {
                this.popupStatus = popupStatus2;
                if (this.popupInfo.autoOpenSoftInput.booleanValue()) {
                    KeyboardUtils.hideSoftInput(this);
                }
                clearFocus();
                this.bottomPopupContainer.close();
            } else {
                return;
            }
        }
        super.dismiss();
    }

    protected int getMaxWidth() {
        int i = this.popupInfo.maxWidth;
        return i == 0 ? XPopupUtils.getWindowWidth(getContext()) : i;
    }

    protected View getTargetSizeView() {
        return getPopupImplView();
    }

    public SmartDragLayout getBottomPopupContainer() {
        return this.bottomPopupContainer;
    }
}
