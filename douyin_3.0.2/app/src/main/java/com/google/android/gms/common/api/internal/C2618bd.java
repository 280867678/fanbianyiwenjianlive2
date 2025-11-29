package com.google.android.gms.common.api.internal;

import java.lang.ref.WeakReference;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.gms.common.api.internal.bd */
/* loaded from: classes.dex */
public final class C2618bd extends AbstractC2632br {

    /* renamed from: a */
    private WeakReference<C2610aw> f19008a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2618bd(C2610aw awVar) {
        this.f19008a = new WeakReference<>(awVar);
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2632br
    /* renamed from: a */
    public final void mo19571a() {
        C2610aw awVar = this.f19008a.get();
        if (awVar != null) {
            awVar.m19671q();
        }
    }
}
