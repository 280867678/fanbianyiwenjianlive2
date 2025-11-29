package com.alipay.android.phone.mrpc.core;

import android.content.Context;

/* renamed from: com.alipay.android.phone.mrpc.core.h */
/* loaded from: classes.dex */
public final class C1559h extends AbstractC1575w {

    /* renamed from: a */
    private Context f10928a;

    public C1559h(Context context) {
        this.f10928a = context;
    }

    @Override // com.alipay.android.phone.mrpc.core.AbstractC1575w
    /* renamed from: a */
    public final <T> T mo33064a(Class<T> cls, C1547aa aaVar) {
        return (T) new C1576x(new C1560i(this, aaVar)).m33062a(cls);
    }
}
