package com.crashlytics.android.core;

import io.fabric.sdk.android.services.network.AbstractC17693e;
import java.io.InputStream;

/* renamed from: com.crashlytics.android.core.r */
/* loaded from: classes2.dex */
class C4298r implements AbstractC17693e {

    /* renamed from: b */
    private final AbstractC4199aj f12575b;

    @Override // io.fabric.sdk.android.services.network.AbstractC17693e
    /* renamed from: d */
    public long mo17490d() {
        return -1L;
    }

    public C4298r(AbstractC4199aj ajVar) {
        this.f12575b = ajVar;
    }

    @Override // io.fabric.sdk.android.services.network.AbstractC17693e
    /* renamed from: a */
    public InputStream mo17493a() {
        return this.f12575b.m56564a();
    }

    @Override // io.fabric.sdk.android.services.network.AbstractC17693e
    /* renamed from: b */
    public String mo17492b() {
        return this.f12575b.m56563b();
    }

    @Override // io.fabric.sdk.android.services.network.AbstractC17693e
    /* renamed from: c */
    public String[] mo17491c() {
        return this.f12575b.m56562c();
    }
}
