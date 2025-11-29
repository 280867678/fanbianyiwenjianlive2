package com.tencent.beacon.base.net.p031a;

import com.tencent.beacon.base.net.NetException;
import com.tencent.beacon.base.net.NetFailure;

/* renamed from: com.tencent.beacon.base.net.a.b */
/* loaded from: classes2.dex */
public interface Callback<T> {
    /* renamed from: a */
    void mo985a(NetFailure eVar);

    /* renamed from: a */
    void mo983a(T t) throws NetException;
}
