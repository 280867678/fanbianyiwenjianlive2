package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.ConnectionResult;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.gms.common.api.internal.cg */
/* loaded from: classes.dex */
public final class RunnableC3012cg implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ BinderC3011cf f21088a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3012cg(BinderC3011cf cfVar) {
        this.f21088a = cfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC3014ci ciVar;
        ciVar = this.f21088a.f21087j;
        ciVar.mo22007b(new ConnectionResult(4));
    }
}
