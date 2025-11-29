package com.umeng.commonsdk.internal.utils;

import android.os.Build;
import com.umeng.commonsdk.internal.utils.C6668d;
import java.io.File;

/* renamed from: com.umeng.commonsdk.internal.utils.g */
/* loaded from: classes.dex */
public class C6672g {
    /* renamed from: a */
    public static boolean m29013a() {
        return m29014b() || m29015c() || m29016d() || m29017e();
    }

    /* renamed from: b */
    private static boolean m29014b() {
        String str = Build.TAGS;
        return str != null && str.contains("test-keys");
    }

    /* renamed from: c */
    private static boolean m29015c() {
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
    private static boolean m29016d() {
        return new C6668d().mo23961a(C6668d.EnumC6669a.check_su_binary) != null;
    }

    /* renamed from: e */
    private static boolean m29017e() {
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
