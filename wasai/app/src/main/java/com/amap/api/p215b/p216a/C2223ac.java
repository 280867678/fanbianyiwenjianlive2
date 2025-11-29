package com.amap.api.p215b.p216a;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Looper;
import com.tencent.qcloud.core.util.IOUtils;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;

/* compiled from: Log.java */
/* renamed from: com.amap.api.b.a.ac */
/* loaded from: classes.dex */
public class C2223ac {

    /* renamed from: a */
    public static final String f10957a = "/a/";

    /* renamed from: b */
    static final String f10958b = "b";

    /* renamed from: c */
    static final String f10959c = "c";

    /* renamed from: d */
    static final String f10960d = "d";

    /* renamed from: e */
    static final String f10961e = "i";

    /* renamed from: f */
    public static final String f10962f = "g";

    /* renamed from: g */
    public static final String f10963g = "h";

    /* renamed from: h */
    public static final String f10964h = "e";

    /* renamed from: i */
    public static final String f10965i = "f";

    /* renamed from: j */
    public static final String f10966j = "j";

    /* renamed from: a */
    public static String m13685a(Context context, String str) {
        return context.getSharedPreferences("AMSKLG_CFG", 0).getString(str, "");
    }

    @TargetApi(9)
    /* renamed from: a */
    public static void m13684a(Context context, String str, String str2) {
        SharedPreferences.Editor edit = context.getSharedPreferences("AMSKLG_CFG", 0).edit();
        edit.putString(str, str2);
        edit.apply();
    }

    /* renamed from: b */
    public static void m13681b(Context context, String str) {
        SharedPreferences.Editor edit = context.getSharedPreferences("AMSKLG_CFG", 0).edit();
        edit.remove(str);
        edit.apply();
    }

    /* renamed from: a */
    public static String m13686a(Context context) {
        return m13678c(context, f10961e);
    }

    /* renamed from: c */
    public static String m13678c(Context context, String str) {
        return context.getFilesDir().getAbsolutePath() + f10957a + str;
    }

    /* renamed from: b */
    public static void m13682b(final Context context) {
        try {
            ExecutorService c = C2226ae.m13665c();
            if (c != null && !c.isShutdown()) {
                c.submit(new Runnable() { // from class: com.amap.api.b.a.ac.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            C2296bs.m13370a(context);
                            C2229af.m13648b(context);
                            C2229af.m13645d(context);
                            C2229af.m13646c(context);
                            C2301bv.m13359a(context);
                            C2298bt.m13366a(context);
                        } catch (RejectedExecutionException unused) {
                        } catch (Throwable th) {
                            C2226ae.m13664c(th, "Lg", "proL");
                        }
                    }
                });
            }
        } catch (Throwable th) {
            C2226ae.m13664c(th, "Lg", "proL");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static List<C2366r> m13679c(Context context) {
        List<C2366r> list = null;
        try {
            synchronized (Looper.getMainLooper()) {
                list = new C2241ao(context, false).m13600a();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return list;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m13683a(String[] strArr, String str) {
        if (strArr == null || str == null) {
            return false;
        }
        try {
            for (String str2 : str.split(IOUtils.LINE_SEPARATOR_UNIX)) {
                if (m13680b(strArr, str2.trim())) {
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
    public static boolean m13680b(String[] strArr, String str) {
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
