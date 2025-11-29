package com.tencent.smtt.sdk;

import com.tencent.smtt.utils.C4752i;
import java.io.File;
import java.io.InputStream;
import java.util.Map;

@Deprecated
public final class CacheManager {
    @Deprecated
    public static boolean cacheDisabled() {
        C4714w a = C4714w.m2839a();
        if (a != null && a.mo52500b()) {
            return ((Boolean) a.mo52501c().mo52525c()).booleanValue();
        }
        Object a2 = C4752i.m3083a("android.webkit.CacheManager", "cacheDisabled");
        if (a2 == null) {
            return false;
        }
        return ((Boolean) a2).booleanValue();
    }

    public static InputStream getCacheFile(String str, boolean z) {
        C4714w a = C4714w.m2839a();
        if (a == null || !a.mo52500b()) {
            return null;
        }
        return a.mo52501c().mo52505a(str, z);
    }

    public static Object getCacheFile(String str, Map<String, String> map) {
        C4714w a = C4714w.m2839a();
        if (a != null && a.mo52500b()) {
            return a.mo52501c().mo52538g();
        }
        try {
            return C4752i.m3080a(Class.forName("android.webkit.CacheManager"), "getCacheFile", (Class<?>[]) new Class[]{String.class, Map.class}, str, map);
        } catch (Exception unused) {
            return null;
        }
    }

    @Deprecated
    public static File getCacheFileBaseDir() {
        C4714w a = C4714w.m2839a();
        return (File) ((a == null || !a.mo52500b()) ? C4752i.m3083a("android.webkit.CacheManager", "getCacheFileBaseDir") : a.mo52501c().mo52538g());
    }
}
