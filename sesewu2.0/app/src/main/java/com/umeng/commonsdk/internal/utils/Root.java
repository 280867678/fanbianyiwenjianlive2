package com.umeng.commonsdk.internal.utils;

import android.os.Build;
import com.umeng.commonsdk.internal.utils.ExecShell;
import java.io.File;
import tencent.p583s1.outline;

/* renamed from: com.umeng.commonsdk.internal.utils.h */
/* loaded from: classes.dex */
public class Root {
    /* renamed from: a */
    public static boolean m10836a() {
        return m10835b() || m10834c() || m10833d() || m10832e();
    }

    /* renamed from: b */
    private static boolean m10835b() {
        String str = Build.TAGS;
        return str != null && str.contains("test-keys");
    }

    /* renamed from: c */
    private static boolean m10834c() {
        try {
            if (new File("/system/app/Superuser.apk").exists()) {
                return true;
            }
        } catch (Exception unused) {
        }
        try {
            return new File("/system/app/Kinguser.apk").exists();
        } catch (Exception unused2) {
            return false;
        }
    }

    /* renamed from: d */
    private static boolean m10833d() {
        return new ExecShell().m10849a(ExecShell.EnumC0684a.check_su_binary) != null;
    }

    /* renamed from: e */
    private static boolean m10832e() {
        String[] strArr = {"/bin", "/system/bin/", "/system/xbin/", "/system/sbin/", "/sbin/", "/vendor/bin/", "/su/bin/", "/data/local/xbin/", "/data/local/bin/", "/system/sd/xbin/", "/system/bin/failsafe/", "/data/local/"};
        for (int i = 0; i < 12; i++) {
            if (new File(outline.m3662D(strArr[i], "su")).exists()) {
                return true;
            }
        }
        return false;
    }
}
