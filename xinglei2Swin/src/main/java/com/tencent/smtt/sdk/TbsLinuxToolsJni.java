package com.tencent.smtt.sdk;

import android.content.Context;
import com.tencent.smtt.utils.TbsLog;
import java.io.File;

class TbsLinuxToolsJni {
    private static boolean a;
    private static boolean b;

    public TbsLinuxToolsJni(Context context) {
        a(context);
    }

    private native int ChmodInner(String str, String str2);

    private void a(Context context) {
        synchronized (TbsLinuxToolsJni.class) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("TbsLinuxToolsJni init mbIsInited is ");
            stringBuilder.append(b);
            TbsLog.i("TbsLinuxToolsJni", stringBuilder.toString());
            if (b) {
                return;
            }
            b = true;
            try {
                File file;
                if (TbsShareManager.isThirdPartyApp(context)) {
                    String a = TbsShareManager.a();
                    if (a == null) {
                        a = TbsShareManager.c(context);
                    }
                    file = new File(a);
                } else {
                    file = o.a().q(context);
                }
                if (file != null) {
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append(file.getAbsolutePath());
                    stringBuilder2.append(File.separator);
                    stringBuilder2.append("liblinuxtoolsfortbssdk_jni.so");
                    if (!(new File(stringBuilder2.toString()).exists() || TbsShareManager.isThirdPartyApp(context))) {
                        file = o.a().p(context);
                    }
                    if (file != null) {
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("TbsLinuxToolsJni init tbsSharePath is ");
                        stringBuilder.append(file.getAbsolutePath());
                        TbsLog.i("TbsLinuxToolsJni", stringBuilder.toString());
                        StringBuilder stringBuilder3 = new StringBuilder();
                        stringBuilder3.append(file.getAbsolutePath());
                        stringBuilder3.append(File.separator);
                        stringBuilder3.append("liblinuxtoolsfortbssdk_jni.so");
                        System.load(stringBuilder3.toString());
                        a = true;
                    }
                }
                ChmodInner("/checkChmodeExists", "700");
            } catch (Throwable th) {
                th.printStackTrace();
                a = false;
                stringBuilder = new StringBuilder();
                stringBuilder.append("TbsLinuxToolsJni init error !!! ");
                stringBuilder.append(th.getMessage());
                stringBuilder.append(" ## ");
                stringBuilder.append(th.getCause());
                TbsLog.i("TbsLinuxToolsJni", stringBuilder.toString());
            }
        }
    }

    public int a(String str, String str2) {
        if (a) {
            return ChmodInner(str, str2);
        }
        TbsLog.e("TbsLinuxToolsJni", "jni not loaded!", true);
        return -1;
    }
}
