package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.internal.C3058g;

/* renamed from: com.google.android.gms.common.api.internal.bm */
/* loaded from: classes.dex */
final class RunnableC2990bm implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ ConnectionResult f21056a;

    /* renamed from: b */
    private final /* synthetic */ C3058g.C3059a f21057b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC2990bm(C3058g.C3059a aVar, ConnectionResult connectionResult) {
        this.f21057b = aVar;
        this.f21056a = connectionResult;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f21057b.mo22050a(this.f21056a);
    }
}
