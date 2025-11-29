package com.tencent.smtt.sdk;

import android.content.Context;
import com.tencent.smtt.utils.TbsLog;
import java.io.File;

/* loaded from: classes2.dex */
public class TbsLinuxToolsJni {

    /* renamed from: a */
    public static boolean f10914a = false;

    /* renamed from: b */
    public static boolean f10915b = false;

    public TbsLinuxToolsJni(Context context) {
        m11929a(context);
    }

    private native int ChmodInner(String str, String str2);

    /* renamed from: a */
    private void m11929a(Context context) {
        File file;
        synchronized (TbsLinuxToolsJni.class) {
            TbsLog.m11334i("TbsLinuxToolsJni", "TbsLinuxToolsJni init mbIsInited is " + f10915b);
            if (!f10915b) {
                f10915b = true;
                if (TbsShareManager.isThirdPartyApp(context)) {
                    String a = TbsShareManager.m11886a();
                    if (a == null) {
                        a = TbsShareManager.m11879c(context);
                    }
                    file = new File(a);
                } else {
                    file = C3741o.m11672a().m11608q(context);
                }
                if (file != null) {
                    if (!new File(file.getAbsolutePath() + File.separator + "liblinuxtoolsfortbssdk_jni.so").exists() && !TbsShareManager.isThirdPartyApp(context)) {
                        file = C3741o.m11672a().m11609p(context);
                    }
                    if (file != null) {
                        TbsLog.m11334i("TbsLinuxToolsJni", "TbsLinuxToolsJni init tbsSharePath is " + file.getAbsolutePath());
                        System.load(file.getAbsolutePath() + File.separator + "liblinuxtoolsfortbssdk_jni.so");
                        f10914a = true;
                    }
                }
                ChmodInner("/checkChmodeExists", "700");
            }
        }
    }

    /* renamed from: a */
    public int m11928a(String str, String str2) {
        if (f10914a) {
            return ChmodInner(str, str2);
        }
        TbsLog.m11335e("TbsLinuxToolsJni", "jni not loaded!", true);
        return -1;
    }
}
