package com.umeng.commonsdk.statistics.internal;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.proguard.UMCommonContent;
import com.umeng.commonsdk.statistics.common.HelperUtils;
import com.umeng.commonsdk.utils.UMUtils;

/* renamed from: com.umeng.commonsdk.statistics.internal.a */
/* loaded from: classes.dex */
public class HeaderHelper {

    /* renamed from: a */
    private static Context f4695a;

    /* renamed from: b */
    private String f4696b;

    /* renamed from: c */
    private String f4697c;

    /* compiled from: HeaderHelper.java */
    /* renamed from: com.umeng.commonsdk.statistics.internal.a$a */
    /* loaded from: classes.dex */
    public static class C0736a {

        /* renamed from: a */
        private static final HeaderHelper f4698a = new HeaderHelper();

        private C0736a() {
        }
    }

    /* renamed from: a */
    public static HeaderHelper m10216a(Context context) {
        if (f4695a == null && context != null) {
            f4695a = context.getApplicationContext();
        }
        return C0736a.f4698a;
    }

    /* renamed from: d */
    private void m10211d(String str) {
        try {
            String replaceAll = str.replaceAll("&=", " ").replaceAll("&&", " ").replaceAll("==", "/");
            this.f4696b = replaceAll + "/Android/" + Build.DISPLAY + "/" + Build.MODEL + "/" + Build.VERSION.RELEASE + " " + HelperUtils.getUmengMD5(UMUtils.getAppkey(f4695a));
        } catch (Throwable th) {
            UMCrashManager.reportCrash(f4695a, th);
        }
    }

    /* renamed from: e */
    private void m10210e(String str) {
        try {
            String str2 = str.split("&&")[0];
            if (!TextUtils.isEmpty(str2)) {
                String[] split = str2.split("&=");
                StringBuilder sb = new StringBuilder();
                sb.append(UMCommonContent.f4361ax);
                for (String str3 : split) {
                    if (!TextUtils.isEmpty(str3)) {
                        String substring = str3.substring(0, 2);
                        if (substring.endsWith("=")) {
                            substring = substring.replace("=", "");
                        }
                        sb.append(substring);
                    }
                }
                this.f4697c = sb.toString();
            }
        } catch (Throwable th) {
            UMCrashManager.reportCrash(f4695a, th);
        }
    }

    /* renamed from: b */
    public boolean m10213b(String str) {
        if (!TextUtils.isEmpty(str)) {
            return str.startsWith(UMCommonContent.f4355ar);
        }
        return false;
    }

    /* renamed from: c */
    public void m10212c(String str) {
        String substring = str.substring(0, str.indexOf(95));
        m10210e(substring);
        m10211d(substring);
    }

    private HeaderHelper() {
        this.f4696b = null;
        this.f4697c = null;
    }

    /* renamed from: b */
    public String m10214b() {
        return this.f4696b;
    }

    /* renamed from: a */
    public boolean m10215a(String str) {
        if (!TextUtils.isEmpty(str)) {
            return str.startsWith("a");
        }
        return false;
    }

    /* renamed from: a */
    public String m10217a() {
        return this.f4697c;
    }
}
