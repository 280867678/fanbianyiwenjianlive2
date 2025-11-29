package com.tencent.smtt.sdk;

import android.content.Context;
import com.tencent.smtt.utils.TbsLog;
import java.io.File;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public class TbsLinuxToolsJni {

    /* renamed from: a */
    private static boolean f45966a;

    /* renamed from: b */
    private static boolean f45967b;

    public TbsLinuxToolsJni(Context context) {
        m27190a(context);
    }

    private native int ChmodInner(String str, String str2);

    /* renamed from: a */
    private void m27190a(Context context) {
        File file;
        synchronized (TbsLinuxToolsJni.class) {
            TbsLog.m26595i("TbsLinuxToolsJni", "TbsLinuxToolsJni init mbIsInited is " + f45967b);
            if (!f45967b) {
                f45967b = true;
                if (TbsShareManager.isThirdPartyApp(context)) {
                    String a = TbsShareManager.m27147a();
                    if (a == null) {
                        a = TbsShareManager.m27140c(context);
                    }
                    file = new File(a);
                } else {
                    file = C13217o.m26933a().m26869q(context);
                }
                if (file != null) {
                    if (!new File(file.getAbsolutePath() + File.separator + "liblinuxtoolsfortbssdk_jni.so").exists() && !TbsShareManager.isThirdPartyApp(context)) {
                        file = C13217o.m26933a().m26870p(context);
                    }
                    if (file != null) {
                        TbsLog.m26595i("TbsLinuxToolsJni", "TbsLinuxToolsJni init tbsSharePath is " + file.getAbsolutePath());
                        System.load(file.getAbsolutePath() + File.separator + "liblinuxtoolsfortbssdk_jni.so");
                        f45966a = true;
                    }
                }
                ChmodInner("/checkChmodeExists", "700");
            }
        }
    }

    /* renamed from: a */
    public int m27189a(String str, String str2) {
        if (f45966a) {
            return ChmodInner(str, str2);
        }
        TbsLog.m26596e("TbsLinuxToolsJni", "jni not loaded!", true);
        return -1;
    }
}
