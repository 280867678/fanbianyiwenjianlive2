package com.slzhibo.library.ui.view.widget.pop.basepopup;

import android.animation.Animator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build.VERSION;
import android.os.Message;
import android.util.Log;
import android.view.DisplayCutout;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.View.MeasureSpec;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup.MarginLayoutParams;
import android.view.ViewTreeObserver.OnGlobalLayoutListener;
import android.view.ViewTreeObserver.OnPreDrawListener;
import android.view.Window;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import com.slzhibo.library.R;
import com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupEvent.EventObserver;
import com.slzhibo.library.ui.view.widget.pop.blur.PopupBlurOption;
import com.slzhibo.library.ui.view.widget.pop.util.KeyboardUtils;
import com.slzhibo.library.ui.view.widget.pop.util.KeyboardUtils.OnKeyboardChangeListener;
import com.slzhibo.library.ui.view.widget.pop.util.PopupUiUtils;
import com.slzhibo.library.ui.view.widget.pop.util.PopupUtils;
import com.slzhibo.library.ui.view.widget.pop.util.log.PopupLog;
import java.util.Map.Entry;
import java.util.WeakHashMap;

final class BasePopupHelper implements OnKeyboardChangeListener, BasePopupFlag, ClearMemoryObject {
    private static final int CONTENT_VIEW_ID = R.id.base_popup_content_root;
    static final int DEFAULT_OVERLAY_NAVIGATION_BAR_MODE = 268435456;
    static final int DEFAULT_OVERLAY_STATUS_BAR_MODE = 805306368;
    static int showCount;
    Animation DEFAULT_MASK_DISMISS_ANIMATION = new AlphaAnimation(1.0f, 0.0f) {
    };
    Animation DEFAULT_MASK_SHOW_ANIMATION = new AlphaAnimation(0.0f, 1.0f) {
    };
    int alignBackgroundGravity;
    int animationStyleRes;
    int contentRootId = CONTENT_VIEW_ID;
    Rect cutoutSafeRect;
    private Runnable dismissAnimationDelayRunnable;
    long dismissDuration;
    WeakHashMap<Object, EventObserver> eventObserverMap;
    int flag = BasePopupFlag.IDLE;
    BasePopupWindow$GravityMode horizontalGravityMode;
    View keybaordAlignView;
    int keybaordAlignViewId;
    int lastOverLayStatusBarMode;
    int lastOverlayNavigationBarMode;
    int layoutDirection;
    MarginLayoutParams layoutParams;
    Rect mAnchorViewBound;
    EditText mAutoShowInputEdittext;
    Drawable mBackgroundDrawable;
    View mBackgroundView;
    PopupBlurOption mBlurOption;
    Animation mDismissAnimation;
    Animator mDismissAnimator;
    OnGlobalLayoutListener mGlobalLayoutListener;
    BasePopupWindow$KeyEventListener mKeyEventListener;
    OnKeyboardChangeListener mKeyboardStateChangeListener;
    View mLinkedTarget;
    LinkedViewLayoutChangeListenerWrapper mLinkedViewLayoutChangeListenerWrapper;
    Animation mMaskViewDismissAnimation;
    Animation mMaskViewShowAnimation;
    BasePopupWindow$OnBeforeShowCallback mOnBeforeShowCallback;
    BasePopupWindow$OnDismissListener mOnDismissListener;
    BasePopupWindow$OnPopupWindowShowListener mOnPopupWindowShowListener;
    BasePopupWindow mPopupWindow;
    Animation mShowAnimation;
    Animator mShowAnimator;
    InnerShowInfo mShowInfo;
    ShowMode mShowMode = ShowMode.SCREEN;
    int mSoftInputMode;
    OnKeyboardChangeListener mUserKeyboardStateChangeListener;
    int maskOffsetX;
    int maskOffsetY;
    int maxHeight;
    int maxWidth;
    int minHeight;
    int minWidth;
    Rect navigationBarBounds;
    int offsetX;
    int offsetY;
    int overlayNavigationBarMode;
    int overlayStatusBarMode;
    int popupGravity;
    int popupViewHeight;
    int popupViewWidth;
    int preMeasureHeight;
    int preMeasureWidth;
    long showDuration;
    BasePopupWindow$GravityMode verticalGravityMode;

    static class InnerShowInfo {
        View mAnchorView;
        boolean positionMode;

        InnerShowInfo(View view, boolean z) {
            this.mAnchorView = view;
            this.positionMode = z;
        }
    }

    class LinkedViewLayoutChangeListenerWrapper implements OnPreDrawListener {
        private boolean hasChange;
        private boolean isAdded;
        private int lastHeight;
        Rect lastLocationRect = new Rect();
        private boolean lastShowState;
        private int lastVisible;
        private int lastWidth;
        private float lastX;
        private float lastY;
        private View mTarget;
        Rect newLocationRect = new Rect();

        public LinkedViewLayoutChangeListenerWrapper(View view) {
            this.mTarget = view;
        }

        void attach() {
            View view = this.mTarget;
            if (view == null) {
                return;
            }
            if (!this.isAdded) {
                view.getGlobalVisibleRect(this.lastLocationRect);
                refreshViewParams();
                this.mTarget.getViewTreeObserver().addOnPreDrawListener(this);
                this.isAdded = true;
            }
        }

        void detach() {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r2 = this;
            r0 = r2.mTarget;
            if (r0 == 0) goto L_0x0013;
        L_0x0004:
            r1 = r2.isAdded;
            if (r1 != 0) goto L_0x0009;
        L_0x0008:
            goto L_0x0013;
        L_0x0009:
            r0 = r0.getViewTreeObserver();	 Catch:{ Exception -> 0x0010 }
            r0.removeOnPreDrawListener(r2);	 Catch:{ Exception -> 0x0010 }
        L_0x0010:
            r0 = 0;
            r2.isAdded = r0;
        L_0x0013:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupHelper.LinkedViewLayoutChangeListenerWrapper.detach():void");
        }

        void refreshViewParams() {
            View view = this.mTarget;
            if (view != null) {
                float x = view.getX();
                float y = this.mTarget.getY();
                int width = this.mTarget.getWidth();
                int height = this.mTarget.getHeight();
                int visibility = this.mTarget.getVisibility();
                boolean isShown = this.mTarget.isShown();
                boolean z = !(x == this.lastX && y == this.lastY && width == this.lastWidth && height == this.lastHeight && visibility == this.lastVisible) && this.isAdded;
                this.hasChange = z;
                if (!this.hasChange) {
                    this.mTarget.getGlobalVisibleRect(this.newLocationRect);
                    if (!this.newLocationRect.equals(this.lastLocationRect)) {
                        this.lastLocationRect.set(this.newLocationRect);
                        if (!handleShowChange(this.mTarget, this.lastShowState, isShown)) {
                            this.hasChange = true;
                        }
                    }
                }
                this.lastX = x;
                this.lastY = y;
                this.lastWidth = width;
                this.lastHeight = height;
                this.lastVisible = visibility;
                this.lastShowState = isShown;
            }
        }

        private boolean handleShowChange(View view, boolean z, boolean z2) {
            if (!z || z2) {
                if (!(z || !z2 || BasePopupHelper.this.mPopupWindow.isShowing())) {
                    BasePopupHelper.this.mPopupWindow.tryToShowPopup(view, false);
                    return true;
                }
            } else if (BasePopupHelper.this.mPopupWindow.isShowing() != null) {
                BasePopupHelper.this.dismiss(false);
                return true;
            }
            return false;
        }

        public boolean onPreDraw() {
            if (this.mTarget == null) {
                return true;
            }
            refreshViewParams();
            if (this.hasChange) {
                BasePopupHelper.this.update(this.mTarget, false);
            }
            return true;
        }
    }

    enum ShowMode {
        RELATIVE_TO_ANCHOR,
        SCREEN,
        POSITION
    }

    void onAnchorBottom() {
    }

    void onAnchorTop() {
    }

    BasePopupHelper(BasePopupWindow basePopupWindow) {
        BasePopupWindow$GravityMode basePopupWindow$GravityMode = BasePopupWindow$GravityMode.RELATIVE_TO_ANCHOR;
        this.horizontalGravityMode = basePopupWindow$GravityMode;
        this.verticalGravityMode = basePopupWindow$GravityMode;
        this.popupGravity = 0;
        this.popupViewWidth = 0;
        this.popupViewHeight = 0;
        this.layoutDirection = 0;
        this.mBackgroundDrawable = new ColorDrawable(BasePopupWindow.DEFAULT_BACKGROUND_COLOR);
        this.alignBackgroundGravity = 48;
        this.mSoftInputMode = 16;
        this.overlayStatusBarMode = DEFAULT_OVERLAY_STATUS_BAR_MODE;
        this.overlayNavigationBarMode = 268435456;
        this.dismissAnimationDelayRunnable = new Runnable() {
            public void run() {
                BasePopupHelper basePopupHelper = BasePopupHelper.this;
                basePopupHelper.flag &= -8388609;
                BasePopupWindow basePopupWindow = basePopupHelper.mPopupWindow;
                if (basePopupWindow != null) {
                    basePopupWindow.superDismiss();
                }
            }
        };
        this.mAnchorViewBound = new Rect();
        this.navigationBarBounds = new Rect();
        this.cutoutSafeRect = new Rect();
        this.mPopupWindow = basePopupWindow;
        this.eventObserverMap = new WeakHashMap();
        this.mMaskViewShowAnimation = this.DEFAULT_MASK_SHOW_ANIMATION;
        this.mMaskViewDismissAnimation = this.DEFAULT_MASK_DISMISS_ANIMATION;
    }

    void observerEvent(Object obj, EventObserver eventObserver) {
        this.eventObserverMap.put(obj, eventObserver);
    }

    void removeEventObserver(Object obj) {
        this.eventObserverMap.remove(obj);
    }

    void sendEvent(Message message) {
        if (message != null && message.what >= 0) {
            for (Entry entry : this.eventObserverMap.entrySet()) {
                if (entry.getValue() != null) {
                    ((EventObserver) entry.getValue()).onEvent(message);
                }
            }
        }
    }

    View inflate(Context context, int i) {
        try {
            context = LayoutInflater.from(context).inflate(i, new FrameLayout(context), false);
            i = context.getLayoutParams();
            if (i != 0) {
                checkAndSetGravity(i);
                if (i instanceof MarginLayoutParams) {
                    this.layoutParams = new MarginLayoutParams((MarginLayoutParams) i);
                } else {
                    this.layoutParams = new MarginLayoutParams(i);
                }
                if (!(this.popupViewWidth == 0 || this.layoutParams.width == this.popupViewWidth)) {
                    this.layoutParams.width = this.popupViewWidth;
                }
                if (!(this.popupViewHeight == 0 || this.layoutParams.height == this.popupViewHeight)) {
                    this.layoutParams.height = this.popupViewHeight;
                }
            }
            return context;
        } catch (Context context2) {
            context2.printStackTrace();
            return null;
        }
    }

    void preMeasurePopupView(View view, int i, int i2) {
        if (view != null) {
            int i3 = 0;
            int makeMeasureSpec = MeasureSpec.makeMeasureSpec(Math.max(i, 0), i == -2 ? 0 : 1073741824);
            i = Math.max(i, i2);
            if (i2 != -2) {
                i3 = 1073741824;
            }
            view.measure(makeMeasureSpec, MeasureSpec.makeMeasureSpec(i, i3));
            this.preMeasureWidth = view.getMeasuredWidth();
            this.preMeasureHeight = view.getMeasuredHeight();
            view.setFocusableInTouchMode(1);
        }
    }

    void checkAndSetGravity(LayoutParams layoutParams) {
        if (layoutParams == null) {
            return;
        }
        if (this.popupGravity == 0) {
            if (layoutParams instanceof LinearLayout.LayoutParams) {
                this.popupGravity = ((LinearLayout.LayoutParams) layoutParams).gravity;
            } else if (layoutParams instanceof FrameLayout.LayoutParams) {
                this.popupGravity = ((FrameLayout.LayoutParams) layoutParams).gravity;
            }
        }
    }

    void startShowAnimate(int i, int i2) {
        if (getShowAnimation(i, i2) == null) {
            getShowAnimator(i, i2);
        }
        i = Message.obtain();
        i.what = 1;
        sendEvent(i);
        i = this.mShowAnimation;
        if (i != 0) {
            i.cancel();
            this.mPopupWindow.mDisplayAnimateView.startAnimation(this.mShowAnimation);
            return;
        }
        i = this.mShowAnimator;
        if (i != 0) {
            i.setTarget(this.mPopupWindow.getDisplayAnimateView());
            this.mShowAnimator.cancel();
            this.mShowAnimator.start();
        }
    }

    void startDismissAnimate(int i, int i2) {
        if (getDismissAnimation(i, i2) == null) {
            getDismissAnimator(i, i2);
        }
        i = this.mDismissAnimation;
        if (i != 0) {
            i.cancel();
            this.mPopupWindow.mDisplayAnimateView.startAnimation(this.mDismissAnimation);
            i = this.mOnDismissListener;
            if (i != 0) {
                i.onDismissAnimationStart();
            }
            setFlag(8388608, true);
            return;
        }
        i = this.mDismissAnimator;
        if (i != 0) {
            i.setTarget(this.mPopupWindow.getDisplayAnimateView());
            this.mDismissAnimator.cancel();
            this.mDismissAnimator.start();
            i = this.mOnDismissListener;
            if (i != 0) {
                i.onDismissAnimationStart();
            }
            setFlag(8388608, true);
        }
    }

    Animation getShowAnimation(int i, int i2) {
        if (this.mShowAnimation == null) {
            this.mShowAnimation = this.mPopupWindow.onCreateShowAnimation(i, i2);
            i = this.mShowAnimation;
            if (i != 0) {
                this.showDuration = PopupUtils.getAnimationDuration(i, 0);
                setToBlur(this.mBlurOption);
            }
        }
        return this.mShowAnimation;
    }

    Animator getShowAnimator(int i, int i2) {
        if (this.mShowAnimator == null) {
            this.mShowAnimator = this.mPopupWindow.onCreateShowAnimator(i, i2);
            i = this.mShowAnimator;
            if (i != 0) {
                this.showDuration = PopupUtils.getAnimatorDuration(i, 0);
                setToBlur(this.mBlurOption);
            }
        }
        return this.mShowAnimator;
    }

    Animation getDismissAnimation(int i, int i2) {
        if (this.mDismissAnimation == null) {
            this.mDismissAnimation = this.mPopupWindow.onCreateDismissAnimation(i, i2);
            i = this.mDismissAnimation;
            if (i != 0) {
                this.dismissDuration = PopupUtils.getAnimationDuration(i, 0);
                setToBlur(this.mBlurOption);
            }
        }
        return this.mDismissAnimation;
    }

    Animator getDismissAnimator(int i, int i2) {
        if (this.mDismissAnimator == null) {
            this.mDismissAnimator = this.mPopupWindow.onCreateDismissAnimator(i, i2);
            i = this.mDismissAnimator;
            if (i != 0) {
                this.dismissDuration = PopupUtils.getAnimatorDuration(i, 0);
                setToBlur(this.mBlurOption);
            }
        }
        return this.mDismissAnimator;
    }

    void setToBlur(PopupBlurOption popupBlurOption) {
        this.mBlurOption = popupBlurOption;
        if (popupBlurOption != null) {
            long j;
            if (popupBlurOption.getBlurInDuration() <= 0) {
                j = this.showDuration;
                if (j > 0) {
                    popupBlurOption.setBlurInDuration(j);
                }
            }
            if (popupBlurOption.getBlurOutDuration() <= 0) {
                j = this.dismissDuration;
                if (j > 0) {
                    popupBlurOption.setBlurOutDuration(j);
                }
            }
        }
    }

    void setShowAnimation(Animation animation) {
        Animation animation2 = this.mShowAnimation;
        if (animation2 != animation) {
            if (animation2 != null) {
                animation2.cancel();
            }
            this.mShowAnimation = animation;
            this.showDuration = PopupUtils.getAnimationDuration(this.mShowAnimation, 0);
            setToBlur(this.mBlurOption);
        }
    }

    void setShowAnimator(Animator animator) {
        if (this.mShowAnimation == null) {
            Animator animator2 = this.mShowAnimator;
            if (animator2 != animator) {
                if (animator2 != null) {
                    animator2.cancel();
                }
                this.mShowAnimator = animator;
                this.showDuration = PopupUtils.getAnimatorDuration(this.mShowAnimator, 0);
                setToBlur(this.mBlurOption);
            }
        }
    }

    void setDismissAnimation(Animation animation) {
        Animation animation2 = this.mDismissAnimation;
        if (animation2 != animation) {
            if (animation2 != null) {
                animation2.cancel();
            }
            this.mDismissAnimation = animation;
            this.dismissDuration = PopupUtils.getAnimationDuration(this.mDismissAnimation, 0);
            setToBlur(this.mBlurOption);
        }
    }

    void setDismissAnimator(Animator animator) {
        if (this.mDismissAnimation == null) {
            Animator animator2 = this.mDismissAnimator;
            if (animator2 != animator) {
                if (animator2 != null) {
                    animator2.cancel();
                }
                this.mDismissAnimator = animator;
                this.dismissDuration = PopupUtils.getAnimatorDuration(this.mDismissAnimator, 0);
                setToBlur(this.mBlurOption);
            }
        }
    }

    BasePopupHelper setPopupViewWidth(int i) {
        if (i != 0) {
            getLayoutParams().width = i;
        }
        return this;
    }

    BasePopupHelper setPopupViewHeight(int i) {
        if (i != 0) {
            getLayoutParams().height = i;
        }
        return this;
    }

    int getPreMeasureWidth() {
        return this.preMeasureWidth;
    }

    int getPreMeasureHeight() {
        return this.preMeasureHeight;
    }

    boolean isPopupFadeEnable() {
        return (this.flag & 128) != 0;
    }

    boolean isWithAnchor() {
        return (this.flag & 512) != 0;
    }

    boolean isFitsizable() {
        return (this.flag & 4096) != 0;
    }

    BasePopupHelper withAnchor(boolean z) {
        setFlag(512, z);
        return this;
    }

    BasePopupHelper setShowLocation(int i, int i2) {
        this.mAnchorViewBound.set(i, i2, i + 1, i2 + 1);
        return this;
    }

    int getPopupGravity() {
        return Gravity.getAbsoluteGravity(this.popupGravity, this.layoutDirection);
    }

    BasePopupHelper setLayoutDirection(int i) {
        this.layoutDirection = i;
        return this;
    }

    BasePopupHelper setPopupGravity(BasePopupWindow$GravityMode basePopupWindow$GravityMode, int i) {
        setPopupGravityMode(basePopupWindow$GravityMode, basePopupWindow$GravityMode);
        this.popupGravity = i;
        return this;
    }

    BasePopupHelper setPopupGravityMode(BasePopupWindow$GravityMode basePopupWindow$GravityMode, BasePopupWindow$GravityMode basePopupWindow$GravityMode2) {
        this.horizontalGravityMode = basePopupWindow$GravityMode;
        this.verticalGravityMode = basePopupWindow$GravityMode2;
        return this;
    }

    int getOffsetX() {
        return this.offsetX;
    }

    int getOffsetY() {
        return this.offsetY;
    }

    boolean isAutoShowInputMethod() {
        return (this.flag & 1024) != 0;
    }

    boolean isAutoLocatePopup() {
        return (this.flag & 256) != 0;
    }

    boolean isOutSideDismiss() {
        return (this.flag & 1) != 0;
    }

    boolean isOutSideTouchable() {
        return (this.flag & 2) != 0;
    }

    BasePopupHelper getAnchorLocation(View view) {
        if (view == null) {
            return this;
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        this.mAnchorViewBound.set(iArr[0], iArr[1], iArr[0] + view.getWidth(), iArr[1] + view.getHeight());
        return this;
    }

    public Rect getAnchorViewBound() {
        return this.mAnchorViewBound;
    }

    boolean isBackPressEnable() {
        return (this.flag & 4) != 0;
    }

    boolean isOverlayStatusbar() {
        return (this.flag & 8) != 0;
    }

    boolean isOverlayNavigationBar() {
        return (this.flag & 32) != 0;
    }

    void refreshNavigationBarBounds() {
        PopupUiUtils.getNavigationBarBounds(this.navigationBarBounds, this.mPopupWindow.getContext());
    }

    int getNavigationBarSize() {
        return Math.min(this.navigationBarBounds.width(), this.navigationBarBounds.height());
    }

    int getNavigationBarGravity() {
        return PopupUiUtils.getNavigationBarGravity(this.navigationBarBounds);
    }

    public int getCutoutGravity() {
        getSafeInsetBounds(this.cutoutSafeRect);
        Rect rect = this.cutoutSafeRect;
        if (rect.left > 0) {
            return 3;
        }
        if (rect.top > 0) {
            return 48;
        }
        if (rect.right > 0) {
            return 5;
        }
        return rect.bottom > 0 ? 80 : 0;
    }

    void getSafeInsetBounds(Rect rect) {
        if (rect != null) {
            if (VERSION.SDK_INT < 28) {
                rect.setEmpty();
                return;
            }
            try {
                DisplayCutout displayCutout = this.mPopupWindow.getContext().getWindow().getDecorView().getRootWindowInsets().getDisplayCutout();
                if (displayCutout == null) {
                    rect.setEmpty();
                } else {
                    rect.set(displayCutout.getSafeInsetLeft(), displayCutout.getSafeInsetTop(), displayCutout.getSafeInsetRight(), displayCutout.getSafeInsetBottom());
                }
            } catch (Rect rect2) {
                PopupLog.e(rect2);
            }
        }
    }

    BasePopupHelper overlayStatusbar(boolean z) {
        if (!z && PopupUiUtils.isActivityFullScreen(this.mPopupWindow.getContext())) {
            Log.e("BasePopupWindow", "setOverlayStatusbar: 全屏Activity下没有StatusBar，此处不能设置为false");
            z = true;
        }
        setFlag(8, z);
        if (z) {
            this.overlayStatusBarMode = this.lastOverLayStatusBarMode;
        } else {
            this.lastOverLayStatusBarMode = this.overlayStatusBarMode;
            this.overlayStatusBarMode = false;
        }
        return this;
    }

    BasePopupHelper setOverlayStatusbarMode(int i) {
        if (isOverlayStatusbar()) {
            this.overlayStatusBarMode = i;
            this.lastOverLayStatusBarMode = i;
        } else {
            this.lastOverLayStatusBarMode = i;
        }
        return this;
    }

    BasePopupHelper overlayNavigationBar(boolean z) {
        setFlag(32, z);
        if (z) {
            this.overlayNavigationBarMode = this.lastOverlayNavigationBarMode;
        } else {
            this.lastOverlayNavigationBarMode = this.overlayNavigationBarMode;
            this.overlayNavigationBarMode = false;
        }
        return this;
    }

    BasePopupHelper setOverlayNavigationBarMode(int i) {
        if (isOverlayNavigationBar()) {
            this.overlayNavigationBarMode = i;
            this.lastOverlayNavigationBarMode = i;
        } else {
            this.lastOverlayNavigationBarMode = i;
        }
        return this;
    }

    PopupBlurOption getBlurOption() {
        return this.mBlurOption;
    }

    Drawable getPopupBackground() {
        return this.mBackgroundDrawable;
    }

    BasePopupHelper setPopupBackground(Drawable drawable) {
        this.mBackgroundDrawable = drawable;
        return this;
    }

    boolean isAlignBackground() {
        return (this.flag & 2048) != 0;
    }

    BasePopupHelper setAlignBackgound(boolean z) {
        setFlag(2048, z);
        if (!z) {
            setAlignBackgroundGravity(false);
        }
        return this;
    }

    int getAlignBackgroundGravity() {
        if (isAlignBackground() && this.alignBackgroundGravity == 0) {
            this.alignBackgroundGravity = 48;
        }
        return this.alignBackgroundGravity;
    }

    BasePopupHelper setAlignBackgroundGravity(int i) {
        this.alignBackgroundGravity = i;
        return this;
    }

    BasePopupHelper setForceAdjustKeyboard(boolean z) {
        setFlag(1048576, z);
        return this;
    }

    boolean isAllowToBlur() {
        PopupBlurOption popupBlurOption = this.mBlurOption;
        return popupBlurOption != null && popupBlurOption.isAllowToBlur();
    }

    boolean isClipChildren() {
        return (this.flag & 16) != 0;
    }

    @NonNull
    MarginLayoutParams getLayoutParams() {
        MarginLayoutParams marginLayoutParams;
        if (this.layoutParams == null) {
            int i = this.popupViewWidth;
            if (i == 0) {
                i = -1;
            }
            int i2 = this.popupViewHeight;
            if (i2 == 0) {
                i2 = -2;
            }
            this.layoutParams = new MarginLayoutParams(i, i2);
        }
        if (this.layoutParams.width > 0) {
            if (this.minWidth > 0) {
                marginLayoutParams = this.layoutParams;
                marginLayoutParams.width = Math.max(marginLayoutParams.width, this.minWidth);
            }
            if (this.maxWidth > 0) {
                marginLayoutParams = this.layoutParams;
                marginLayoutParams.width = Math.min(marginLayoutParams.width, this.maxWidth);
            }
        }
        if (this.layoutParams.height > 0) {
            if (this.minHeight > 0) {
                marginLayoutParams = this.layoutParams;
                marginLayoutParams.height = Math.max(marginLayoutParams.height, this.minHeight);
            }
            if (this.maxHeight > 0) {
                marginLayoutParams = this.layoutParams;
                marginLayoutParams.height = Math.min(marginLayoutParams.height, this.maxHeight);
            }
        }
        return this.layoutParams;
    }

    int getShowCount() {
        return showCount;
    }

    BasePopupHelper setContentRootId(View view) {
        if (view == null) {
            return this;
        }
        if (view.getId() == -1) {
            view.setId(CONTENT_VIEW_ID);
        }
        this.contentRootId = view.getId();
        return this;
    }

    int getSoftInputMode() {
        return this.mSoftInputMode;
    }

    View getBackgroundView() {
        return this.mBackgroundView;
    }

    BasePopupHelper setBackgroundView(View view) {
        this.mBackgroundView = view;
        return this;
    }

    int getMaxWidth() {
        return this.maxWidth;
    }

    int getMaxHeight() {
        return this.maxHeight;
    }

    ShowMode getShowMode() {
        return this.mShowMode;
    }

    BasePopupHelper setShowMode(ShowMode showMode) {
        this.mShowMode = showMode;
        return this;
    }

    int getMinWidth() {
        return this.minWidth;
    }

    int getMinHeight() {
        return this.minHeight;
    }

    boolean isResizeable() {
        return (this.flag & 4096) != 0;
    }

    public BasePopupHelper linkTo(View view) {
        if (view == null) {
            view = this.mLinkedViewLayoutChangeListenerWrapper;
            if (view != null) {
                view.detach();
                this.mLinkedViewLayoutChangeListenerWrapper = null;
            }
            this.mLinkedTarget = null;
            return this;
        }
        this.mLinkedTarget = view;
        return this;
    }

    boolean isSyncMaskAnimationDuration() {
        return (this.flag & 16777216) != 0;
    }

    boolean isAlignAnchorWidth() {
        boolean z = false;
        if (isWithAnchor()) {
            InnerShowInfo innerShowInfo = this.mShowInfo;
            if (innerShowInfo != null && innerShowInfo.positionMode) {
                return false;
            }
            if ((this.flag & BasePopupFlag.AS_WIDTH_AS_ANCHOR) != 0) {
                z = true;
            }
        }
        return z;
    }

    boolean isAlignAnchorHeight() {
        boolean z = false;
        if (isWithAnchor()) {
            InnerShowInfo innerShowInfo = this.mShowInfo;
            if (innerShowInfo != null && innerShowInfo.positionMode) {
                return false;
            }
            if ((this.flag & BasePopupFlag.AS_HEIGHT_AS_ANCHOR) != 0) {
                z = true;
            }
        }
        return z;
    }

    void prepare(View view, boolean z) {
        InnerShowInfo innerShowInfo = this.mShowInfo;
        if (innerShowInfo == null) {
            this.mShowInfo = new InnerShowInfo(view, z);
        } else {
            innerShowInfo.mAnchorView = view;
            innerShowInfo.positionMode = z;
        }
        if (z) {
            setShowMode(ShowMode.POSITION);
        } else {
            setShowMode(view == null ? ShowMode.SCREEN : ShowMode.RELATIVE_TO_ANCHOR);
        }
        getAnchorLocation(view);
        applyToPopupWindow();
    }

    private void applyToPopupWindow() {
        BasePopupWindow basePopupWindow = this.mPopupWindow;
        if (basePopupWindow != null) {
            PopupWindow popupWindow = basePopupWindow.mPopupWindowProxy;
            if (popupWindow != null) {
                popupWindow.setSoftInputMode(this.mSoftInputMode);
                this.mPopupWindow.mPopupWindowProxy.setAnimationStyle(this.animationStyleRes);
                this.mPopupWindow.mPopupWindowProxy.setTouchable((this.flag & BasePopupFlag.TOUCHABLE) != 0);
            }
        }
    }

    void onDismiss() {
        int i = VERSION.SDK_INT;
        if (i == 21 || i == 22) {
            showCount--;
            showCount = Math.max(0, showCount);
        }
        if (isAutoShowInputMethod()) {
            KeyboardUtils.close(this.mPopupWindow.getContext());
        }
        LinkedViewLayoutChangeListenerWrapper linkedViewLayoutChangeListenerWrapper = this.mLinkedViewLayoutChangeListenerWrapper;
        if (linkedViewLayoutChangeListenerWrapper != null) {
            linkedViewLayoutChangeListenerWrapper.detach();
        }
    }

    void setFlag(int i, boolean z) {
        if (z) {
            this.flag |= i;
            if (i == true) {
                this.flag |= 512;
                return;
            }
            return;
        }
        this.flag = (i ^ -1) & this.flag;
    }

    boolean onDispatchKeyEvent(KeyEvent keyEvent) {
        BasePopupWindow$KeyEventListener basePopupWindow$KeyEventListener = this.mKeyEventListener;
        if (basePopupWindow$KeyEventListener == null || !basePopupWindow$KeyEventListener.onKey(keyEvent)) {
            return this.mPopupWindow.onDispatchKeyEvent(keyEvent);
        }
        return true;
    }

    boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.mPopupWindow.onInterceptTouchEvent(motionEvent);
    }

    boolean onTouchEvent(MotionEvent motionEvent) {
        return this.mPopupWindow.onTouchEvent(motionEvent);
    }

    boolean onBackPressed() {
        return this.mPopupWindow.onBackPressed();
    }

    boolean onOutSideTouch() {
        return this.mPopupWindow.onOutSideTouch();
    }

    void onShow() {
        prepareShow();
        if ((this.flag & 4194304) == 0) {
            int i;
            if (this.mShowAnimation != null) {
                if (this.mShowAnimator != null) {
                    startShowAnimate(this.mPopupWindow.mDisplayAnimateView.getWidth(), this.mPopupWindow.mDisplayAnimateView.getHeight());
                    i = VERSION.SDK_INT;
                    if (i == 21 || i == 22) {
                        showCount++;
                    }
                }
            }
            this.mPopupWindow.mDisplayAnimateView.getViewTreeObserver().addOnGlobalLayoutListener(new OnGlobalLayoutListener() {
                public void onGlobalLayout() {
                    BasePopupHelper.this.mPopupWindow.mDisplayAnimateView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    BasePopupHelper basePopupHelper = BasePopupHelper.this;
                    basePopupHelper.startShowAnimate(basePopupHelper.mPopupWindow.mDisplayAnimateView.getWidth(), BasePopupHelper.this.mPopupWindow.mDisplayAnimateView.getHeight());
                }
            });
            i = VERSION.SDK_INT;
            showCount++;
        }
    }

    void onAttachToWindow() {
        BasePopupWindow basePopupWindow = this.mPopupWindow;
        if (basePopupWindow != null) {
            basePopupWindow.onShowing();
        }
        BasePopupWindow$OnPopupWindowShowListener basePopupWindow$OnPopupWindowShowListener = this.mOnPopupWindowShowListener;
        if (basePopupWindow$OnPopupWindowShowListener != null) {
            basePopupWindow$OnPopupWindowShowListener.onShowing();
        }
    }

    void onPopupLayout(@NonNull Rect rect, @NonNull Rect rect2) {
        BasePopupWindow basePopupWindow = this.mPopupWindow;
        if (basePopupWindow != null) {
            basePopupWindow.onPopupLayout(rect, rect2);
        }
    }

    private void prepareShow() {
        if (this.mGlobalLayoutListener == null) {
            this.mGlobalLayoutListener = KeyboardUtils.observerKeyboardChange(this.mPopupWindow.getContext(), new OnKeyboardChangeListener() {
                public void onKeyboardChange(Rect rect, boolean z) {
                    BasePopupHelper.this.onKeyboardChange(rect, z);
                    if (BasePopupHelper.this.mPopupWindow.isShowing() == null) {
                        PopupUiUtils.safeRemoveGlobalLayoutListener(BasePopupHelper.this.mPopupWindow.getContext().getWindow().getDecorView(), BasePopupHelper.this.mGlobalLayoutListener);
                    }
                }
            });
        }
        PopupUiUtils.safeAddGlobalLayoutListener(this.mPopupWindow.getContext().getWindow().getDecorView(), this.mGlobalLayoutListener);
        View view = this.mLinkedTarget;
        if (view != null) {
            if (this.mLinkedViewLayoutChangeListenerWrapper == null) {
                this.mLinkedViewLayoutChangeListenerWrapper = new LinkedViewLayoutChangeListenerWrapper(view);
            }
            if (!this.mLinkedViewLayoutChangeListenerWrapper.isAdded) {
                this.mLinkedViewLayoutChangeListenerWrapper.attach();
            }
        }
    }

    void dismiss(boolean z) {
        BasePopupWindow basePopupWindow = this.mPopupWindow;
        if (basePopupWindow == null) {
            return;
        }
        if (!basePopupWindow.onBeforeDismissInternal(this.mOnDismissListener)) {
            return;
        }
        if (this.mPopupWindow.mDisplayAnimateView == null) {
            return;
        }
        if (!z || (this.flag & 8388608) == 0) {
            Message message = BasePopupEvent.getMessage(2);
            if (z) {
                startDismissAnimate(this.mPopupWindow.mDisplayAnimateView.getWidth(), this.mPopupWindow.mDisplayAnimateView.getHeight());
                message.arg1 = true;
                this.mPopupWindow.mDisplayAnimateView.removeCallbacks(this.dismissAnimationDelayRunnable);
                this.mPopupWindow.mDisplayAnimateView.postDelayed(this.dismissAnimationDelayRunnable, Math.max(this.dismissDuration, 0));
            } else {
                message.arg1 = false;
                this.mPopupWindow.superDismiss();
            }
            StackFetcher.remove(this.mPopupWindow);
            sendEvent(message);
        }
    }

    void forceDismiss() {
        Animation animation = this.mDismissAnimation;
        if (animation != null) {
            animation.cancel();
        }
        Animator animator = this.mDismissAnimator;
        if (animator != null) {
            animator.cancel();
        }
        BasePopupWindow basePopupWindow = this.mPopupWindow;
        if (basePopupWindow != null) {
            KeyboardUtils.close(basePopupWindow.getContext());
        }
        Runnable runnable = this.dismissAnimationDelayRunnable;
        if (runnable != null) {
            runnable.run();
        }
    }

    public void onKeyboardChange(Rect rect, boolean z) {
        OnKeyboardChangeListener onKeyboardChangeListener = this.mKeyboardStateChangeListener;
        if (onKeyboardChangeListener != null) {
            onKeyboardChangeListener.onKeyboardChange(rect, z);
        }
        onKeyboardChangeListener = this.mUserKeyboardStateChangeListener;
        if (onKeyboardChangeListener != null) {
            onKeyboardChangeListener.onKeyboardChange(rect, z);
        }
    }

    void update(View view, boolean z) {
        if (!this.mPopupWindow.isShowing()) {
            return;
        }
        if (this.mPopupWindow.mContentView != null) {
            prepare(view, z);
            this.mPopupWindow.mPopupWindowProxy.update();
        }
    }

    void onUpdate() {
        InnerShowInfo innerShowInfo = this.mShowInfo;
        if (innerShowInfo != null) {
            View view = innerShowInfo.mAnchorView;
            if (view == null) {
                view = null;
            }
            prepare(view, this.mShowInfo.positionMode);
        }
    }

    void dispatchOutSideEvent(MotionEvent motionEvent) {
        BasePopupWindow basePopupWindow = this.mPopupWindow;
        if (basePopupWindow != null) {
            basePopupWindow.dispatchOutSideEvent(motionEvent);
        }
    }

    @Nullable
    static Activity findActivity(Object obj) {
        return findActivity(obj, true);
    }

    @Nullable
    static Activity findActivity(Object obj, boolean z) {
        obj = obj instanceof Context ? PopupUtils.getActivity((Context) obj) : obj instanceof Fragment ? ((Fragment) obj).getActivity() : obj instanceof Dialog ? PopupUtils.getActivity(((Dialog) obj).getContext()) : null;
        return (obj == null && z) ? BasePopupSDK.getInstance().getTopActivity() : obj;
    }

    @Nullable
    static View findDecorView(Object obj) {
        Window window;
        Window window2;
        View view = null;
        if (obj instanceof Dialog) {
            window = ((Dialog) obj).getWindow();
        } else {
            if (obj instanceof DialogFragment) {
                DialogFragment dialogFragment = (DialogFragment) obj;
                if (dialogFragment.getDialog() == null) {
                    obj = dialogFragment.getView();
                } else {
                    window = dialogFragment.getDialog().getWindow();
                }
            } else if (obj instanceof Fragment) {
                obj = ((Fragment) obj).getView();
            } else if (obj instanceof Context) {
                obj = PopupUtils.getActivity((Context) obj);
                if (obj == null) {
                    obj = null;
                } else {
                    obj = obj.findViewById(16908290);
                }
            } else {
                obj = null;
                window2 = obj;
                if (obj == null) {
                    return obj;
                }
                if (window2 == null) {
                    view = window2.getDecorView();
                }
                return view;
            }
            window2 = null;
            if (obj == null) {
                return obj;
            }
            if (window2 == null) {
                view = window2.getDecorView();
            }
            return view;
        }
        window2 = window;
        obj = null;
        if (obj == null) {
            return obj;
        }
        if (window2 == null) {
            view = window2.getDecorView();
        }
        return view;
    }

    public void clear(boolean z) {
        z = this.mPopupWindow;
        if (z) {
            z = z.mDisplayAnimateView;
            if (z) {
                z.removeCallbacks(this.dismissAnimationDelayRunnable);
            }
        }
        z = this.eventObserverMap;
        if (z) {
            z.clear();
        }
        z = this.mShowAnimation;
        if (z) {
            z.cancel();
            this.mShowAnimation.setAnimationListener(null);
        }
        z = this.mDismissAnimation;
        if (z) {
            z.cancel();
            this.mDismissAnimation.setAnimationListener(null);
        }
        z = this.mShowAnimator;
        if (z) {
            z.cancel();
            this.mShowAnimator.removeAllListeners();
        }
        z = this.mDismissAnimator;
        if (z) {
            z.cancel();
            this.mDismissAnimator.removeAllListeners();
        }
        z = this.mBlurOption;
        if (z) {
            z.clear();
        }
        z = this.mShowInfo;
        if (z) {
            z.mAnchorView = null;
        }
        if (this.mGlobalLayoutListener) {
            PopupUiUtils.safeRemoveGlobalLayoutListener(this.mPopupWindow.getContext().getWindow().getDecorView(), this.mGlobalLayoutListener);
        }
        z = this.mLinkedViewLayoutChangeListenerWrapper;
        if (z) {
            z.detach();
        }
        this.dismissAnimationDelayRunnable = null;
        this.mShowAnimation = null;
        this.mDismissAnimation = null;
        this.mShowAnimator = null;
        this.mDismissAnimator = null;
        this.eventObserverMap = null;
        this.mPopupWindow = null;
        this.mOnPopupWindowShowListener = null;
        this.mOnDismissListener = null;
        this.mOnBeforeShowCallback = null;
        this.mBlurOption = null;
        this.mBackgroundDrawable = null;
        this.mBackgroundView = null;
        this.mAutoShowInputEdittext = null;
        this.mKeyboardStateChangeListener = null;
        this.mShowInfo = null;
        this.mLinkedViewLayoutChangeListenerWrapper = null;
        this.mLinkedTarget = null;
        this.mGlobalLayoutListener = null;
        this.mUserKeyboardStateChangeListener = null;
        this.mKeyEventListener = null;
        this.keybaordAlignView = null;
    }
}
