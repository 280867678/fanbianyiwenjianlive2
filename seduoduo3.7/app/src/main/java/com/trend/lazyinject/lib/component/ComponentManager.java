package com.trend.lazyinject.lib.component;

import android.text.TextUtils;
import com.trend.lazyinject.annotation.DebugLog;
import com.trend.lazyinject.annotation.Name;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes2.dex */
public class ComponentManager {

    /* renamed from: a */
    public static Map<Class, Object> f33964a = new ConcurrentHashMap();

    /* renamed from: b */
    public static Map<Object, Singletons> f33965b = new ConcurrentHashMap();

    /* renamed from: c */
    public static Map<String, Class> f33966c = new ConcurrentHashMap();

    /* renamed from: a */
    public static <T> void m7433a(Class<T> cls, T t, boolean z) {
        if (cls.isInstance(t)) {
            Name name = (Name) cls.getAnnotation(Name.class);
            if (name == null || TextUtils.isEmpty(name.value())) {
                f33964a.put(cls, t);
                if (z) {
                    f33965b.put(cls, new Singletons());
                    ComponentBuilder.m7436c(cls);
                    return;
                }
                return;
            }
            m7434a(cls, t, name.value());
        }
    }

    /* renamed from: a */
    public static <T> void m7434a(Class cls, T t, String str) {
        if (cls.isInstance(t)) {
            f33964a.put(cls, t);
            f33966c.put(str, cls);
        }
    }

    @DebugLog
    /* renamed from: a */
    public static <T> T m7435a(Class<T> cls) {
        T t = (T) f33964a.get(cls);
        if (t != null) {
            return t;
        }
        synchronized (cls) {
            T t2 = (T) f33964a.get(cls);
            if (t2 == null) {
                Iterator<Object> it = f33964a.values().iterator();
                while (it.hasNext()) {
                    T t3 = (T) it.next();
                    if (cls.isInstance(t3)) {
                        return t3;
                    }
                }
                BuildWrapper a = ComponentBuilder.m7438a(cls);
                if (a != null) {
                    t2 = a.f33959a;
                    if (!a.f33960b) {
                        m7433a((Class) cls, (Object) t2, true);
                    }
                }
            }
            return t2;
        }
    }
}
