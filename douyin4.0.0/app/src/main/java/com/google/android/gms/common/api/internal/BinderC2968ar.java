package com.google.android.gms.common.api.internal;

import androidx.annotation.BinderThread;
import com.google.android.gms.signin.internal.BinderC4154c;
import com.google.android.gms.signin.internal.zaj;
import java.lang.ref.WeakReference;

/* renamed from: com.google.android.gms.common.api.internal.ar */
/* loaded from: classes.dex */
final class BinderC2968ar extends BinderC4154c {

    /* renamed from: a */
    private final WeakReference<C2961ak> f20992a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public BinderC2968ar(C2961ak akVar) {
        this.f20992a = new WeakReference<>(akVar);
    }

    @Override // com.google.android.gms.signin.internal.BinderC4154c, com.google.android.gms.signin.internal.AbstractC4155d
    @BinderThread
    /* renamed from: a */
    public final void mo18215a(zaj zajVar) {
        C2983bf bfVar;
        C2961ak akVar = this.f20992a.get();
        if (akVar != null) {
            bfVar = akVar.f20960a;
            bfVar.m22242a(new C2969as(this, akVar, akVar, zajVar));
        }
    }
}
