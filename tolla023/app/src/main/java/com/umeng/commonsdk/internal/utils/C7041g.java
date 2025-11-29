package com.umeng.commonsdk.internal.utils;

import android.os.Build;
import com.umeng.commonsdk.internal.utils.C7037d;
import java.io.File;

/* renamed from: com.umeng.commonsdk.internal.utils.g */
/* loaded from: classes2.dex */
public class C7041g {
    /* renamed from: a */
    public static boolean m3382a() {
        return m3381b() || m3380c() || m3379d() || m3378e();
    }

    /* renamed from: b */
    private static boolean m3381b() {
        String str = Build.TAGS;
        return str != null && str.contains("test-keys");
    }

    /* renamed from: c */
    private static boolean m3380c() {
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
    private static boolean m3379d() {
        return new C7037d().m3385a(C7037d.EnumC7038a.check_su_binary) != null;
    }

    /* renamed from: e */
    private static boolean m3378e() {
        String[] strArr = {"/bin", "/system/bin/", "/system/xbin/", "/system/sbin/", "/sbin/", "/vendor/bin/", "/su/bin/", "/data/local/xbin/", "/data/local/bin/", "/system/sd/xbin/", "/system/bin/failsafe/", "/data/local/"};
        for (int i = 0; i < 12; i++) {
            String str = strArr[i];
            if (new File(str + "su").exists()) {
                return true;
            }
        }
        return false;
    }
}
