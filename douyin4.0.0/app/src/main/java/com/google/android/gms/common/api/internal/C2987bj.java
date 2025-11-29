package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.internal.ComponentCallbacks2C3004c;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.gms.common.api.internal.bj */
/* loaded from: classes.dex */
public final class C2987bj implements ComponentCallbacks2C3004c.AbstractC3005a {

    /* renamed from: a */
    private final /* synthetic */ C3058g f21053a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2987bj(C3058g gVar) {
        this.f21053a = gVar;
    }

    @Override // com.google.android.gms.common.api.internal.ComponentCallbacks2C3004c.AbstractC3005a
    /* renamed from: a */
    public final void mo16782a(boolean z) {
        this.f21053a.f21220q.sendMessage(this.f21053a.f21220q.obtainMessage(1, Boolean.valueOf(z)));
    }
}
