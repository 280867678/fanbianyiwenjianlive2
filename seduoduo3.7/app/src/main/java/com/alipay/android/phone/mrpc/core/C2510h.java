package com.alipay.android.phone.mrpc.core;

import android.content.Context;

/* renamed from: com.alipay.android.phone.mrpc.core.h */
/* loaded from: classes.dex */
public final class C2510h extends AbstractC2526w {

    /* renamed from: a */
    public Context f8641a;

    public C2510h(Context context) {
        this.f8641a = context;
    }

    @Override // com.alipay.android.phone.mrpc.core.AbstractC2526w
    /* renamed from: a */
    public final <T> T mo35827a(Class<T> cls, C2498aa aaVar) {
        return (T) new C2527x(new C2511i(this, aaVar)).m35825a(cls);
    }
}
