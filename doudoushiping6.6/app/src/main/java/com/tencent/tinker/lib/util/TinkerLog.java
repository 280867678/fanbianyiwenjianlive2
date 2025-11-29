package com.tencent.tinker.lib.util;

import android.util.Log;
import com.tomatolive.library.utils.ConstantUtils;

/* loaded from: classes3.dex */
public class TinkerLog {
    private static final String TAG = "Tinker.TinkerLog";
    private static TinkerLogImp debugLog = new TinkerLogImp() { // from class: com.tencent.tinker.lib.util.TinkerLog.1
        @Override // com.tencent.tinker.lib.util.TinkerLog.TinkerLogImp
        /* renamed from: v */
        public void mo26420v(String str, String str2, Object... objArr) {
            if (!(objArr == null || objArr.length == 0)) {
                str2 = String.format(str2, objArr);
            }
            Log.v(str, str2);
        }

        @Override // com.tencent.tinker.lib.util.TinkerLog.TinkerLogImp
        /* renamed from: i */
        public void mo26421i(String str, String str2, Object... objArr) {
            if (!(objArr == null || objArr.length == 0)) {
                str2 = String.format(str2, objArr);
            }
            Log.i(str, str2);
        }

        @Override // com.tencent.tinker.lib.util.TinkerLog.TinkerLogImp
        /* renamed from: d */
        public void mo26423d(String str, String str2, Object... objArr) {
            if (!(objArr == null || objArr.length == 0)) {
                str2 = String.format(str2, objArr);
            }
            Log.d(str, str2);
        }

        @Override // com.tencent.tinker.lib.util.TinkerLog.TinkerLogImp
        /* renamed from: w */
        public void mo26419w(String str, String str2, Object... objArr) {
            if (!(objArr == null || objArr.length == 0)) {
                str2 = String.format(str2, objArr);
            }
            Log.w(str, str2);
        }

        @Override // com.tencent.tinker.lib.util.TinkerLog.TinkerLogImp
        /* renamed from: e */
        public void mo26422e(String str, String str2, Object... objArr) {
            if (!(objArr == null || objArr.length == 0)) {
                str2 = String.format(str2, objArr);
            }
            Log.e(str, str2);
        }

        @Override // com.tencent.tinker.lib.util.TinkerLog.TinkerLogImp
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
    private static TinkerLogImp tinkerLogImp = debugLog;

    /* loaded from: classes3.dex */
    public interface TinkerLogImp {
        /* renamed from: d */
        void mo26423d(String str, String str2, Object... objArr);

        /* renamed from: e */
        void mo26422e(String str, String str2, Object... objArr);

        /* renamed from: i */
        void mo26421i(String str, String str2, Object... objArr);

        void printErrStackTrace(String str, Throwable th, String str2, Object... objArr);

        /* renamed from: v */
        void mo26420v(String str, String str2, Object... objArr);

        /* renamed from: w */
        void mo26419w(String str, String str2, Object... objArr);
    }

    public static void setTinkerLogImp(TinkerLogImp tinkerLogImp2) {
        tinkerLogImp = tinkerLogImp2;
    }

    public static TinkerLogImp getImpl() {
        return tinkerLogImp;
    }

    /* renamed from: v */
    public static void m26425v(String str, String str2, Object... objArr) {
        TinkerLogImp tinkerLogImp2 = tinkerLogImp;
        if (tinkerLogImp2 != null) {
            tinkerLogImp2.mo26420v(str, str2, objArr);
        }
    }

    /* renamed from: e */
    public static void m26427e(String str, String str2, Object... objArr) {
        TinkerLogImp tinkerLogImp2 = tinkerLogImp;
        if (tinkerLogImp2 != null) {
            tinkerLogImp2.mo26422e(str, str2, objArr);
        }
    }

    /* renamed from: w */
    public static void m26424w(String str, String str2, Object... objArr) {
        TinkerLogImp tinkerLogImp2 = tinkerLogImp;
        if (tinkerLogImp2 != null) {
            tinkerLogImp2.mo26419w(str, str2, objArr);
        }
    }

    /* renamed from: i */
    public static void m26426i(String str, String str2, Object... objArr) {
        TinkerLogImp tinkerLogImp2 = tinkerLogImp;
        if (tinkerLogImp2 != null) {
            tinkerLogImp2.mo26421i(str, str2, objArr);
        }
    }

    /* renamed from: d */
    public static void m26428d(String str, String str2, Object... objArr) {
        TinkerLogImp tinkerLogImp2 = tinkerLogImp;
        if (tinkerLogImp2 != null) {
            tinkerLogImp2.mo26423d(str, str2, objArr);
        }
    }

    public static void printErrStackTrace(String str, Throwable th, String str2, Object... objArr) {
        TinkerLogImp tinkerLogImp2 = tinkerLogImp;
        if (tinkerLogImp2 != null) {
            tinkerLogImp2.printErrStackTrace(str, th, str2, objArr);
        }
    }
}
