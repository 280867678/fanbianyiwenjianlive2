package com.tencent.smtt.sdk;

import android.content.Context;
import com.tencent.smtt.utils.TbsLog;
import java.io.File;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes9.dex */
public class TbsLinuxToolsJni {

    /* renamed from: a */
    private static boolean f3509a = false;

    /* renamed from: b */
    private static boolean f3510b = false;

    public TbsLinuxToolsJni(Context context) {
        m989a(context);
    }

    private native int ChmodInner(String str, String str2);

    /* renamed from: a */
    private void m989a(Context context) {
        File file;
        synchronized (TbsLinuxToolsJni.class) {
            TbsLog.m394i("TbsLinuxToolsJni", "TbsLinuxToolsJni init mbIsInited is " + f3510b);
            if (!f3510b) {
                f3510b = true;
                if (TbsShareManager.isThirdPartyApp(context)) {
                    String a = TbsShareManager.m946a();
                    if (a == null) {
                        a = TbsShareManager.m939c(context);
                    }
                    file = new File(a);
                } else {
                    file = C8579o.m732a().m668q(context);
                }
                if (file != null) {
                    if (!new File(file.getAbsolutePath() + File.separator + "liblinuxtoolsfortbssdk_jni.so").exists() && !TbsShareManager.isThirdPartyApp(context)) {
                        file = C8579o.m732a().m669p(context);
                    }
                    if (file != null) {
                        TbsLog.m394i("TbsLinuxToolsJni", "TbsLinuxToolsJni init tbsSharePath is " + file.getAbsolutePath());
                        System.load(file.getAbsolutePath() + File.separator + "liblinuxtoolsfortbssdk_jni.so");
                        f3509a = true;
                    }
                }
                ChmodInner("/checkChmodeExists", "700");
            }
        }
    }

    /* renamed from: a */
    public int m988a(String str, String str2) {
        if (f3509a) {
            return ChmodInner(str, str2);
        }
        TbsLog.m395e("TbsLinuxToolsJni", "jni not loaded!", true);
        return -1;
    }
}
