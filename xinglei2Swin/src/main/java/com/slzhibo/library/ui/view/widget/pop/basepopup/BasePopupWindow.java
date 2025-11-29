package com.slzhibo.library.ui.view.widget.pop.basepopup;

import android.animation.Animator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build.VERSION;
import android.os.Looper;
import android.os.Message;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.EditText;
import android.widget.PopupWindow;
import android.widget.PopupWindow.OnDismissListener;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle.Event;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.slzhibo.library.ui.view.widget.pop.basepopup.PopupWindowProxy.BasePopupContextWrapper;
import com.slzhibo.library.ui.view.widget.pop.blur.PopupBlurOption;
import com.slzhibo.library.ui.view.widget.pop.util.KeyboardUtils.OnKeyboardChangeListener;
import com.slzhibo.library.ui.view.widget.pop.util.PopupUiUtils;
import com.slzhibo.library.ui.view.widget.pop.util.log.PopupLog;

public abstract class BasePopupWindow implements OnDismissListener, LifecycleObserver {
    public static int DEFAULT_BACKGROUND_COLOR = Color.parseColor("#8f000000");
    public static final int FLAG_KEYBOARD_ALIGN_TO_ROOT = 131072;
    public static final int FLAG_KEYBOARD_ALIGN_TO_VIEW = 65536;
    public static final int FLAG_KEYBOARD_ANIMATE_ALIGN = 524288;
    public static final int FLAG_KEYBOARD_FORCE_ADJUST = 1048576;
    public static final int FLAG_KEYBOARD_IGNORE_OVER = 262144;
    public static final int MATCH_PARENT = -1;
    private static final int MAX_RETRY_SHOW_TIME = 3;
    static final String TAG = "BasePopupWindow";
    public static final int WRAP_CONTENT = -2;
    private boolean isDestroyed;
    private volatile boolean isExitAnimatePlaying;
    private View mAnchorDecorView;
    View mContentView;
    Activity mContext;
    View mDisplayAnimateView;
    private BasePopupHelper mHelper;
    PopupWindowProxy mPopupWindowProxy;
    Object ownerAnchorParent;
    boolean pendingPopupWindow;

    public void onAnchorBottom() {
    }

    @Deprecated
    public void onAnchorBottom(View view, View view2) {
    }

    public void onAnchorTop() {
    }

    @Deprecated
    public void onAnchorTop(View view, View view2) {
    }

    public boolean onBeforeDismiss() {
        return true;
    }

    public boolean onBeforeShow() {
        return true;
    }

    protected View onCreateAnimateView() {
        return null;
    }

    void onCreateConstructor(Object obj, int i, int i2) {
    }

    public abstract View onCreateContentView();

    protected Animation onCreateDismissAnimation() {
        return null;
    }

    protected Animator onCreateDismissAnimator() {
        return null;
    }

    protected Animation onCreateShowAnimation() {
        return null;
    }

    protected Animator onCreateShowAnimator() {
        return null;
    }

    public boolean onDispatchKeyEvent(KeyEvent keyEvent) {
        return false;
    }

    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    public void onPopupLayout(@NonNull Rect rect, @NonNull Rect rect2) {
    }

    public void onShowing() {
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    public void onViewCreated(@NonNull View view) {
    }

    public void onWindowFocusChanged(View view, boolean z) {
    }

    public BasePopupWindow(Context context) {
        this(context, 0, 0);
    }

    public BasePopupWindow(Context context, int i, int i2) {
        this(context, i, i2, 0);
    }

    public BasePopupWindow(Fragment fragment) {
        this(fragment, 0, 0);
    }

    public BasePopupWindow(Fragment fragment, int i, int i2) {
        this(fragment, i, i2, 0);
    }

    public BasePopupWindow(Dialog dialog) {
        this(dialog, 0, 0);
    }

    public BasePopupWindow(Dialog dialog, int i, int i2) {
        this(dialog, i, i2, 0);
    }

    BasePopupWindow(Object obj, int i, int i2, int i3) {
        this.isExitAnimatePlaying = false;
        this.ownerAnchorParent = obj;
        i3 = BasePopupHelper.findActivity(obj);
        if (i3 != 0) {
            if (i3 instanceof LifecycleOwner) {
                bindLifecycleOwner((LifecycleOwner) i3);
            } else {
                listenForLifeCycle(i3);
            }
            onCreateConstructor(obj, i, i2);
            this.mContext = i3;
            this.mHelper = new BasePopupHelper(this);
            initView(i, i2);
            return;
        }
        throw new NullPointerException();
    }

    public BasePopupWindow bindLifecycleOwner(LifecycleOwner lifecycleOwner) {
        if (getContext() instanceof LifecycleOwner) {
            ((LifecycleOwner) getContext()).getLifecycle().removeObserver(this);
        }
        lifecycleOwner.getLifecycle().addObserver(this);
        return this;
    }

    private void listenForLifeCycle(Activity activity) {
        activity.getWindow().getDecorView().addOnAttachStateChangeListener(new BasePopupWindow$1(this));
    }

    void initView(int i, int i2) {
        this.mContentView = onCreateContentView();
        this.mHelper.setContentRootId(this.mContentView);
        this.mDisplayAnimateView = onCreateAnimateView();
        if (this.mDisplayAnimateView == null) {
            this.mDisplayAnimateView = this.mContentView;
        }
        setWidth(i);
        setHeight(i2);
        this.mPopupWindowProxy = new PopupWindowProxy(new BasePopupContextWrapper(getContext(), this.mHelper));
        this.mPopupWindowProxy.setContentView(this.mContentView);
        this.mPopupWindowProxy.setOnDismissListener(this);
        setPopupAnimationStyle(0);
        i = this.mContentView;
        if (i != 0) {
            onViewCreated(i);
        }
    }

    protected Animation onCreateShowAnimation(int i, int i2) {
        return onCreateShowAnimation();
    }

    protected Animation onCreateDismissAnimation(int i, int i2) {
        return onCreateDismissAnimation();
    }

    protected Animator onCreateShowAnimator(int i, int i2) {
        return onCreateShowAnimator();
    }

    protected Animator onCreateDismissAnimator(int i, int i2) {
        return onCreateDismissAnimator();
    }

    public BasePopupWindow setPopupFadeEnable(boolean z) {
        this.mHelper.setFlag(128, z);
        return this;
    }

    public boolean isPopupFadeEnable() {
        return this.mHelper.isPopupFadeEnable();
    }

    public BasePopupWindow setPopupAnimationStyle(int i) {
        this.mHelper.animationStyleRes = i;
        return this;
    }

    public void showPopupWindow() {
        if (checkPerformShow(null)) {
            this.mHelper.withAnchor(false);
            tryToShowPopup(null, false);
        }
    }

    @Deprecated
    public void showPopupWindow(int i) {
        Activity context = getContext();
        if (context != null) {
            showPopupWindow(context.findViewById(i));
        } else {
            onShowError(new NullPointerException());
        }
    }

    public void showPopupWindow(View view) {
        if (checkPerformShow(view)) {
            if (view != null) {
                this.mHelper.withAnchor(true);
            }
            tryToShowPopup(view, false);
        }
    }

    public void showPopupWindow(int i, int i2) {
        if (checkPerformShow(null)) {
            this.mHelper.setShowLocation(i, i2);
            this.mHelper.withAnchor(true);
            tryToShowPopup(null, true);
        }
    }

    public void update() {
        this.mHelper.update(null, false);
    }

    public void update(View view) {
        this.mHelper.update(view, false);
    }

    public void update(int i, int i2) {
        if (!isShowing()) {
            return;
        }
        if (getContentView() != null) {
            this.mHelper.setShowLocation(i, i2);
            this.mHelper.withAnchor(true);
            this.mHelper.update(null, true);
        }
    }

    public void update(float f, float f2) {
        if (!isShowing()) {
            return;
        }
        if (getContentView() != null) {
            setWidth((int) f).setHeight((int) f2).update();
        }
    }

    public void update(int i, int i2, float f, float f2) {
        if (!isShowing()) {
            return;
        }
        if (getContentView() != null) {
            this.mHelper.setShowLocation(i, i2);
            this.mHelper.withAnchor(true);
            this.mHelper.setPopupViewWidth((int) f);
            this.mHelper.setPopupViewHeight((int) f2);
            this.mHelper.update(0.0f, true);
        }
    }

    void tryToShowPopup(View view, boolean z) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            if (!isShowing()) {
                if (this.mContentView != null) {
                    if (this.isDestroyed) {
                        onShowError(new IllegalAccessException("IllegalAccessException"));
                        return;
                    }
                    View decorView = getDecorView();
                    if (decorView == null) {
                        onShowError(new NullPointerException());
                        return;
                    }
                    String str = "IllegalStateException";
                    if (decorView.getWindowToken() == null) {
                        onShowError(new IllegalStateException(str));
                        pendingPopupWindow(decorView, view, z);
                        return;
                    } else if (onBeforeShow()) {
                        this.mHelper.prepare(view, z);
                        try {
                            if (isShowing() != null) {
                                onShowError(new IllegalStateException(str));
                                return;
                            } else {
                                this.mHelper.onShow();
                                this.mPopupWindowProxy.showAtLocation(decorView, 0, 0, 0);
                            }
                        } catch (View view2) {
                            view2.printStackTrace();
                            superDismiss();
                            onShowError(view2);
                        }
                    } else {
                        return;
                    }
                }
            }
            return;
        }
        throw new BasePopupWindow$CalledFromWrongThreadException("CalledFromWrongThreadException");
    }

    final boolean onBeforeDismissInternal(@Nullable BasePopupWindow$OnDismissListener basePopupWindow$OnDismissListener) {
        boolean onBeforeDismiss = onBeforeDismiss();
        if (basePopupWindow$OnDismissListener != null) {
            return onBeforeDismiss && basePopupWindow$OnDismissListener.onBeforeDismiss() != null;
        } else {
            return onBeforeDismiss;
        }
    }

    protected void onShowError(Exception exception) {
        PopupLog.e(TAG, new Object[]{"onShowError: ", exception});
        onLogInternal(exception.getMessage());
    }

    @Nullable
    private View getDecorView() {
        this.mAnchorDecorView = BasePopupHelper.findDecorView(this.ownerAnchorParent);
        return this.mAnchorDecorView;
    }

    void dispatchOutSideEvent(MotionEvent motionEvent) {
        if (this.mHelper.isOutSideTouchable()) {
            WindowManagerProxy prevWindow = this.mPopupWindowProxy.prevWindow();
            if (prevWindow == null) {
                View view = this.mAnchorDecorView;
                if (view != null) {
                    view.getRootView().dispatchTouchEvent(motionEvent);
                    return;
                } else {
                    this.mContext.getWindow().getDecorView().getRootView().dispatchTouchEvent(motionEvent);
                    return;
                }
            }
            prevWindow.dispatchToDecorProxy(motionEvent);
        }
    }

    private void pendingPopupWindow(@NonNull View view, @Nullable View view2, boolean z) {
        if (!this.pendingPopupWindow) {
            this.pendingPopupWindow = true;
            view.addOnAttachStateChangeListener(new BasePopupWindow$2(this, view2, z));
        }
    }

    public BasePopupWindow setAdjustInputMethod(boolean z) {
        setAdjustInputMethod(z, 16);
        return this;
    }

    public BasePopupWindow setAdjustInputMethod(boolean z, int i) {
        if (z) {
            setSoftInputMode(i);
        } else {
            setSoftInputMode(true);
        }
        return this;
    }

    public BasePopupWindow setAdjustInputMode(int i) {
        return setAdjustInputMode(0, i);
    }

    public BasePopupWindow setAdjustInputMode(int i, int i2) {
        BasePopupHelper basePopupHelper = this.mHelper;
        basePopupHelper.keybaordAlignViewId = i;
        basePopupHelper.setFlag(2031616, false);
        this.mHelper.setFlag(i2, true);
        return this;
    }

    public BasePopupWindow setAdjustInputMode(View view, int i) {
        BasePopupHelper basePopupHelper = this.mHelper;
        basePopupHelper.keybaordAlignView = view;
        basePopupHelper.setFlag(2031616, false);
        this.mHelper.setFlag(i, true);
        return this;
    }

    public BasePopupWindow setAutoShowInputMethod(boolean z) {
        this.mHelper.setFlag(1024, z);
        return this;
    }

    public BasePopupWindow setAutoShowInputMethod(EditText editText, boolean z) {
        this.mHelper.mAutoShowInputEdittext = editText;
        return setAutoShowInputMethod(z);
    }

    @Deprecated
    public BasePopupWindow setSoftInputMode(int i) {
        this.mHelper.mSoftInputMode = i;
        return this;
    }

    public BasePopupWindow setBackPressEnable(boolean z) {
        this.mHelper.setFlag(4, z);
        return this;
    }

    public View createPopupById(int i) {
        return this.mHelper.inflate(getContext(), i);
    }

    public <T extends View> T findViewById(int i) {
        View view = this.mContentView;
        return (view == null || i == 0) ? null : view.findViewById(i);
    }

    @Deprecated
    public BasePopupWindow setPopupWindowFullScreen(boolean z) {
        return setOverlayStatusbar(z);
    }

    public BasePopupWindow setOverlayStatusbar(boolean z) {
        this.mHelper.overlayStatusbar(z);
        return this;
    }

    public BasePopupWindow setOverlayStatusbarMode(int i) {
        this.mHelper.setOverlayStatusbarMode(i);
        return this;
    }

    public BasePopupWindow setOverlayNavigationBar(boolean z) {
        this.mHelper.overlayNavigationBar(z);
        return this;
    }

    public BasePopupWindow setOverlayNavigationBarMode(int i) {
        this.mHelper.setOverlayNavigationBarMode(i);
        return this;
    }

    public BasePopupWindow setBackgroundColor(int i) {
        this.mHelper.setPopupBackground(new ColorDrawable(i));
        return this;
    }

    public BasePopupWindow setBackground(int i) {
        if (i == 0) {
            return setBackground((Drawable) 0);
        }
        if (VERSION.SDK_INT >= 21) {
            return setBackground(getContext().getDrawable(i));
        }
        return setBackground(getContext().getResources().getDrawable(i));
    }

    public BasePopupWindow setBackground(Drawable drawable) {
        this.mHelper.setPopupBackground(drawable);
        return this;
    }

    public BasePopupWindow setBackgroundView(View view) {
        this.mHelper.setBackgroundView(view);
        return this;
    }

    public Drawable getPopupBackground() {
        return this.mHelper.getPopupBackground();
    }

    public BasePopupWindow setBlurBackgroundEnable(boolean z) {
        return setBlurBackgroundEnable(z, null);
    }

    public BasePopupWindow setBlurBackgroundEnable(boolean z, BasePopupWindow$OnBlurOptionInitListener basePopupWindow$OnBlurOptionInitListener) {
        Activity context = getContext();
        if (context == null) {
            onLogInternal("无法配置默认模糊脚本，因为context不是activity");
            return this;
        }
        PopupBlurOption popupBlurOption = null;
        if (z) {
            popupBlurOption = new PopupBlurOption();
            popupBlurOption.setFullScreen(true).setBlurInDuration(-1).setBlurOutDuration(-1);
            if (basePopupWindow$OnBlurOptionInitListener != null) {
                basePopupWindow$OnBlurOptionInitListener.onCreateBlurOption(popupBlurOption);
            }
            basePopupWindow$OnBlurOptionInitListener = getDecorView();
            if ((basePopupWindow$OnBlurOptionInitListener instanceof ViewGroup) && basePopupWindow$OnBlurOptionInitListener.getId() == 16908290) {
                popupBlurOption.setBlurView(((ViewGroup) context.getWindow().getDecorView()).getChildAt(0));
                popupBlurOption.setFullScreen(true);
            } else {
                popupBlurOption.setBlurView(basePopupWindow$OnBlurOptionInitListener);
            }
        }
        return setBlurOption(popupBlurOption);
    }

    public BasePopupWindow setBlurOption(PopupBlurOption popupBlurOption) {
        this.mHelper.setToBlur(popupBlurOption);
        return this;
    }

    protected void setViewClickListener(OnClickListener onClickListener, View... viewArr) {
        for (View view : viewArr) {
            if (!(view == null || onClickListener == null)) {
                view.setOnClickListener(onClickListener);
            }
        }
    }

    public boolean isShowing() {
        PopupWindow popupWindow = this.mPopupWindowProxy;
        return popupWindow == null ? false : popupWindow.isShowing();
    }

    public BasePopupWindow$OnDismissListener getOnDismissListener() {
        return this.mHelper.mOnDismissListener;
    }

    public BasePopupWindow setOnPopupWindowShowListener(BasePopupWindow$OnPopupWindowShowListener basePopupWindow$OnPopupWindowShowListener) {
        this.mHelper.mOnPopupWindowShowListener = basePopupWindow$OnPopupWindowShowListener;
        return this;
    }

    public BasePopupWindow setOnDismissListener(BasePopupWindow$OnDismissListener basePopupWindow$OnDismissListener) {
        this.mHelper.mOnDismissListener = basePopupWindow$OnDismissListener;
        return this;
    }

    public BasePopupWindow$OnBeforeShowCallback getOnBeforeShowCallback() {
        return this.mHelper.mOnBeforeShowCallback;
    }

    public BasePopupWindow setOnBeforeShowCallback(BasePopupWindow$OnBeforeShowCallback basePopupWindow$OnBeforeShowCallback) {
        this.mHelper.mOnBeforeShowCallback = basePopupWindow$OnBeforeShowCallback;
        return this;
    }

    public BasePopupWindow setShowAnimation(Animation animation) {
        this.mHelper.setShowAnimation(animation);
        return this;
    }

    public Animation getShowAnimation() {
        return this.mHelper.mShowAnimation;
    }

    public BasePopupWindow setShowAnimator(Animator animator) {
        this.mHelper.setShowAnimator(animator);
        return this;
    }

    public Animator getShowAnimator() {
        return this.mHelper.mShowAnimator;
    }

    public BasePopupWindow setDismissAnimation(Animation animation) {
        this.mHelper.setDismissAnimation(animation);
        return this;
    }

    public Animation getDismissAnimation() {
        return this.mHelper.mDismissAnimation;
    }

    public BasePopupWindow setDismissAnimator(Animator animator) {
        this.mHelper.setDismissAnimator(animator);
        return this;
    }

    public Animator getDismissAnimator() {
        return this.mHelper.mDismissAnimator;
    }

    public Activity getContext() {
        return this.mContext;
    }

    public View getContentView() {
        return this.mContentView;
    }

    public View getDisplayAnimateView() {
        return this.mDisplayAnimateView;
    }

    public PopupWindow getPopupWindow() {
        return this.mPopupWindowProxy;
    }

    public int getOffsetX() {
        return this.mHelper.getOffsetX();
    }

    public int getMaskOffsetX() {
        return this.mHelper.maskOffsetX;
    }

    public BasePopupWindow setOffsetX(int i) {
        this.mHelper.offsetX = i;
        return this;
    }

    public BasePopupWindow setMaskOffsetX(int i) {
        this.mHelper.maskOffsetX = i;
        return this;
    }

    public int getOffsetY() {
        return this.mHelper.getOffsetY();
    }

    public int getMaskOffsetY() {
        return this.mHelper.maskOffsetY;
    }

    public BasePopupWindow setOffsetY(int i) {
        this.mHelper.offsetY = i;
        return this;
    }

    public BasePopupWindow setMaskOffsetY(int i) {
        this.mHelper.maskOffsetY = i;
        return this;
    }

    public int getPopupGravity() {
        return this.mHelper.getPopupGravity();
    }

    public BasePopupWindow setPopupGravity(int i) {
        this.mHelper.popupGravity = i;
        return this;
    }

    public BasePopupWindow setPopupGravity(BasePopupWindow$GravityMode basePopupWindow$GravityMode, int i) {
        this.mHelper.setPopupGravity(basePopupWindow$GravityMode, i);
        return this;
    }

    public BasePopupWindow setPopupGravityMode(BasePopupWindow$GravityMode basePopupWindow$GravityMode) {
        this.mHelper.setPopupGravityMode(basePopupWindow$GravityMode, basePopupWindow$GravityMode);
        return this;
    }

    public BasePopupWindow setPopupGravityMode(BasePopupWindow$GravityMode basePopupWindow$GravityMode, BasePopupWindow$GravityMode basePopupWindow$GravityMode2) {
        this.mHelper.setPopupGravityMode(basePopupWindow$GravityMode, basePopupWindow$GravityMode2);
        return this;
    }

    public boolean isAutoLocatePopup() {
        return this.mHelper.isAutoLocatePopup();
    }

    public BasePopupWindow setAutoLocatePopup(boolean z) {
        this.mHelper.setFlag(256, z);
        return this;
    }

    public int getHeight() {
        View view = this.mContentView;
        if (view == null) {
            return 0;
        }
        return view.getHeight();
    }

    public int getWidth() {
        View view = this.mContentView;
        if (view == null) {
            return 0;
        }
        return view.getWidth();
    }

    public void preMeasure(int i, int i2) {
        this.mHelper.preMeasurePopupView(this.mContentView, i, i2);
    }

    public int getPreMeasureWidth() {
        return this.mHelper.preMeasureWidth;
    }

    public int getPreMeasureHeight() {
        return this.mHelper.preMeasureHeight;
    }

    @Deprecated
    public BasePopupWindow setAllowDismissWhenTouchOutside(boolean z) {
        setOutSideDismiss(z);
        return this;
    }

    public BasePopupWindow setOutSideDismiss(boolean z) {
        this.mHelper.setFlag(1, z);
        return this;
    }

    @Deprecated
    public BasePopupWindow setAllowInterceptTouchEvent(boolean z) {
        setOutSideTouchable(z ^ 1);
        return this;
    }

    public BasePopupWindow setOutSideTouchable(boolean z) {
        this.mHelper.setFlag(2, z);
        return this;
    }

    public BasePopupWindow setClipChildren(boolean z) {
        this.mHelper.setFlag(16, z);
        return this;
    }

    public boolean isAllowDismissWhenTouchOutside() {
        return this.mHelper.isOutSideDismiss();
    }

    @Deprecated
    public boolean isAllowInterceptTouchEvent() {
        return this.mHelper.isOutSideTouchable() ^ 1;
    }

    public boolean isOutSideTouchable() {
        return this.mHelper.isOutSideTouchable();
    }

    public BasePopupWindow setAlignBackground(boolean z) {
        this.mHelper.setAlignBackgound(z);
        return this;
    }

    public BasePopupWindow setAlignBackgroundGravity(int i) {
        this.mHelper.setAlignBackgroundGravity(i);
        return this;
    }

    public BasePopupWindow linkTo(View view) {
        this.mHelper.linkTo(view);
        return this;
    }

    public BasePopupWindow setWidth(int i) {
        this.mHelper.setPopupViewWidth(i);
        return this;
    }

    public BasePopupWindow setHeight(int i) {
        this.mHelper.setPopupViewHeight(i);
        return this;
    }

    public BasePopupWindow setMaxWidth(int i) {
        this.mHelper.maxWidth = i;
        return this;
    }

    public BasePopupWindow setMaxHeight(int i) {
        this.mHelper.maxHeight = i;
        return this;
    }

    public BasePopupWindow setMinWidth(int i) {
        this.mHelper.minWidth = i;
        return this;
    }

    public BasePopupWindow setMinHeight(int i) {
        this.mHelper.minHeight = i;
        return this;
    }

    public BasePopupWindow setFitSize(boolean z) {
        this.mHelper.setFlag(4096, z);
        return this;
    }

    public BasePopupWindow setMaskViewShowAnimation(Animation animation) {
        this.mHelper.mMaskViewShowAnimation = animation;
        return this;
    }

    public BasePopupWindow setMaskViewDismissAnimation(Animation animation) {
        this.mHelper.mMaskViewDismissAnimation = animation;
        return this;
    }

    public BasePopupWindow syncMaskAnimationDuration(boolean z) {
        this.mHelper.setFlag(16777216, z);
        return this;
    }

    public BasePopupWindow setOnKeyboardChangeListener(OnKeyboardChangeListener onKeyboardChangeListener) {
        this.mHelper.mUserKeyboardStateChangeListener = onKeyboardChangeListener;
        return this;
    }

    public BasePopupWindow setKeyEventListener(BasePopupWindow$KeyEventListener basePopupWindow$KeyEventListener) {
        this.mHelper.mKeyEventListener = basePopupWindow$KeyEventListener;
        return this;
    }

    public BasePopupWindow setWidthAsAnchorView(boolean z) {
        this.mHelper.setFlag(BasePopupFlag.AS_WIDTH_AS_ANCHOR, z);
        return this;
    }

    public BasePopupWindow setHeightAsAnchorView(boolean z) {
        this.mHelper.setFlag(BasePopupFlag.AS_HEIGHT_AS_ANCHOR, z);
        return this;
    }

    public BasePopupWindow setLayoutDirection(int i) {
        this.mHelper.layoutDirection = i;
        return this;
    }

    public BasePopupWindow setTouchable(boolean z) {
        this.mHelper.setFlag(BasePopupFlag.TOUCHABLE, z);
        if (isShowing()) {
            ((PopupWindowProxy) getPopupWindow()).updateFlag(z ? true : true, true, new int[]{16});
        }
        return this;
    }

    public BasePopupWindow updateKeyboardAlign() {
        Message obtain = Message.obtain();
        obtain.what = 3;
        this.mHelper.sendEvent(obtain);
        return this;
    }

    void superDismiss() {
        try {
            this.mPopupWindowProxy.superDismiss();
        } catch (Exception e) {
            e.printStackTrace();
        } catch (Throwable th) {
            this.mHelper.onDismiss();
        }
        this.mHelper.onDismiss();
    }

    public void dismiss() {
        dismiss(true);
    }

    public void dismiss(boolean z) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new BasePopupWindow$CalledFromWrongThreadException("CalledFromWrongThreadException");
        } else if (!isShowing()) {
        } else {
            if (this.mContentView != null) {
                this.mHelper.dismiss(z);
            }
        }
    }

    @Deprecated
    public void dismissWithOutAnimate() {
        dismiss(false);
    }

    @OnLifecycleEvent(Event.ON_DESTROY)
    public void onDestroy() {
        this.isDestroyed = true;
        onLogInternal("onDestroy");
        this.mHelper.forceDismiss();
        PopupWindowProxy popupWindowProxy = this.mPopupWindowProxy;
        if (popupWindowProxy != null) {
            popupWindowProxy.clear(true);
        }
        BasePopupHelper basePopupHelper = this.mHelper;
        if (basePopupHelper != null) {
            basePopupHelper.clear(true);
        }
        this.ownerAnchorParent = null;
        this.mAnchorDecorView = null;
        this.mPopupWindowProxy = null;
        this.mDisplayAnimateView = null;
        this.mContentView = null;
        this.mContext = null;
    }

    private boolean checkPerformShow(View view) {
        BasePopupHelper basePopupHelper = this.mHelper;
        BasePopupWindow$OnBeforeShowCallback basePopupWindow$OnBeforeShowCallback = basePopupHelper.mOnBeforeShowCallback;
        boolean z = true;
        if (basePopupWindow$OnBeforeShowCallback == null) {
            return true;
        }
        View view2 = this.mContentView;
        if (basePopupHelper.mShowAnimation == null) {
            if (basePopupHelper.mShowAnimator == null) {
                z = false;
            }
        }
        return basePopupWindow$OnBeforeShowCallback.onBeforeShow(view2, view, z);
    }

    public boolean onBackPressed() {
        if (!this.mHelper.isBackPressEnable()) {
            return false;
        }
        dismiss();
        return true;
    }

    public boolean onOutSideTouch() {
        if (this.mHelper.isOutSideDismiss()) {
            dismiss();
            return true;
        } else if (this.mHelper.isOutSideTouchable()) {
            return false;
        } else {
            return true;
        }
    }

    public void onDismiss() {
        OnDismissListener onDismissListener = this.mHelper.mOnDismissListener;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
        this.isExitAnimatePlaying = false;
    }

    public int computeGravity(@NonNull Rect rect, @NonNull Rect rect2) {
        return PopupUiUtils.computeGravity(rect, rect2);
    }

    protected float dipToPx(float f) {
        if (getContext() == null) {
            return f;
        }
        return (f * getContext().getResources().getDisplayMetrics().density) + 0.5f;
    }

    public static void setDebugMode(boolean z) {
        PopupLog.setOpenLog(z);
    }

    protected void onLogInternal(String str) {
        PopupLog.d(TAG, new Object[]{str});
    }
}
