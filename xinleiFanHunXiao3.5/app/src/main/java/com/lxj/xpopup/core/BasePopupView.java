package com.lxj.xpopup.core;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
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

/* loaded from: classes.dex */
public abstract class BasePopupView extends FrameLayout implements OnNavigationBarListener, LifecycleObserver {
    private static Stack<BasePopupView> stack = new Stack<>();
    protected BlurAnimator blurAnimator;
    protected FullScreenDialog dialog;
    Runnable dismissWithRunnable;
    protected PopupAnimator popupContentAnimator;
    public PopupInfo popupInfo;
    private ShowSoftInputTask showSoftInputTask;
    private int touchSlop;

    /* renamed from: x */
    private float f1441x;

    /* renamed from: y */
    private float f1442y;
    public PopupStatus popupStatus = PopupStatus.Dismiss;
    private boolean isCreated = false;
    private Handler handler = new Handler(Looper.getMainLooper());
    private boolean isKeyboardUp = true;
    private Runnable initTask = new Runnable() { // from class: com.lxj.xpopup.core.BasePopupView.1
        @Override // java.lang.Runnable
        public void run() {
            BasePopupView.this.applySize(false);
            BasePopupView.this.getPopupContentView().setAlpha(1.0f);
            BasePopupView.this.collectAnimator();
            XPopupCallback xPopupCallback = BasePopupView.this.popupInfo.xPopupCallback;
            if (xPopupCallback != null) {
                xPopupCallback.beforeShow();
            }
            BasePopupView.this.doShowAnimation();
            BasePopupView.this.doAfterShow();
        }
    };
    private boolean hasMoveUp = false;
    private Runnable attachTask = new Runnable() { // from class: com.lxj.xpopup.core.BasePopupView.2
        @Override // java.lang.Runnable
        public void run() {
            BasePopupView.this.attachDialog();
            if (BasePopupView.this.getContext() instanceof FragmentActivity) {
                ((FragmentActivity) BasePopupView.this.getContext()).getLifecycle().addObserver(BasePopupView.this);
            }
            BasePopupView basePopupView = BasePopupView.this;
            basePopupView.popupInfo.decorView = (ViewGroup) basePopupView.dialog.getWindow().getDecorView();
            KeyboardUtils.registerSoftInputChangedListener(BasePopupView.this.dialog.getWindow(), BasePopupView.this, new KeyboardUtils.OnSoftInputChangedListener() { // from class: com.lxj.xpopup.core.BasePopupView.2.1
                @Override // com.lxj.xpopup.util.KeyboardUtils.OnSoftInputChangedListener
                public void onSoftInputChanged(int i) {
                    if (BasePopupView.this.isKeyboardUp) {
                        if (i == 0) {
                            XPopupUtils.moveDown(BasePopupView.this);
                            if (BasePopupView.this.hasMoveUp) {
                                BasePopupView.this.onSoftInputHide();
                            }
                            BasePopupView.this.hasMoveUp = false;
                            return;
                        }
                        BasePopupView basePopupView2 = BasePopupView.this;
                        if (!(basePopupView2 instanceof FullScreenPopupView) || basePopupView2.popupStatus != PopupStatus.Showing) {
                            BasePopupView basePopupView3 = BasePopupView.this;
                            if (!(basePopupView3 instanceof PartShadowPopupView) || basePopupView3.popupStatus != PopupStatus.Showing) {
                                XPopupUtils.moveUpToKeyboard(i, BasePopupView.this);
                                BasePopupView.this.hasMoveUp = true;
                            }
                        }
                    }
                }
            });
            BasePopupView.this.init();
        }
    };
    private Runnable doAfterShowTask = new Runnable() { // from class: com.lxj.xpopup.core.BasePopupView.3
        @Override // java.lang.Runnable
        public void run() {
            XPopupCallback xPopupCallback;
            BasePopupView basePopupView = BasePopupView.this;
            basePopupView.popupStatus = PopupStatus.Show;
            basePopupView.onShow();
            BasePopupView.this.focusAndProcessBackPress();
            PopupInfo popupInfo = BasePopupView.this.popupInfo;
            if (!(popupInfo == null || (xPopupCallback = popupInfo.xPopupCallback) == null)) {
                xPopupCallback.onShow();
            }
            FullScreenDialog fullScreenDialog = BasePopupView.this.dialog;
            if (fullScreenDialog != null && XPopupUtils.getDecorViewInvisibleHeight(fullScreenDialog.getWindow()) > 0 && !BasePopupView.this.hasMoveUp) {
                XPopupUtils.moveUpToKeyboard(XPopupUtils.getDecorViewInvisibleHeight(BasePopupView.this.dialog.getWindow()), BasePopupView.this);
            }
        }
    };
    private Runnable doAfterDismissTask = new Runnable() { // from class: com.lxj.xpopup.core.BasePopupView.6
        @Override // java.lang.Runnable
        public void run() {
            XPopupCallback xPopupCallback;
            if (BasePopupView.this.popupInfo.autoOpenSoftInput.booleanValue()) {
                BasePopupView basePopupView = BasePopupView.this;
                if (basePopupView instanceof PartShadowPopupView) {
                    KeyboardUtils.hideSoftInput(basePopupView);
                }
            }
            BasePopupView.this.onDismiss();
            Runnable runnable = BasePopupView.this.dismissWithRunnable;
            if (runnable != null) {
                runnable.run();
                BasePopupView.this.dismissWithRunnable = null;
            }
            BasePopupView.this.popupStatus = PopupStatus.Dismiss;
            NavigationBarObserver.getInstance().removeOnNavigationBarListener(BasePopupView.this);
            if (!BasePopupView.stack.isEmpty()) {
                BasePopupView.stack.pop();
            }
            PopupInfo popupInfo = BasePopupView.this.popupInfo;
            if (popupInfo != null && popupInfo.isRequestFocus) {
                if (!BasePopupView.stack.isEmpty()) {
                    ((BasePopupView) BasePopupView.stack.get(BasePopupView.stack.size() - 1)).focusAndProcessBackPress();
                } else {
                    View findViewById = BasePopupView.this.popupInfo.decorView.findViewById(16908290);
                    if (findViewById != null) {
                        findViewById.setFocusable(true);
                        findViewById.setFocusableInTouchMode(true);
                    }
                }
            }
            BasePopupView basePopupView2 = BasePopupView.this;
            PopupInfo popupInfo2 = basePopupView2.popupInfo;
            if (!(popupInfo2 == null || popupInfo2.decorView == null)) {
                basePopupView2.dialog.dismiss();
            }
            PopupInfo popupInfo3 = BasePopupView.this.popupInfo;
            if (popupInfo3 != null && (xPopupCallback = popupInfo3.xPopupCallback) != null) {
                xPopupCallback.onDismiss();
            }
        }
    };
    protected ShadowBgAnimator shadowBgAnimator = new ShadowBgAnimator(this);

    /* JADX INFO: Access modifiers changed from: protected */
    public void applyDarkTheme() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int getImplLayoutId() {
        return -1;
    }

    protected List<String> getInternalFragmentNames() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int getMaxWidth() {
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

    /* JADX INFO: Access modifiers changed from: protected */
    public void initPopupContent() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void onCreate() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void onShow() {
    }

    protected void onSoftInputHide() {
    }

    public BasePopupView(@NonNull Context context) {
        super(context);
        this.touchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
        View inflate = LayoutInflater.from(context).inflate(getPopupLayoutId(), (ViewGroup) this, false);
        inflate.setAlpha(0.0f);
        addView(inflate);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void init() {
        NavigationBarObserver.getInstance().register(getContext());
        NavigationBarObserver.getInstance().addOnNavigationBarListener(this);
        if (!this.isCreated) {
            initPopupContent();
        }
        if (!(this instanceof FullScreenPopupView) && !(this instanceof ImageViewerPopupView)) {
            XPopupUtils.setWidthHeight(getTargetSizeView(), (getMaxWidth() == 0 || getPopupWidth() <= getMaxWidth()) ? getPopupWidth() : getMaxWidth(), (getMaxHeight() == 0 || getPopupHeight() <= getMaxHeight()) ? getPopupHeight() : getMaxHeight());
        }
        if (!this.isCreated) {
            this.isCreated = true;
            onCreate();
            XPopupCallback xPopupCallback = this.popupInfo.xPopupCallback;
            if (xPopupCallback != null) {
                xPopupCallback.onCreated();
            }
        }
        this.handler.postDelayed(this.initTask, 50L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void collectAnimator() {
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
            PopupAnimator popupAnimator2 = this.popupContentAnimator;
            if (popupAnimator2 != null) {
                popupAnimator2.initAnimator();
            }
        }
    }

    @Override // com.lxj.xpopup.util.navbar.OnNavigationBarListener
    public void onNavigationBarChange(boolean z) {
        if (!z) {
            applyFull();
        } else {
            applySize(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void applyFull() {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        layoutParams.topMargin = 0;
        layoutParams.leftMargin = 0;
        layoutParams.bottomMargin = 0;
        layoutParams.rightMargin = 0;
        setLayoutParams(layoutParams);
    }

    protected void applySize(boolean z) {
        int phoneScreenHeight = XPopupUtils.getPhoneScreenHeight(this.dialog.getWindow());
        int i = 0;
        if (this.popupInfo.decorView.getChildCount() > 0) {
            phoneScreenHeight = this.popupInfo.decorView.getChildAt(0).getMeasuredHeight();
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        int rotation = ((WindowManager) getContext().getSystemService("window")).getDefaultDisplay().getRotation();
        boolean isNavBarVisible = XPopupUtils.isNavBarVisible(this.dialog.getWindow());
        if (rotation == 0) {
            layoutParams.leftMargin = 0;
            layoutParams.rightMargin = 0;
            layoutParams.bottomMargin = 0;
        } else if (rotation == 1) {
            layoutParams.bottomMargin = 0;
            layoutParams.rightMargin = isNavBarVisible ? XPopupUtils.getPhoneScreenHeight(this.dialog.getWindow()) - phoneScreenHeight : 0;
            layoutParams.leftMargin = 0;
        } else if (rotation == 3) {
            layoutParams.bottomMargin = 0;
            layoutParams.leftMargin = 0;
            if (isNavBarVisible) {
                i = XPopupUtils.getPhoneScreenHeight(this.dialog.getWindow()) - phoneScreenHeight;
            }
            layoutParams.rightMargin = i;
        }
        setLayoutParams(layoutParams);
    }

    public BasePopupView show() {
        Activity activity = (Activity) getContext();
        if (activity != null && !activity.isFinishing()) {
            PopupStatus popupStatus = this.popupStatus;
            PopupStatus popupStatus2 = PopupStatus.Showing;
            if (popupStatus == popupStatus2) {
                return this;
            }
            this.popupStatus = popupStatus2;
            FullScreenDialog fullScreenDialog = this.dialog;
            if (fullScreenDialog != null && fullScreenDialog.isShowing()) {
                return this;
            }
            this.handler.post(this.attachTask);
        }
        return this;
    }

    public void setKeyboardUp(boolean z) {
        this.isKeyboardUp = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void attachDialog() {
        if (this.dialog == null) {
            this.dialog = new FullScreenDialog(getContext()).setContent(this);
        }
        this.dialog.show();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void doAfterShow() {
        this.handler.removeCallbacks(this.doAfterShowTask);
        this.handler.postDelayed(this.doAfterShowTask, getAnimationDuration());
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
            ShowSoftInputTask showSoftInputTask = this.showSoftInputTask;
            if (showSoftInputTask == null) {
                this.showSoftInputTask = new ShowSoftInputTask(view);
            } else {
                this.handler.removeCallbacks(showSoftInputTask);
            }
            this.handler.postDelayed(this.showSoftInputTask, 10L);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void dismissOrHideSoftInput() {
        if (KeyboardUtils.sDecorViewInvisibleHeightPre == 0) {
            dismiss();
        } else {
            KeyboardUtils.hideSoftInput(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes7.dex */
    public static class ShowSoftInputTask implements Runnable {
        View focusView;
        boolean isDone = false;

        public ShowSoftInputTask(View view) {
            this.focusView = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            View view = this.focusView;
            if (view != null && !this.isDone) {
                this.isDone = true;
                KeyboardUtils.showSoftInput(view);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes7.dex */
    public class BackPressListener implements View.OnKeyListener {
        BackPressListener() {
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(View view, int i, KeyEvent keyEvent) {
            XPopupCallback xPopupCallback;
            if (i != 4 || keyEvent.getAction() != 1) {
                return false;
            }
            if (BasePopupView.this.popupInfo.isDismissOnBackPressed.booleanValue() && ((xPopupCallback = BasePopupView.this.popupInfo.xPopupCallback) == null || !xPopupCallback.onBackPressed())) {
                BasePopupView.this.dismissOrHideSoftInput();
            }
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.lxj.xpopup.core.BasePopupView$7 */
    /* loaded from: classes7.dex */
    public static /* synthetic */ class C33167 {
        static final /* synthetic */ int[] $SwitchMap$com$lxj$xpopup$enums$PopupAnimation = new int[PopupAnimation.values().length];

        static {
            try {
                $SwitchMap$com$lxj$xpopup$enums$PopupAnimation[PopupAnimation.ScaleAlphaFromCenter.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$lxj$xpopup$enums$PopupAnimation[PopupAnimation.ScaleAlphaFromLeftTop.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$lxj$xpopup$enums$PopupAnimation[PopupAnimation.ScaleAlphaFromRightTop.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$lxj$xpopup$enums$PopupAnimation[PopupAnimation.ScaleAlphaFromLeftBottom.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$lxj$xpopup$enums$PopupAnimation[PopupAnimation.ScaleAlphaFromRightBottom.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$lxj$xpopup$enums$PopupAnimation[PopupAnimation.TranslateAlphaFromLeft.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$lxj$xpopup$enums$PopupAnimation[PopupAnimation.TranslateAlphaFromTop.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$lxj$xpopup$enums$PopupAnimation[PopupAnimation.TranslateAlphaFromRight.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$lxj$xpopup$enums$PopupAnimation[PopupAnimation.TranslateAlphaFromBottom.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$lxj$xpopup$enums$PopupAnimation[PopupAnimation.TranslateFromLeft.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$lxj$xpopup$enums$PopupAnimation[PopupAnimation.TranslateFromTop.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$com$lxj$xpopup$enums$PopupAnimation[PopupAnimation.TranslateFromRight.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$com$lxj$xpopup$enums$PopupAnimation[PopupAnimation.TranslateFromBottom.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                $SwitchMap$com$lxj$xpopup$enums$PopupAnimation[PopupAnimation.ScrollAlphaFromLeft.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                $SwitchMap$com$lxj$xpopup$enums$PopupAnimation[PopupAnimation.ScrollAlphaFromLeftTop.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                $SwitchMap$com$lxj$xpopup$enums$PopupAnimation[PopupAnimation.ScrollAlphaFromTop.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                $SwitchMap$com$lxj$xpopup$enums$PopupAnimation[PopupAnimation.ScrollAlphaFromRightTop.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                $SwitchMap$com$lxj$xpopup$enums$PopupAnimation[PopupAnimation.ScrollAlphaFromRight.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                $SwitchMap$com$lxj$xpopup$enums$PopupAnimation[PopupAnimation.ScrollAlphaFromRightBottom.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                $SwitchMap$com$lxj$xpopup$enums$PopupAnimation[PopupAnimation.ScrollAlphaFromBottom.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                $SwitchMap$com$lxj$xpopup$enums$PopupAnimation[PopupAnimation.ScrollAlphaFromLeftBottom.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                $SwitchMap$com$lxj$xpopup$enums$PopupAnimation[PopupAnimation.NoAnimation.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
        }
    }

    protected PopupAnimator genAnimatorByPopupType() {
        PopupAnimation popupAnimation;
        PopupInfo popupInfo = this.popupInfo;
        if (popupInfo == null || (popupAnimation = popupInfo.popupAnimation) == null) {
            return null;
        }
        switch (C33167.$SwitchMap$com$lxj$xpopup$enums$PopupAnimation[popupAnimation.ordinal()]) {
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

    /* JADX INFO: Access modifiers changed from: protected */
    public void doShowAnimation() {
        BlurAnimator blurAnimator;
        if (this.popupInfo.hasShadowBg.booleanValue() && !this.popupInfo.hasBlurBg.booleanValue()) {
            this.shadowBgAnimator.animateShow();
        } else if (this.popupInfo.hasBlurBg.booleanValue() && (blurAnimator = this.blurAnimator) != null) {
            blurAnimator.animateShow();
        }
        PopupAnimator popupAnimator = this.popupContentAnimator;
        if (popupAnimator != null) {
            popupAnimator.animateShow();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void doDismissAnimation() {
        BlurAnimator blurAnimator;
        if (this.popupInfo.hasShadowBg.booleanValue() && !this.popupInfo.hasBlurBg.booleanValue()) {
            this.shadowBgAnimator.animateDismiss();
        } else if (this.popupInfo.hasBlurBg.booleanValue() && (blurAnimator = this.blurAnimator) != null) {
            blurAnimator.animateDismiss();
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
        if (this.popupInfo.popupAnimation == PopupAnimation.NoAnimation) {
            return 10;
        }
        return 10 + XPopup.getAnimationDuration();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int getMaxHeight() {
        return this.popupInfo.maxHeight;
    }

    protected View getTargetSizeView() {
        return getPopupContentView();
    }

    public void dismiss() {
        this.handler.removeCallbacks(this.attachTask);
        this.handler.removeCallbacks(this.initTask);
        PopupStatus popupStatus = this.popupStatus;
        if (popupStatus != PopupStatus.Dismissing && popupStatus != PopupStatus.Dismiss) {
            this.popupStatus = PopupStatus.Dismissing;
            clearFocus();
            doDismissAnimation();
            doAfterDismiss();
        }
    }

    public void smartDismiss() {
        this.handler.post(new Runnable() { // from class: com.lxj.xpopup.core.BasePopupView.4
            @Override // java.lang.Runnable
            public void run() {
                BasePopupView.this.delayDismiss(XPopup.getAnimationDuration() + 50);
            }
        });
    }

    public void delayDismiss(long j) {
        if (j < 0) {
            j = 0;
        }
        this.handler.postDelayed(new Runnable() { // from class: com.lxj.xpopup.core.BasePopupView.5
            @Override // java.lang.Runnable
            public void run() {
                BasePopupView.this.dismiss();
            }
        }, j);
    }

    public void delayDismissWith(long j, Runnable runnable) {
        this.dismissWithRunnable = runnable;
        delayDismiss(j);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void doAfterDismiss() {
        PopupInfo popupInfo = this.popupInfo;
        if (popupInfo != null && popupInfo.decorView != null) {
            if (popupInfo.autoOpenSoftInput.booleanValue() && !(this instanceof PartShadowPopupView)) {
                KeyboardUtils.hideSoftInput(this);
            }
            this.handler.removeCallbacks(this.doAfterDismissTask);
            this.handler.postDelayed(this.doAfterDismissTask, getAnimationDuration());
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

    /* JADX INFO: Access modifiers changed from: protected */
    public void onDismiss() {
        FragmentManager supportFragmentManager;
        List<Fragment> fragments;
        if ((getContext() instanceof FragmentActivity) && (fragments = (supportFragmentManager = ((FragmentActivity) getContext()).getSupportFragmentManager()).getFragments()) != null && fragments.size() > 0 && getInternalFragmentNames() != null) {
            for (int i = 0; i < fragments.size(); i++) {
                if (getInternalFragmentNames().contains(fragments.get(i).getClass().getSimpleName())) {
                    supportFragmentManager.beginTransaction().remove(fragments.get(i)).commitAllowingStateLoss();
                }
            }
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        destroy();
    }

    public void destroy() {
        FullScreenDialog fullScreenDialog = this.dialog;
        if (fullScreenDialog != null) {
            fullScreenDialog.dismiss();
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

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        Bitmap bitmap;
        super.onDetachedFromWindow();
        stack.clear();
        this.handler.removeCallbacksAndMessages(null);
        NavigationBarObserver.getInstance().removeOnNavigationBarListener(this);
        PopupInfo popupInfo = this.popupInfo;
        if (popupInfo != null) {
            ViewGroup viewGroup = popupInfo.decorView;
            if (viewGroup != null) {
                KeyboardUtils.removeLayoutChangeListener(viewGroup, this);
            }
            PopupInfo popupInfo2 = this.popupInfo;
            if (popupInfo2.isDestroyOnDismiss) {
                popupInfo2.atView = null;
                popupInfo2.watchView = null;
                popupInfo2.xPopupCallback = null;
                this.popupInfo = null;
            }
        }
        this.popupStatus = PopupStatus.Dismiss;
        this.showSoftInputTask = null;
        this.hasMoveUp = false;
        BlurAnimator blurAnimator = this.blurAnimator;
        if (blurAnimator != null && (bitmap = blurAnimator.decorBitmap) != null && !bitmap.isRecycled()) {
            this.blurAnimator.decorBitmap.recycle();
            this.blurAnimator.decorBitmap = null;
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Rect rect = new Rect();
        getPopupContentView().getGlobalVisibleRect(rect);
        if (!XPopupUtils.isInRect(motionEvent.getX(), motionEvent.getY(), rect)) {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.f1441x = motionEvent.getX();
                this.f1442y = motionEvent.getY();
            } else if (action == 1) {
                if (((float) Math.sqrt(Math.pow(motionEvent.getX() - this.f1441x, 2.0d) + Math.pow(motionEvent.getY() - this.f1442y, 2.0d))) < this.touchSlop && this.popupInfo.isDismissOnTouchOutside.booleanValue()) {
                    dismiss();
                }
                this.f1441x = 0.0f;
                this.f1442y = 0.0f;
            }
        }
        return true;
    }

    public void setOnKeyNewListener() {
        setOnKeyListener(new BackPressListener());
    }

    public void setOnKeyNewListener(EditText editText) {
        editText.setOnKeyListener(new BackPressListener());
    }
}
