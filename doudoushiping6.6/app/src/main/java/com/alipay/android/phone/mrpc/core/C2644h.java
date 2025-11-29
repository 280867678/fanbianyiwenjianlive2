package com.alipay.android.phone.mrpc.core;

import android.content.Context;

/* renamed from: com.alipay.android.phone.mrpc.core.h */
/* loaded from: classes2.dex */
public final class C2644h extends AbstractC2660w {

    /* renamed from: a */
    private Context f5170a;

    public C2644h(Context context) {
        this.f5170a = context;
    }

    @Override // com.alipay.android.phone.mrpc.core.AbstractC2660w
    /* renamed from: a */
    public final <T> T mo67110a(Class<T> cls, C2632aa aaVar) {
        return (T) new C2661x(new C2645i(this, aaVar)).m67108a(cls);
    }
}
