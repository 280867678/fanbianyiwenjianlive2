package com.google.android.gms.common.api.internal;

import java.lang.ref.WeakReference;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.gms.common.api.internal.bd */
/* loaded from: classes.dex */
public final class C2981bd extends AbstractC2995br {

    /* renamed from: a */
    private WeakReference<C2973aw> f21034a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2981bd(C2973aw awVar) {
        this.f21034a = new WeakReference<>(awVar);
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2995br
    /* renamed from: a */
    public final void mo22156a() {
        C2973aw awVar = this.f21034a.get();
        if (awVar != null) {
            awVar.m22256q();
        }
    }
}
