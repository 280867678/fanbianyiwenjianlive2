package com.slzhibo.library.ui.view.widget.pop.basepopup;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.slzhibo.library.ui.view.widget.pop.util.log.PopupLog;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;

@SuppressLint({"All"})
@Deprecated
public enum BasePopupUnsafe {
    INSTANCE;

    public static class StackDumpInfo {
        static volatile StackDumpInfo CACHE;
        public String className;
        public String lineNum;
        public String methodName;
        public String popupAddress;
        public String popupClassName;

        public StackDumpInfo(StackTraceElement stackTraceElement) {
            record(stackTraceElement);
        }

        void record(StackTraceElement stackTraceElement) {
            if (stackTraceElement != null) {
                this.className = stackTraceElement.getFileName();
                this.methodName = stackTraceElement.getMethodName();
                this.lineNum = String.valueOf(stackTraceElement.getLineNumber());
            }
            this.popupClassName = null;
            this.popupAddress = null;
        }

        static StackDumpInfo obtain(StackTraceElement stackTraceElement) {
            if (CACHE == null) {
                return new StackDumpInfo(stackTraceElement);
            }
            CACHE.record(stackTraceElement);
            return CACHE;
        }

        public String toString() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("StackDumpInfo{className='");
            stringBuilder.append(this.className);
            stringBuilder.append('\'');
            stringBuilder.append(", methodName='");
            stringBuilder.append(this.methodName);
            stringBuilder.append('\'');
            stringBuilder.append(", lineNum='");
            stringBuilder.append(this.lineNum);
            stringBuilder.append('\'');
            stringBuilder.append(", popupClassName='");
            stringBuilder.append(this.popupClassName);
            stringBuilder.append('\'');
            stringBuilder.append(", popupAddress='");
            stringBuilder.append(this.popupAddress);
            stringBuilder.append('\'');
            stringBuilder.append('}');
            return stringBuilder.toString();
        }
    }

    static class StackFetcher {
        private static final Map<String, StackDumpInfo> STACK_MAP = null;

        StackFetcher() {
        }

        static {
            STACK_MAP = new HashMap();
        }

        private static StackTraceElement getCurrentStackTrace() {
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            int stackOffset = PopupLog.getStackOffset(stackTrace, BasePopupUnsafe.class);
            if (stackOffset == -1) {
                stackOffset = PopupLog.getStackOffset(stackTrace, StackFetcher.class);
                if (stackOffset == -1) {
                    return null;
                }
            }
            return stackTrace[stackOffset];
        }

        private static StackDumpInfo record(BasePopupWindow basePopupWindow) {
            return (StackDumpInfo) STACK_MAP.put(key(basePopupWindow), StackDumpInfo.obtain(getCurrentStackTrace()));
        }

        static void remove(BasePopupWindow basePopupWindow) {
            StackDumpInfo.CACHE = (StackDumpInfo) STACK_MAP.remove(key(basePopupWindow));
        }

        private static StackDumpInfo get(BasePopupWindow basePopupWindow) {
            Object key = key(basePopupWindow);
            StackDumpInfo stackDumpInfo = (StackDumpInfo) STACK_MAP.get(key(basePopupWindow));
            if (!(TextUtils.isEmpty(key) || stackDumpInfo == null)) {
                String[] split = key.split("@");
                if (split.length == 2) {
                    stackDumpInfo.popupClassName = split[0];
                    stackDumpInfo.popupAddress = split[1];
                }
            }
            return stackDumpInfo;
        }

        private static String key(BasePopupWindow basePopupWindow) {
            return String.valueOf(basePopupWindow);
        }
    }

    @Deprecated
    public void dismissAllPopup(boolean z) {
        HashMap hashMap = PopupWindowQueueManager.sQueueMap;
        if (!hashMap.isEmpty()) {
            for (LinkedList it : hashMap.values()) {
                Iterator it2 = it.iterator();
                while (it2.hasNext()) {
                    BasePopupHelper basePopupHelper = ((WindowManagerProxy) it2.next()).mPopupHelper;
                    if (basePopupHelper != null) {
                        BasePopupWindow basePopupWindow = basePopupHelper.mPopupWindow;
                        if (basePopupWindow != null) {
                            basePopupWindow.dismiss(z);
                        }
                    }
                }
            }
        }
    }

    @Deprecated
    @Nullable
    public StackDumpInfo dump(BasePopupWindow basePopupWindow) {
        return basePopupWindow == null ? null : StackFetcher.record(basePopupWindow);
    }

    @Deprecated
    @Nullable
    public StackDumpInfo getDump(BasePopupWindow basePopupWindow) {
        return StackFetcher.get(basePopupWindow);
    }

    @java.lang.Deprecated
    @androidx.annotation.Nullable
    public android.view.WindowManager getWindowManager(com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupWindow r1) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = this;
        r1 = r1.mPopupWindowProxy;	 Catch:{ Exception -> 0x000d }
        r1 = r1.mBasePopupContextWrapper;	 Catch:{ Exception -> 0x000d }
        r1 = r1.mWindowManagerProxy;	 Catch:{ Exception -> 0x000d }
        r1 = java.util.Objects.requireNonNull(r1);	 Catch:{ Exception -> 0x000d }
        r1 = (android.view.WindowManager) r1;	 Catch:{ Exception -> 0x000d }
        return r1;
    L_0x000d:
        r1 = 0;
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupUnsafe.getWindowManager(com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupWindow):android.view.WindowManager");
    }

    @java.lang.Deprecated
    @androidx.annotation.Nullable
    public android.view.View getBasePopupDecorViewProxy(com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupWindow r1) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = this;
        r1 = r0.getWindowManager(r1);	 Catch:{ Exception -> 0x000f }
        r1 = (com.slzhibo.library.ui.view.widget.pop.basepopup.WindowManagerProxy) r1;	 Catch:{ Exception -> 0x000f }
        r1 = r1.mPopupDecorViewProxy;	 Catch:{ Exception -> 0x000f }
        r1 = java.util.Objects.requireNonNull(r1);	 Catch:{ Exception -> 0x000f }
        r1 = (android.view.View) r1;	 Catch:{ Exception -> 0x000f }
        return r1;
    L_0x000f:
        r1 = 0;
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupUnsafe.getBasePopupDecorViewProxy(com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupWindow):android.view.View");
    }

    @java.lang.Deprecated
    @androidx.annotation.Nullable
    public android.view.ViewGroup.LayoutParams getDecorViewLayoutParams(com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupWindow r1) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = this;
        r1 = r0.getBasePopupDecorViewProxy(r1);	 Catch:{ Exception -> 0x0009 }
        r1 = r1.getLayoutParams();	 Catch:{ Exception -> 0x0009 }
        return r1;
    L_0x0009:
        r1 = 0;
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupUnsafe.getDecorViewLayoutParams(com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupWindow):android.view.ViewGroup$LayoutParams");
    }
}
