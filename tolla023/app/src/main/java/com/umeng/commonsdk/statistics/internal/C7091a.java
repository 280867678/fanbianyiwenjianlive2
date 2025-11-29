package com.umeng.commonsdk.statistics.internal;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.umeng.analytics.pro.C6817am;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.statistics.common.HelperUtils;
import com.umeng.commonsdk.utils.UMUtils;

/* renamed from: com.umeng.commonsdk.statistics.internal.a */
/* loaded from: classes2.dex */
public class C7091a {

    /* renamed from: a */
    private static Context f28817a;

    /* renamed from: b */
    private String f28818b;

    /* renamed from: c */
    private String f28819c;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.umeng.commonsdk.statistics.internal.a$a */
    /* loaded from: classes2.dex */
    public static class C7093a {

        /* renamed from: a */
        private static final C7091a f28820a = new C7091a();

        private C7093a() {
        }
    }

    private C7091a() {
        this.f28818b = null;
        this.f28819c = null;
    }

    /* renamed from: a */
    public static C7091a m3153a(Context context) {
        if (f28817a == null && context != null) {
            f28817a = context.getApplicationContext();
        }
        return C7093a.f28820a;
    }

    /* renamed from: e */
    private void m3147e(String str) {
        try {
            String replaceAll = str.replaceAll("&=", " ").replaceAll("&&", " ").replaceAll("==", "/");
            this.f28818b = replaceAll + "/Android/" + Build.DISPLAY + "/" + Build.MODEL + "/" + Build.VERSION.RELEASE + " " + HelperUtils.getUmengMD5(UMUtils.getAppkey(f28817a));
        } catch (Throwable th) {
            UMCrashManager.reportCrash(f28817a, th);
        }
    }

    /* renamed from: f */
    private void m3146f(String str) {
        try {
            String str2 = str.split("&&")[0];
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            String[] split = str2.split("&=");
            StringBuilder sb = new StringBuilder();
            sb.append(C6817am.f26906aP);
            for (String str3 : split) {
                if (!TextUtils.isEmpty(str3)) {
                    String substring = str3.substring(0, 2);
                    if (substring.endsWith("=")) {
                        substring = substring.replace("=", "");
                    }
                    sb.append(substring);
                }
            }
            this.f28819c = sb.toString();
        } catch (Throwable th) {
            UMCrashManager.reportCrash(f28817a, th);
        }
    }

    /* renamed from: a */
    public String m3154a() {
        return this.f28819c;
    }

    /* renamed from: a */
    public boolean m3152a(String str) {
        if (!TextUtils.isEmpty(str)) {
            return str.startsWith(C6817am.f26938av);
        }
        return false;
    }

    /* renamed from: b */
    public String m3151b() {
        return this.f28818b;
    }

    /* renamed from: b */
    public boolean m3150b(String str) {
        if (!TextUtils.isEmpty(str)) {
            return str.startsWith(C6817am.f26898aH);
        }
        return false;
    }

    /* renamed from: c */
    public boolean m3149c(String str) {
        if (!TextUtils.isEmpty(str)) {
            return str.startsWith(C6817am.f26894aD);
        }
        return false;
    }

    /* renamed from: d */
    public void m3148d(String str) {
        String substring = str.substring(0, str.indexOf(95));
        m3146f(substring);
        m3147e(substring);
    }
}
