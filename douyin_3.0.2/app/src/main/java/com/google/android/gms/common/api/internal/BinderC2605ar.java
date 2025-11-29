package com.google.android.gms.common.api.internal;

import androidx.annotation.BinderThread;
import com.google.android.gms.signin.internal.BinderC3791c;
import com.google.android.gms.signin.internal.zaj;
import java.lang.ref.WeakReference;

/* renamed from: com.google.android.gms.common.api.internal.ar */
/* loaded from: classes.dex */
final class BinderC2605ar extends BinderC3791c {

    /* renamed from: a */
    private final WeakReference<C2598ak> f18966a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public BinderC2605ar(C2598ak akVar) {
        this.f18966a = new WeakReference<>(akVar);
    }

    @Override // com.google.android.gms.signin.internal.BinderC3791c, com.google.android.gms.signin.internal.AbstractC3792d
    @BinderThread
    /* renamed from: a */
    public final void mo15630a(zaj zajVar) {
        C2620bf bfVar;
        C2598ak akVar = this.f18966a.get();
        if (akVar != null) {
            bfVar = akVar.f18934a;
            bfVar.m19657a(new C2606as(this, akVar, akVar, zajVar));
        }
    }
}
