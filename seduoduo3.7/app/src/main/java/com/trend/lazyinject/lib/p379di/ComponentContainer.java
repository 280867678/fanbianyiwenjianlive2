package com.trend.lazyinject.lib.p379di;

import com.trend.lazyinject.lib.provider.IProvider;
import java.io.Serializable;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: com.trend.lazyinject.lib.di.ComponentContainer */
/* loaded from: classes2.dex */
public class ComponentContainer implements Serializable {

    /* renamed from: a */
    public Class f33969a;

    /* renamed from: b */
    public Map<Type, IProvider> f33970b = new ConcurrentHashMap();

    /* renamed from: c */
    public Map<String, IProvider> f33971c = new HashMap();

    /* renamed from: d */
    public Map<String, Method> f33972d = new HashMap();

    /* renamed from: a */
    public void m7432a(Class cls) {
        this.f33969a = cls;
    }

    /* renamed from: b */
    public IProvider m7428b(String str) {
        return this.f33971c.get(str);
    }

    /* renamed from: a */
    public void m7429a(Type type, IProvider iProvider) {
        this.f33970b.put(type, iProvider);
        this.f33971c.put(iProvider.mo7406a(), iProvider);
    }

    /* renamed from: a */
    public void m7430a(Method method) {
        this.f33972d.put(method.toGenericString(), method);
    }

    /* renamed from: a */
    public Method m7431a(String str) {
        return this.f33972d.get(str);
    }
}
