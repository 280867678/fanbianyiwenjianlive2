package com.lxj.xpopup.core;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.lxj.xpopup.R;
import com.lxj.xpopup.animator.PopupAnimator;
import com.lxj.xpopup.enums.PopupPosition;
import com.lxj.xpopup.enums.PopupStatus;
import com.lxj.xpopup.util.KeyboardUtils;
import com.lxj.xpopup.widget.PopupDrawerLayout;
import com.lxj.xpopup.widget.PopupDrawerLayout.OnCloseListener;

public abstract class DrawerPopupView extends BasePopupView {
    protected FrameLayout drawerContentContainer = ((FrameLayout) findViewById(R.id.drawerContentContainer));
    PopupDrawerLayout drawerLayout = ((PopupDrawerLayout) findViewById(R.id.drawerLayout));

    protected void doAfterShow() {
    }

    public void doDismissAnimation() {
    }

    public int getAnimationDuration() {
        return 0;
    }

    protected PopupAnimator getPopupAnimator() {
        return null;
    }

    public DrawerPopupView(@NonNull Context context) {
        super(context);
        this.drawerContentContainer.addView(LayoutInflater.from(getContext()).inflate(getImplLayoutId(), this.drawerContentContainer, false));
    }

    protected int getPopupLayoutId() {
        return R.layout._xpopup_drawer_popup_view;
    }

    protected void initPopupContent() {
        super.initPopupContent();
        this.drawerLayout.enableShadow = this.popupInfo.hasShadowBg.booleanValue();
        this.drawerLayout.isCanClose = this.popupInfo.isDismissOnTouchOutside.booleanValue();
        this.drawerLayout.setOnCloseListener(new OnCloseListener() {
            public void onClose() {
                DrawerPopupView.this.doAfterDismiss();
            }

            public void onOpen() {
                super.doAfterShow();
            }

            public void onDismissing(float f) {
                f = DrawerPopupView.this;
                f.drawerLayout.isDrawStatusBarShadow = f.popupInfo.hasStatusBarShadow.booleanValue();
            }
        });
        getPopupImplView().setTranslationX((float) this.popupInfo.offsetX);
        getPopupImplView().setTranslationY((float) this.popupInfo.offsetY);
        PopupDrawerLayout popupDrawerLayout = this.drawerLayout;
        PopupPosition popupPosition = this.popupInfo.popupPosition;
        if (popupPosition == null) {
            popupPosition = PopupPosition.Left;
        }
        popupDrawerLayout.setDrawerPosition(popupPosition);
        this.drawerLayout.enableDrag = this.popupInfo.enableDrag.booleanValue();
        this.drawerLayout.setOnClickListener(new DrawerPopupView$2(this));
    }

    public void doShowAnimation() {
        this.drawerLayout.open();
    }

    public void dismiss() {
        PopupStatus popupStatus = this.popupStatus;
        PopupStatus popupStatus2 = PopupStatus.Dismissing;
        if (popupStatus != popupStatus2) {
            this.popupStatus = popupStatus2;
            if (this.popupInfo.autoOpenSoftInput.booleanValue()) {
                KeyboardUtils.hideSoftInput(this);
            }
            clearFocus();
            this.drawerLayout.close();
            super.dismiss();
        }
    }

    protected View getTargetSizeView() {
        return getPopupImplView();
    }
}
