package com.alipay.p188b.p189a.p190a.p194c;

import android.os.Environment;
import java.io.File;

/* renamed from: com.alipay.b.a.a.c.c */
/* loaded from: classes.dex */
public final class C1842c {
    /* renamed from: a */
    public static String m16527a(String str) {
        try {
            if (!m16528a()) {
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
    public static boolean m16528a() {
        String externalStorageState = Environment.getExternalStorageState();
        if (externalStorageState == null || externalStorageState.length() <= 0) {
            return false;
        }
        return (externalStorageState.equals("mounted") || externalStorageState.equals("mounted_ro")) && Environment.getExternalStorageDirectory() != null;
    }
}
