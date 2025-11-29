package com.lxj.xpopup.core;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import androidx.annotation.NonNull;
import com.lxj.xpopup.animator.PopupAnimator;
import com.lxj.xpopup.animator.ScrollScaleAnimator;
import com.lxj.xpopup.enums.PopupAnimation;
import com.lxj.xpopup.enums.PopupPosition;
import com.lxj.xpopup.util.XPopupUtils;

public class HorizontalAttachPopupView extends AttachPopupView {
    public HorizontalAttachPopupView(@NonNull Context context) {
        super(context);
    }

    protected void initPopupContent() {
        super.initPopupContent();
        int i = this.popupInfo.offsetY;
        if (i == 0) {
            i = XPopupUtils.dp2px(getContext(), 0.0f);
        }
        this.defaultOffsetY = i;
        i = this.popupInfo.offsetX;
        if (i == 0) {
            i = XPopupUtils.dp2px(getContext(), 4.0f);
        }
        this.defaultOffsetX = i;
    }

    protected void doAttach() {
        float f;
        float f2;
        int measuredWidth = getPopupContentView().getMeasuredWidth();
        int measuredHeight = getPopupContentView().getMeasuredHeight();
        PopupInfo popupInfo = this.popupInfo;
        PointF pointF = popupInfo.touchPoint;
        boolean z = true;
        if (pointF != null) {
            if (pointF.x <= ((float) (XPopupUtils.getWindowWidth(getContext()) / 2))) {
                z = false;
            }
            this.isShowLeft = z;
            f = (this.popupInfo.touchPoint.y - (((float) measuredHeight) * 0.5f)) + ((float) this.defaultOffsetY);
            f2 = isShowLeftToTarget() ? (this.popupInfo.touchPoint.x - ((float) measuredWidth)) - ((float) this.defaultOffsetX) : ((float) this.defaultOffsetX) + this.popupInfo.touchPoint.x;
        } else {
            int[] iArr = new int[2];
            popupInfo.getAtView().getLocationOnScreen(iArr);
            Rect rect = new Rect(iArr[0], iArr[1], iArr[0] + this.popupInfo.getAtView().getMeasuredWidth(), iArr[1] + this.popupInfo.getAtView().getMeasuredHeight());
            if ((rect.left + rect.right) / 2 <= XPopupUtils.getWindowWidth(getContext()) / 2) {
                z = false;
            }
            this.isShowLeft = z;
            f2 = isShowLeftToTarget() ? (float) ((rect.left - measuredWidth) - this.defaultOffsetX) : (float) (rect.right + this.defaultOffsetX);
            f = (float) ((rect.top + ((rect.height() - measuredHeight) / 2)) + this.defaultOffsetY);
        }
        getPopupContentView().setTranslationX(f2);
        getPopupContentView().setTranslationY(f);
    }

    private boolean isShowLeftToTarget() {
        return (this.isShowLeft || this.popupInfo.popupPosition == PopupPosition.Left) && this.popupInfo.popupPosition != PopupPosition.Right;
    }

    protected PopupAnimator getPopupAnimator() {
        PopupAnimator scrollScaleAnimator;
        if (isShowLeftToTarget()) {
            scrollScaleAnimator = new ScrollScaleAnimator(getPopupContentView(), PopupAnimation.ScrollAlphaFromRight);
        } else {
            scrollScaleAnimator = new ScrollScaleAnimator(getPopupContentView(), PopupAnimation.ScrollAlphaFromLeft);
        }
        scrollScaleAnimator.isOnlyScaleX = true;
        return scrollScaleAnimator;
    }
}
