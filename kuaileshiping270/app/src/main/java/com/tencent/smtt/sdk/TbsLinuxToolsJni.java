package com.tencent.smtt.sdk;

import android.content.Context;
import com.tencent.smtt.utils.TbsLog;
import java.io.File;

/* loaded from: classes4.dex */
public class TbsLinuxToolsJni {

    /* renamed from: a */
    public static boolean f1478a;

    /* renamed from: b */
    public static boolean f1479b;

    public TbsLinuxToolsJni(Context context) {
        m841a(context);
    }

    private native int ChmodInner(String str, String str2);

    /* renamed from: a */
    private void m841a(Context context) {
        synchronized (TbsLinuxToolsJni.class) {
            TbsLog.m215i("TbsLinuxToolsJni", "TbsLinuxToolsJni init mbIsInited is " + f1479b);
            if (!f1479b) {
                f1479b = true;
                File file = TbsShareManager.isThirdPartyApp(context) ? new File(TbsShareManager.m798a()) : C2626p.m563a().m497r(context);
                if (file != null) {
                    if (!new File(file.getAbsolutePath() + File.separator + "liblinuxtoolsfortbssdk_jni.so").exists() && !TbsShareManager.isThirdPartyApp(context)) {
                        file = C2626p.m563a().m498q(context);
                    }
                    if (file != null) {
                        TbsLog.m215i("TbsLinuxToolsJni", "TbsLinuxToolsJni init tbsSharePath is " + file.getAbsolutePath());
                        System.load(file.getAbsolutePath() + File.separator + "liblinuxtoolsfortbssdk_jni.so");
                        f1478a = true;
                    }
                }
                ChmodInner("/checkChmodeExists", "700");
            }
        }
    }

    /* renamed from: a */
    public int m840a(String str, String str2) {
        if (f1478a) {
            return ChmodInner(str, str2);
        }
        TbsLog.m216e("TbsLinuxToolsJni", "jni not loaded!", true);
        return -1;
    }
}
