package com.trend.lazyinject.lib.ipc;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

/* loaded from: classes2.dex */
public class IPCInvokeHandler implements InvocationHandler {

    /* renamed from: a */
    public Class f33976a;

    /* renamed from: b */
    public LazyInjectIPC f33977b;

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        LazyInjectIPC lazyInjectIPC = this.f33977b;
        if (lazyInjectIPC != null) {
            return lazyInjectIPC.mo7411b(this.f33976a, method.toGenericString(), objArr);
        }
        return null;
    }
}
