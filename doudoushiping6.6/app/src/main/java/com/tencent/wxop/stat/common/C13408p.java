package com.tencent.wxop.stat.common;

import java.io.File;

/* renamed from: com.tencent.wxop.stat.common.p */
/* loaded from: classes5.dex */
class C13408p {

    /* renamed from: a */
    private static int f46926a = -1;

    /* renamed from: a */
    public static boolean m26207a() {
        int i = f46926a;
        if (i == 1) {
            return true;
        }
        if (i == 0) {
            return false;
        }
        String[] strArr = {"/bin", "/system/bin/", "/system/xbin/", "/system/sbin/", "/sbin/", "/vendor/bin/"};
        for (int i2 = 0; i2 < 6; i2++) {
            try {
                if (new File(strArr[i2] + "su").exists()) {
                    f46926a = 1;
                    return true;
                }
            } catch (Exception unused) {
            }
        }
        f46926a = 0;
        return false;
    }
}
