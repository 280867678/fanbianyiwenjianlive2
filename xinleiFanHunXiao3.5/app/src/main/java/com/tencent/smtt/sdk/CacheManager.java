package com.tencent.smtt.sdk;

import com.tencent.smtt.utils.C8653i;
import java.io.File;
import java.io.InputStream;
import java.util.Map;

@Deprecated
/* loaded from: classes9.dex */
public final class CacheManager {
    @Deprecated
    public static boolean cacheDisabled() {
        C8615w a = C8615w.m526a();
        if (a != null && a.m523b()) {
            return ((Boolean) a.m521c().m497c()).booleanValue();
        }
        Object a2 = C8653i.m296a("android.webkit.CacheManager", "cacheDisabled");
        if (a2 == null) {
            return false;
        }
        return ((Boolean) a2).booleanValue();
    }

    public static InputStream getCacheFile(String str, boolean z) {
        C8615w a = C8615w.m526a();
        if (a == null || !a.m523b()) {
            return null;
        }
        return a.m521c().m507a(str, z);
    }

    public static Object getCacheFile(String str, Map<String, String> map) {
        C8615w a = C8615w.m526a();
        if (a != null && a.m523b()) {
            return a.m521c().m484g();
        }
        try {
            return C8653i.m300a(Class.forName("android.webkit.CacheManager"), "getCacheFile", (Class<?>[]) new Class[]{String.class, Map.class}, str, map);
        } catch (Exception unused) {
            return null;
        }
    }

    @Deprecated
    public static File getCacheFileBaseDir() {
        C8615w a = C8615w.m526a();
        return (File) ((a == null || !a.m523b()) ? C8653i.m296a("android.webkit.CacheManager", "getCacheFileBaseDir") : a.m521c().m484g());
    }
}
