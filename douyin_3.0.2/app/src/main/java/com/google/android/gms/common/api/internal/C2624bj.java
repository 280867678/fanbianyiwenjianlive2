package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.internal.ComponentCallbacks2C2641c;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.gms.common.api.internal.bj */
/* loaded from: classes.dex */
public final class C2624bj implements ComponentCallbacks2C2641c.AbstractC2642a {

    /* renamed from: a */
    private final /* synthetic */ C2695g f19027a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2624bj(C2695g gVar) {
        this.f19027a = gVar;
    }

    @Override // com.google.android.gms.common.api.internal.ComponentCallbacks2C2641c.AbstractC2642a
    /* renamed from: a */
    public final void mo14197a(boolean z) {
        this.f19027a.f19194q.sendMessage(this.f19027a.f19194q.obtainMessage(1, Boolean.valueOf(z)));
    }
}
