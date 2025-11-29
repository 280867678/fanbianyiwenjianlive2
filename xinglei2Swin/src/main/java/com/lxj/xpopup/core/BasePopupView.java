package com.lxj.xpopup.core;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.FrameLayout.LayoutParams;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle.Event;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.animator.BlurAnimator;
import com.lxj.xpopup.animator.EmptyAnimator;
import com.lxj.xpopup.animator.PopupAnimator;
import com.lxj.xpopup.animator.ScaleAlphaAnimator;
import com.lxj.xpopup.animator.ScrollScaleAnimator;
import com.lxj.xpopup.animator.ShadowBgAnimator;
import com.lxj.xpopup.animator.TranslateAlphaAnimator;
import com.lxj.xpopup.animator.TranslateAnimator;
import com.lxj.xpopup.enums.PopupAnimation;
import com.lxj.xpopup.enums.PopupStatus;
import com.lxj.xpopup.impl.FullScreenPopupView;
import com.lxj.xpopup.impl.PartShadowPopupView;
import com.lxj.xpopup.interfaces.XPopupCallback;
import com.lxj.xpopup.util.KeyboardUtils;
import com.lxj.xpopup.util.XPopupUtils;
import com.lxj.xpopup.util.navbar.NavigationBarObserver;
import com.lxj.xpopup.util.navbar.OnNavigationBarListener;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public abstract class BasePopupView extends FrameLayout implements OnNavigationBarListener, LifecycleObserver {
    private static Stack<BasePopupView> stack = new Stack();
    private Runnable attachTask = new BasePopupView$2(this);
    protected BlurAnimator blurAnimator;
    protected FullScreenDialog dialog;
    Runnable dismissWithRunnable;
    private Runnable doAfterDismissTask = new BasePopupView$6(this);
    private Runnable doAfterShowTask = new BasePopupView$3(this);
    private Handler handler = new Handler(Looper.getMainLooper());
    private boolean hasMoveUp = false;
    private Runnable initTask = new BasePopupView$1(this);
    private boolean isCreated = false;
    private boolean isKeyboardUp = true;
    protected PopupAnimator popupContentAnimator;
    public PopupInfo popupInfo;
    public PopupStatus popupStatus = PopupStatus.Dismiss;
    protected ShadowBgAnimator shadowBgAnimator;
    private BasePopupView$ShowSoftInputTask showSoftInputTask;
    private int touchSlop;
    private float x;
    private float y;

    protected void applyDarkTheme() {
    }

    protected int getImplLayoutId() {
        return -1;
    }

    protected List<String> getInternalFragmentNames() {
        return null;
    }

    protected int getMaxWidth() {
        return 0;
    }

    protected PopupAnimator getPopupAnimator() {
        return null;
    }

    protected int getPopupHeight() {
        return 0;
    }

    protected abstract int getPopupLayoutId();

    protected int getPopupWidth() {
        return 0;
    }

    protected void initPopupContent() {
    }

    protected void onCreate() {
    }

    protected void onShow() {
    }

    protected void onSoftInputHide() {
    }

    public BasePopupView(@NonNull Context context) {
        super(context);
        this.touchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
        this.shadowBgAnimator = new ShadowBgAnimator(this);
        context = LayoutInflater.from(context).inflate(getPopupLayoutId(), this, false);
        context.setAlpha(0.0f);
        addView(context);
    }

    protected void init() {
        NavigationBarObserver.getInstance().register(getContext());
        NavigationBarObserver.getInstance().addOnNavigationBarListener(this);
        if (!this.isCreated) {
            initPopupContent();
        }
        if (!((this instanceof FullScreenPopupView) || (this instanceof ImageViewerPopupView))) {
            View targetSizeView = getTargetSizeView();
            int popupWidth = (getMaxWidth() == 0 || getPopupWidth() <= getMaxWidth()) ? getPopupWidth() : getMaxWidth();
            int popupHeight = (getMaxHeight() == 0 || getPopupHeight() <= getMaxHeight()) ? getPopupHeight() : getMaxHeight();
            XPopupUtils.setWidthHeight(targetSizeView, popupWidth, popupHeight);
        }
        if (!this.isCreated) {
            this.isCreated = true;
            onCreate();
            XPopupCallback xPopupCallback = this.popupInfo.xPopupCallback;
            if (xPopupCallback != null) {
                xPopupCallback.onCreated();
            }
        }
        this.handler.postDelayed(this.initTask, 50);
    }

    private void collectAnimator() {
        if (this.popupContentAnimator == null) {
            PopupAnimator popupAnimator = this.popupInfo.customAnimator;
            if (popupAnimator != null) {
                this.popupContentAnimator = popupAnimator;
                this.popupContentAnimator.targetView = getPopupContentView();
            } else {
                this.popupContentAnimator = genAnimatorByPopupType();
                if (this.popupContentAnimator == null) {
                    this.popupContentAnimator = getPopupAnimator();
                }
            }
            if (this.popupInfo.hasShadowBg.booleanValue()) {
                this.shadowBgAnimator.initAnimator();
            }
            if (this.popupInfo.hasBlurBg.booleanValue()) {
                this.blurAnimator = new BlurAnimator(this);
                this.blurAnimator.hasShadowBg = this.popupInfo.hasShadowBg.booleanValue();
                this.blurAnimator.decorBitmap = XPopupUtils.view2Bitmap(((Activity) getContext()).getWindow().getDecorView());
                this.blurAnimator.initAnimator();
            }
            popupAnimator = this.popupContentAnimator;
            if (popupAnimator != null) {
                popupAnimator.initAnimator();
            }
        }
    }

    public void onNavigationBarChange(boolean z) {
        if (z) {
            applySize(true);
        } else {
            applyFull();
        }
    }

    protected void applyFull() {
        LayoutParams layoutParams = (LayoutParams) getLayoutParams();
        layoutParams.topMargin = 0;
        layoutParams.leftMargin = 0;
        layoutParams.bottomMargin = 0;
        layoutParams.rightMargin = 0;
        setLayoutParams(layoutParams);
    }

    protected void applySize(boolean z) {
        z = XPopupUtils.getPhoneScreenHeight(this.dialog.getWindow());
        int i = 0;
        if (this.popupInfo.decorView.getChildCount() > 0) {
            z = this.popupInfo.decorView.getChildAt(0).getMeasuredHeight();
        }
        LayoutParams layoutParams = (LayoutParams) getLayoutParams();
        int rotation = ((WindowManager) getContext().getSystemService("window")).getDefaultDisplay().getRotation();
        boolean isNavBarVisible = XPopupUtils.isNavBarVisible(this.dialog.getWindow());
        if (rotation == 0) {
            layoutParams.leftMargin = 0;
            layoutParams.rightMargin = 0;
            layoutParams.bottomMargin = 0;
        } else if (rotation == 1) {
            layoutParams.bottomMargin = 0;
            layoutParams.rightMargin = isNavBarVisible ? XPopupUtils.getPhoneScreenHeight(this.dialog.getWindow()) - z : false;
            layoutParams.leftMargin = 0;
        } else if (rotation == 3) {
            layoutParams.bottomMargin = 0;
            layoutParams.leftMargin = 0;
            if (isNavBarVisible) {
                i = XPopupUtils.getPhoneScreenHeight(this.dialog.getWindow()) - z;
            }
            layoutParams.rightMargin = i;
        }
        setLayoutParams(layoutParams);
    }

    public BasePopupView show() {
        Activity activity = (Activity) getContext();
        if (activity != null) {
            if (!activity.isFinishing()) {
                PopupStatus popupStatus = this.popupStatus;
                PopupStatus popupStatus2 = PopupStatus.Showing;
                if (popupStatus == popupStatus2) {
                    return this;
                }
                this.popupStatus = popupStatus2;
                Dialog dialog = this.dialog;
                if (dialog != null && dialog.isShowing()) {
                    return this;
                }
                this.handler.post(this.attachTask);
            }
        }
        return this;
    }

    public void setKeyboardUp(boolean z) {
        this.isKeyboardUp = z;
    }

    private void attachDialog() {
        if (this.dialog == null) {
            this.dialog = new FullScreenDialog(getContext()).setContent(this);
        }
        this.dialog.show();
    }

    protected void doAfterShow() {
        this.handler.removeCallbacks(this.doAfterShowTask);
        this.handler.postDelayed(this.doAfterShowTask, (long) getAnimationDuration());
    }

    public void focusAndProcessBackPress() {
        if (this.popupInfo.isRequestFocus) {
            setFocusableInTouchMode(true);
            requestFocus();
            if (!stack.contains(this)) {
                stack.push(this);
            }
        }
        setOnKeyNewListener();
        if (!this.popupInfo.autoFocusEditText) {
            showSoftInput(this);
        }
        ArrayList arrayList = new ArrayList();
        XPopupUtils.findAllEditText(arrayList, (ViewGroup) getPopupContentView());
        for (int i = 0; i < arrayList.size(); i++) {
            EditText editText = (EditText) arrayList.get(i);
            setOnKeyNewListener(editText);
            if (i == 0 && this.popupInfo.autoFocusEditText) {
                editText.setFocusable(true);
                editText.setFocusableInTouchMode(true);
                editText.requestFocus();
                showSoftInput(editText);
            }
        }
    }

    protected void showSoftInput(View view) {
        if (this.popupInfo.autoOpenSoftInput.booleanValue()) {
            Runnable runnable = this.showSoftInputTask;
            if (runnable == null) {
                this.showSoftInputTask = new BasePopupView$ShowSoftInputTask(view);
            } else {
                this.handler.removeCallbacks(runnable);
            }
            this.handler.postDelayed(this.showSoftInputTask, 10);
        }
    }

    protected void dismissOrHideSoftInput() {
        if (KeyboardUtils.sDecorViewInvisibleHeightPre == 0) {
            dismiss();
        } else {
            KeyboardUtils.hideSoftInput(this);
        }
    }

    protected PopupAnimator genAnimatorByPopupType() {
        PopupInfo popupInfo = this.popupInfo;
        if (popupInfo != null) {
            Enum enumR = popupInfo.popupAnimation;
            if (enumR != null) {
                switch (BasePopupView$7.$SwitchMap$com$lxj$xpopup$enums$PopupAnimation[enumR.ordinal()]) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                        return new ScaleAlphaAnimator(getPopupContentView(), this.popupInfo.popupAnimation);
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                        return new TranslateAlphaAnimator(getPopupContentView(), this.popupInfo.popupAnimation);
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        return new TranslateAnimator(getPopupContentView(), this.popupInfo.popupAnimation);
                    case 14:
                    case 15:
                    case 16:
                    case 17:
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                        return new ScrollScaleAnimator(getPopupContentView(), this.popupInfo.popupAnimation);
                    case 22:
                        return new EmptyAnimator(getPopupContentView());
                    default:
                        return null;
                }
            }
        }
        return null;
    }

    protected void doShowAnimation() {
        if (this.popupInfo.hasShadowBg.booleanValue() && !this.popupInfo.hasBlurBg.booleanValue()) {
            this.shadowBgAnimator.animateShow();
        } else if (this.popupInfo.hasBlurBg.booleanValue()) {
            BlurAnimator blurAnimator = this.blurAnimator;
            if (blurAnimator != null) {
                blurAnimator.animateShow();
            }
        }
        PopupAnimator popupAnimator = this.popupContentAnimator;
        if (popupAnimator != null) {
            popupAnimator.animateShow();
        }
    }

    protected void doDismissAnimation() {
        if (this.popupInfo.hasShadowBg.booleanValue() && !this.popupInfo.hasBlurBg.booleanValue()) {
            this.shadowBgAnimator.animateDismiss();
        } else if (this.popupInfo.hasBlurBg.booleanValue()) {
            BlurAnimator blurAnimator = this.blurAnimator;
            if (blurAnimator != null) {
                blurAnimator.animateDismiss();
            }
        }
        PopupAnimator popupAnimator = this.popupContentAnimator;
        if (popupAnimator != null) {
            popupAnimator.animateDismiss();
        }
    }

    public View getPopupContentView() {
        return getChildAt(0);
    }

    public View getPopupImplView() {
        return ((ViewGroup) getPopupContentView()).getChildAt(0);
    }

    public int getAnimationDuration() {
        return this.popupInfo.popupAnimation == PopupAnimation.NoAnimation ? 10 : 10 + XPopup.getAnimationDuration();
    }

    protected int getMaxHeight() {
        return this.popupInfo.maxHeight;
    }

    protected View getTargetSizeView() {
        return getPopupContentView();
    }

    public void dismiss() {
        this.handler.removeCallbacks(this.attachTask);
        this.handler.removeCallbacks(this.initTask);
        PopupStatus popupStatus = this.popupStatus;
        if (popupStatus == PopupStatus.Dismissing) {
            return;
        }
        if (popupStatus != PopupStatus.Dismiss) {
            this.popupStatus = PopupStatus.Dismissing;
            clearFocus();
            doDismissAnimation();
            doAfterDismiss();
        }
    }

    public void smartDismiss() {
        this.handler.post(new BasePopupView$4(this));
    }

    public void delayDismiss(long j) {
        if (j < 0) {
            j = 0;
        }
        this.handler.postDelayed(new BasePopupView$5(this), j);
    }

    public void delayDismissWith(long j, Runnable runnable) {
        this.dismissWithRunnable = runnable;
        delayDismiss(j);
    }

    protected void doAfterDismiss() {
        PopupInfo popupInfo = this.popupInfo;
        if (popupInfo == null) {
            return;
        }
        if (popupInfo.decorView != null) {
            if (popupInfo.autoOpenSoftInput.booleanValue() && !(this instanceof PartShadowPopupView)) {
                KeyboardUtils.hideSoftInput(this);
            }
            this.handler.removeCallbacks(this.doAfterDismissTask);
            this.handler.postDelayed(this.doAfterDismissTask, (long) getAnimationDuration());
        }
    }

    public void dismissWith(Runnable runnable) {
        this.dismissWithRunnable = runnable;
        dismiss();
    }

    public boolean isShow() {
        return this.popupStatus != PopupStatus.Dismiss;
    }

    public boolean isDismiss() {
        return this.popupStatus == PopupStatus.Dismiss;
    }

    public void toggle() {
        if (isShow()) {
            dismiss();
        } else {
            show();
        }
    }

    protected void onDismiss() {
        if (getContext() instanceof FragmentActivity) {
            FragmentManager supportFragmentManager = ((FragmentActivity) getContext()).getSupportFragmentManager();
            List fragments = supportFragmentManager.getFragments();
            if (fragments != null && fragments.size() > 0 && getInternalFragmentNames() != null) {
                for (int i = 0; i < fragments.size(); i++) {
                    if (getInternalFragmentNames().contains(((Fragment) fragments.get(i)).getClass().getSimpleName())) {
                        supportFragmentManager.beginTransaction().remove((Fragment) fragments.get(i)).commitAllowingStateLoss();
                    }
                }
            }
        }
    }

    @OnLifecycleEvent(Event.ON_DESTROY)
    public void onDestroy() {
        destroy();
    }

    public void destroy() {
        Dialog dialog = this.dialog;
        if (dialog != null) {
            dialog.dismiss();
        }
        onDetachedFromWindow();
        PopupInfo popupInfo = this.popupInfo;
        if (popupInfo != null) {
            popupInfo.atView = null;
            popupInfo.watchView = null;
            popupInfo.xPopupCallback = null;
        }
        this.popupInfo = null;
    }

    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        stack.clear();
        this.handler.removeCallbacksAndMessages(null);
        NavigationBarObserver.getInstance().removeOnNavigationBarListener(this);
        PopupInfo popupInfo = this.popupInfo;
        if (popupInfo != null) {
            View view = popupInfo.decorView;
            if (view != null) {
                KeyboardUtils.removeLayoutChangeListener(view, this);
            }
            popupInfo = this.popupInfo;
            if (popupInfo.isDestroyOnDismiss) {
                popupInfo.atView = null;
                popupInfo.watchView = null;
                popupInfo.xPopupCallback = null;
                this.popupInfo = null;
            }
        }
        this.popupStatus = PopupStatus.Dismiss;
        this.showSoftInputTask = null;
        this.hasMoveUp = false;
        BlurAnimator blurAnimator = this.blurAnimator;
        if (blurAnimator != null) {
            Bitmap bitmap = blurAnimator.decorBitmap;
            if (bitmap != null && !bitmap.isRecycled()) {
                this.blurAnimator.decorBitmap.recycle();
                this.blurAnimator.decorBitmap = null;
            }
        }
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        Rect rect = new Rect();
        getPopupContentView().getGlobalVisibleRect(rect);
        if (!XPopupUtils.isInRect(motionEvent.getX(), motionEvent.getY(), rect)) {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.x = motionEvent.getX();
                this.y = motionEvent.getY();
            } else if (action == 1) {
                if (((float) Math.sqrt(Math.pow((double) (motionEvent.getX() - this.x), 2.0d) + Math.pow((double) (motionEvent.getY() - this.y), 2.0d))) < ((float) this.touchSlop) && this.popupInfo.isDismissOnTouchOutside.booleanValue() != null) {
                    dismiss();
                }
                this.x = 0.0f;
                this.y = 0.0f;
            }
        }
        return true;
    }

    public void setOnKeyNewListener() {
        setOnKeyListener(new BasePopupView$BackPressListener(this));
    }

    public void setOnKeyNewListener(EditText editText) {
        editText.setOnKeyListener(new BasePopupView$BackPressListener(this));
    }
}
