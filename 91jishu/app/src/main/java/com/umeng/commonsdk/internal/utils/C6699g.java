package com.umeng.commonsdk.internal.utils;

import android.os.Build;
import com.umeng.commonsdk.internal.utils.C6695d;
import java.io.File;

/* renamed from: com.umeng.commonsdk.internal.utils.g */
/* loaded from: classes.dex */
public class C6699g {
    /* renamed from: a */
    public static boolean m3253a() {
        return m3252b() || m3251c() || m3250d() || m3249e();
    }

    /* renamed from: b */
    private static boolean m3252b() {
        String str = Build.TAGS;
        return str != null && str.contains("test-keys");
    }

    /* renamed from: c */
    private static boolean m3251c() {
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
    private static boolean m3250d() {
        return new C6695d().m3256a(C6695d.EnumC6696a.check_su_binary) != null;
    }

    /* renamed from: e */
    private static boolean m3249e() {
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
