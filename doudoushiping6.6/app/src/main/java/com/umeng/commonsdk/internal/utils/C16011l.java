package com.umeng.commonsdk.internal.utils;

import android.os.Build;
import com.umeng.commonsdk.internal.utils.C15995e;
import java.io.File;

/* renamed from: com.umeng.commonsdk.internal.utils.l */
/* loaded from: classes5.dex */
public class C16011l {
    /* renamed from: a */
    public static boolean m24509a() {
        return m24508b() || m24507c() || m24506d() || m24505e();
    }

    /* renamed from: b */
    private static boolean m24508b() {
        String str = Build.TAGS;
        return str != null && str.contains("test-keys");
    }

    /* renamed from: c */
    private static boolean m24507c() {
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
    private static boolean m24506d() {
        return new C15995e().m24578a(C15995e.EnumC15996a.check_su_binary) != null;
    }

    /* renamed from: e */
    private static boolean m24505e() {
        String[] strArr;
        for (String str : new String[]{"/bin", "/system/bin/", "/system/xbin/", "/system/sbin/", "/sbin/", "/vendor/bin/", "/su/bin/", "/data/local/xbin/", "/data/local/bin/", "/system/sd/xbin/", "/system/bin/failsafe/", "/data/local/"}) {
            if (new File(str + "su").exists()) {
                return true;
            }
        }
        return false;
    }
}
