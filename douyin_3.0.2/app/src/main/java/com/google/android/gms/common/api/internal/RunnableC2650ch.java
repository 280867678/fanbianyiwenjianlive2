package com.google.android.gms.common.api.internal;

import com.google.android.gms.signin.internal.zaj;

/* renamed from: com.google.android.gms.common.api.internal.ch */
/* loaded from: classes.dex */
final class RunnableC2650ch implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ zaj f19063a;

    /* renamed from: b */
    private final /* synthetic */ BinderC2648cf f19064b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC2650ch(BinderC2648cf cfVar, zaj zajVar) {
        this.f19064b = cfVar;
        this.f19063a = zajVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f19064b.m19627b(this.f19063a);
    }
}
