package com.alipay.android.phone.mrpc.core;

import android.content.Context;

/* renamed from: com.alipay.android.phone.mrpc.core.h */
/* loaded from: classes.dex */
public final class C1347h extends AbstractC1363w {

    /* renamed from: a */
    private Context f9398a;

    public C1347h(Context context) {
        this.f9398a = context;
    }

    @Override // com.alipay.android.phone.mrpc.core.AbstractC1363w
    /* renamed from: a */
    public final <T> T mo29220a(Class<T> cls, C1335aa aaVar) {
        return (T) new C1364x(new C1348i(this, aaVar)).m29218a(cls);
    }
}
