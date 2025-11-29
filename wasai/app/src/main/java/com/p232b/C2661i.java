package com.p232b;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Looper;
import com.tencent.qcloud.core.util.IOUtils;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;

/* compiled from: Log.java */
/* renamed from: com.b.i */
/* loaded from: classes.dex */
public final class C2661i {

    /* renamed from: a */
    public static final String f13272a = "/a/";

    /* renamed from: b */
    static final String f13273b = "b";

    /* renamed from: c */
    static final String f13274c = "c";

    /* renamed from: d */
    static final String f13275d = "d";

    /* renamed from: e */
    static final String f13276e = "i";

    /* renamed from: f */
    public static final String f13277f = "g";

    /* renamed from: g */
    public static final String f13278g = "h";

    /* renamed from: h */
    public static final String f13279h = "e";

    /* renamed from: i */
    public static final String f13280i = "f";

    /* renamed from: j */
    public static final String f13281j = "j";

    /* renamed from: a */
    public static String m11692a(Context context) {
        return m11684c(context, f13276e);
    }

    /* renamed from: a */
    public static String m11691a(Context context, String str) {
        return context.getSharedPreferences("AMSKLG_CFG", 0).getString(str, "");
    }

    @TargetApi(9)
    /* renamed from: a */
    public static void m11690a(Context context, String str, String str2) {
        SharedPreferences.Editor edit = context.getSharedPreferences("AMSKLG_CFG", 0).edit();
        edit.putString(str, str2);
        edit.apply();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m11689a(String[] strArr, String str) {
        if (!(strArr == null || str == null)) {
            try {
                for (String str2 : str.split(IOUtils.LINE_SEPARATOR_UNIX)) {
                    if (m11686b(strArr, str2.trim())) {
                        return true;
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return false;
    }

    /* renamed from: b */
    public static void m11688b(final Context context) {
        try {
            ExecutorService d = C2664k.m11670d();
            if (d != null && !d.isShutdown()) {
                d.submit(new Runnable() { // from class: com.b.i.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            C2551aw.m12436a(context);
                            C2667l.m11659b(context);
                            C2667l.m11656d(context);
                            C2667l.m11657c(context);
                            C2559ba.m12423a(context);
                            C2554ay.m12430a(context);
                        } catch (RejectedExecutionException unused) {
                        } catch (Throwable th) {
                            C2664k.m11672b(th, "Lg", "proL");
                        }
                    }
                });
            }
        } catch (Throwable th) {
            C2664k.m11672b(th, "Lg", "proL");
        }
    }

    /* renamed from: b */
    public static void m11687b(Context context, String str) {
        SharedPreferences.Editor edit = context.getSharedPreferences("AMSKLG_CFG", 0).edit();
        edit.remove(str);
        edit.apply();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static boolean m11686b(String[] strArr, String str) {
        if (!(strArr == null || str == null)) {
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
        }
        return false;
    }

    /* renamed from: c */
    public static String m11684c(Context context, String str) {
        return context.getFilesDir().getAbsolutePath() + f13272a + str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static List<C2651dn> m11685c(Context context) {
        List<C2651dn> list = null;
        try {
            synchronized (Looper.getMainLooper()) {
                list = new C2680u(context, false).m11613a();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return list;
    }
}
