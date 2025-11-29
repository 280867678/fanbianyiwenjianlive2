package com.google.firebase.iid;

import android.content.Intent;

/* renamed from: com.google.firebase.iid.ad */
/* loaded from: classes.dex */
final class RunnableC4094ad implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ Intent f23144a;

    /* renamed from: b */
    private final /* synthetic */ Intent f23145b;

    /* renamed from: c */
    private final /* synthetic */ zzc f23146c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC4094ad(zzc zzcVar, Intent intent, Intent intent2) {
        this.f23146c = zzcVar;
        this.f23144a = intent;
        this.f23145b = intent2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f23146c.m13891c(this.f23144a);
        this.f23146c.m13890d(this.f23145b);
    }
}
