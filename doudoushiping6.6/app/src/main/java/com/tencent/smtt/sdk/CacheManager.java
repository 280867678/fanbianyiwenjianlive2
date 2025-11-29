package com.tencent.smtt.sdk;

import com.tencent.smtt.utils.C13291i;
import java.io.File;
import java.io.InputStream;
import java.util.Map;

@Deprecated
/* loaded from: classes5.dex */
public final class CacheManager {
    @Deprecated
    public static boolean cacheDisabled() {
        C13253w a = C13253w.m26727a();
        if (a != null && a.m26724b()) {
            return ((Boolean) a.m26722c().m26698c()).booleanValue();
        }
        Object a2 = C13291i.m26497a("android.webkit.CacheManager", "cacheDisabled");
        if (a2 == null) {
            return false;
        }
        return ((Boolean) a2).booleanValue();
    }

    public static InputStream getCacheFile(String str, boolean z) {
        C13253w a = C13253w.m26727a();
        if (a == null || !a.m26724b()) {
            return null;
        }
        return a.m26722c().m26708a(str, z);
    }

    public static Object getCacheFile(String str, Map<String, String> map) {
        C13253w a = C13253w.m26727a();
        if (a != null && a.m26724b()) {
            return a.m26722c().m26685g();
        }
        try {
            return C13291i.m26501a(Class.forName("android.webkit.CacheManager"), "getCacheFile", (Class<?>[]) new Class[]{String.class, Map.class}, str, map);
        } catch (Exception unused) {
            return null;
        }
    }

    @Deprecated
    public static File getCacheFileBaseDir() {
        C13253w a = C13253w.m26727a();
        return (File) ((a == null || !a.m26724b()) ? C13291i.m26497a("android.webkit.CacheManager", "getCacheFileBaseDir") : a.m26722c().m26685g());
    }
}
