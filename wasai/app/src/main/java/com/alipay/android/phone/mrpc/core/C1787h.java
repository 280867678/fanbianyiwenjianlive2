package com.alipay.android.phone.mrpc.core;

import android.content.Context;

/* renamed from: com.alipay.android.phone.mrpc.core.h */
/* loaded from: classes.dex */
public final class C1787h extends AbstractC1803w {

    /* renamed from: a */
    private Context f7992a;

    public C1787h(Context context) {
        this.f7992a = context;
    }

    @Override // com.alipay.android.phone.mrpc.core.AbstractC1803w
    /* renamed from: a */
    public final <T> T mo16735a(Class<T> cls, C1775aa aaVar) {
        return (T) new C1804x(new C1788i(this, aaVar)).m16733a(cls);
    }
}
