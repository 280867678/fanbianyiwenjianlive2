package com.slzhibo.library.ui.view.widget.pop.util.log;

import android.text.TextUtils;
import android.util.Log;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android.DanmakuFactory;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Logger;

public class PopupLog {
    private static final boolean LOG_LONG = true;
    private static final int MAX_LOG_MSG_LENGTH = 4000;
    private static final String TAG = "BasePopup";
    private static final AtomicBoolean sLOG = new AtomicBoolean(false);

    /* renamed from: com.slzhibo.library.ui.view.widget.pop.util.log.PopupLog$1 */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$slzhibo$library$ui$view$widget$pop$util$log$PopupLog$LogMethod = new int[LogMethod.values().length];

        static {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r0 = com.slzhibo.library.ui.view.widget.pop.util.log.PopupLog.LogMethod.values();
            r0 = r0.length;
            r0 = new int[r0];
            $SwitchMap$com$slzhibo$library$ui$view$widget$pop$util$log$PopupLog$LogMethod = r0;
            r0 = $SwitchMap$com$slzhibo$library$ui$view$widget$pop$util$log$PopupLog$LogMethod;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = com.slzhibo.library.ui.view.widget.pop.util.log.PopupLog.LogMethod.d;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0014 }
            r2 = 1;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0014 }
        L_0x0014:
            r0 = $SwitchMap$com$slzhibo$library$ui$view$widget$pop$util$log$PopupLog$LogMethod;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = com.slzhibo.library.ui.view.widget.pop.util.log.PopupLog.LogMethod.e;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x001f }
            r2 = 2;	 Catch:{ NoSuchFieldError -> 0x001f }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x001f }
        L_0x001f:
            r0 = $SwitchMap$com$slzhibo$library$ui$view$widget$pop$util$log$PopupLog$LogMethod;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = com.slzhibo.library.ui.view.widget.pop.util.log.PopupLog.LogMethod.i;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x002a }
            r2 = 3;	 Catch:{ NoSuchFieldError -> 0x002a }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x002a }
        L_0x002a:
            r0 = $SwitchMap$com$slzhibo$library$ui$view$widget$pop$util$log$PopupLog$LogMethod;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r1 = com.slzhibo.library.ui.view.widget.pop.util.log.PopupLog.LogMethod.v;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0035 }
            r2 = 4;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0035 }
        L_0x0035:
            r0 = $SwitchMap$com$slzhibo$library$ui$view$widget$pop$util$log$PopupLog$LogMethod;	 Catch:{ NoSuchFieldError -> 0x0040 }
            r1 = com.slzhibo.library.ui.view.widget.pop.util.log.PopupLog.LogMethod.w;	 Catch:{ NoSuchFieldError -> 0x0040 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0040 }
            r2 = 5;	 Catch:{ NoSuchFieldError -> 0x0040 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0040 }
        L_0x0040:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.pop.util.log.PopupLog.1.<clinit>():void");
        }
    }

    private enum LogMethod {
        i,
        d,
        w,
        e,
        v
    }

    private static void logInternal(LogMethod logMethod, String str, Object... objArr) {
        if (isOpenLog()) {
            try {
                objArr = getContent(objArr);
                if (((long) objArr.length()) <= DanmakuFactory.MIN_DANMAKU_DURATION) {
                    logMethod(logMethod, str, objArr);
                } else {
                    while (objArr.length() > 4000) {
                        objArr = objArr.replace(objArr.substring(0, 4000), "");
                        logMethod(logMethod, str, objArr);
                    }
                    logMethod(logMethod, str, objArr);
                }
            } catch (LogMethod logMethod2) {
                logMethod2.printStackTrace();
            }
        }
    }

    private static void logMethod(LogMethod logMethod, String str, String str2) {
        if (isOpenLog()) {
            logMethod = AnonymousClass1.$SwitchMap$com$slzhibo$library$ui$view$widget$pop$util$log$PopupLog$LogMethod[logMethod.ordinal()];
            if (logMethod == 1) {
                Log.d(str, str2);
            } else if (logMethod == 2) {
                Log.e(str, str2);
            } else if (logMethod == 3) {
                Log.i(str, str2);
            } else if (logMethod == 4) {
                Log.v(str, str2);
            } else if (logMethod != 5) {
                Log.i(str, str2);
            } else {
                Log.w(str, str2);
            }
        }
    }

    private static String getContent(Object... objArr) {
        return wrapLogWithMethodLocation(LogPrinterParser.parseContent(objArr));
    }

    private static String wrapLogWithMethodLocation(String str) {
        String methodName;
        int lineNumber;
        StackTraceElement currentStackTrace = getCurrentStackTrace();
        String str2 = "unknown";
        if (currentStackTrace != null) {
            str2 = currentStackTrace.getFileName();
            methodName = currentStackTrace.getMethodName();
            lineNumber = currentStackTrace.getLineNumber();
        } else {
            lineNumber = -1;
            methodName = str2;
        }
        StringBuilder stringBuilder = new StringBuilder();
        str = wrapJson(str);
        stringBuilder.append("  (");
        stringBuilder.append(str2);
        stringBuilder.append(":");
        stringBuilder.append(lineNumber);
        stringBuilder.append(") #");
        stringBuilder.append(methodName);
        stringBuilder.append("：");
        stringBuilder.append('\n');
        stringBuilder.append(str);
        return stringBuilder.toString();
    }

    private static StackTraceElement getCurrentStackTrace() {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        int stackOffset = getStackOffset(stackTrace, PopupLog.class);
        if (stackOffset == -1) {
            stackOffset = getStackOffset(stackTrace, Logger.class);
            if (stackOffset == -1) {
                stackOffset = getStackOffset(stackTrace, Log.class);
                if (stackOffset == -1) {
                    return null;
                }
            }
        }
        return stackTrace[stackOffset];
    }

    public static int getStackOffset(StackTraceElement[] stackTraceElementArr, Class cls) {
        int i = -1;
        for (int i2 = 0; i2 < stackTraceElementArr.length; i2++) {
            if (TextUtils.equals(stackTraceElementArr[i2].getClassName(), cls.getName())) {
                i = i2;
            } else if (i > -1) {
                break;
            }
        }
        if (i == -1) {
            return i;
        }
        i++;
        return i >= stackTraceElementArr.length ? stackTraceElementArr.length - 1 : i;
    }

    public static String wrapLocation(Class cls, int i) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(".(");
        stringBuilder.append(cls.getSimpleName());
        stringBuilder.append(".java:");
        stringBuilder.append(i);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public static java.lang.String wrapJson(java.lang.String r4) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = android.text.TextUtils.isEmpty(r4);
        if (r0 == 0) goto L_0x0009;
    L_0x0006:
        r4 = "json为空";
        return r4;
    L_0x0009:
        r0 = "{";	 Catch:{ JSONException -> 0x0062 }
        r0 = r4.startsWith(r0);	 Catch:{ JSONException -> 0x0062 }
        r1 = 10;	 Catch:{ JSONException -> 0x0062 }
        if (r0 == 0) goto L_0x0037;	 Catch:{ JSONException -> 0x0062 }
    L_0x0013:
        r0 = new org.json.JSONObject;	 Catch:{ JSONException -> 0x0062 }
        r0.<init>(r4);	 Catch:{ JSONException -> 0x0062 }
        r2 = 2;	 Catch:{ JSONException -> 0x0062 }
        r0 = r0.toString(r2);	 Catch:{ JSONException -> 0x0062 }
        r2 = new java.lang.StringBuilder;	 Catch:{ JSONException -> 0x0062 }
        r2.<init>();	 Catch:{ JSONException -> 0x0062 }
        r3 = "\n================JSON================\n";	 Catch:{ JSONException -> 0x0062 }
        r2.append(r3);	 Catch:{ JSONException -> 0x0062 }
        r2.append(r0);	 Catch:{ JSONException -> 0x0062 }
        r2.append(r1);	 Catch:{ JSONException -> 0x0062 }
        r0 = "================JSON================\n";	 Catch:{ JSONException -> 0x0062 }
        r2.append(r0);	 Catch:{ JSONException -> 0x0062 }
        r4 = r2.toString();	 Catch:{ JSONException -> 0x0062 }
        goto L_0x0062;	 Catch:{ JSONException -> 0x0062 }
    L_0x0037:
        r0 = "[";	 Catch:{ JSONException -> 0x0062 }
        r0 = r4.startsWith(r0);	 Catch:{ JSONException -> 0x0062 }
        if (r0 == 0) goto L_0x0062;	 Catch:{ JSONException -> 0x0062 }
    L_0x003f:
        r0 = new org.json.JSONArray;	 Catch:{ JSONException -> 0x0062 }
        r0.<init>(r4);	 Catch:{ JSONException -> 0x0062 }
        r2 = 4;	 Catch:{ JSONException -> 0x0062 }
        r0 = r0.toString(r2);	 Catch:{ JSONException -> 0x0062 }
        r2 = new java.lang.StringBuilder;	 Catch:{ JSONException -> 0x0062 }
        r2.<init>();	 Catch:{ JSONException -> 0x0062 }
        r3 = "\n================JSONARRAY================\n";	 Catch:{ JSONException -> 0x0062 }
        r2.append(r3);	 Catch:{ JSONException -> 0x0062 }
        r2.append(r0);	 Catch:{ JSONException -> 0x0062 }
        r2.append(r1);	 Catch:{ JSONException -> 0x0062 }
        r0 = "================JSONARRAY================\n";	 Catch:{ JSONException -> 0x0062 }
        r2.append(r0);	 Catch:{ JSONException -> 0x0062 }
        r4 = r2.toString();	 Catch:{ JSONException -> 0x0062 }
    L_0x0062:
        return r4;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.pop.util.log.PopupLog.wrapJson(java.lang.String):java.lang.String");
    }

    public static void setOpenLog(boolean z) {
        sLOG.set(z);
    }

    public static boolean isOpenLog() {
        return sLOG.get();
    }

    public static void i(Object obj) {
        i(TAG, obj);
    }

    public static void i(String str, Object... objArr) {
        logInternal(LogMethod.i, str, objArr);
    }

    public static void d(Object... objArr) {
        d(TAG, objArr);
    }

    public static void d(String str, Object... objArr) {
        logInternal(LogMethod.d, str, objArr);
    }

    public static void e(Object... objArr) {
        e(TAG, objArr);
    }

    public static void e(String str, Object... objArr) {
        logInternal(LogMethod.e, str, objArr);
    }

    public static void v(Object... objArr) {
        v(TAG, objArr);
    }

    public static void v(String str, Object... objArr) {
        logInternal(LogMethod.v, str, objArr);
    }

    public static void w(Object... objArr) {
        w(TAG, objArr);
    }

    public static void w(String str, Object... objArr) {
        logInternal(LogMethod.w, str, objArr);
    }
}
