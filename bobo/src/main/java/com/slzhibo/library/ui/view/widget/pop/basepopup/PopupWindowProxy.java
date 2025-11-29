package com.slzhibo.library.ui.view.widget.pop.basepopup;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import com.slzhibo.library.ui.view.widget.pop.util.PopupUtils;

/* access modifiers changed from: package-private */
public class PopupWindowProxy extends PopupWindow implements ClearMemoryObject {
    private static final int FULL_SCREEN_FLAG = 5894;
    private static final String TAG = "PopupWindowProxy";
    private boolean isHandledFullScreen;
    BasePopupContextWrapper mBasePopupContextWrapper;
    private boolean oldFocusable = true;

    public PopupWindowProxy(BasePopupContextWrapper basePopupContextWrapper) {
        super(basePopupContextWrapper);
        this.mBasePopupContextWrapper = basePopupContextWrapper;
        setFocusable(true);
        setOutsideTouchable(true);
        setBackgroundDrawable(new ColorDrawable());
        setInputMethodMode(1);
    }

    public void update() {
        try {
            this.mBasePopupContextWrapper.mWindowManagerProxy.update();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void handleFullScreenFocusable() {
        this.oldFocusable = isFocusable();
        setFocusable(false);
        this.isHandledFullScreen = true;
    }

    private void restoreFocusable() {
        updateFocusable(this.oldFocusable);
        setFocusable(this.oldFocusable);
        this.isHandledFullScreen = false;
    }

    /* access modifiers changed from: package-private */
    public void updateFocusable(boolean z) {
        BasePopupContextWrapper basePopupContextWrapper = this.mBasePopupContextWrapper;
        if (basePopupContextWrapper != null && basePopupContextWrapper.mWindowManagerProxy != null) {
            this.mBasePopupContextWrapper.mWindowManagerProxy.updateFocus(z);
        }
    }

    /* access modifiers changed from: package-private */
    public void updateFlag(int i, boolean z, int... iArr) {
        BasePopupContextWrapper basePopupContextWrapper = this.mBasePopupContextWrapper;
        if (basePopupContextWrapper != null && basePopupContextWrapper.mWindowManagerProxy != null) {
            this.mBasePopupContextWrapper.mWindowManagerProxy.updateFlag(i, z, iArr);
        }
    }

    public void showAtLocation(View view, int i, int i2, int i3) {
        Activity activity;
        if (!isShowing() && (activity = PopupUtils.getActivity(view.getContext(), false)) != null) {
            onBeforeShowExec(activity);
            super.showAtLocation(view, i, i2, i3);
            onAfterShowExec(activity);
        }
    }

    /* access modifiers changed from: package-private */
    public void onBeforeShowExec(Activity activity) {
        if (isFullScreen(activity)) {
            handleFullScreenFocusable();
        }
    }

    /* access modifiers changed from: package-private */
    public void onAfterShowExec(Activity activity) {
        if (this.isHandledFullScreen) {
            int i = FULL_SCREEN_FLAG;
            if (activity != null) {
                i = activity.getWindow().getDecorView().getSystemUiVisibility();
            }
            getContentView().setSystemUiVisibility(i);
            restoreFocusable();
        }
    }

    /* access modifiers changed from: package-private */
    public boolean isFullScreen(Activity activity) {
        if (activity == null) {
            return false;
        }
        try {
            View decorView = activity.getWindow().getDecorView();
            int i = activity.getWindow().getAttributes().flags;
            int windowSystemUiVisibility = decorView.getWindowSystemUiVisibility();
            if ((i & 1024) == 0 && (windowSystemUiVisibility & 2) == 0 && (windowSystemUiVisibility & 512) == 0) {
                return false;
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public void dismiss() {
        BasePopupContextWrapper basePopupContextWrapper = this.mBasePopupContextWrapper;
        if (basePopupContextWrapper != null && basePopupContextWrapper.helper != null) {
            this.mBasePopupContextWrapper.helper.dismiss(true);
        }
    }

    /* access modifiers changed from: package-private */
    public void superDismiss() {
        try {
            super.dismiss();
        } catch (Exception e) {
            e.printStackTrace();
        } catch (Throwable th) {
            clear(false);
            throw th;
        }
        clear(false);
    }

    /* access modifiers changed from: package-private */
    public WindowManagerProxy prevWindow() {
        BasePopupContextWrapper basePopupContextWrapper = this.mBasePopupContextWrapper;
        if (basePopupContextWrapper == null || basePopupContextWrapper.mWindowManagerProxy == null) {
            return null;
        }
        return this.mBasePopupContextWrapper.mWindowManagerProxy.preWindow();
    }

    @Override // com.slzhibo.library.ui.view.widget.pop.basepopup.ClearMemoryObject
    public void clear(boolean z) {
        BasePopupContextWrapper basePopupContextWrapper = this.mBasePopupContextWrapper;
        if (basePopupContextWrapper != null) {
            basePopupContextWrapper.clear(z);
        }
        PopupUtils.clearViewFromParent(getContentView());
        if (z) {
            this.mBasePopupContextWrapper = null;
        }
    }

    /* access modifiers changed from: package-private */
    public static class BasePopupContextWrapper extends ContextWrapper implements ClearMemoryObject {
        BasePopupHelper helper;
        WindowManagerProxy mWindowManagerProxy;

        public BasePopupContextWrapper(Context context, BasePopupHelper basePopupHelper) {
            super(context);
            this.helper = basePopupHelper;
        }

        @Override // android.content.Context, android.content.ContextWrapper
        public Object getSystemService(String str) {
            if (!TextUtils.equals(str, "window")) {
                return super.getSystemService(str);
            }
            WindowManagerProxy windowManagerProxy = this.mWindowManagerProxy;
            if (windowManagerProxy != null) {
                return windowManagerProxy;
            }
            this.mWindowManagerProxy = new WindowManagerProxy((WindowManager) super.getSystemService(str), this.helper);
            return this.mWindowManagerProxy;
        }

        @Override // com.slzhibo.library.ui.view.widget.pop.basepopup.ClearMemoryObject
        public void clear(boolean z) {
            WindowManagerProxy windowManagerProxy = this.mWindowManagerProxy;
            if (windowManagerProxy != null) {
                windowManagerProxy.clear(z);
            }
            if (z) {
                this.helper = null;
                this.mWindowManagerProxy = null;
            }
        }
    }
}
