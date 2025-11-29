package com.seven.movie.hotfix.tk.shareutil;

import android.os.Handler;
import android.os.Message;
import android.util.Log;
import com.slzhibo.library.utils.ConstantUtils;
import java.lang.reflect.Constructor;

public class ShareTinkerLog {
    public static final int FN_LOG_PRINT_PENDING_LOGS = 4002;
    public static final int FN_LOG_PRINT_STACKTRACE = 4001;
    private static final String TAG = "Tinker.ShareTinkerLog";
    private static final TinkerLogImp debugLog = new TinkerLogImp() {
        public void v(String str, String str2, Object... objArr) {
            if (objArr != null) {
                if (objArr.length != 0) {
                    str2 = String.format(str2, objArr);
                }
            }
            Log.v(str, str2);
        }

        public void i(String str, String str2, Object... objArr) {
            if (objArr != null) {
                if (objArr.length != 0) {
                    str2 = String.format(str2, objArr);
                }
            }
            Log.i(str, str2);
        }

        public void d(String str, String str2, Object... objArr) {
            if (objArr != null) {
                if (objArr.length != 0) {
                    str2 = String.format(str2, objArr);
                }
            }
            Log.d(str, str2);
        }

        public void w(String str, String str2, Object... objArr) {
            if (objArr != null) {
                if (objArr.length != 0) {
                    str2 = String.format(str2, objArr);
                }
            }
            Log.w(str, str2);
        }

        public void e(String str, String str2, Object... objArr) {
            if (objArr != null) {
                if (objArr.length != 0) {
                    str2 = String.format(str2, objArr);
                }
            }
            Log.e(str, str2);
        }

        public void printErrStackTrace(String str, Throwable th, String str2, Object... objArr) {
            if (objArr != null) {
                if (objArr.length != 0) {
                    str2 = String.format(str2, objArr);
                }
            }
            if (str2 == null) {
                str2 = "";
            }
            objArr = new StringBuilder();
            objArr.append(str2);
            objArr.append(ConstantUtils.PLACEHOLDER_STR_TWO);
            objArr.append(Log.getStackTraceString(th));
            Log.e(str, objArr.toString());
        }
    };
    private static final TinkerLogImp[] tinkerLogImpRef = new TinkerLogImp[]{debugLog};
    private static final Handler[] tinkerLogInlineFenceRef = new Handler[]{null};

    public interface TinkerLogImp {
        void d(String str, String str2, Object... objArr);

        void e(String str, String str2, Object... objArr);

        void i(String str, String str2, Object... objArr);

        void printErrStackTrace(String str, Throwable th, String str2, Object... objArr);

        void v(String str, String str2, Object... objArr);

        void w(String str, String str2, Object... objArr);
    }

    static {
        synchronized (tinkerLogInlineFenceRef) {
            try {
                Constructor declaredConstructor = Class.forName("com.tencent.tinker.loader.shareutil.TinkerLogInlineFence").getDeclaredConstructor(new Class[0]);
                declaredConstructor.setAccessible(true);
                tinkerLogInlineFenceRef[0] = (Handler) declaredConstructor.newInstance(new Object[0]);
            } catch (Throwable th) {
                Log.e(TAG, "[-] Fail to create inline fence instance.", th);
                tinkerLogInlineFenceRef[0] = null;
            }
        }
    }

    private static Handler getInlineFence() {
        Handler handler;
        synchronized (tinkerLogInlineFenceRef) {
            handler = tinkerLogInlineFenceRef[0];
        }
        return handler;
    }

    public static TinkerLogImp getDefaultImpl() {
        return debugLog;
    }

    public static void setTinkerLogImp(TinkerLogImp tinkerLogImp) {
        synchronized (tinkerLogImpRef) {
            tinkerLogImpRef[0] = tinkerLogImp;
            if (!(tinkerLogImp == null || tinkerLogImp == debugLog)) {
                printPendingLogs();
            }
        }
    }

    public static TinkerLogImp getImpl() {
        TinkerLogImp tinkerLogImp;
        synchronized (tinkerLogImpRef) {
            tinkerLogImp = tinkerLogImpRef[0];
        }
        return tinkerLogImp;
    }

    public static void v(String str, String str2, Object... objArr) {
        printLog(2, str, str2, objArr);
    }

    public static void d(String str, String str2, Object... objArr) {
        printLog(3, str, str2, objArr);
    }

    public static void i(String str, String str2, Object... objArr) {
        printLog(4, str, str2, objArr);
    }

    public static void w(String str, String str2, Object... objArr) {
        printLog(5, str, str2, objArr);
    }

    public static void e(String str, String str2, Object... objArr) {
        printLog(6, str, str2, objArr);
    }

    public static void printErrStackTrace(String str, Throwable th, String str2, Object... objArr) {
        printLog(str, th, str2, objArr);
    }

    public static void printPendingLogs() {
        Handler inlineFence = getInlineFence();
        if (inlineFence != null) {
            Message obtain = Message.obtain(inlineFence, FN_LOG_PRINT_PENDING_LOGS);
            inlineFence.handleMessage(obtain);
            obtain.recycle();
        }
    }

    private static void printLog(int i, String str, String str2, Object... objArr) {
        long currentTimeMillis = System.currentTimeMillis();
        Object obj = new Object[]{Integer.valueOf(i), Long.valueOf(currentTimeMillis), str, str2, objArr};
        Handler inlineFence = getInlineFence();
        if (inlineFence != null) {
            i = Message.obtain(inlineFence, i, obj);
            inlineFence.handleMessage(i);
            i.recycle();
            return;
        }
        i = debugLog;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("!! NO_LOG_IMPL !! Original Log: ");
        stringBuilder.append(str2);
        i.e(str, stringBuilder.toString(), objArr);
    }

    private static void printLog(String str, Throwable th, String str2, Object... objArr) {
        long currentTimeMillis = System.currentTimeMillis();
        Object obj = new Object[]{Integer.valueOf(4001), Long.valueOf(currentTimeMillis), str, th, str2, objArr};
        Handler inlineFence = getInlineFence();
        if (inlineFence != null) {
            str = Message.obtain(inlineFence, 4001, obj);
            inlineFence.handleMessage(str);
            str.recycle();
            return;
        }
        TinkerLogImp tinkerLogImp = debugLog;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("!! NO_LOG_IMPL !! Original Log: ");
        stringBuilder.append(str2);
        tinkerLogImp.printErrStackTrace(str, th, stringBuilder.toString(), objArr);
    }
}
