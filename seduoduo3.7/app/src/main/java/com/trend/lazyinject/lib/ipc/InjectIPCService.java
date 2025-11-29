package com.trend.lazyinject.lib.ipc;

import com.trend.lazyinject.lib.p379di.DIImpl;

/* loaded from: classes2.dex */
public class InjectIPCService implements LazyInjectIPC {
    @Override // com.trend.lazyinject.lib.ipc.LazyInjectIPC
    /* renamed from: a */
    public Object mo7412a(Class cls, String str, Object[] objArr) {
        return DIImpl.m7423b(cls, str, objArr);
    }

    @Override // com.trend.lazyinject.lib.ipc.LazyInjectIPC
    /* renamed from: b */
    public Object mo7411b(Class cls, String str, Object[] objArr) {
        return DIImpl.m7426a(cls, str, objArr);
    }
}
