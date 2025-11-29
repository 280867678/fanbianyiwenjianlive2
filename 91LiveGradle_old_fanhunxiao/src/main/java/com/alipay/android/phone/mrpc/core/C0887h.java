package com.alipay.android.phone.mrpc.core;

import android.content.Context;

/* renamed from: com.alipay.android.phone.mrpc.core.h */
public final class C0887h extends AbstractC0903w {

    /* renamed from: a */
    private Context f790a;

    public C0887h(Context context) {
        this.f790a = context;
    }

    @Override // com.alipay.android.phone.mrpc.core.AbstractC0903w
    /* renamed from: a */
    public final <T> T mo12552a(Class<T> cls, C0875aa aaVar) {
        return (T) new C0904x(new C0888i(this, aaVar)).mo12586a(cls);
    }
}
