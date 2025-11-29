package com.google.android.gms.common.api.internal;

import com.google.android.gms.signin.internal.zaj;

/* renamed from: com.google.android.gms.common.api.internal.ch */
/* loaded from: classes.dex */
final class RunnableC3013ch implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ zaj f21089a;

    /* renamed from: b */
    private final /* synthetic */ BinderC3011cf f21090b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3013ch(BinderC3011cf cfVar, zaj zajVar) {
        this.f21090b = cfVar;
        this.f21089a = zajVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f21090b.m22212b(this.f21089a);
    }
}
