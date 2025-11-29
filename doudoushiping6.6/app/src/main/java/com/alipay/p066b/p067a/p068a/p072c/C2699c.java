package com.alipay.p066b.p067a.p068a.p072c;

import android.os.Environment;
import java.io.File;

/* renamed from: com.alipay.b.a.a.c.c */
/* loaded from: classes2.dex */
public final class C2699c {
    /* renamed from: a */
    public static String m66916a(String str) {
        try {
            if (!m66917a()) {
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
    public static boolean m66917a() {
        String externalStorageState = Environment.getExternalStorageState();
        if (externalStorageState == null || externalStorageState.length() <= 0) {
            return false;
        }
        return (externalStorageState.equals("mounted") || externalStorageState.equals("mounted_ro")) && Environment.getExternalStorageDirectory() != null;
    }
}
