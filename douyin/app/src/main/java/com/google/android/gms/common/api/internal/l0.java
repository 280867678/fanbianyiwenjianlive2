package com.google.android.gms.common.api.internal;

import android.content.Context;
import com.google.android.gms.common.e;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class l0 implements Runnable {
    private final /* synthetic */ k0 o0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public l0(k0 k0Var) {
        this.o0 = k0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e eVar;
        Context context;
        eVar = this.o0.f5839d;
        context = this.o0.f5838c;
        eVar.a(context);
    }
}
