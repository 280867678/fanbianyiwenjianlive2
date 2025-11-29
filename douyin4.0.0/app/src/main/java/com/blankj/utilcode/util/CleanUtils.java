package com.blankj.utilcode.util;

import android.os.Environment;
import java.io.File;

/* renamed from: com.blankj.utilcode.util.m */
/* loaded from: classes.dex */
public final class CleanUtils {
    private CleanUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static boolean m29205a() {
        return UtilsBridge.m29893c(C1973bg.m29992a().getCacheDir());
    }

    /* renamed from: b */
    public static boolean m29203b() {
        return UtilsBridge.m29893c(C1973bg.m29992a().getFilesDir());
    }

    /* renamed from: c */
    public static boolean m29201c() {
        return UtilsBridge.m29893c(new File(C1973bg.m29992a().getFilesDir().getParent(), "databases"));
    }

    /* renamed from: a */
    public static boolean m29204a(String str) {
        return C1973bg.m29992a().deleteDatabase(str);
    }

    /* renamed from: d */
    public static boolean m29200d() {
        return UtilsBridge.m29893c(new File(C1973bg.m29992a().getFilesDir().getParent(), "shared_prefs"));
    }

    /* renamed from: e */
    public static boolean m29199e() {
        return "mounted".equals(Environment.getExternalStorageState()) && UtilsBridge.m29893c(C1973bg.m29992a().getExternalCacheDir());
    }

    /* renamed from: b */
    public static boolean m29202b(String str) {
        return UtilsBridge.m29893c(UtilsBridge.m29878f(str));
    }
}
