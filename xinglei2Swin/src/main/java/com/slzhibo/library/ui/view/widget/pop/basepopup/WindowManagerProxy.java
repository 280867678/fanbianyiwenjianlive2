package com.slzhibo.library.ui.view.widget.pop.basepopup;

import android.app.Activity;
import android.os.Build.VERSION;
import android.text.TextUtils;
import android.view.Display;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.WindowInsets.Type;
import android.view.WindowManager;
import androidx.annotation.Nullable;
import com.slzhibo.library.ui.view.widget.pop.util.PopupUiUtils;
import com.slzhibo.library.ui.view.widget.pop.util.log.PopupLog;
import java.util.HashMap;
import java.util.LinkedList;

final class WindowManagerProxy implements WindowManager, ClearMemoryObject {
    static final WindowFlagCompat FLAG_COMPAT;
    private static final String TAG = "WindowManagerProxy";
    boolean isAddedToQueue;
    PopupDecorViewProxy mPopupDecorViewProxy;
    BasePopupHelper mPopupHelper;
    private WindowManager mWindowManager;

    static class PopupWindowQueueManager {
        static final HashMap<String, LinkedList<WindowManagerProxy>> sQueueMap = new HashMap();

        private static class SingleTonHolder {
            private static PopupWindowQueueManager INSTANCE = new PopupWindowQueueManager();

            private SingleTonHolder() {
            }
        }

        private PopupWindowQueueManager() {
        }

        static PopupWindowQueueManager getInstance() {
            return SingleTonHolder.INSTANCE;
        }

        String getKey(WindowManagerProxy windowManagerProxy) {
            if (windowManagerProxy != null) {
                windowManagerProxy = windowManagerProxy.mPopupHelper;
                if (windowManagerProxy != null) {
                    windowManagerProxy = windowManagerProxy.mPopupWindow;
                    if (windowManagerProxy != null) {
                        return String.valueOf(windowManagerProxy.getContext());
                    }
                }
            }
            return null;
        }

        void put(WindowManagerProxy windowManagerProxy) {
            if (windowManagerProxy != null) {
                if (!windowManagerProxy.isAddedToQueue) {
                    CharSequence key = getKey(windowManagerProxy);
                    if (!TextUtils.isEmpty(key)) {
                        LinkedList linkedList = (LinkedList) sQueueMap.get(key);
                        if (linkedList == null) {
                            linkedList = new LinkedList();
                            sQueueMap.put(key, linkedList);
                        }
                        linkedList.addLast(windowManagerProxy);
                        windowManagerProxy.isAddedToQueue = true;
                        PopupLog.d(WindowManagerProxy.TAG, new Object[]{linkedList});
                    }
                }
            }
        }

        void remove(WindowManagerProxy windowManagerProxy) {
            if (windowManagerProxy != null) {
                if (windowManagerProxy.isAddedToQueue) {
                    CharSequence key = getKey(windowManagerProxy);
                    if (!TextUtils.isEmpty(key)) {
                        LinkedList linkedList = (LinkedList) sQueueMap.get(key);
                        if (linkedList != null) {
                            linkedList.remove(windowManagerProxy);
                        }
                        windowManagerProxy.isAddedToQueue = false;
                        PopupLog.d(WindowManagerProxy.TAG, new Object[]{linkedList});
                    }
                }
            }
        }

        void clear(String str) {
            LinkedList linkedList = (LinkedList) sQueueMap.get(str);
            if (linkedList != null) {
                linkedList.clear();
            }
            sQueueMap.remove(str);
            PopupLog.d(WindowManagerProxy.TAG, new Object[]{linkedList, sQueueMap});
        }

        @Nullable
        WindowManagerProxy preWindow(WindowManagerProxy windowManagerProxy) {
            if (windowManagerProxy == null) {
                return null;
            }
            CharSequence key = getKey(windowManagerProxy);
            if (TextUtils.isEmpty(key)) {
                return null;
            }
            LinkedList linkedList = (LinkedList) sQueueMap.get(key);
            if (linkedList == null) {
                return null;
            }
            windowManagerProxy = linkedList.indexOf(windowManagerProxy) - 1;
            if (windowManagerProxy < null || windowManagerProxy >= linkedList.size()) {
                return null;
            }
            return (WindowManagerProxy) linkedList.get(windowManagerProxy);
        }
    }

    interface WindowFlagCompat {

        public static class Api30Impl implements WindowFlagCompat {
            public void setupFlag(LayoutParams layoutParams, BasePopupHelper basePopupHelper) {
                if ((layoutParams instanceof WindowManager.LayoutParams) && basePopupHelper != null) {
                    WindowManager.LayoutParams layoutParams2 = (WindowManager.LayoutParams) layoutParams;
                    if (VERSION.SDK_INT >= 28) {
                        Activity context = basePopupHelper.mPopupWindow.getContext();
                        if (context != null) {
                            layoutParams2.layoutInDisplayCutoutMode = context.getWindow().getAttributes().layoutInDisplayCutoutMode;
                        }
                    }
                    int fitInsetsTypes = layoutParams2.getFitInsetsTypes();
                    if (basePopupHelper.isOverlayStatusbar()) {
                        PopupLog.i(WindowManagerProxy.TAG, "applyHelper  >>>  覆盖状态栏");
                        if (VERSION.SDK_INT >= 28) {
                            basePopupHelper = basePopupHelper.getCutoutGravity();
                            if (basePopupHelper == 48 || basePopupHelper == 80) {
                                layoutParams2.layoutInDisplayCutoutMode = 1;
                            }
                        }
                    }
                    layoutParams2.setFitInsetsTypes(((Type.statusBars() ^ -1) & fitInsetsTypes) & (Type.navigationBars() ^ -1));
                }
            }
        }

        public static class BeforeApi30Impl implements WindowFlagCompat {
            public void setupFlag(LayoutParams layoutParams, BasePopupHelper basePopupHelper) {
                if ((layoutParams instanceof WindowManager.LayoutParams) && basePopupHelper != null) {
                    WindowManager.LayoutParams layoutParams2 = (WindowManager.LayoutParams) layoutParams;
                    if (VERSION.SDK_INT >= 28) {
                        Activity context = basePopupHelper.mPopupWindow.getContext();
                        if (context != null) {
                            layoutParams2.layoutInDisplayCutoutMode = context.getWindow().getAttributes().layoutInDisplayCutoutMode;
                        }
                    }
                    if (basePopupHelper.isOverlayStatusbar()) {
                        PopupLog.i(WindowManagerProxy.TAG, "applyHelper  >>>  覆盖状态栏");
                        if (VERSION.SDK_INT >= 28) {
                            basePopupHelper = basePopupHelper.getCutoutGravity();
                            if (basePopupHelper == 48 || basePopupHelper == 80) {
                                layoutParams2.layoutInDisplayCutoutMode = 1;
                            }
                        }
                    }
                    layoutParams2.flags |= 256;
                    layoutParams2.flags |= 512;
                    if (VERSION.SDK_INT >= 18) {
                        layoutParams2.flags |= BasePopupFlag.AS_WIDTH_AS_ANCHOR;
                    }
                }
            }
        }

        void setupFlag(LayoutParams layoutParams, BasePopupHelper basePopupHelper);
    }

    public void clear(boolean r1) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: com.slzhibo.library.ui.view.widget.pop.basepopup.WindowManagerProxy.clear(boolean):void
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r0 = this;
        r0 = r1.mPopupDecorViewProxy;
        if (r0 == 0) goto L_0x000b;
        r0 = r1.mPopupDecorViewProxy;
        r1.removeViewImmediate(r0);
        goto L_0x000b;
        if (r2 == 0) goto L_0x0023;
        r2 = com.slzhibo.library.ui.view.widget.pop.basepopup.WindowManagerProxy.PopupWindowQueueManager.getInstance();
        r2 = r2.getKey(r1);
        r0 = com.slzhibo.library.ui.view.widget.pop.basepopup.WindowManagerProxy.PopupWindowQueueManager.getInstance();
        r0.clear(r2);
        r2 = 0;
        r1.mWindowManager = r2;
        r1.mPopupDecorViewProxy = r2;
        r1.mPopupHelper = r2;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.pop.basepopup.WindowManagerProxy.clear(boolean):void");
    }

    static {
        if (VERSION.SDK_INT >= 30) {
            FLAG_COMPAT = new Api30Impl();
        } else {
            FLAG_COMPAT = new BeforeApi30Impl();
        }
    }

    WindowManagerProxy(WindowManager windowManager, BasePopupHelper basePopupHelper) {
        this.mWindowManager = windowManager;
        this.mPopupHelper = basePopupHelper;
    }

    public Display getDefaultDisplay() {
        WindowManager windowManager = this.mWindowManager;
        return windowManager == null ? null : windowManager.getDefaultDisplay();
    }

    public void removeViewImmediate(View view) {
        String str;
        Object[] objArr = new Object[1];
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("WindowManager.removeViewImmediate  >>>  ");
        if (view == null) {
            str = null;
        } else {
            str = view.getClass().getSimpleName();
        }
        stringBuilder.append(str);
        objArr[0] = stringBuilder.toString();
        PopupLog.i(TAG, objArr);
        PopupWindowQueueManager.getInstance().remove(this);
        if (this.mWindowManager != null) {
            if (view != null) {
                if (isPopupInnerDecorView(view)) {
                    View view2 = this.mPopupDecorViewProxy;
                    if (view2 != null) {
                        if (VERSION.SDK_INT < 19 || view2.isAttachedToWindow() != null) {
                            this.mWindowManager.removeViewImmediate(view2);
                            this.mPopupDecorViewProxy.clear(true);
                            this.mPopupDecorViewProxy = null;
                        } else {
                            return;
                        }
                    }
                }
                this.mWindowManager.removeViewImmediate(view);
            }
        }
    }

    public void addView(View view, LayoutParams layoutParams) {
        String str;
        Object[] objArr = new Object[1];
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("WindowManager.addView  >>>  ");
        if (view == null) {
            str = null;
        } else {
            str = view.getClass().getName();
        }
        stringBuilder.append(str);
        objArr[0] = stringBuilder.toString();
        PopupLog.i(TAG, objArr);
        PopupWindowQueueManager.getInstance().put(this);
        if (this.mWindowManager == null) {
            return;
        }
        if (view != null) {
            if (isPopupInnerDecorView(view)) {
                FLAG_COMPAT.setupFlag(layoutParams, this.mPopupHelper);
                this.mPopupDecorViewProxy = new PopupDecorViewProxy(view.getContext(), this.mPopupHelper);
                this.mPopupDecorViewProxy.wrapPopupDecorView(view, (WindowManager.LayoutParams) layoutParams);
                this.mWindowManager.addView(this.mPopupDecorViewProxy, fitLayoutParamsPosition(layoutParams));
                return;
            }
            this.mWindowManager.addView(view, layoutParams);
        }
    }

    private LayoutParams fitLayoutParamsPosition(LayoutParams layoutParams) {
        if (layoutParams instanceof WindowManager.LayoutParams) {
            WindowManager.LayoutParams layoutParams2 = (WindowManager.LayoutParams) layoutParams;
            BasePopupHelper basePopupHelper = this.mPopupHelper;
            if (basePopupHelper != null) {
                if (basePopupHelper.getShowCount() > 1) {
                    layoutParams2.type = 1002;
                }
                layoutParams2.y = 0;
                layoutParams2.x = 0;
                layoutParams2.width = -1;
                layoutParams2.height = -1;
            }
            FLAG_COMPAT.setupFlag(layoutParams2, this.mPopupHelper);
        }
        return layoutParams;
    }

    public void updateViewLayout(View view, LayoutParams layoutParams) {
        String str;
        Object[] objArr = new Object[1];
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("WindowManager.updateViewLayout  >>>  ");
        if (view == null) {
            str = null;
        } else {
            str = view.getClass().getName();
        }
        stringBuilder.append(str);
        objArr[0] = stringBuilder.toString();
        PopupLog.i(TAG, objArr);
        if (this.mWindowManager == null) {
            return;
        }
        if (view != null) {
            if ((!isPopupInnerDecorView(view) || this.mPopupDecorViewProxy == null) && view != this.mPopupDecorViewProxy) {
                this.mWindowManager.updateViewLayout(view, layoutParams);
            } else {
                this.mWindowManager.updateViewLayout(this.mPopupDecorViewProxy, fitLayoutParamsPosition(layoutParams));
            }
        }
    }

    void updateFocus(boolean z) {
        if (this.mWindowManager != null) {
            View view = this.mPopupDecorViewProxy;
            if (view != null) {
                LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams instanceof WindowManager.LayoutParams) {
                    WindowManager.LayoutParams layoutParams2;
                    if (z) {
                        layoutParams2 = (WindowManager.LayoutParams) layoutParams;
                        layoutParams2.flags &= -131081;
                    } else {
                        layoutParams2 = (WindowManager.LayoutParams) layoutParams;
                        layoutParams2.flags |= 8;
                    }
                }
                this.mWindowManager.updateViewLayout(view, layoutParams);
            }
        }
    }

    void updateFlag(int i, boolean z, int... iArr) {
        if (iArr == null) {
            return;
        }
        if (iArr.length != 0) {
            if (this.mWindowManager != null) {
                View view = this.mPopupDecorViewProxy;
                if (view != null) {
                    LayoutParams layoutParams = view.getLayoutParams();
                    if (layoutParams instanceof WindowManager.LayoutParams) {
                        for (int i2 : iArr) {
                            WindowManager.LayoutParams layoutParams2;
                            if (i == -1) {
                                layoutParams2 = (WindowManager.LayoutParams) layoutParams;
                                layoutParams2.flags = i2 | layoutParams2.flags;
                            } else if (i == -2) {
                                layoutParams2 = (WindowManager.LayoutParams) layoutParams;
                                layoutParams2.flags = (i2 ^ -1) & layoutParams2.flags;
                            }
                        }
                    }
                    if (z) {
                        this.mWindowManager.updateViewLayout(view, layoutParams);
                    }
                }
            }
        }
    }

    public void update() {
        if (this.mWindowManager != null) {
            PopupDecorViewProxy popupDecorViewProxy = this.mPopupDecorViewProxy;
            if (popupDecorViewProxy != null) {
                popupDecorViewProxy.updateLayout();
            }
        }
    }

    public void removeView(View view) {
        String str;
        Object[] objArr = new Object[1];
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("WindowManager.removeView  >>>  ");
        if (view == null) {
            str = null;
        } else {
            str = view.getClass().getSimpleName();
        }
        stringBuilder.append(str);
        objArr[0] = stringBuilder.toString();
        PopupLog.i(TAG, objArr);
        PopupWindowQueueManager.getInstance().remove(this);
        if (this.mWindowManager == null) {
            return;
        }
        if (view != null) {
            if (isPopupInnerDecorView(view)) {
                View view2 = this.mPopupDecorViewProxy;
                if (view2 != null) {
                    this.mWindowManager.removeView(view2);
                    this.mPopupDecorViewProxy = null;
                    return;
                }
            }
            this.mWindowManager.removeView(view);
        }
    }

    private boolean isPopupInnerDecorView(View view) {
        if (!PopupUiUtils.isPopupDecorView(view)) {
            if (PopupUiUtils.isPopupViewContainer(view) == null) {
                return null;
            }
        }
        return true;
    }

    @Nullable
    WindowManagerProxy preWindow() {
        return PopupWindowQueueManager.getInstance().preWindow(this);
    }

    void dispatchToDecorProxy(MotionEvent motionEvent) {
        PopupDecorViewProxy popupDecorViewProxy = this.mPopupDecorViewProxy;
        if (popupDecorViewProxy != null) {
            popupDecorViewProxy.dispatchTouchEvent(motionEvent);
        }
    }
}
