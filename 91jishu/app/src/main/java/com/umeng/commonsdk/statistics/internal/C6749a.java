package com.umeng.commonsdk.statistics.internal;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.umeng.analytics.pro.C6475am;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.statistics.common.HelperUtils;
import com.umeng.commonsdk.utils.UMUtils;

/* renamed from: com.umeng.commonsdk.statistics.internal.a */
/* loaded from: classes.dex */
public class C6749a {

    /* renamed from: a */
    private static Context f28059a;

    /* renamed from: b */
    private String f28060b;

    /* renamed from: c */
    private String f28061c;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.umeng.commonsdk.statistics.internal.a$a */
    /* loaded from: classes.dex */
    public static class C6751a {

        /* renamed from: a */
        private static final C6749a f28062a = new C6749a();

        private C6751a() {
        }
    }

    private C6749a() {
        this.f28060b = null;
        this.f28061c = null;
    }

    /* renamed from: a */
    public static C6749a m3024a(Context context) {
        if (f28059a == null && context != null) {
            f28059a = context.getApplicationContext();
        }
        return C6751a.f28062a;
    }

    /* renamed from: e */
    private void m3018e(String str) {
        try {
            String replaceAll = str.replaceAll("&=", " ").replaceAll("&&", " ").replaceAll("==", "/");
            this.f28060b = replaceAll + "/Android/" + Build.DISPLAY + "/" + Build.MODEL + "/" + Build.VERSION.RELEASE + " " + HelperUtils.getUmengMD5(UMUtils.getAppkey(f28059a));
        } catch (Throwable th) {
            UMCrashManager.reportCrash(f28059a, th);
        }
    }

    /* renamed from: f */
    private void m3017f(String str) {
        try {
            String str2 = str.split("&&")[0];
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            String[] split = str2.split("&=");
            StringBuilder sb = new StringBuilder();
            sb.append(C6475am.f26148aP);
            for (String str3 : split) {
                if (!TextUtils.isEmpty(str3)) {
                    String substring = str3.substring(0, 2);
                    if (substring.endsWith("=")) {
                        substring = substring.replace("=", "");
                    }
                    sb.append(substring);
                }
            }
            this.f28061c = sb.toString();
        } catch (Throwable th) {
            UMCrashManager.reportCrash(f28059a, th);
        }
    }

    /* renamed from: a */
    public String m3025a() {
        return this.f28061c;
    }

    /* renamed from: a */
    public boolean m3023a(String str) {
        if (!TextUtils.isEmpty(str)) {
            return str.startsWith(C6475am.f26180av);
        }
        return false;
    }

    /* renamed from: b */
    public String m3022b() {
        return this.f28060b;
    }

    /* renamed from: b */
    public boolean m3021b(String str) {
        if (!TextUtils.isEmpty(str)) {
            return str.startsWith(C6475am.f26140aH);
        }
        return false;
    }

    /* renamed from: c */
    public boolean m3020c(String str) {
        if (!TextUtils.isEmpty(str)) {
            return str.startsWith(C6475am.f26136aD);
        }
        return false;
    }

    /* renamed from: d */
    public void m3019d(String str) {
        String substring = str.substring(0, str.indexOf(95));
        m3017f(substring);
        m3018e(substring);
    }
}
