package com.alipay.android.phone.mrpc.core;

import android.content.Context;

/* renamed from: com.alipay.android.phone.mrpc.core.h */
/* loaded from: classes.dex */
public final class C0933h extends AbstractC0949w {

    /* renamed from: a */
    private Context f123a;

    public C0933h(Context context) {
        this.f123a = context;
    }

    @Override // com.alipay.android.phone.mrpc.core.AbstractC0949w
    /* renamed from: a */
    public final <T> T mo2543a(Class<T> cls, C0921aa aaVar) {
        return (T) new C0950x(new C0934i(this, aaVar)).m2541a(cls);
    }
}
