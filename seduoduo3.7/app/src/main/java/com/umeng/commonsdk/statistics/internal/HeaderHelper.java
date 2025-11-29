package com.umeng.commonsdk.statistics.internal;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.statistics.common.HelperUtils;
import com.umeng.commonsdk.utils.UMUtils;

/* renamed from: com.umeng.commonsdk.statistics.internal.a */
/* loaded from: classes2.dex */
public class HeaderHelper {

    /* renamed from: a */
    public static Context f34864a;

    /* renamed from: b */
    public String f34865b;

    /* renamed from: c */
    public String f34866c;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: HeaderHelper.java */
    /* renamed from: com.umeng.commonsdk.statistics.internal.a$a */
    /* loaded from: classes2.dex */
    public static class C5071a {

        /* renamed from: a */
        public static final HeaderHelper f34867a = new HeaderHelper();
    }

    /* renamed from: a */
    public static HeaderHelper m6508a(Context context) {
        if (f34864a == null && context != null) {
            f34864a = context.getApplicationContext();
        }
        return C5071a.f34867a;
    }

    /* renamed from: b */
    public boolean m6505b(String str) {
        if (!TextUtils.isEmpty(str)) {
            return str.startsWith("t");
        }
        return false;
    }

    /* renamed from: c */
    public void m6504c(String str) {
        String substring = str.substring(0, str.indexOf(95));
        m6502e(substring);
        m6503d(substring);
    }

    /* renamed from: d */
    public final void m6503d(String str) {
        try {
            String replaceAll = str.replaceAll("&=", " ").replaceAll("&&", " ").replaceAll("==", "/");
            this.f34865b = replaceAll + "/Android/" + Build.DISPLAY + "/" + Build.MODEL + "/" + Build.VERSION.RELEASE + " " + HelperUtils.m6634c(UMUtils.m6325c(f34864a));
        } catch (Throwable th) {
            UMCrashManager.m7016a(f34864a, th);
        }
    }

    /* renamed from: e */
    public final void m6502e(String str) {
        try {
            String str2 = str.split("&&")[0];
            if (!TextUtils.isEmpty(str2)) {
                String[] split = str2.split("&=");
                StringBuilder sb = new StringBuilder();
                sb.append("ut/");
                for (String str3 : split) {
                    if (!TextUtils.isEmpty(str3)) {
                        String substring = str3.substring(0, 2);
                        if (substring.endsWith("=")) {
                            substring = substring.replace("=", "");
                        }
                        sb.append(substring);
                    }
                }
                this.f34866c = sb.toString();
            }
        } catch (Throwable th) {
            UMCrashManager.m7016a(f34864a, th);
        }
    }

    public HeaderHelper() {
        this.f34865b = null;
        this.f34866c = null;
    }

    /* renamed from: b */
    public String m6506b() {
        return this.f34865b;
    }

    /* renamed from: a */
    public boolean m6507a(String str) {
        if (!TextUtils.isEmpty(str)) {
            return str.startsWith("a");
        }
        return false;
    }

    /* renamed from: a */
    public String m6509a() {
        return this.f34866c;
    }
}
