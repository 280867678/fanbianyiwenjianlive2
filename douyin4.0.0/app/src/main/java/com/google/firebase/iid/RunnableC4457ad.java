package com.google.firebase.iid;

import android.content.Intent;

/* renamed from: com.google.firebase.iid.ad */
/* loaded from: classes2.dex */
final class RunnableC4457ad implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ Intent f25170a;

    /* renamed from: b */
    private final /* synthetic */ Intent f25171b;

    /* renamed from: c */
    private final /* synthetic */ zzc f25172c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC4457ad(zzc zzcVar, Intent intent, Intent intent2) {
        this.f25172c = zzcVar;
        this.f25170a = intent;
        this.f25171b = intent2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f25172c.m16476c(this.f25170a);
        this.f25172c.m16475d(this.f25171b);
    }
}
