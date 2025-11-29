package com.google.android.gms.common.api.internal;

import android.content.Context;
import com.google.android.gms.common.C2772e;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.gms.common.api.internal.al */
/* loaded from: classes.dex */
public final class RunnableC2599al implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ C2598ak f18955a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC2599al(C2598ak akVar) {
        this.f18955a = akVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C2772e eVar;
        Context context;
        eVar = this.f18955a.f18937d;
        context = this.f18955a.f18936c;
        eVar.m19186d(context);
    }
}
