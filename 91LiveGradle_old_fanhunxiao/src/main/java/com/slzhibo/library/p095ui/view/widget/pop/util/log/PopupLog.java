package com.slzhibo.library.p095ui.view.widget.pop.util.log;

import android.text.TextUtils;
import android.util.Log;
import com.zzz.ipfssdk.callback.exception.CodeState;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Logger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.slzhibo.library.ui.view.widget.pop.util.log.PopupLog */
public class PopupLog {
    private static final AtomicBoolean sLOG = new AtomicBoolean(false);

    /* access modifiers changed from: private */
    /* renamed from: com.slzhibo.library.ui.view.widget.pop.util.log.PopupLog$LogMethod */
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
                if (((long) content.length()) <= 4000) {
                    logMethod(logMethod, str, content);
                    return;
                }
                while (content.length() > 4000) {
                    content = content.replace(content.substring(0, CodeState.CODES.CODE_PLAYER_PLAY_ERROR), "");
                    logMethod(logMethod, str, content);
                }
                logMethod(logMethod, str, content);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* access modifiers changed from: package-private */
    /* renamed from: com.slzhibo.library.ui.view.widget.pop.util.log.PopupLog$1 */
    public static /* synthetic */ class C41841 {

        /* renamed from: $SwitchMap$com$slzhibo$library$ui$view$widget$pop$util$log$PopupLog$LogMethod */
        static final /* synthetic */ int[] f1924x17633d58 = new int[LogMethod.values().length];

        /* JADX WARNING: Can't wrap try/catch for region: R(12:0|1|2|3|4|5|6|7|8|9|10|12) */
        /* JADX WARNING: Code restructure failed: missing block: B:13:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0014 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001f */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x002a */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0035 */
        static {
            f1924x17633d58[LogMethod.d.ordinal()] = 1;
            f1924x17633d58[LogMethod.e.ordinal()] = 2;
            f1924x17633d58[LogMethod.i.ordinal()] = 3;
            f1924x17633d58[LogMethod.v.ordinal()] = 4;
            f1924x17633d58[LogMethod.w.ordinal()] = 5;
        }
    }

    private static void logMethod(LogMethod logMethod, String str, String str2) {
        if (isOpenLog()) {
            int i = C41841.f1924x17633d58[logMethod.ordinal()];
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

    public static String wrapJson(String str) {
        if (TextUtils.isEmpty(str)) {
            return "json为空";
        }
        try {
            if (str.startsWith("{")) {
                String jSONObject = new JSONObject(str).toString(2);
                return "\n================JSON================\n" + jSONObject + '\n' + "================JSON================\n";
            } else if (!str.startsWith("[")) {
                return str;
            } else {
                String jSONArray = new JSONArray(str).toString(4);
                return "\n================JSONARRAY================\n" + jSONArray + '\n' + "================JSONARRAY================\n";
            }
        } catch (JSONException unused) {
            return str;
        }
    }

    public static boolean isOpenLog() {
        return sLOG.get();
    }

    /* renamed from: i */
    public static void m2155i(Object obj) {
        m2156i("BasePopup", obj);
    }

    /* renamed from: i */
    public static void m2156i(String str, Object... objArr) {
        logInternal(LogMethod.i, str, objArr);
    }

    /* renamed from: d */
    public static void m2152d(String str, Object... objArr) {
        logInternal(LogMethod.d, str, objArr);
    }

    /* renamed from: e */
    public static void m2154e(Object... objArr) {
        m2153e("BasePopup", objArr);
    }

    /* renamed from: e */
    public static void m2153e(String str, Object... objArr) {
        logInternal(LogMethod.e, str, objArr);
    }
}
