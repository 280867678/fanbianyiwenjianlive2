package com.seven.movie.hotfix.p082tk.shareutil;

import android.os.Handler;
import android.os.Message;
import android.util.Log;
import com.slzhibo.library.utils.ConstantUtils;
import java.lang.reflect.Constructor;

/* renamed from: com.seven.movie.hotfix.tk.shareutil.ShareTinkerLog */
/* loaded from: classes12.dex */
public class ShareTinkerLog {
    public static final int FN_LOG_PRINT_PENDING_LOGS = 4002;
    public static final int FN_LOG_PRINT_STACKTRACE = 4001;
    private static final String TAG = "Tinker.ShareTinkerLog";
    private static final Handler[] tinkerLogInlineFenceRef = {null};
    private static final TinkerLogImp debugLog = new TinkerLogImp() { // from class: com.seven.movie.hotfix.tk.shareutil.ShareTinkerLog.1
        @Override // com.seven.movie.hotfix.p082tk.shareutil.ShareTinkerLog.TinkerLogImp
        /* renamed from: v */
        public void mo1361v(String str, String str2, Object... objArr) {
            if (!(objArr == null || objArr.length == 0)) {
                str2 = String.format(str2, objArr);
            }
            Log.v(str, str2);
        }

        @Override // com.seven.movie.hotfix.p082tk.shareutil.ShareTinkerLog.TinkerLogImp
        /* renamed from: i */
        public void mo1362i(String str, String str2, Object... objArr) {
            if (!(objArr == null || objArr.length == 0)) {
                str2 = String.format(str2, objArr);
            }
            Log.i(str, str2);
        }

        @Override // com.seven.movie.hotfix.p082tk.shareutil.ShareTinkerLog.TinkerLogImp
        /* renamed from: d */
        public void mo1364d(String str, String str2, Object... objArr) {
            if (!(objArr == null || objArr.length == 0)) {
                str2 = String.format(str2, objArr);
            }
            Log.d(str, str2);
        }

        @Override // com.seven.movie.hotfix.p082tk.shareutil.ShareTinkerLog.TinkerLogImp
        /* renamed from: w */
        public void mo1360w(String str, String str2, Object... objArr) {
            if (!(objArr == null || objArr.length == 0)) {
                str2 = String.format(str2, objArr);
            }
            Log.w(str, str2);
        }

        @Override // com.seven.movie.hotfix.p082tk.shareutil.ShareTinkerLog.TinkerLogImp
        /* renamed from: e */
        public void mo1363e(String str, String str2, Object... objArr) {
            if (!(objArr == null || objArr.length == 0)) {
                str2 = String.format(str2, objArr);
            }
            Log.e(str, str2);
        }

        @Override // com.seven.movie.hotfix.p082tk.shareutil.ShareTinkerLog.TinkerLogImp
        public void printErrStackTrace(String str, Throwable th, String str2, Object... objArr) {
            if (!(objArr == null || objArr.length == 0)) {
                str2 = String.format(str2, objArr);
            }
            if (str2 == null) {
                str2 = "";
            }
            Log.e(str, str2 + ConstantUtils.PLACEHOLDER_STR_TWO + Log.getStackTraceString(th));
        }
    };
    private static final TinkerLogImp[] tinkerLogImpRef = {debugLog};

    /* renamed from: com.seven.movie.hotfix.tk.shareutil.ShareTinkerLog$TinkerLogImp */
    /* loaded from: classes12.dex */
    public interface TinkerLogImp {
        /* renamed from: d */
        void mo1364d(String str, String str2, Object... objArr);

        /* renamed from: e */
        void mo1363e(String str, String str2, Object... objArr);

        /* renamed from: i */
        void mo1362i(String str, String str2, Object... objArr);

        void printErrStackTrace(String str, Throwable th, String str2, Object... objArr);

        /* renamed from: v */
        void mo1361v(String str, String str2, Object... objArr);

        /* renamed from: w */
        void mo1360w(String str, String str2, Object... objArr);
    }

    static {
        synchronized (tinkerLogInlineFenceRef) {
            try {
                Constructor<?> declaredConstructor = Class.forName("com.tencent.tinker.loader.shareutil.TinkerLogInlineFence").getDeclaredConstructor(new Class[0]);
                declaredConstructor.setAccessible(true);
                tinkerLogInlineFenceRef[0] = (Handler) declaredConstructor.newInstance(new Object[0]);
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

    /* renamed from: v */
    public static void m1366v(String str, String str2, Object... objArr) {
        printLog(2, str, str2, objArr);
    }

    /* renamed from: d */
    public static void m1369d(String str, String str2, Object... objArr) {
        printLog(3, str, str2, objArr);
    }

    /* renamed from: i */
    public static void m1367i(String str, String str2, Object... objArr) {
        printLog(4, str, str2, objArr);
    }

    /* renamed from: w */
    public static void m1365w(String str, String str2, Object... objArr) {
        printLog(5, str, str2, objArr);
    }

    /* renamed from: e */
    public static void m1368e(String str, String str2, Object... objArr) {
        printLog(6, str, str2, objArr);
    }

    public static void printErrStackTrace(String str, Throwable th, String str2, Object... objArr) {
        printLog(str, th, str2, objArr);
    }

    public static void printPendingLogs() {
        Handler inlineFence = getInlineFence();
        if (inlineFence != null) {
            Message obtain = Message.obtain(inlineFence, (int) FN_LOG_PRINT_PENDING_LOGS);
            inlineFence.handleMessage(obtain);
            obtain.recycle();
        }
    }

    private static void printLog(int i, String str, String str2, Object... objArr) {
        Object[] objArr2 = {Integer.valueOf(i), Long.valueOf(System.currentTimeMillis()), str, str2, objArr};
        Handler inlineFence = getInlineFence();
        if (inlineFence != null) {
            Message obtain = Message.obtain(inlineFence, i, objArr2);
            inlineFence.handleMessage(obtain);
            obtain.recycle();
            return;
        }
        TinkerLogImp tinkerLogImp = debugLog;
        tinkerLogImp.mo1363e(str, "!! NO_LOG_IMPL !! Original Log: " + str2, objArr);
    }

    private static void printLog(String str, Throwable th, String str2, Object... objArr) {
        Object[] objArr2 = {4001, Long.valueOf(System.currentTimeMillis()), str, th, str2, objArr};
        Handler inlineFence = getInlineFence();
        if (inlineFence != null) {
            Message obtain = Message.obtain(inlineFence, 4001, objArr2);
            inlineFence.handleMessage(obtain);
            obtain.recycle();
            return;
        }
        TinkerLogImp tinkerLogImp = debugLog;
        tinkerLogImp.printErrStackTrace(str, th, "!! NO_LOG_IMPL !! Original Log: " + str2, objArr);
    }
}
