package com.trend.lazyinject.lib.ipc;

import android.text.TextUtils;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes2.dex */
public class InjectIPCClientManager {

    /* renamed from: a */
    public static Map<String, LazyInjectIPC> f33980a = new ConcurrentHashMap();

    /* renamed from: b */
    public static Map<Class, String> f33981b = new ConcurrentHashMap();

    /* renamed from: a */
    public static LazyInjectIPC m7416a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        LazyInjectIPC lazyInjectIPC = f33980a.get(str);
        if (lazyInjectIPC != null) {
            return lazyInjectIPC;
        }
        synchronized (str.intern()) {
            LazyInjectIPC lazyInjectIPC2 = f33980a.get(str);
            if (lazyInjectIPC2 != null) {
                return lazyInjectIPC2;
            }
            InjectIPCProviderClient injectIPCProviderClient = new InjectIPCProviderClient(str);
            f33980a.put(str, injectIPCProviderClient);
            return injectIPCProviderClient;
        }
    }

    /* renamed from: b */
    public static String m7415b(Class cls) {
        return f33981b.get(cls);
    }

    /* renamed from: a */
    public static LazyInjectIPC m7417a(Class cls) {
        return m7416a(m7415b(cls));
    }
}
