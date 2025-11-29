package com.kwad.sdk.core.config;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class b {

    /* renamed from: a */
    public static final Map<String, Set<com.kwad.sdk.core.config.item.b>> f3168a = new ConcurrentHashMap();

    /* renamed from: b */
    private static SharedPreferences f3169b = null;

    private static Set<com.kwad.sdk.core.config.item.b> a(String str) {
        if (!TextUtils.isEmpty(str)) {
            return f3168a.get(str);
        }
        return null;
    }

    public static void a(Context context, com.kwad.sdk.core.config.item.b bVar) {
        SharedPreferences c;
        if (bVar == null || (c = c(context)) == null) {
            return;
        }
        try {
            bVar.a(c);
        } catch (Exception e) {
            com.kwad.sdk.core.d.b.b(e);
        }
    }

    private static void a(SharedPreferences.Editor editor) {
        if (editor != null) {
            for (String str : f3168a.keySet()) {
                Set<com.kwad.sdk.core.config.item.b> set = f3168a.get(str);
                if (set != null && !set.isEmpty()) {
                    for (com.kwad.sdk.core.config.item.b bVar : set) {
                        if (bVar != null) {
                            bVar.a(editor);
                        }
                    }
                }
            }
        }
    }

    private static void a(SharedPreferences sharedPreferences) {
        if (sharedPreferences != null) {
            for (String str : f3168a.keySet()) {
                Set<com.kwad.sdk.core.config.item.b> set = f3168a.get(str);
                if (set != null && !set.isEmpty()) {
                    for (com.kwad.sdk.core.config.item.b bVar : set) {
                        if (bVar != null) {
                            try {
                                bVar.a(sharedPreferences);
                            } catch (Exception e) {
                                com.kwad.sdk.core.d.b.b(e);
                            }
                        }
                    }
                }
            }
        }
    }

    public static <T> void a(com.kwad.sdk.core.config.item.b<T> bVar) {
        String a2 = bVar.a();
        if (TextUtils.isEmpty(a2)) {
            return;
        }
        Set<com.kwad.sdk.core.config.item.b> a3 = a(a2);
        if (a3 == null) {
            a3 = new CopyOnWriteArraySet<>();
            f3168a.put(a2, a3);
        }
        a3.add(bVar);
    }

    public static void a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        for (String str : f3168a.keySet()) {
            Set<com.kwad.sdk.core.config.item.b> set = f3168a.get(str);
            if (set != null && !set.isEmpty() && jSONObject.has(str)) {
                for (com.kwad.sdk.core.config.item.b bVar : set) {
                    if (bVar != null) {
                        bVar.a(jSONObject);
                    }
                }
            }
        }
    }

    public static synchronized boolean a(Context context) {
        synchronized (b.class) {
            SharedPreferences c = c(context);
            if (c != null) {
                SharedPreferences.Editor edit = c.edit();
                a(edit);
                return edit.commit();
            }
            return false;
        }
    }

    public static synchronized void b(Context context) {
        synchronized (b.class) {
            SharedPreferences c = c(context);
            if (c != null) {
                a(c);
            }
        }
    }

    private static SharedPreferences c(Context context) {
        if (f3169b == null && context != null) {
            f3169b = context.getSharedPreferences("ksadsdk_config", 0);
        }
        return f3169b;
    }
}
