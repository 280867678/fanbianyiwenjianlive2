package com.alipay.security.mobile.module.p328c;

import android.os.Environment;
import java.io.File;

/* renamed from: com.alipay.security.mobile.module.c.c */
/* loaded from: classes.dex */
public final class C2665c {
    /* renamed from: a */
    public static String m35233a(String str) {
        try {
            if (!m35234a()) {
                return null;
            }
            File file = new File(Environment.getExternalStorageDirectory().getAbsolutePath(), str);
            if (!file.exists()) {
                return null;
            }
            file.delete();
            return "";
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static boolean m35234a() {
        String externalStorageState = Environment.getExternalStorageState();
        if (externalStorageState == null || externalStorageState.length() <= 0) {
            return false;
        }
        return (externalStorageState.equals("mounted") || externalStorageState.equals("mounted_ro")) && Environment.getExternalStorageDirectory() != null;
    }
}
