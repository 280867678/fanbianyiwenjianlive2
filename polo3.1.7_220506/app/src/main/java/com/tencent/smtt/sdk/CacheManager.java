package com.tencent.smtt.sdk;

import com.tencent.smtt.utils.C3815i;
import java.io.File;
import java.io.InputStream;
import java.util.Map;

@Deprecated
/* loaded from: classes2.dex */
public final class CacheManager {
    @Deprecated
    public static boolean cacheDisabled() {
        C3777w a = C3777w.m11466a();
        if (a != null && a.m11463b()) {
            return ((Boolean) a.m11461c().m11437c()).booleanValue();
        }
        Object a2 = C3815i.m11236a("android.webkit.CacheManager", "cacheDisabled");
        if (a2 == null) {
            return false;
        }
        return ((Boolean) a2).booleanValue();
    }

    public static InputStream getCacheFile(String str, boolean z) {
        C3777w a = C3777w.m11466a();
        if (a == null || !a.m11463b()) {
            return null;
        }
        return a.m11461c().m11447a(str, z);
    }

    public static Object getCacheFile(String str, Map<String, String> map) {
        C3777w a = C3777w.m11466a();
        if (a != null && a.m11463b()) {
            return a.m11461c().m11424g();
        }
        try {
            return C3815i.m11240a(Class.forName("android.webkit.CacheManager"), "getCacheFile", (Class<?>[]) new Class[]{String.class, Map.class}, str, map);
        } catch (Exception unused) {
            return null;
        }
    }

    @Deprecated
    public static File getCacheFileBaseDir() {
        C3777w a = C3777w.m11466a();
        return (File) ((a == null || !a.m11463b()) ? C3815i.m11236a("android.webkit.CacheManager", "getCacheFileBaseDir") : a.m11461c().m11424g());
    }
}
