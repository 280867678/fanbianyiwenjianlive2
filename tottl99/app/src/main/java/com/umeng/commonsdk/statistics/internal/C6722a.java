package com.umeng.commonsdk.statistics.internal;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.umeng.analytics.pro.C6448am;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.statistics.common.HelperUtils;
import com.umeng.commonsdk.utils.UMUtils;

/* renamed from: com.umeng.commonsdk.statistics.internal.a */
/* loaded from: classes.dex */
public class C6722a {

    /* renamed from: a */
    private static Context f25210a;

    /* renamed from: b */
    private String f25211b;

    /* renamed from: c */
    private String f25212c;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.umeng.commonsdk.statistics.internal.a$a */
    /* loaded from: classes.dex */
    public static class C6724a {

        /* renamed from: a */
        private static final C6722a f25213a = new C6722a();

        private C6724a() {
        }
    }

    private C6722a() {
        this.f25211b = null;
        this.f25212c = null;
    }

    /* renamed from: a */
    public static C6722a m29249a(Context context) {
        if (f25210a == null && context != null) {
            f25210a = context.getApplicationContext();
        }
        return C6724a.f25213a;
    }

    /* renamed from: e */
    private void m29250e(String str) {
        try {
            String replaceAll = str.replaceAll("&=", " ").replaceAll("&&", " ").replaceAll("==", "/");
            this.f25211b = replaceAll + "/Android/" + Build.DISPLAY + "/" + Build.MODEL + "/" + Build.VERSION.RELEASE + " " + HelperUtils.getUmengMD5(UMUtils.getAppkey(f25210a));
        } catch (Throwable th) {
            UMCrashManager.reportCrash(f25210a, th);
        }
    }

    /* renamed from: f */
    private void m29251f(String str) {
        try {
            String str2 = str.split("&&")[0];
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            String[] split = str2.split("&=");
            StringBuilder sb = new StringBuilder();
            sb.append(C6448am.f23987aP);
            for (String str3 : split) {
                if (!TextUtils.isEmpty(str3)) {
                    String substring = str3.substring(0, 2);
                    if (substring.endsWith("=")) {
                        substring = substring.replace("=", "");
                    }
                    sb.append(substring);
                }
            }
            this.f25212c = sb.toString();
        } catch (Throwable th) {
            UMCrashManager.reportCrash(f25210a, th);
        }
    }

    /* renamed from: a */
    public String mo24084a() {
        return this.f25212c;
    }

    /* renamed from: a */
    public boolean mo24085a(String str) {
        if (!TextUtils.isEmpty(str)) {
            return str.startsWith(C6448am.f24019av);
        }
        return false;
    }

    /* renamed from: b */
    public String mo24086b() {
        return this.f25211b;
    }

    /* renamed from: b */
    public boolean mo24087b(String str) {
        if (!TextUtils.isEmpty(str)) {
            return str.startsWith(C6448am.f23979aH);
        }
        return false;
    }

    /* renamed from: c */
    public boolean mo24088c(String str) {
        if (!TextUtils.isEmpty(str)) {
            return str.startsWith(C6448am.f23975aD);
        }
        return false;
    }

    /* renamed from: d */
    public void mo24089d(String str) {
        String substring = str.substring(0, str.indexOf(95));
        m29251f(substring);
        m29250e(substring);
    }
}
