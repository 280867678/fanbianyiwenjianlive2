package com.tencent.smtt.sdk;

import android.content.Context;
import com.tencent.smtt.utils.TbsLog;
import java.io.File;

/* loaded from: classes2.dex */
public class TbsLinuxToolsJni {

    /* renamed from: a */
    public static boolean f33329a;

    /* renamed from: b */
    public static boolean f33330b;

    public TbsLinuxToolsJni(Context context) {
        m8150a(context);
    }

    private native int ChmodInner(String str, String str2);

    /* renamed from: a */
    private void m8150a(Context context) {
        File file;
        synchronized (TbsLinuxToolsJni.class) {
            TbsLog.m7612i("TbsLinuxToolsJni", "TbsLinuxToolsJni init mbIsInited is " + f33330b);
            if (!f33330b) {
                f33330b = true;
                if (TbsShareManager.isThirdPartyApp(context)) {
                    String a = TbsShareManager.m8107a();
                    if (a == null) {
                        a = TbsShareManager.m8100c(context);
                    }
                    file = new File(a);
                } else {
                    file = C4828m.m7949a().m7885q(context);
                }
                if (file != null) {
                    if (!new File(file.getAbsolutePath() + File.separator + "liblinuxtoolsfortbssdk_jni.so").exists() && !TbsShareManager.isThirdPartyApp(context)) {
                        file = C4828m.m7949a().m7886p(context);
                    }
                    if (file != null) {
                        TbsLog.m7612i("TbsLinuxToolsJni", "TbsLinuxToolsJni init tbsSharePath is " + file.getAbsolutePath());
                        System.load(file.getAbsolutePath() + File.separator + "liblinuxtoolsfortbssdk_jni.so");
                        f33329a = true;
                    }
                }
                ChmodInner("/checkChmodeExists", "700");
            }
        }
    }

    /* renamed from: a */
    public int m8149a(String str, String str2) {
        if (f33329a) {
            return ChmodInner(str, str2);
        }
        TbsLog.m7613e("TbsLinuxToolsJni", "jni not loaded!", true);
        return -1;
    }
}
