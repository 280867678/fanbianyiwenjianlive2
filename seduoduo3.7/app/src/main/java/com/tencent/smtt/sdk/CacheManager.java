package com.tencent.smtt.sdk;

import com.tencent.smtt.utils.C4902i;
import java.io.File;
import java.io.InputStream;
import java.util.Map;

/* loaded from: classes2.dex */
public final class CacheManager {
    @Deprecated
    public static boolean cacheDisabled() {
        C4851u a = C4851u.m7803a();
        if (a != null && a.m7800b()) {
            return ((Boolean) a.m7798c().m7715c()).booleanValue();
        }
        Object a2 = C4902i.m7517a("android.webkit.CacheManager", "cacheDisabled");
        if (a2 == null) {
            return false;
        }
        return ((Boolean) a2).booleanValue();
    }

    public static InputStream getCacheFile(String str, boolean z) {
        C4851u a = C4851u.m7803a();
        if (a == null || !a.m7800b()) {
            return null;
        }
        return a.m7798c().m7725a(str, z);
    }

    public static Object getCacheFile(String str, Map<String, String> map) {
        C4851u a = C4851u.m7803a();
        if (a != null && a.m7800b()) {
            return a.m7798c().m7702g();
        }
        try {
            return C4902i.m7521a(Class.forName("android.webkit.CacheManager"), "getCacheFile", (Class<?>[]) new Class[]{String.class, Map.class}, str, map);
        } catch (Exception unused) {
            return null;
        }
    }

    @Deprecated
    public static File getCacheFileBaseDir() {
        C4851u a = C4851u.m7803a();
        return (File) ((a == null || !a.m7800b()) ? C4902i.m7517a("android.webkit.CacheManager", "getCacheFileBaseDir") : a.m7798c().m7702g());
    }
}
