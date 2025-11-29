package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.ConnectionResult;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.gms.common.api.internal.cg */
/* loaded from: classes.dex */
public final class RunnableC2649cg implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ BinderC2648cf f19062a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC2649cg(BinderC2648cf cfVar) {
        this.f19062a = cfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC2651ci ciVar;
        ciVar = this.f19062a.f19061j;
        ciVar.mo19422b(new ConnectionResult(4));
    }
}
