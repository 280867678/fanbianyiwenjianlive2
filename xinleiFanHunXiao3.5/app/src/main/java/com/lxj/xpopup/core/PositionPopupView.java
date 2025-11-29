package com.lxj.xpopup.core;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.lxj.xpopup.C3278R;
import com.lxj.xpopup.animator.PopupAnimator;
import com.lxj.xpopup.animator.ScaleAlphaAnimator;
import com.lxj.xpopup.enums.PopupAnimation;
import com.lxj.xpopup.util.XPopupUtils;
import com.lxj.xpopup.widget.PartShadowContainer;

/* loaded from: classes7.dex */
public class PositionPopupView extends BasePopupView {
    PartShadowContainer attachPopupContainer = (PartShadowContainer) findViewById(C3278R.C3283id.attachPopupContainer);

    public PositionPopupView(@NonNull Context context) {
        super(context);
        this.attachPopupContainer.addView(LayoutInflater.from(getContext()).inflate(getImplLayoutId(), (ViewGroup) this.attachPopupContainer, false));
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    protected int getPopupLayoutId() {
        return C3278R.C3285layout._xpopup_attach_popup_view;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public void initPopupContent() {
        super.initPopupContent();
        XPopupUtils.applyPopupSize((ViewGroup) getPopupContentView(), getMaxWidth(), getMaxHeight(), new Runnable() { // from class: com.lxj.xpopup.core.PositionPopupView.1
            @Override // java.lang.Runnable
            public void run() {
                PositionPopupView positionPopupView = PositionPopupView.this;
                PopupInfo popupInfo = positionPopupView.popupInfo;
                if (popupInfo.isCenterHorizontal) {
                    PositionPopupView.this.attachPopupContainer.setTranslationX((XPopupUtils.getWindowWidth(positionPopupView.getContext()) - PositionPopupView.this.attachPopupContainer.getMeasuredWidth()) / 2.0f);
                } else {
                    positionPopupView.attachPopupContainer.setTranslationX(popupInfo.offsetX);
                }
                PositionPopupView positionPopupView2 = PositionPopupView.this;
                positionPopupView2.attachPopupContainer.setTranslationY(positionPopupView2.popupInfo.offsetY);
            }
        });
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    protected PopupAnimator getPopupAnimator() {
        return new ScaleAlphaAnimator(getPopupContentView(), PopupAnimation.ScaleAlphaFromCenter);
    }
}
