package com.lxj.xpopup.core;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build.VERSION;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.ViewGroup.LayoutParams;
import androidx.annotation.NonNull;
import com.lxj.xpopup.R;
import com.lxj.xpopup.animator.PopupAnimator;
import com.lxj.xpopup.animator.ScrollScaleAnimator;
import com.lxj.xpopup.enums.PopupAnimation;
import com.lxj.xpopup.enums.PopupPosition;
import com.lxj.xpopup.util.XPopupUtils;
import com.lxj.xpopup.widget.PartShadowContainer;

public abstract class AttachPopupView extends BasePopupView {
    protected PartShadowContainer attachPopupContainer = ((PartShadowContainer) findViewById(R.id.attachPopupContainer));
    protected int bgDrawableMargin = 6;
    protected int defaultOffsetX = 0;
    protected int defaultOffsetY = 0;
    boolean isShowLeft;
    public boolean isShowUp;
    float maxX = 0.0f;
    float maxY = ((float) XPopupUtils.getWindowHeight(getContext()));
    float translationX = 0.0f;
    float translationY = 0.0f;

    public AttachPopupView(@NonNull Context context) {
        super(context);
    }

    protected int getPopupLayoutId() {
        return R.layout._xpopup_attach_popup_view;
    }

    protected void initPopupContent() {
        super.initPopupContent();
        this.attachPopupContainer.addView(LayoutInflater.from(getContext()).inflate(getImplLayoutId(), this.attachPopupContainer, false));
        if (this.popupInfo.getAtView() == null) {
            if (this.popupInfo.touchPoint == null) {
                throw new IllegalArgumentException("atView() or touchPoint must not be null for AttachPopupView ！");
            }
        }
        int i = this.popupInfo.offsetY;
        if (i == 0) {
            i = XPopupUtils.dp2px(getContext(), 4.0f);
        }
        this.defaultOffsetY = i;
        i = this.popupInfo.offsetX;
        if (i == 0) {
            i = XPopupUtils.dp2px(getContext(), 0.0f);
        }
        this.defaultOffsetX = i;
        this.attachPopupContainer.setTranslationX((float) this.popupInfo.offsetX);
        this.attachPopupContainer.setTranslationY((float) this.popupInfo.offsetY);
        applyBg();
        XPopupUtils.applyPopupSize((ViewGroup) getPopupContentView(), getMaxWidth(), getMaxHeight(), new AttachPopupView$1(this));
    }

    protected void applyBg() {
        if (!this.popupInfo.hasShadowBg.booleanValue()) {
            if (VERSION.SDK_INT >= 21) {
                if (getPopupImplView().getBackground() != null) {
                    this.attachPopupContainer.setBackground(getPopupImplView().getBackground().getConstantState().newDrawable());
                    getPopupImplView().setBackground(null);
                } else {
                    this.attachPopupContainer.setBackgroundColor(-1);
                }
                this.attachPopupContainer.setElevation((float) XPopupUtils.dp2px(getContext(), 20.0f));
            } else if (getPopupImplView().getBackground() == null) {
                int i = this.defaultOffsetX;
                int i2 = this.bgDrawableMargin;
                this.defaultOffsetX = i - i2;
                this.defaultOffsetY -= i2;
                this.attachPopupContainer.setBackgroundResource(R.drawable._xpopup_shadow);
            } else {
                Drawable newDrawable = getPopupImplView().getBackground().getConstantState().newDrawable();
                getPopupImplView().setBackground(null);
                this.attachPopupContainer.setBackground(newDrawable);
            }
        }
    }

    protected void doAttach() {
        PopupInfo popupInfo = this.popupInfo;
        PointF pointF = popupInfo.touchPoint;
        boolean z = true;
        if (pointF != null) {
            this.maxX = Math.max(pointF.x - ((float) getPopupContentView().getMeasuredWidth()), 0.0f);
            if ((this.popupInfo.touchPoint.y + ((float) getPopupContentView().getMeasuredHeight()) > this.maxY ? 1 : null) != null) {
                this.isShowUp = this.popupInfo.touchPoint.y > ((float) (XPopupUtils.getWindowHeight(getContext()) / 2));
            } else {
                this.isShowUp = false;
            }
            if (this.popupInfo.touchPoint.x >= ((float) (XPopupUtils.getWindowWidth(getContext()) / 2))) {
                z = false;
            }
            this.isShowLeft = z;
            LayoutParams layoutParams;
            if (isShowUpToTarget()) {
                if (((float) getPopupContentView().getMeasuredHeight()) > this.popupInfo.touchPoint.y) {
                    layoutParams = getPopupContentView().getLayoutParams();
                    layoutParams.height = (int) (this.popupInfo.touchPoint.y - ((float) XPopupUtils.getStatusBarHeight()));
                    getPopupContentView().setLayoutParams(layoutParams);
                }
            } else if (((float) getPopupContentView().getMeasuredHeight()) + this.popupInfo.touchPoint.y > ((float) XPopupUtils.getWindowHeight(getContext()))) {
                layoutParams = getPopupContentView().getLayoutParams();
                layoutParams.height = (int) (((float) XPopupUtils.getWindowHeight(getContext())) - this.popupInfo.touchPoint.y);
                getPopupContentView().setLayoutParams(layoutParams);
            }
            getPopupContentView().post(new AttachPopupView$2(this));
            return;
        }
        int[] iArr = new int[2];
        popupInfo.getAtView().getLocationOnScreen(iArr);
        Rect rect = new Rect(iArr[0], iArr[1], iArr[0] + this.popupInfo.getAtView().getMeasuredWidth(), iArr[1] + this.popupInfo.getAtView().getMeasuredHeight());
        this.maxX = (float) Math.max(rect.right - getPopupContentView().getMeasuredWidth(), 0);
        int i = (rect.left + rect.right) / 2;
        if ((((float) (rect.bottom + getPopupContentView().getMeasuredHeight())) > this.maxY ? 1 : null) != null) {
            this.isShowUp = (rect.top + rect.bottom) / 2 > XPopupUtils.getWindowHeight(getContext()) / 2;
        } else {
            this.isShowUp = false;
        }
        if (i >= XPopupUtils.getWindowWidth(getContext()) / 2) {
            z = false;
        }
        this.isShowLeft = z;
        LayoutParams layoutParams2;
        if (isShowUpToTarget()) {
            if (getPopupContentView().getMeasuredHeight() > rect.top) {
                layoutParams2 = getPopupContentView().getLayoutParams();
                layoutParams2.height = rect.top - XPopupUtils.getStatusBarHeight();
                getPopupContentView().setLayoutParams(layoutParams2);
            }
        } else if (getPopupContentView().getMeasuredHeight() + rect.bottom > XPopupUtils.getWindowHeight(getContext())) {
            layoutParams2 = getPopupContentView().getLayoutParams();
            layoutParams2.height = XPopupUtils.getWindowHeight(getContext()) - rect.bottom;
            getPopupContentView().setLayoutParams(layoutParams2);
        }
        getPopupContentView().post(new AttachPopupView$3(this, rect));
    }

    protected boolean isShowUpToTarget() {
        return (this.isShowUp || this.popupInfo.popupPosition == PopupPosition.Top) && this.popupInfo.popupPosition != PopupPosition.Bottom;
    }

    protected PopupAnimator getPopupAnimator() {
        PopupAnimator scrollScaleAnimator;
        if (isShowUpToTarget()) {
            scrollScaleAnimator = new ScrollScaleAnimator(getPopupContentView(), this.isShowLeft ? PopupAnimation.ScrollAlphaFromLeftBottom : PopupAnimation.ScrollAlphaFromRightBottom);
        } else {
            scrollScaleAnimator = new ScrollScaleAnimator(getPopupContentView(), this.isShowLeft ? PopupAnimation.ScrollAlphaFromLeftTop : PopupAnimation.ScrollAlphaFromRightTop);
        }
        return scrollScaleAnimator;
    }
}
