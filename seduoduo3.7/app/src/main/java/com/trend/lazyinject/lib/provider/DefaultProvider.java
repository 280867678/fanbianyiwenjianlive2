package com.trend.lazyinject.lib.provider;

import com.trend.lazyinject.lib.ipc.InjectIPCClientManager;
import com.trend.lazyinject.lib.ipc.LazyInjectIPC;
import java.lang.reflect.Method;

/* loaded from: classes2.dex */
public class DefaultProvider implements IProvider {

    /* renamed from: a */
    public Method f33990a;

    /* renamed from: b */
    public Class f33991b;

    /* renamed from: c */
    public boolean f33992c;

    /* renamed from: d */
    public volatile boolean f33993d = false;

    public DefaultProvider(Class cls, Method method) {
        this.f33991b = cls;
        this.f33990a = method;
    }

    @Override // com.trend.lazyinject.lib.provider.IProvider
    /* renamed from: a */
    public Object mo7405a(Object obj, Object... objArr) throws Throwable {
        return m7407b(obj, objArr);
    }

    /* renamed from: b */
    public Object m7407b(Object obj, Object... objArr) throws Throwable {
        if (m7408b()) {
            LazyInjectIPC a = InjectIPCClientManager.m7417a(this.f33991b);
            if (a == null) {
                return null;
            }
            return a.mo7412a(this.f33991b, mo7406a(), objArr);
        } else if (objArr == null) {
            return this.f33990a.invoke(obj, new Object[0]);
        } else {
            return this.f33990a.invoke(obj, objArr);
        }
    }

    @Override // com.trend.lazyinject.lib.provider.IProvider
    /* renamed from: a */
    public void mo7404a(boolean z) {
        this.f33992c = z;
    }

    @Override // com.trend.lazyinject.lib.provider.IProvider
    /* renamed from: a */
    public String mo7406a() {
        return this.f33990a.toGenericString();
    }

    /* renamed from: b */
    public boolean m7408b() {
        return this.f33993d;
    }
}
