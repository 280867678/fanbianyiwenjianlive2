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

class PopupWindowProxy extends PopupWindow implements ClearMemoryObject {
    private static final int FULL_SCREEN_FLAG = 5894;
    private static final String TAG = "PopupWindowProxy";
    private boolean isHandledFullScreen;
    BasePopupContextWrapper mBasePopupContextWrapper;
    private boolean oldFocusable = true;

    static class BasePopupContextWrapper extends ContextWrapper implements ClearMemoryObject {
        BasePopupHelper helper;
        WindowManagerProxy mWindowManagerProxy;

        public BasePopupContextWrapper(Context context, BasePopupHelper basePopupHelper) {
            super(context);
            this.helper = basePopupHelper;
        }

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

    void updateFocusable(boolean z) {
        BasePopupContextWrapper basePopupContextWrapper = this.mBasePopupContextWrapper;
        if (basePopupContextWrapper != null) {
            WindowManagerProxy windowManagerProxy = basePopupContextWrapper.mWindowManagerProxy;
            if (windowManagerProxy != null) {
                windowManagerProxy.updateFocus(z);
            }
        }
    }

    void updateFlag(int i, boolean z, int... iArr) {
        BasePopupContextWrapper basePopupContextWrapper = this.mBasePopupContextWrapper;
        if (basePopupContextWrapper != null) {
            WindowManagerProxy windowManagerProxy = basePopupContextWrapper.mWindowManagerProxy;
            if (windowManagerProxy != null) {
                windowManagerProxy.updateFlag(i, z, iArr);
            }
        }
    }

    public void showAtLocation(View view, int i, int i2, int i3) {
        if (!isShowing()) {
            Activity activity = PopupUtils.getActivity(view.getContext(), false);
            if (activity != null) {
                onBeforeShowExec(activity);
                super.showAtLocation(view, i, i2, i3);
                onAfterShowExec(activity);
            }
        }
    }

    void onBeforeShowExec(Activity activity) {
        if (isFullScreen(activity) != null) {
            handleFullScreenFocusable();
        }
    }

    void onAfterShowExec(Activity activity) {
        if (this.isHandledFullScreen) {
            int i = FULL_SCREEN_FLAG;
            if (activity != null) {
                i = activity.getWindow().getDecorView().getSystemUiVisibility();
            }
            getContentView().setSystemUiVisibility(i);
            restoreFocusable();
        }
    }

    boolean isFullScreen(android.app.Activity r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r2 = this;
        r0 = 0;
        if (r3 != 0) goto L_0x0004;
    L_0x0003:
        return r0;
    L_0x0004:
        r1 = r3.getWindow();	 Catch:{ Exception -> 0x0027 }
        r1 = r1.getDecorView();	 Catch:{ Exception -> 0x0027 }
        r3 = r3.getWindow();	 Catch:{ Exception -> 0x0027 }
        r3 = r3.getAttributes();	 Catch:{ Exception -> 0x0027 }
        r3 = r3.flags;	 Catch:{ Exception -> 0x0027 }
        r1 = r1.getWindowSystemUiVisibility();	 Catch:{ Exception -> 0x0027 }
        r3 = r3 & 1024;
        if (r3 != 0) goto L_0x0026;
    L_0x001e:
        r3 = r1 & 2;
        if (r3 != 0) goto L_0x0026;
    L_0x0022:
        r3 = r1 & 512;
        if (r3 == 0) goto L_0x0027;
    L_0x0026:
        r0 = 1;
    L_0x0027:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.pop.basepopup.PopupWindowProxy.isFullScreen(android.app.Activity):boolean");
    }

    public void dismiss() {
        BasePopupContextWrapper basePopupContextWrapper = this.mBasePopupContextWrapper;
        if (basePopupContextWrapper != null) {
            BasePopupHelper basePopupHelper = basePopupContextWrapper.helper;
            if (basePopupHelper != null) {
                basePopupHelper.dismiss(true);
            }
        }
    }

    void superDismiss() {
        try {
            super.dismiss();
        } catch (Exception e) {
            e.printStackTrace();
        } catch (Throwable th) {
            clear(false);
        }
        clear(false);
    }

    WindowManagerProxy prevWindow() {
        BasePopupContextWrapper basePopupContextWrapper = this.mBasePopupContextWrapper;
        if (basePopupContextWrapper != null) {
            WindowManagerProxy windowManagerProxy = basePopupContextWrapper.mWindowManagerProxy;
            if (windowManagerProxy != null) {
                return windowManagerProxy.preWindow();
            }
        }
        return null;
    }

    public void clear(boolean z) {
        BasePopupContextWrapper basePopupContextWrapper = this.mBasePopupContextWrapper;
        if (basePopupContextWrapper != null) {
            basePopupContextWrapper.clear(z);
        }
        PopupUtils.clearViewFromParent(getContentView());
        if (z) {
            this.mBasePopupContextWrapper = false;
        }
    }
}
