package com.google.android.gms.common.api.internal;

import android.app.Dialog;

/* renamed from: com.google.android.gms.common.api.internal.df */
/* loaded from: classes.dex */
final class C2678df extends AbstractC2632br {

    /* renamed from: a */
    private final /* synthetic */ Dialog f19120a;

    /* renamed from: b */
    private final /* synthetic */ RunnableC2677de f19121b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2678df(RunnableC2677de deVar, Dialog dialog) {
        this.f19121b = deVar;
        this.f19120a = dialog;
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2632br
    /* renamed from: a */
    public final void mo19571a() {
        this.f19121b.f19118a.m19574h();
        if (this.f19120a.isShowing()) {
            this.f19120a.dismiss();
        }
    }
}
