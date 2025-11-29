package com.lxj.xpopup.core;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.FrameLayout.LayoutParams;
import androidx.annotation.NonNull;
import com.lxj.xpopup.R;
import com.lxj.xpopup.animator.PopupAnimator;
import com.lxj.xpopup.animator.ScaleAlphaAnimator;
import com.lxj.xpopup.enums.PopupAnimation;
import com.lxj.xpopup.util.XPopupUtils;

public class CenterPopupView extends BasePopupView {
    protected int bindItemLayoutId;
    protected int bindLayoutId;
    protected FrameLayout centerPopupContainer = ((FrameLayout) findViewById(R.id.centerPopupContainer));

    protected int getImplLayoutId() {
        return 0;
    }

    public CenterPopupView(@NonNull Context context) {
        super(context);
    }

    protected int getPopupLayoutId() {
        return R.layout._xpopup_center_popup_view;
    }

    protected void initPopupContent() {
        super.initPopupContent();
        View inflate = LayoutInflater.from(getContext()).inflate(getImplLayoutId(), this.centerPopupContainer, false);
        LayoutParams layoutParams = (LayoutParams) inflate.getLayoutParams();
        layoutParams.gravity = 17;
        this.centerPopupContainer.addView(inflate, layoutParams);
        getPopupContentView().setTranslationX((float) this.popupInfo.offsetX);
        getPopupContentView().setTranslationY((float) this.popupInfo.offsetY);
        XPopupUtils.applyPopupSize((ViewGroup) getPopupContentView(), getMaxWidth(), getMaxHeight());
    }

    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setTranslationY(0.0f);
    }

    protected int getMaxWidth() {
        int i = this.popupInfo.maxWidth;
        return i == 0 ? (int) (((float) XPopupUtils.getWindowWidth(getContext())) * 0.8f) : i;
    }

    protected PopupAnimator getPopupAnimator() {
        return new ScaleAlphaAnimator(getPopupContentView(), PopupAnimation.ScaleAlphaFromCenter);
    }
}
