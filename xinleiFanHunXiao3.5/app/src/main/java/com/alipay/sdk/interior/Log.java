package com.alipay.sdk.interior;

import android.content.Context;
import android.os.SystemClock;
import com.alipay.sdk.app.statistic.C0994a;
import com.alipay.sdk.sys.C1033b;
import com.alipay.sdk.util.C1040c;

/* loaded from: classes.dex */
public class Log {

    /* renamed from: a */
    private static long f517a;

    /* loaded from: classes.dex */
    public interface ISdkLogCallback {
        void onLogLine(String str);
    }

    public static void setupLogCallback(ISdkLogCallback iSdkLogCallback) {
        C1040c.m2035a(iSdkLogCallback);
    }

    public static boolean forcedLogReport(Context context) {
        try {
            C1033b.m2087a().m2086a(context);
            long elapsedRealtime = SystemClock.elapsedRealtime() / 1000;
            if (elapsedRealtime - f517a < 600) {
                return false;
            }
            f517a = elapsedRealtime;
            C0994a.m2250a(context);
            return true;
        } catch (Exception e) {
            C1040c.m2031a(e);
            return false;
        }
    }
}
