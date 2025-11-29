package com.slzhibo.library.p115ui.view.widget.pop.util.log;

import android.text.TextUtils;
import android.util.Log;
import com.slzhibo.library.p115ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android.DanmakuFactory;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Logger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.slzhibo.library.ui.view.widget.pop.util.log.PopupLog */
/* loaded from: classes11.dex */
public class PopupLog {
    private static final boolean LOG_LONG = true;
    private static final int MAX_LOG_MSG_LENGTH = 4000;
    private static final String TAG = "BasePopup";
    private static final AtomicBoolean sLOG = new AtomicBoolean(false);

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.slzhibo.library.ui.view.widget.pop.util.log.PopupLog$LogMethod */
    /* loaded from: classes11.dex */
    public enum LogMethod {
        i,
        d,
        w,
        e,
        v
    }

    private static void logInternal(LogMethod logMethod, String str, Object... objArr) {
        if (isOpenLog()) {
            try {
                String content = getContent(objArr);
                if (content.length() <= DanmakuFactory.MIN_DANMAKU_DURATION) {
                    logMethod(logMethod, str, content);
                    return;
                }
                while (content.length() > 4000) {
                    content = content.replace(content.substring(0, 4000), "");
                    logMethod(logMethod, str, content);
                }
                logMethod(logMethod, str, content);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.slzhibo.library.ui.view.widget.pop.util.log.PopupLog$1 */
    /* loaded from: classes11.dex */
    public static /* synthetic */ class C79301 {

        /* renamed from: $SwitchMap$com$slzhibo$library$ui$view$widget$pop$util$log$PopupLog$LogMethod */
        static final /* synthetic */ int[] f3151x17633d58 = new int[LogMethod.values().length];

        static {
            try {
                f3151x17633d58[LogMethod.d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3151x17633d58[LogMethod.e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3151x17633d58[LogMethod.i.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f3151x17633d58[LogMethod.v.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f3151x17633d58[LogMethod.w.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    private static void logMethod(LogMethod logMethod, String str, String str2) {
        if (isOpenLog()) {
            int i = C79301.f3151x17633d58[logMethod.ordinal()];
            if (i == 1) {
                Log.d(str, str2);
            } else if (i == 2) {
                Log.e(str, str2);
            } else if (i == 3) {
                Log.i(str, str2);
            } else if (i == 4) {
                Log.v(str, str2);
            } else if (i != 5) {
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
        String str2;
        int i;
        StackTraceElement currentStackTrace = getCurrentStackTrace();
        String str3 = "unknown";
        if (currentStackTrace != null) {
            str3 = currentStackTrace.getFileName();
            str2 = currentStackTrace.getMethodName();
            i = currentStackTrace.getLineNumber();
        } else {
            i = -1;
            str2 = str3;
        }
        StringBuilder sb = new StringBuilder();
        String wrapJson = wrapJson(str);
        sb.append("  (");
        sb.append(str3);
        sb.append(":");
        sb.append(i);
        sb.append(") #");
        sb.append(str2);
        sb.append("：");
        sb.append('\n');
        sb.append(wrapJson);
        return sb.toString();
    }

    private static StackTraceElement getCurrentStackTrace() {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        int stackOffset = getStackOffset(stackTrace, PopupLog.class);
        if (stackOffset == -1 && (stackOffset = getStackOffset(stackTrace, Logger.class)) == -1 && (stackOffset = getStackOffset(stackTrace, Log.class)) == -1) {
            return null;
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
        int i3 = i + 1;
        return i3 >= stackTraceElementArr.length ? stackTraceElementArr.length - 1 : i3;
    }

    public static String wrapLocation(Class cls, int i) {
        return ".(" + cls.getSimpleName() + ".java:" + i + ")";
    }

    public static String wrapJson(String str) {
        if (TextUtils.isEmpty(str)) {
            return "json为空";
        }
        try {
            if (str.startsWith("{")) {
                str = "\n================JSON================\n" + new JSONObject(str).toString(2) + "\n================JSON================\n";
            } else if (str.startsWith("[")) {
                str = "\n================JSONARRAY================\n" + new JSONArray(str).toString(4) + "\n================JSONARRAY================\n";
            }
        } catch (JSONException unused) {
        }
        return str;
    }

    public static void setOpenLog(boolean z) {
        sLOG.set(z);
    }

    public static boolean isOpenLog() {
        return sLOG.get();
    }

    /* renamed from: i */
    public static void m1339i(Object obj) {
        m1338i(TAG, obj);
    }

    /* renamed from: i */
    public static void m1338i(String str, Object... objArr) {
        logInternal(LogMethod.i, str, objArr);
    }

    /* renamed from: d */
    public static void m1342d(Object... objArr) {
        m1343d(TAG, objArr);
    }

    /* renamed from: d */
    public static void m1343d(String str, Object... objArr) {
        logInternal(LogMethod.d, str, objArr);
    }

    /* renamed from: e */
    public static void m1340e(Object... objArr) {
        m1341e(TAG, objArr);
    }

    /* renamed from: e */
    public static void m1341e(String str, Object... objArr) {
        logInternal(LogMethod.e, str, objArr);
    }

    /* renamed from: v */
    public static void m1336v(Object... objArr) {
        m1337v(TAG, objArr);
    }

    /* renamed from: v */
    public static void m1337v(String str, Object... objArr) {
        logInternal(LogMethod.v, str, objArr);
    }

    /* renamed from: w */
    public static void m1334w(Object... objArr) {
        m1335w(TAG, objArr);
    }

    /* renamed from: w */
    public static void m1335w(String str, Object... objArr) {
        logInternal(LogMethod.w, str, objArr);
    }
}
