package com.amap.api.p213a.p214a;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Looper;
import com.tencent.qcloud.core.util.IOUtils;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;

/* renamed from: com.amap.api.a.a.gx */
/* loaded from: classes.dex */
public class Log {

    /* renamed from: a */
    public static final String f9989a = "/a/";

    /* renamed from: b */
    static final String f9990b = "b";

    /* renamed from: c */
    static final String f9991c = "c";

    /* renamed from: d */
    static final String f9992d = "d";

    /* renamed from: e */
    static final String f9993e = "i";

    /* renamed from: f */
    public static final String f9994f = "g";

    /* renamed from: g */
    public static final String f9995g = "h";

    /* renamed from: h */
    public static final String f9996h = "e";

    /* renamed from: i */
    public static final String f9997i = "f";

    /* renamed from: j */
    public static final String f9998j = "j";

    /* renamed from: a */
    public static String m14829a(Context context, String str) {
        return context.getSharedPreferences("AMSKLG_CFG", 0).getString(str, "");
    }

    @TargetApi(9)
    /* renamed from: a */
    public static void m14828a(Context context, String str, String str2) {
        SharedPreferences.Editor edit = context.getSharedPreferences("AMSKLG_CFG", 0).edit();
        edit.putString(str, str2);
        edit.apply();
    }

    /* renamed from: b */
    public static void m14825b(Context context, String str) {
        SharedPreferences.Editor edit = context.getSharedPreferences("AMSKLG_CFG", 0).edit();
        edit.remove(str);
        edit.apply();
    }

    /* renamed from: a */
    public static String m14830a(Context context) {
        return m14822c(context, f9993e);
    }

    /* renamed from: c */
    public static String m14822c(Context context, String str) {
        return context.getFilesDir().getAbsolutePath() + f9989a + str;
    }

    /* renamed from: b */
    public static void m14826b(final Context context) {
        try {
            ExecutorService d = SDKLogHandler.m14806d();
            if (d != null && !d.isShutdown()) {
                d.submit(new Runnable() { // from class: com.amap.api.a.a.gx.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            MarkInfoManager.m14373a(context);
                            ErrorLogManager.m14774b(context);
                            ErrorLogManager.m14771d(context);
                            ErrorLogManager.m14772c(context);
                            StatisticsManager.m14345a(context);
                            OfflineLocManager.m14365a(context);
                        } catch (RejectedExecutionException unused) {
                        } catch (Throwable th) {
                            SDKLogHandler.m14807c(th, "Lg", "proL");
                        }
                    }
                });
            }
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "Lg", "proL");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static List<SDKInfo> m14823c(Context context) {
        List<SDKInfo> list = null;
        try {
            synchronized (Looper.getMainLooper()) {
                list = new SDKDBOperation(context, false).m14723a();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return list;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m14827a(String[] strArr, String str) {
        if (strArr == null || str == null) {
            return false;
        }
        try {
            for (String str2 : str.split(IOUtils.LINE_SEPARATOR_UNIX)) {
                if (m14824b(strArr, str2.trim())) {
                    return true;
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static boolean m14824b(String[] strArr, String str) {
        if (strArr == null || str == null) {
            return false;
        }
        try {
            String str2 = str;
            for (String str3 : strArr) {
                str2 = str2.trim();
                if (str2.startsWith("at ")) {
                    if (str2.contains(str3 + ".") && str2.endsWith(")") && !str2.contains("uncaughtException")) {
                        return true;
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return false;
    }
}
