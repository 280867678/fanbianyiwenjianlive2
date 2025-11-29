package com.google.android.gms.common.api.internal;

import android.content.Context;
import com.google.android.gms.common.C3135e;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.gms.common.api.internal.al */
/* loaded from: classes.dex */
public final class RunnableC2962al implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ C2961ak f20981a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC2962al(C2961ak akVar) {
        this.f20981a = akVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C3135e eVar;
        Context context;
        eVar = this.f20981a.f20963d;
        context = this.f20981a.f20962c;
        eVar.m21771d(context);
    }
}
