package com.wasai.apk.p429d;

import android.app.Application;
import android.text.TextUtils;
import com.tencent.bugly.crashreport.CrashReport;
import com.wasai.apk.base.AppManager;

/* renamed from: com.wasai.apk.d.l */
/* loaded from: classes2.dex */
public class NasiBugly {
    /* renamed from: a */
    public static void m4378a(Throwable th) {
        CrashReport.postCatchedException(th);
    }

    /* renamed from: a */
    public static void m4380a(Application application) {
        CrashReport.initCrashReport(application, "de5dc635af", true);
    }

    /* renamed from: a */
    public static void m4379a(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            CrashReport.putUserData(AppManager.m4489h(), str, str2);
        }
    }
}
