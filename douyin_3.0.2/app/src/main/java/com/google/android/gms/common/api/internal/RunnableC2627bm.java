package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.internal.C2695g;

/* renamed from: com.google.android.gms.common.api.internal.bm */
/* loaded from: classes.dex */
final class RunnableC2627bm implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ ConnectionResult f19030a;

    /* renamed from: b */
    private final /* synthetic */ C2695g.C2696a f19031b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC2627bm(C2695g.C2696a aVar, ConnectionResult connectionResult) {
        this.f19031b = aVar;
        this.f19030a = connectionResult;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f19031b.mo19465a(this.f19030a);
    }
}
