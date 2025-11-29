package com.tencent.smtt.sdk;

import android.content.Context;
import com.tencent.smtt.utils.TbsLog;
import java.io.File;

/* access modifiers changed from: package-private */
public class TbsLinuxToolsJni {

    /* renamed from: a */
    private static boolean f2259a;

    /* renamed from: b */
    private static boolean f2260b;

    public TbsLinuxToolsJni(Context context) {
        m2373a(context);
    }

    private native int ChmodInner(String str, String str2);

    /* renamed from: a */
    private void m2373a(Context context) {
        File file;
        synchronized (TbsLinuxToolsJni.class) {
            TbsLog.m2975i("TbsLinuxToolsJni", "TbsLinuxToolsJni init mbIsInited is " + f2260b);
            if (!f2260b) {
                f2260b = true;
                try {
                    if (TbsShareManager.isThirdPartyApp(context)) {
                        String a = TbsShareManager.m2419a();
                        if (a == null) {
                            a = TbsShareManager.m2425c(context);
                        }
                        file = new File(a);
                    } else {
                        file = C4678o.m2633a().mo52393q(context);
                    }
                    if (file != null) {
                        if (!new File(file.getAbsolutePath() + File.separator + "liblinuxtoolsfortbssdk_jni.so").exists() && !TbsShareManager.isThirdPartyApp(context)) {
                            file = C4678o.m2633a().mo52392p(context);
                        }
                        if (file != null) {
                            TbsLog.m2975i("TbsLinuxToolsJni", "TbsLinuxToolsJni init tbsSharePath is " + file.getAbsolutePath());
                            System.load(file.getAbsolutePath() + File.separator + "liblinuxtoolsfortbssdk_jni.so");
                            f2259a = true;
                        }
                    }
                    ChmodInner("/checkChmodeExists", "700");
                } catch (Throwable th) {
                    th.printStackTrace();
                    f2259a = false;
                    TbsLog.m2975i("TbsLinuxToolsJni", "TbsLinuxToolsJni init error !!! " + th.getMessage() + " ## " + th.getCause());
                }
            }
        }
    }

    /* renamed from: a */
    public int mo51791a(String str, String str2) {
        if (f2259a) {
            return ChmodInner(str, str2);
        }
        TbsLog.m2974e("TbsLinuxToolsJni", "jni not loaded!", true);
        return -1;
    }
}
