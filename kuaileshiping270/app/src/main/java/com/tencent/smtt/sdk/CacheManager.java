package com.tencent.smtt.sdk;

import com.tencent.smtt.utils.C2705i;
import java.io.File;
import java.io.InputStream;
import java.util.Map;

@Deprecated
/* loaded from: classes4.dex */
public final class CacheManager {
    @Deprecated
    public static boolean cacheDisabled() {
        C2661x a = C2661x.m354a();
        if (a != null && a.m351b()) {
            return ((Boolean) a.m349c().m325c()).booleanValue();
        }
        Object a2 = C2705i.m110a("android.webkit.CacheManager", "cacheDisabled");
        if (a2 == null) {
            return false;
        }
        return ((Boolean) a2).booleanValue();
    }

    public static InputStream getCacheFile(String str, boolean z) {
        C2661x a = C2661x.m354a();
        if (a == null || !a.m351b()) {
            return null;
        }
        return a.m349c().m335a(str, z);
    }

    public static Object getCacheFile(String str, Map<String, String> map) {
        C2661x a = C2661x.m354a();
        if (a != null && a.m351b()) {
            return a.m349c().m312g();
        }
        try {
            return C2705i.m114a(Class.forName("android.webkit.CacheManager"), "getCacheFile", (Class<?>[]) new Class[]{String.class, Map.class}, str, map);
        } catch (Exception unused) {
            return null;
        }
    }

    @Deprecated
    public static File getCacheFileBaseDir() {
        C2661x a = C2661x.m354a();
        return (File) ((a == null || !a.m351b()) ? C2705i.m110a("android.webkit.CacheManager", "getCacheFileBaseDir") : a.m349c().m312g());
    }
}
